package p446w0;

import Ei.k0;
import O1.c;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78705a;

    static {
        k0.b(16, 8);
        f78705a = 200;
    }

    public static d6 a(InterfaceC6988n interfaceC6988n) {
        int iX0 = ((c) interfaceC6988n.y(C5675o0.f67966h)).x0(c6.f79026a);
        boolean zE = interfaceC6988n.e(iX0);
        Object objA = interfaceC6988n.A();
        if (zE || objA == InterfaceC6988n.a.f86081a) {
            objA = new d6(iX0);
            interfaceC6988n.t(objA);
        }
        return (d6) objA;
    }
}
