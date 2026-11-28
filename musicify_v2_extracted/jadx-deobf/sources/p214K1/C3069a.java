package p214K1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: K1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C3069a {

    /* JADX INFO: renamed from: a */
    public final float f9968a;

    public final boolean equals(Object obj) {
        if (obj instanceof C3069a) {
            return Float.compare(this.f9968a, ((C3069a) obj).f9968a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9968a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f9968a + ')';
    }
}
