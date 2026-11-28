package p084Di;

import bi.C10087z;
import dj.C18167f;
import java.util.List;
import p035Bd.C0354c;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1150k;
import p168Hi.C1990N;
import p168Hi.C2025q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import tj.C23360c;

/* JADX INFO: renamed from: Di.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0882e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C0884g f2920a;

    /* JADX INFO: renamed from: b */
    public final C23360c f2921b;

    public C0882e(C0884g c0884g, C23360c c23360c) {
        this.f2920a = c0884g;
        this.f2921b = c23360c;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C0884g c0884g = this.f2920a;
        InterfaceC21233l<InterfaceC1108D, InterfaceC1150k> interfaceC21233l = c0884g.f2929b;
        C1990N c1990n = c0884g.f2928a;
        InterfaceC1150k interfaceC1150kInvoke = interfaceC21233l.invoke(c1990n);
        EnumC1106B enumC1106B = EnumC1106B.ABSTRACT;
        EnumC1140f enumC1140f = EnumC1140f.INTERFACE;
        List listM568l = C0354c.m568l(c1990n.f6462d.m773e());
        C18167f c18167f = C0884g.f2926g;
        C23360c c23360c = this.f2921b;
        C2025q c2025q = new C2025q(interfaceC1150kInvoke, c18167f, enumC1106B, enumC1140f, listM568l, c23360c);
        c2025q.m3354U(new C0878a(c23360c, c2025q), C10087z.f36821a, null);
        return c2025q;
    }
}
