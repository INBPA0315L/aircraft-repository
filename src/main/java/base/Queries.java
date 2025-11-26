package base;

import lombok.NonNull;

import java.util.List;
import java.util.Set;

/**
 * Defines queries for your {@link Repository} implementation.
 *
 * @param <T> the type of your entity (first class)
 * @param <U> the type of your nested class (second class)
 * @param <V> the type of your enum class
 */
public interface Queries<T, U, V extends Enum<V>> {

    /**
     * {@return the earliest release year in the dataset}
     */
    int findEarliestReleaseYear();

    /**
     * Returns the sorted copy of the dataset using the {@link Comparable} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the code (ascending)
     *     <li> the release year (descending)
     *     <li> the type (ascending)
     * </ol>
     * </p>
     *
     * <p>
     * Notes:
     * <ol>
     *     <li>The method cannot modify the original list.
     *     <li>This task includes the implementation of the {@link Comparable} interface in your model class due to its nature.
     * </ol>
     * </p>
     *
     * @return the sorted copy of the list
     */
    List<T> orderAircraftsUsingComparable();

    /**
     * Returns the sorted copy of the dataset using the {@link java.util.Comparator} interface.
     *
     * <p>
     * The stages:
     * <ol>
     *     <li> the code (descending)
     *     <li> the release year (ascending)
     *     <li> the type (descending)
     * </ol>
     * </p>
     *
     * <p>
     * Notes:
     * <ol>
     *     <li>The method cannot modify the original list.
     * </ol>
     * </p>
     *
     * @return the sorted copy of the list
     */
    List<T> orderAircraftsUsingComparator();

    /**
     * {@return the first configuration used by the given airline}
     *
     * @param airline the airline
     */
    U findFirstConfigurationByAirline(
            @NonNull String airline);

    /**
     * {@return the codes of those aircrafts that have any configuration with the given popularity}
     *
     * @param popularity the popularity
     */
    Set<String> findAircraftCodesByPopularity(
            int popularity);

    /**
     * {@return all the aircrafts that were built by the given manufacturer but are not operated by the given airline}
     *
     * @param manufacturer the manufacturer
     * @param airline      the airline
     */
    List<T> findAircraftsByManufacturerWithoutAirline(
            @NonNull V manufacturer,
            @NonNull String airline);
}