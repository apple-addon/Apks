package p807p0;

import bi.C10076o;
import java.util.List;
import p035Bd.C0354c;
import p089E1.C0949I;
import p089E1.C0952L;
import p089E1.C0967b;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0975j;
import p419U0.C6544d;
import p558b0.C9625O1;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21335g0 extends AbstractC21342k<C21335g0> {

    /* JADX INFO: renamed from: h */
    public final C0952L f69291h;

    /* JADX INFO: renamed from: i */
    public final C9625O1 f69292i;

    public C21335g0(C0952L c0952l, InterfaceC0942B interfaceC0942B, C9625O1 c9625o1, C21373z0 c21373z0) {
        super(c0952l.f3074a, c0952l.f3075b, c9625o1 != null ? c9625o1.f34860a : null, interfaceC0942B, c21373z0);
        this.f69291h = c0952l;
        this.f69292i = c9625o1;
    }

    /* JADX INFO: renamed from: q */
    public final List<InterfaceC0975j> m28086q(InterfaceC21233l<? super C21335g0, ? extends InterfaceC0975j> interfaceC21233l) {
        if (!C25664W.m31988d(this.f69312f)) {
            return C10076o.m14390t(new C0967b("", 0), new C0949I(C25664W.m31991g(this.f69312f), C25664W.m31991g(this.f69312f)));
        }
        InterfaceC0975j interfaceC0975jInvoke = interfaceC21233l.invoke(this);
        if (interfaceC0975jInvoke != null) {
            return C0354c.m568l(interfaceC0975jInvoke);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: r */
    public final int m28087r(C9625O1 c9625o1, int i10) {
        C6544d c6544dMo26996N;
        InterfaceC20458A interfaceC20458A = c9625o1.f34861b;
        if (interfaceC20458A == null) {
            c6544dMo26996N = C6544d.f22020e;
        } else {
            InterfaceC20458A interfaceC20458A2 = c9625o1.f34862c;
            c6544dMo26996N = interfaceC20458A2 != null ? interfaceC20458A2.mo26996N(interfaceC20458A, true) : null;
            if (c6544dMo26996N == null) {
                c6544dMo26996N = C6544d.f22020e;
            }
        }
        long j10 = this.f69291h.f3075b;
        int i11 = C25664W.f88246c;
        InterfaceC0942B interfaceC0942B = this.f69310d;
        int iMo1645b = interfaceC0942B.mo1645b((int) (j10 & 4294967295L));
        C25659Q c25659q = c9625o1.f34860a;
        C6544d c6544dM31972c = c25659q.m31972c(iMo1645b);
        return interfaceC0942B.mo1644a(c25659q.f88232b.m32042g((((long) Float.floatToRawIntBits(c6544dM31972c.f22021a)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (c6544dMo26996N.m8823e() & 4294967295L)) * i10) + c6544dM31972c.f22022b)) & 4294967295L)));
    }
}
