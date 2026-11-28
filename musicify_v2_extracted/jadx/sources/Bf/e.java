package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends d {
    @Override // Bf.d
    public final void c(m mVar, float f10, float f11) {
        mVar.f(f11 * f10, 180.0f, 90.0f);
        double d10 = f11;
        double d11 = f10;
        mVar.e((float) (Math.sin(Math.toRadians(90.0f)) * d10 * d11), (float) (Math.sin(Math.toRadians(0.0f)) * d10 * d11));
    }
}
