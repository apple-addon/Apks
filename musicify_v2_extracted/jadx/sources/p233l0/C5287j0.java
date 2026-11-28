package p233l0;

import Ba.c0;
import E1.C1043b;
import E1.C1049h;
import E1.I;
import E1.InterfaceC1051j;
import J3.r;
import Nj.C1727u0;
import android.view.inputmethod.HandwritingGesture;
import kotlin.Pair;
import p024b0.C2991b1;
import p213k0.a;
import p213k0.e;
import p213k0.g;
import p270n0.c;
import p425ui.j;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: renamed from: l0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5287j0 {
    public static int a(m1 m1Var, HandwritingGesture handwritingGesture) {
        e eVar = m1Var.f63325a;
        C2991b1 c2991b1 = m1Var.f63326b;
        c cVar = c.MergeIfPossible;
        eVar.f61749b.a().b();
        a aVar = eVar.f61749b;
        aVar.f61735g = null;
        m1Var.l(aVar);
        e.a(eVar, c2991b1, true, cVar);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        m1.h(m1Var, fallbackText, null, false, 12);
        return 5;
    }

    public static int b(HandwritingGesture handwritingGesture, c0 c0Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        c0Var.invoke(new C1043b(fallbackText, 1));
        return 5;
    }

    public static void c(m1 m1Var, long j10, int i10) {
        if (W.d(j10)) {
            e eVar = m1Var.f63325a;
            C2991b1 c2991b1 = m1Var.f63326b;
            c cVar = c.MergeIfPossible;
            eVar.f61749b.a().b();
            a aVar = eVar.f61749b;
            aVar.f61735g = null;
            m1Var.l(aVar);
            e.a(eVar, c2991b1, true, cVar);
            return;
        }
        long jE = m1Var.e(j10);
        C2991b1 c2991b2 = m1Var.f63326b;
        c cVar2 = c.MergeIfPossible;
        e eVar2 = m1Var.f63325a;
        eVar2.f61749b.a().b();
        a aVar2 = eVar2.f61749b;
        int i11 = (int) (jE >> 32);
        int i12 = (int) (jE & 4294967295L);
        if (i11 >= i12) {
            aVar2.getClass();
            throw new IllegalArgumentException(r.d(i11, i12, "Do not set reversed or empty range: ", " > "));
        }
        E0 e10 = aVar2.f61730b;
        aVar2.f61735g = new Pair<>(new g(i10), new W(C1727u0.d(j.h(i11, 0, e10.length()), j.h(i12, 0, e10.length()))));
        e.a(eVar2, c2991b2, true, cVar2);
    }

    public static void d(long j10, C7015c c7015c, boolean z10, c0 c0Var) {
        if (z10) {
            j10 = C5291l0.a(j10, c7015c);
        }
        int i10 = (int) (4294967295L & j10);
        c0Var.invoke(new C5289k0(new InterfaceC1051j[]{new I(i10, i10), new C1049h(W.e(j10), 0)}));
    }
}
