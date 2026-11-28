package p116F7;

import bi.C10076o;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0815u;
import p214K1.C3082n;
import p234L0.InterfaceC3430w;
import p803oi.InterfaceC21237p;
import p985z1.C25650H;
import p985z1.C25653K;

/* JADX INFO: renamed from: F7.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1338u implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4033a;

    public /* synthetic */ C1338u(int i10) {
        this.f4033a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4033a) {
            case 0:
                InterfaceC0815u.a s10 = (InterfaceC0815u.a) obj2;
                C19981l.m26525g((String) obj, "<unused var>");
                C19981l.m26525g(s10, "s");
                return InterfaceC0815u.a.m1461a(s10, null, null, false, false, false, false, 61);
            default:
                C3082n c3082n = (C3082n) obj2;
                return C10076o.m14386p(C25650H.m31963a(new C3082n.a(c3082n.f10001a), C25653K.f88197e, (InterfaceC3430w) obj), Boolean.valueOf(c3082n.f10002b));
        }
    }
}
