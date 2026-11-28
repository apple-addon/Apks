package p293O;

import p170I.C2126l0;
import p170I.C2128m;

/* JADX INFO: renamed from: O.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4251t {

    /* JADX INFO: renamed from: a */
    public static final a f14421a = a.f14422a;

    /* JADX INFO: renamed from: O.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f14422a = new a();

        /* JADX INFO: renamed from: b */
        public static final C2126l0 f14423b = C2128m.m3508e(0.0f, 0.0f, null, 7);

        /* JADX INFO: renamed from: c */
        public static final C25999a f14424c = new C25999a();

        /* JADX INFO: renamed from: O.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25999a implements InterfaceC4251t {
        }
    }

    /* JADX INFO: renamed from: a */
    default float mo6419a(float f10, float f11, float f12) {
        f14421a.getClass();
        float f13 = f11 + f10;
        if ((f10 >= 0.0f && f13 <= f12) || (f10 < 0.0f && f13 > f12)) {
            return 0.0f;
        }
        float f14 = f13 - f12;
        return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
    }
}
