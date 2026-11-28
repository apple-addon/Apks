package p273N;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3018i1;
import p212K.C3058w;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5621q0;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.EnumC5624r0;
import p378S0.C5673w;
import p379S1.C5708k;
import p379S1.EnumC5696U;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C7017y;
import p539a0.C8365h;
import p558b0.C9634S;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: N.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3784n {

    /* JADX INFO: renamed from: a */
    public static final C3774d f12796a;

    static {
        EnumC5696U enumC5696U = EnumC5696U.Inherit;
        C25551T c25551t = C5708k.f19299a;
        EnumC5696U enumC5696U2 = EnumC5696U.Inherit;
        EnumC5696U enumC5696U3 = EnumC5696U.Inherit;
        long j10 = C7017y.f23608e;
        long j11 = C7017y.f23605b;
        f12796a = new C3774d(j10, j11, j11, C7017y.m9469b(j11, 0.38f), C7017y.m9469b(j11, 0.38f));
    }

    /* JADX INFO: renamed from: a */
    public static final void m5766a(final C3774d c3774d, final InterfaceC4280i interfaceC4280i, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-527864079);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c3774d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        int i12 = i11;
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C5550O0.m8150h(C5621q0.m8231b(C3058w.m4886b(C5673w.m8268a(interfaceC4280i, C3778h.f12764d, C8365h.m10884a(C3778h.f12765e), false, 0L, 28), c3774d.f12748a, C6981a0.f23513a), EnumC5624r0.Max), 0.0f, C3778h.f12769i, 1), C3018i1.m4849b(c25613qMo31819i), true, true);
            int i13 = (i12 << 3) & 7168;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4850c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c1852h.invoke(C5515B.f18790a, c25613qMo31819i, Integer.valueOf(((i13 >> 6) & 112) | 6));
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: N.k
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C3784n.m5766a(c3774d, interfaceC4280i, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5767b(InterfaceC4280i interfaceC4280i, final C3774d c3774d, final InterfaceC21233l<? super C3777g, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-625529233);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c25613qMo31819i.mo31809O(c3774d) ? 32 : 16);
        }
        int i16 = i13 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128);
        if (c25613qMo31819i.mo31829s(i16 & 1, (i16 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            if (i14 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            if (i15 != 0) {
                c3774d = f12796a;
            }
            m5766a(c3774d, interfaceC4280i, C1853i.m3073c(-250345048, true, new InterfaceC21238q() { // from class: N.i
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C3777g();
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        C3777g c3777g = (C3777g) objMo31795A;
                        c3777g.f12760a.clear();
                        interfaceC21233l.invoke(c3777g);
                        c3777g.m5765a(c3774d, interfaceC25604n2, 0);
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i16 << 3) & 112) | ((i16 >> 3) & 14) | C13449BR.showDescription);
        } else {
            c25613qMo31819i.mo31803I();
        }
        final InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        final C3774d c3774d2 = c3774d;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c3774d2, interfaceC21233l, i10, i11) { // from class: N.j

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C3774d f12780b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f12781c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f12782d;

                {
                    this.f12782d = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l2 = this.f12781c;
                    int i17 = this.f12782d;
                    C3784n.m5767b(this.f12779a, this.f12780b, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m, i17);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5768c(final String str, final boolean z10, final C3774d c3774d, final InterfaceC4280i interfaceC4280i, final InterfaceC21238q interfaceC21238q, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2001167027);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c3774d) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21238q) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i12 = i11;
        if (c25613qMo31819i.mo31829s(i12 & 1, (74899 & i12) != 74898)) {
            C4276e.b bVar = C3778h.f12766f;
            C5584e.k kVar = C5584e.f18972a;
            float f10 = C3778h.f12768h;
            C5584e.j jVarM8186g = C5584e.m8186g(f10);
            boolean z11 = ((i12 & 112) == 32) | ((458752 & i12) == 131072);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: N.l
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (z10) {
                            interfaceC21222a.invoke();
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C2980U.m4801c(interfaceC4280i, z10, str, null, (InterfaceC21222a) objMo31795A, 12), 1.0f);
            float f11 = C3778h.f12761a;
            float f12 = C3778h.f12762b;
            float f13 = C3778h.f12763c;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8206q(interfaceC4280iM8194e, f11, f13, f12, f13), f10, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(jVarM8186g, bVar, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            if (interfaceC21238q == null) {
                c25613qMo31819i.mo31810P(-1597947094);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1597947093);
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                float f14 = C3778h.f12770j;
                InterfaceC4280i interfaceC4280iM8202m = C5589f1.m8202m(aVar2, f14, 0.0f, f14, f14, 2);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8202m, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                interfaceC21238q.invoke(new C7017y(z10 ? c3774d.f12750c : c3774d.f12752e), c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            }
            C25665X c25665x = new C25665X(z10 ? c3774d.f12749b : c3774d.f12751d, C3778h.f12773m, C3778h.f12774n, null, null, null, C3778h.f12776p, C3778h.f12767g, 0, C3778h.f12775o, 16613240);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C9634S.m13991b(str, new C5642x0(1.0f, true), c25665x, null, 0, false, 1, 0, null, c25613qMo31819i, (i12 & 14) | 1572864, 952);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: N.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    C3784n.m5768c(str, z10, c3774d, interfaceC4280i2, interfaceC21238q, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
