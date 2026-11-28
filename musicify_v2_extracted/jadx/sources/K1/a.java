package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9856a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f9856a, ((a) obj).f9856a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9856a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f9856a + ')';
    }
}
