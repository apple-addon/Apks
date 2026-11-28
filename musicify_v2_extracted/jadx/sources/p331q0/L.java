package p331q0;

import Bc.b;
import Ck.j0;
import I.B;
import I.R0;
import L0.d;
import L0.u;
import S.C2054d;
import com.apple.android.music.playback.BR;
import p057cb.H0;
import p308oi.a;
import p308oi.l;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f68976a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f68977b = BR.sidePadding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R0<Float> f68978c = new R0<>(256, (B) null, 6);

    public static final M a(N n10, InterfaceC6988n interfaceC6988n) {
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        Object objA = interfaceC6988n.A();
        if (objA == c0912a) {
            objA = new b(9);
            interfaceC6988n.t(objA);
        }
        l lVar = (l) objA;
        Object[] objArr = new Object[0];
        u uVar = new u(new C2054d(2, (byte) 0), new j0(lVar, 5));
        boolean zO = interfaceC6988n.O(lVar);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == c0912a) {
            objA2 = new H0(n10, 3, lVar);
            interfaceC6988n.t(objA2);
        }
        return (M) d.b(objArr, uVar, (a) objA2, interfaceC6988n, 0);
    }
}
