package p740l0;

import android.view.inputmethod.HandwritingGesture;
import kotlin.Pair;
import p032Ba.C0308c0;
import p089E1.C0949I;
import p089E1.C0967b;
import p089E1.C0973h;
import p089E1.InterfaceC0975j;
import p195J3.C2521r;
import p292Nj.C4130u0;
import p558b0.C9664b1;
import p723k0.C19631a;
import p723k0.C19635e;
import p723k0.C19637g;
import p769n0.EnumC20716c;
import p902ui.C23539j;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: l0.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20075j0 {
    /* JADX INFO: renamed from: a */
    public static int m26597a(C20085m1 c20085m1, HandwritingGesture handwritingGesture) {
        C19635e c19635e = c20085m1.f64948a;
        C9664b1 c9664b1 = c20085m1.f64949b;
        EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
        c19635e.f63351b.m26195a().m26636b();
        C19631a c19631a = c19635e.f63351b;
        c19631a.f63337g = null;
        c20085m1.m26633l(c19631a);
        C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        C20085m1.m26622h(c20085m1, fallbackText, null, false, 12);
        return 5;
    }

    /* JADX INFO: renamed from: b */
    public static int m26598b(HandwritingGesture handwritingGesture, C0308c0 c0308c0) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        c0308c0.invoke(new C0967b(fallbackText, 1));
        return 5;
    }

    /* JADX INFO: renamed from: c */
    public static void m26599c(C20085m1 c20085m1, long j10, int i10) {
        if (C25664W.m31988d(j10)) {
            C19635e c19635e = c20085m1.f64948a;
            C9664b1 c9664b1 = c20085m1.f64949b;
            EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
            c19635e.f63351b.m26195a().m26636b();
            C19631a c19631a = c19635e.f63351b;
            c19631a.f63337g = null;
            c20085m1.m26633l(c19631a);
            C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
            return;
        }
        long jM26628e = c20085m1.m26628e(j10);
        C9664b1 c9664b2 = c20085m1.f64949b;
        EnumC20716c enumC20716c2 = EnumC20716c.MergeIfPossible;
        C19635e c19635e2 = c20085m1.f64948a;
        c19635e2.f63351b.m26195a().m26636b();
        C19631a c19631a2 = c19635e2.f63351b;
        int i11 = (int) (jM26628e >> 32);
        int i12 = (int) (jM26628e & 4294967295L);
        if (i11 >= i12) {
            c19631a2.getClass();
            throw new IllegalArgumentException(C2521r.m4025d(i11, i12, "Do not set reversed or empty range: ", " > "));
        }
        C20005E0 c20005e0 = c19631a2.f63332b;
        c19631a2.f63337g = new Pair<>(new C19637g(i10), new C25664W(C4130u0.m6260d(C23539j.m29860h(i11, 0, c20005e0.length()), C23539j.m29860h(i12, 0, c20005e0.length()))));
        C19635e.m26201a(c19635e2, c9664b2, true, enumC20716c2);
    }

    /* JADX INFO: renamed from: d */
    public static void m26600d(long j10, C25672c c25672c, boolean z10, C0308c0 c0308c0) {
        if (z10) {
            j10 = C20081l0.m26601a(j10, c25672c);
        }
        int i10 = (int) (4294967295L & j10);
        c0308c0.invoke(new C20078k0(new InterfaceC0975j[]{new C0949I(i10, i10), new C0973h(C25664W.m31989e(j10), 0)}));
    }
}
