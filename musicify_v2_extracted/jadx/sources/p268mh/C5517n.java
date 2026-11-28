package p268mh;

import V0.C2537c;
import X0.c;
import android.os.Build;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;

/* JADX INFO: renamed from: mh.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5517n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, mh.k] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v7, types: [mh.a] */
    public static final void a(C5514k c5514k, c cVar) {
        Object objA;
        l.g(c5514k, "<this>");
        boolean z10 = Build.VERSION.SDK_INT >= 31 && C2537c.b(cVar.E1().a()).isHardwareAccelerated();
        boolean zE = C5516m.e(c5514k);
        if (zE && z10) {
            InterfaceC5504a f10 = c5514k.f65586m0;
            if (!(f10 instanceof F)) {
                f10 = new F(c5514k);
            }
            c5514k.v2(f10);
            return;
        }
        if (zE) {
            InterfaceC5504a interfaceC5504a = c5514k.f65586m0;
            boolean z11 = interfaceC5504a instanceof M;
            ?? r10 = interfaceC5504a;
            if (!z11) {
                M.f65504h.getClass();
                Object obj = null;
                if (M.f65505i) {
                    try {
                        objA = new M(c5514k);
                    } catch (Throwable th2) {
                        objA = r.a(th2);
                    }
                    if (q.a(objA) != null) {
                        M.f65505i = false;
                    }
                    obj = (M) (objA instanceof q.a ? null : objA);
                }
                r10 = obj;
            }
            if (r10 != 0) {
                c5514k.v2(r10);
                return;
            }
        }
        if (c5514k.f65586m0 instanceof V) {
            return;
        }
        c5514k.v2(new V(c5514k));
    }
}
