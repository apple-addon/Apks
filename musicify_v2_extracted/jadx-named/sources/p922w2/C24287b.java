package p922w2;

import java.util.Objects;

/* JADX INFO: renamed from: w2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24287b<F, S> {

    /* JADX INFO: renamed from: a */
    public final F f82021a;

    /* JADX INFO: renamed from: b */
    public final S f82022b;

    public C24287b(F f10, S s10) {
        this.f82021a = f10;
        this.f82022b = s10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C24287b)) {
            return false;
        }
        C24287b c24287b = (C24287b) obj;
        return Objects.equals(c24287b.f82021a, this.f82021a) && Objects.equals(c24287b.f82022b, this.f82022b);
    }

    public final int hashCode() {
        F f10 = this.f82021a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f82022b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f82021a + " " + this.f82022b + "}";
    }
}
