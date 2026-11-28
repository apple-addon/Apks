package p293O;

import p984z0.C25532J;

/* JADX INFO: renamed from: O.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4257v {

    /* JADX INFO: renamed from: a */
    public static final C25532J f14453a = new C25532J(new C4254u(0));

    /* JADX INFO: renamed from: b */
    public static final a f14454b = new a();

    /* JADX INFO: renamed from: O.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4251t {
        @Override // p293O.InterfaceC4251t
        /* JADX INFO: renamed from: a */
        public final float mo6419a(float f10, float f11, float f12) {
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
