package O;

/* JADX INFO: renamed from: O.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1779v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.J f14272a = new p506z0.J(new C1777u(0));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14273b = new a();

    /* JADX INFO: renamed from: O.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1775t {
        @Override // O.InterfaceC1775t
        public final float a(float f10, float f11, float f12) {
            float fAbs = Math.abs((f11 + f10) - f10);
            float f13 = (0.3f * f12) - (0.0f * fAbs);
            float f14 = f12 - f13;
            if ((fAbs <= f12) && f14 < fAbs) {
                f13 = f12 - fAbs;
            }
            return f10 - f13;
        }
    }
}
