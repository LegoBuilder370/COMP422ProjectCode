import java.util.HashSet;
import java.util.Objects;

public class MyTuple {

    HashSet<Integer> mask;
    int lastCity;

    public MyTuple(HashSet<Integer> mask, int lastCity) {
        this.mask = mask;
        this.lastCity = lastCity;
    }

    public HashSet<Integer> getMask() {
        return mask;
    }

    public void setMask(HashSet<Integer> mask) {
        this.mask = mask;
    }

    public int getLastCity() {
        return lastCity;
    }

    public void setLastCity(int lastCity) {
        this.lastCity = lastCity;
    }

    @Override
    public String toString() {
        return "MyTuple{" +
                mask +
                ", " + lastCity +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || !(object instanceof MyTuple)) {
            return false;
        }

        MyTuple other = (MyTuple) object;
        if (this.lastCity == other.lastCity && this.mask.equals(other.mask)) {
            return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(mask, lastCity);
    }
}
