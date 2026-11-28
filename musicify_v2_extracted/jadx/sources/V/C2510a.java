package V;

import O.D0;
import W.C2640f0;

/* JADX INFO: renamed from: V.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2510a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23108c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23110e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23106a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B0.c<C2640f0.b> f23107b = new B0.c<>(0, new C2640f0.b[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23109d = -1;

    public static int a(E e10, boolean z10) {
        return z10 ? ((InterfaceC2523n) p042bi.v.l0(e10.h())).getIndex() + 1 : ((InterfaceC2523n) p042bi.v.b0(e10.h())).getIndex() - 1;
    }

    public static int b(E e10, boolean z10) {
        if (z10) {
            InterfaceC2523n interfaceC2523n = (InterfaceC2523n) p042bi.v.l0(e10.h());
            return (e10.a() == D0.Vertical ? interfaceC2523n.f() : interfaceC2523n.h()) + 1;
        }
        InterfaceC2523n interfaceC2523n2 = (InterfaceC2523n) p042bi.v.b0(e10.h());
        return (e10.a() == D0.Vertical ? interfaceC2523n2.f() : interfaceC2523n2.h()) - 1;
    }
}
