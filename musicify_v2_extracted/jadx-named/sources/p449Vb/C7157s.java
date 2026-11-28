package p449Vb;

/* JADX INFO: renamed from: Vb.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7157s {

    /* JADX INFO: renamed from: a */
    public final float f24368a;

    public C7157s(float f10) {
        this.f24368a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7157s) && Float.compare(this.f24368a, ((C7157s) obj).f24368a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24368a);
    }

    public final String toString() {
        return "DeterminateProgress(progress=" + this.f24368a + ")";
    }
}
