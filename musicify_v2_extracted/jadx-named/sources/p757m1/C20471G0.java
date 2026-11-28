package p757m1;

/* JADX INFO: renamed from: m1.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20471G0 {
    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX INFO: renamed from: a */
    public static final float m27017a(AbstractC20556y0.a aVar, boolean z10, AbstractC20469F0[] abstractC20469F0Arr, float f10) {
        float f11 = Float.NaN;
        for (AbstractC20469F0 abstractC20469F0 : abstractC20469F0Arr) {
            float fMo27055d = aVar.mo27055d(abstractC20469F0);
            if (Float.isNaN(f11)) {
                f11 = fMo27055d;
            } else if (z10 == (fMo27055d > f11)) {
                f11 = fMo27055d;
            }
        }
        return Float.isNaN(f11) ? f10 : f11;
    }
}
