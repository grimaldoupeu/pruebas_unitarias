package pe.edu.upeu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para MergeTwoListsImpl
 * Incluye tests con JUnit 5 y Mockito
 */
class MergeTwoListsTest {

    @Spy
    @InjectMocks
    private MergeTwoListsImpl mergeTwoLists;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Nested
    @DisplayName("Tests de los Ejemplos del Ejercicio")
    class EjemplosTest {

        @Test
        @DisplayName("Ejemplo 1: list1 = [1,2,4], list2 = [1,3,4] → [1,1,2,3,4,4]")
        void testEjemplo1() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 2, 4});
            ListNode list2 = mergeTwoLists.createList(new int[]{1, 3, 4});
            int[] expected = {1, 1, 2, 3, 4, 4};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
            verify(mergeTwoLists, times(1)).mergeTwoLists(any(), any());
        }

        @Test
        @DisplayName("Ejemplo 2: list1 = [], list2 = [] → []")
        void testEjemplo2() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{});
            ListNode list2 = mergeTwoLists.createList(new int[]{});
            int[] expected = {};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Ejemplo 3: list1 = [], list2 = [0] → [0]")
        void testEjemplo3() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{});
            ListNode list2 = mergeTwoLists.createList(new int[]{0});
            int[] expected = {0};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }
    }

    @Nested
    @DisplayName("Tests de Casos Extremos")
    class CasosExtremosTest {

        @Test
        @DisplayName("Primera lista null")
        void testPrimeraListaNull() {
            // Arrange
            ListNode list1 = null;
            ListNode list2 = mergeTwoLists.createList(new int[]{1, 2, 3});
            int[] expected = {1, 2, 3};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Segunda lista null")
        void testSegundaListaNull() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 2, 3});
            ListNode list2 = null;
            int[] expected = {1, 2, 3};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Ambas listas null")
        void testAmbasListasNull() {
            // Arrange
            ListNode list1 = null;
            ListNode list2 = null;

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);

            // Assert
            assertNull(result);
        }

        @Test
        @DisplayName("Listas con un solo elemento")
        void testUnSoloElemento() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{5});
            ListNode list2 = mergeTwoLists.createList(new int[]{3});
            int[] expected = {3, 5};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }
    }

    @Nested
    @DisplayName("Tests de Restricciones")
    class RestriccionesTest {

        @Test
        @DisplayName("Valores en el rango [-100, 100]")
        void testRangoValores() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{-100, -50, 0});
            ListNode list2 = mergeTwoLists.createList(new int[]{50, 100});

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            for (int val : actual) {
                assertTrue(val >= -100 && val <= 100,
                        "Todos los valores deben estar en [-100, 100]");
            }
        }

        @Test
        @DisplayName("Número de nodos dentro del límite (máximo 50)")
        void testLimiteNodos() {
            // Arrange
            int[] arr1 = new int[25];
            int[] arr2 = new int[25];
            for (int i = 0; i < 25; i++) {
                arr1[i] = i * 2;
                arr2[i] = i * 2 + 1;
            }
            ListNode list1 = mergeTwoLists.createList(arr1);
            ListNode list2 = mergeTwoLists.createList(arr2);

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertTrue(actual.length <= 50,
                    "El número de nodos debe ser ≤ 50");
        }
    }

    @Nested
    @DisplayName("Tests de Orden y Estructura")
    class OrdenEstructuraTest {

        @Test
        @DisplayName("La lista resultante está en orden no decreciente")
        void testOrdenNoDecreciente() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 5, 9, 15});
            ListNode list2 = mergeTwoLists.createList(new int[]{2, 6, 10, 20});

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);

            // Assert
            ListNode current = result;
            while (current != null && current.getNext() != null) {
                assertTrue(current.getVal() <= current.getNext().getVal(),
                        "Los valores deben estar en orden no decreciente");
                current = current;
            }
        }

        @Test
        @DisplayName("Todos elementos de list1 menores que list2")
        void testList1MenorQueList2() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 2, 3});
            ListNode list2 = mergeTwoLists.createList(new int[]{10, 20, 30});
            int[] expected = {1, 2, 3, 10, 20, 30};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Listas con valores duplicados")
        void testValoresDuplicados() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 1, 2, 2});
            ListNode list2 = mergeTwoLists.createList(new int[]{1, 2, 3, 3});
            int[] expected = {1, 1, 1, 2, 2, 2, 3, 3};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Listas de diferente tamaño")
        void testDiferentesTamanos() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 3, 5, 7, 9});
            ListNode list2 = mergeTwoLists.createList(new int[]{2, 4});
            int[] expected = {1, 2, 3, 4, 5, 7, 9};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }
    }

    @Nested
    @DisplayName("Tests de Métodos Auxiliares")
    class MetodosAuxiliaresTest {

        @Test
        @DisplayName("createList crea correctamente una lista")
        void testCreateList() {
            // Arrange
            int[] values = {1, 2, 3, 4, 5};

            // Act
            ListNode result = mergeTwoLists.createList(values);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(values, actual);
            verify(mergeTwoLists, times(1)).createList(values);
            verify(mergeTwoLists, times(1)).toArray(result);
        }

        @Test
        @DisplayName("toArray convierte correctamente a array")
        void testToArray() {
            // Arrange
            ListNode head = new ListNode(1);
            head.next = new ListNode(2);
            head.next.next = new ListNode(3);
            int[] expected = {1, 2, 3};

            // Act
            int[] actual = mergeTwoLists.toArray(head);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("printList imprime correctamente")
        void testPrintList() {
            // Arrange
            ListNode list = mergeTwoLists.createList(new int[]{1, 2, 3});

            // Act
            String result = mergeTwoLists.printList(list);

            // Assert
            assertEquals("[1,2,3]", result);
        }

        @Test
        @DisplayName("printList con lista vacía")
        void testPrintListVacia() {
            // Arrange
            ListNode list = null;

            // Act
            String result = mergeTwoLists.printList(list);

            // Assert
            assertEquals("[]", result);
        }

        @Test
        @DisplayName("createList con array vacío retorna null")
        void testCreateListVacia() {
            // Arrange
            int[] values = {};

            // Act
            ListNode result = mergeTwoLists.createList(values);

            // Assert
            assertNull(result);
        }

        @Test
        @DisplayName("createList con array null retorna null")
        void testCreateListNull() {
            // Arrange
            int[] values = null;

            // Act
            ListNode result = mergeTwoLists.createList(values);

            // Assert
            assertNull(result);
        }
    }

    @Nested
    @DisplayName("Tests con Valores Negativos")
    class ValoresNegativosTest {

        @Test
        @DisplayName("Listas con valores negativos")
        void testValoresNegativos() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{-10, -5, 0});
            ListNode list2 = mergeTwoLists.createList(new int[]{-8, -3, 2});
            int[] expected = {-10, -8, -5, -3, 0, 2};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Solo valores negativos")
        void testSoloNegativos() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{-20, -10});
            ListNode list2 = mergeTwoLists.createList(new int[]{-15, -5});
            int[] expected = {-20, -15, -10, -5};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }

        @Test
        @DisplayName("Mezcla de valores positivos y negativos")
        void testMezclaPositivosNegativos() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{-5, 0, 5});
            ListNode list2 = mergeTwoLists.createList(new int[]{-3, 3, 10});
            int[] expected = {-5, -3, 0, 3, 5, 10};

            // Act
            ListNode result = mergeTwoLists.mergeTwoLists(list1, list2);
            int[] actual = mergeTwoLists.toArray(result);

            // Assert
            assertArrayEquals(expected, actual);
        }
    }

    @Nested
    @DisplayName("Tests con Mockito - Verificación de llamadas")
    class MockitoVerificacionTest {

        @Test
        @DisplayName("Verificar que mergeTwoLists es llamado correctamente")
        void testVerificarLlamadaMergeTwoLists() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 2});
            ListNode list2 = mergeTwoLists.createList(new int[]{3, 4});

            // Act
            mergeTwoLists.mergeTwoLists(list1, list2);

            // Assert
            verify(mergeTwoLists, times(1)).mergeTwoLists(list1, list2);
        }

        @Test
        @DisplayName("Verificar múltiples llamadas a createList")
        void testVerificarMultiplesLlamadasCreateList() {
            // Arrange & Act
            mergeTwoLists.createList(new int[]{1, 2, 3});
            mergeTwoLists.createList(new int[]{4, 5, 6});
            mergeTwoLists.createList(new int[]{7, 8, 9});

            // Assert
            verify(mergeTwoLists, times(3)).createList(any(int[].class));
        }

        @Test
        @DisplayName("Verificar que toArray nunca es llamado cuando no se usa")
        void testVerificarToArrayNoLlamado() {
            // Arrange
            ListNode list1 = mergeTwoLists.createList(new int[]{1, 2});
            ListNode list2 = mergeTwoLists.createList(new int[]{3, 4});

            // Act
            mergeTwoLists.mergeTwoLists(list1, list2);

            // Assert - toArray no debe ser llamado solo con merge
            verify(mergeTwoLists, never()).toArray(any());
        }
    }
}