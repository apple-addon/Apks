package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G f27979c = new G(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27981b;

    public G(long j10, long j11) {
        this.f27980a = j10;
        this.f27981b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G.class == obj.getClass()) {
            G g10 = (G) obj;
            if (this.f27980a == g10.f27980a && this.f27981b == g10.f27981b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f27980a) * 31) + ((int) this.f27981b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.f27980a);
        sb2.append(", position=");
        return F9.k.b(this.f27981b, "]", sb2);
    }
}
