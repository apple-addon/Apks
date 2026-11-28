package p132g0;

import N.h;
import O0.i;
import O4.D;
import S.C2062f1;
import S.C2076l;
import S0.l;
import Sb.C2155a2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p057cb.k1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f58386a = new B();

    public final void a(Drawable drawable, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(257732500);
        int i11 = (c6994qI.C(drawable) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            i iVarN = C2062f1.n(i.a.f14365a, h.f12617j);
            boolean zC = c6994qI.C(drawable);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new D(drawable, 9);
                c6994qI.t(objA);
            }
            C2076l.a(l.a(iVarN, (p308oi.l) objA), c6994qI, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new z(this, drawable, i10);
        }
    }

    public final void b(Icon icon, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(2116504409);
        int i11 = (c6994qI.C(icon) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            boolean zO = c6994qI.O(icon) | c6994qI.O(context);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = icon.loadDrawable(context);
                c6994qI.t(objA);
            }
            Drawable drawable = (Drawable) objA;
            if (drawable == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new k1(i10, 2, this, icon);
                    return;
                }
                return;
            }
            a(drawable, c6994qI, 48);
        } else {
            c6994qI.I();
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new C2155a2(i10, 2, this, icon);
        }
    }
}
