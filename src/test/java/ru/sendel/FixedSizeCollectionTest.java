package ru.sendel;

import static org.assertj.core.api.Assertions.as;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.InstanceOfAssertFactories.LIST;
import static org.junit.jupiter.api.Assertions.*;

class FixedSizeCollectionTest {

    // Проверяет, что новая коллекция создается пустой
    @Test
    void whenCollectionIsCreated_thenSizeZero() {
        var collection = new FixedSizeCollection<String>(3);
        assertThat(collection).hasSize(0);
    }

    // Проверяет, что после добавления элемента размер увеличивается и элемент присутствует в коллекции
    @Test
    void whenAddElement_thenSizeOneAndElementExistInCollection() {
        var collection = new FixedSizeCollection<Integer>(3);
        collection.add(5);

        assertThat(collection).hasSize(1);
        assertThat(collection).containsExactlyInAnyOrderElementsOf(List.of(5));
    }

    // Проверяет, что add возвращает true при успешном добавлении и false при переполнении
    @Test
    void whenAddElementsSuccessful_thenReturnTrue() {
        var collection = new FixedSizeCollection<Integer>(1);
        assertThat(collection.add(6)).isTrue();
        assertThat(collection.add(6)).isFalse();
    }

    // Проверяет, что добавление null запрещено и коллекция не изменяется
    @Test
    void whenAddNull_NothingChanges() {
        var collection = new FixedSizeCollection<String>(6);
        assertThat(collection.add(null)).isFalse();
        assertThat(collection).hasSize(0);
    }

    // Проверяет корректную работу поиска существующего и отсутствующего элемента
    @Test
    void whenSearchInCollectionExistentElement_thenFoundIt() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("f");
        collection.add("a");

        assertThat(collection.contains("f")).isTrue();
        assertThat(collection.contains("b")).isFalse();
        assertThat(collection.contains(null)).isFalse();
    }

    // Проверяет, что containsAll находит все элементы другой коллекции
    @Test
    void whenSearchInCollectionExistentElements_thenFoundThem() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("f");
        collection.add("a");
        collection.add("h");
        collection.add("r");

        var otherCollection = new FixedSizeCollection<String>(2);
        otherCollection.add("f");
        otherCollection.add("h");

        assertThat(collection.containsAll(otherCollection)).isTrue();
    }

    // Проверяет, что addAll добавляет все элементы из другой коллекции
    @Test
    void whenAddOtherCollection_thenAllElementsAddes() {
        var collection = new FixedSizeCollection<Integer>(8);
        collection.add(6);
        collection.add(7);

        var otherCollection = new FixedSizeCollection<Integer>(8);
        otherCollection.add(9);
        otherCollection.add(7);

        assertThat(collection.addAll(otherCollection)).isTrue();
        assertThat(collection).containsExactlyInAnyOrder(6, 7, 7, 9);
    }

    // Проверяет удаление существующего элемента и возврат false для отсутствующего
    @Test
    void whenRemoveExistentElement_thenReturnTrueAndRemoveIt() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("f");
        collection.add("a");

        assertThat(collection.remove("f")).isTrue();
        assertThat(collection.remove("h")).isFalse();
        assertThat(collection).containsExactlyInAnyOrder("a").hasSize(1);
    }

    // Проверяет, что removeAll удаляет все элементы, содержащиеся в другой коллекции
    @Test
    void whenRemoveByAnotherCollection_thenThoseElementsNotFound() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("f");
        collection.add("a");
        collection.add("a");
        collection.add("b");
        collection.add("c");
        collection.add("e");

        var otherCollection = new FixedSizeCollection<String>(6);
        otherCollection.add("e");
        otherCollection.add("a");

        assertThat(collection.removeAll(otherCollection)).isTrue();
        assertThat(collection).containsExactlyInAnyOrder("f", "b", "c").hasSize(3);
    }

    // Проверяет, что clear удаляет все элементы из коллекции
    @Test
    void whenClearCollection_thenSizeZeroAndNoElements() {
        var collectin = new FixedSizeCollection<String>(6);
        collectin.add("f");
        collectin.add("a");
        collectin.add("a");

        collectin.clear();

        assertThat(collectin).hasSize(0).containsExactlyInAnyOrderElementsOf(List.of());
    }

    // Проверяет, что toArray возвращает новый массив со всеми элементами коллекции
    @Test
    void whenToArray_thenAlwaysNewArray() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("f");
        collection.add("a");
        collection.add("a");

        Object[] actual = collection.toArray();

        assertThat(actual).isEqualTo(new Object[]{"f", "a", "a"});

    }

    // Проверяет, что типизированный toArray возвращает новый массив нужного типа
    @Test
    void whenToArrayWithType_thenAlwaysNewArray() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("f");
        collection.add("a");
        collection.add("a");

        String[] actual = collection.toArray(new String[0]);

        assertThat(actual).containsExactly("f", "a", "a");
    }

    // Проверяет, что retainAll оставляет только элементы, присутствующие в другой коллекции
    @Test
    void whenRetainExistingElementsThenCollectionChanged() {
        var collection = new FixedSizeCollection<String>(6);
        collection.add("a");
        collection.add("b");
        collection.add("c");
        collection.add("d");

        var other = new FixedSizeCollection<String>(3);
        other.add("b");
        other.add("d");

        boolean result = collection.retainAll(other);

        assertThat(result).isTrue();
        assertThat(collection).hasSize(2);
        assertThat(collection.toArray()).containsExactly("b", "d");
    }

    // Проверяет, что retainAll возвращает false, если коллекция не изменилась
    @Test
    void whenAllElementsRetainedThenReturnFalse() {
        var collection = new FixedSizeCollection<String>(4);
        collection.add("a");
        collection.add("b");

        var other = new FixedSizeCollection<String>(3);
        other.add("a");
        other.add("b");
        other.add("c");

        boolean result = collection.retainAll(other);

        assertThat(result).isFalse();
        assertThat(collection.toArray()).containsExactly("a", "b");
    }

    // Проверяет, что retainAll очищает коллекцию, если общих элементов нет
    @Test
    void whenNoElementsRetainedThenCollectionBecomesEmpty() {
        var collection = new FixedSizeCollection<String>(4);
        collection.add("a");
        collection.add("b");

        var other = new FixedSizeCollection<String>(2);
        other.add("x");
        other.add("y");

        boolean result = collection.retainAll(other);

        assertThat(result).isTrue();
        assertThat(collection).isEmpty();
    }
}
