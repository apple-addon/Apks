package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26597e;

    public e(float f10) {
        super(null);
        this.f26597e = f10;
    }

    @Override // Y1.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            float fG = g();
            float fG2 = ((e) obj).g();
            if ((Float.isNaN(fG) && Float.isNaN(fG2)) || fG == fG2) {
                return true;
            }
        }
        return false;
    }

    @Override // Y1.c
    public final float g() {
        char[] cArr;
        if (Float.isNaN(this.f26597e) && (cArr = this.f26593a) != null && cArr.length >= 1) {
            this.f26597e = Float.parseFloat(f());
        }
        return this.f26597e;
    }

    @Override // Y1.c
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f10 = this.f26597e;
        return iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }

    @Override // Y1.c
    public final int n() {
        char[] cArr;
        if (Float.isNaN(this.f26597e) && (cArr = this.f26593a) != null && cArr.length >= 1) {
            this.f26597e = Integer.parseInt(f());
        }
        return (int) this.f26597e;
    }
}
