package Vb;

/* JADX INFO: renamed from: Vb.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2590s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24052a;

    public C2590s(float f10) {
        this.f24052a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2590s) && Float.compare(this.f24052a, ((C2590s) obj).f24052a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24052a);
    }

    public final String toString() {
        return "DeterminateProgress(progress=" + this.f24052a + ")";
    }
}
