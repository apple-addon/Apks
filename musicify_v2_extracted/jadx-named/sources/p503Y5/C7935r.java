package p503Y5;

import com.google.android.exoplayer2.C16311C;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p438V0.C6956B;
import p438V0.C7010r;
import p483X5.InterfaceC7668g;
import p518Z0.AbstractC8041c;
import p708j6.C19318d;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Y5.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7935r {
    /* JADX INFO: renamed from: a */
    public static final void m10398a(Object obj, InterfaceC4280i interfaceC4280i, AbstractC8041c abstractC8041c, AbstractC8041c abstractC8041c2, InterfaceC21233l interfaceC21233l, InterfaceC20527k interfaceC20527k, C6956B c6956b, int i10, InterfaceC25604n interfaceC25604n, int i11, int i12, int i13) {
        interfaceC25604n.mo31836z(1693837359);
        AbstractC8041c abstractC8041c3 = (i13 & 8) != 0 ? null : abstractC8041c;
        AbstractC8041c abstractC8041c4 = (i13 & 16) != 0 ? null : abstractC8041c2;
        InterfaceC21233l interfaceC21233l2 = (i13 & 256) != 0 ? null : interfaceC21233l;
        C4276e c4276e = InterfaceC4274c.a.f14524e;
        InterfaceC20527k interfaceC20527k2 = (i13 & 1024) != 0 ? InterfaceC20527k.a.f66631b : interfaceC20527k;
        C6956B c6956b2 = (i13 & 4096) != 0 ? null : c6956b;
        int i14 = (i13 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? 1 : i10;
        C7931n.a aVar = C7931n.f27142a;
        InterfaceC7668g interfaceC7668gM10397a = C7933p.m10397a(C7934q.f27144a, interfaceC25604n);
        int i15 = i11 << 3;
        int i16 = (i11 & 112) | 2392584 | (i15 & 7168) | (i15 & 29360128) | (i15 & 234881024) | (i15 & 1879048192);
        int i17 = i12 << 3;
        int i18 = (i17 & 3670016) | ((i11 >> 27) & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (i17 & 458752);
        interfaceC25604n.mo31836z(-1481548872);
        C7924g c7924g = new C7924g(obj, aVar, interfaceC7668gM10397a);
        C19318d c19318d = C7940w.f27152b;
        InterfaceC21233l c7939v = (abstractC8041c3 == null && abstractC8041c4 == null && abstractC8041c4 == null) ? C7919b.f27073W : new C7939v(abstractC8041c3, abstractC8041c4, abstractC8041c4);
        int i19 = i18 << 15;
        C7918a.m10380a(c7924g, null, interfaceC4280i, c7939v, interfaceC21233l2 != null ? new C7938u(interfaceC21233l2) : null, c4276e, interfaceC20527k2, 1.0f, c6956b2, i14, true, interfaceC25604n, (i16 & 112) | ((i16 >> 3) & 896) | (i19 & 458752) | (i19 & 3670016) | (i19 & 29360128) | (i19 & 234881024) | (i19 & 1879048192), (i18 >> 15) & 14);
        interfaceC25604n.mo31808N();
        interfaceC25604n.mo31808N();
    }

    /* JADX INFO: renamed from: b */
    public static final void m10399b(Object obj, String str, InterfaceC4280i interfaceC4280i, InterfaceC20527k interfaceC20527k, C7010r c7010r, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        interfaceC25604n.mo31836z(1451072229);
        if ((i11 & 4) != 0) {
            interfaceC4280i = InterfaceC4280i.a.f14547a;
        }
        InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        C7919b.a aVar = C7919b.f27073W;
        if ((i11 & 64) != 0) {
            interfaceC20527k = InterfaceC20527k.a.f66631b;
        }
        InterfaceC20527k interfaceC20527k2 = interfaceC20527k;
        int i12 = i10 << 3;
        C7918a.m10381b(obj, str, C7933p.m10397a(C7934q.f27144a, interfaceC25604n), interfaceC4280i2, aVar, null, interfaceC20527k2, (i11 & 256) != 0 ? null : c7010r, interfaceC25604n, (i10 & 112) | 520 | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (29360128 & i12) | (234881024 & i12) | (i12 & 1879048192), (i10 >> 27) & 14, 0);
        interfaceC25604n.mo31808N();
    }
}
