package p499Y1;

/* JADX INFO: renamed from: Y1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7892e extends C7890c {

    /* JADX INFO: renamed from: e */
    public float f26955e;

    public C7892e(float f10) {
        super(null);
        this.f26955e = f10;
    }

    @Override // p499Y1.C7890c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7892e) {
            float fMo10361g = mo10361g();
            float fMo10361g2 = ((C7892e) obj).mo10361g();
            if ((Float.isNaN(fMo10361g) && Float.isNaN(fMo10361g2)) || fMo10361g == fMo10361g2) {
                return true;
            }
        }
        return false;
    }

    @Override // p499Y1.C7890c
    /* JADX INFO: renamed from: g */
    public final float mo10361g() {
        char[] cArr;
        if (Float.isNaN(this.f26955e) && (cArr = this.f26951a) != null && cArr.length >= 1) {
            this.f26955e = Float.parseFloat(m10360f());
        }
        return this.f26955e;
    }

    @Override // p499Y1.C7890c
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f10 = this.f26955e;
        return iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }

    @Override // p499Y1.C7890c
    /* JADX INFO: renamed from: n */
    public final int mo10362n() {
        char[] cArr;
        if (Float.isNaN(this.f26955e) && (cArr = this.f26951a) != null && cArr.length >= 1) {
            this.f26955e = Integer.parseInt(m10360f());
        }
        return (int) this.f26955e;
    }
}
