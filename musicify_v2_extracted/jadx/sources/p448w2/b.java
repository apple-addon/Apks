package p448w2;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f80194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f80195b;

    public b(F f10, S s10) {
        this.f80194a = f10;
        this.f80195b = s10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f80194a, this.f80194a) && Objects.equals(bVar.f80195b, this.f80195b);
    }

    public final int hashCode() {
        F f10 = this.f80194a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f80195b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f80194a + " " + this.f80195b + "}";
    }
}
