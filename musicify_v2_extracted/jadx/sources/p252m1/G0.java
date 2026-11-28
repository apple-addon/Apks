package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {
    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float a(y0.a aVar, boolean z10, F0[] f0Arr, float f10) {
        float f11 = Float.NaN;
        for (F0 f12 : f0Arr) {
            float fD = aVar.d(f12);
            if (Float.isNaN(f11)) {
                f11 = fD;
            } else if (z10 == (fD > f11)) {
                f11 = fD;
            }
        }
        return Float.isNaN(f11) ? f10 : f11;
    }
}
