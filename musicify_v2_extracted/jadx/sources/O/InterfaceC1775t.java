package O;

import I.C1250l0;
import I.C1251m;

/* JADX INFO: renamed from: O.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1775t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14241a = a.f14242a;

    /* JADX INFO: renamed from: O.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f14242a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1250l0 f14243b = C1251m.e(0.0f, 0.0f, null, 7);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0143a f14244c = new C0143a();

        /* JADX INFO: renamed from: O.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0143a implements InterfaceC1775t {
        }
    }

    default float a(float f10, float f11, float f12) {
        f14241a.getClass();
        float f13 = f11 + f10;
        if ((f10 >= 0.0f && f13 <= f12) || (f10 < 0.0f && f13 > f12)) {
            return 0.0f;
        }
        float f14 = f13 - f12;
        return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
    }
}
