package p807p0;

import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import la.C20236f0;
import p064Ck.C0658F;
import p064Ck.C0659G;
import p089E1.C0953M;
import p112F3.C1255m;
import p122Fd.C1417d;
import p150H.C1787a;
import p151H0.C1852h;
import p151H0.C1853i;
import p214K1.EnumC3075g;
import p292Nj.C4060K;
import p294O0.C4272a;
import p294O0.C4275d;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p378S0.C5656f;
import p378S0.C5662l;
import p379S1.C5695T;
import p379S1.C5708k;
import p379S1.EnumC5696U;
import p438V0.C6982b;
import p438V0.C6992g;
import p438V0.C7010r;
import p438V0.C7017y;
import p438V0.InterfaceC6969O;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p558b0.EnumC9597F0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21390G0;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: p0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21340j {
    /* JADX INFO: renamed from: a */
    public static final void m28088a(final InterfaceC21356r interfaceC21356r, final InterfaceC4274c interfaceC4274c, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final C1852h c1852h2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1090171650);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC21356r) : c25613qMo31819i.mo31797C(interfaceC21356r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4274c) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        boolean z10 = true;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            boolean z11 = (i11 & 112) == 32;
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !c25613qMo31819i.mo31809O(interfaceC21356r))) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21352p(interfaceC4274c, interfaceC21356r);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c1852h2 = c1852h;
            C5708k.m8288a((C21352p) objMo31795A, null, new C5695T(false, EnumC5696U.Inherit, false), c1852h2, c25613qMo31819i, ((i11 << 3) & 7168) | C13449BR.showDescription, 2);
        } else {
            c1852h2 = c1852h;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: p0.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4274c interfaceC4274c2 = interfaceC4274c;
                    C1852h c1852h3 = c1852h2;
                    C21340j.m28088a(interfaceC21356r, interfaceC4274c2, c1852h3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX INFO: renamed from: b */
    public static final void m28089b(final InterfaceC21356r interfaceC21356r, final boolean z10, final EnumC3075g enumC3075g, final boolean z11, long j10, final float f10, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        long j11;
        final boolean z12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-466280168);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC21356r) : c25613qMo31819i.mo31797C(interfaceC21356r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31815e(enumC3075g.ordinal()) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            j11 = j10;
            i12 |= ((i11 & 16) == 0 && c25613qMo31819i.mo31816f(j11)) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            j11 = j10;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 1048576 : 524288;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (533651 & i12) != 533650)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
            } else if ((i11 & 16) != 0) {
                i12 &= -57345;
                j11 = 9205357640488583168L;
            }
            c25613qMo31819i.m31918Z();
            if (z10) {
                float f11 = C21314S.f69234a;
                if ((enumC3075g != EnumC3075g.Ltr || z11) && !(enumC3075g == EnumC3075g.Rtl && z11)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } else {
                float f12 = C21314S.f69234a;
                if ((enumC3075g == EnumC3075g.Ltr && !z11) || (enumC3075g == EnumC3075g.Rtl && z11)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            }
            C4275d c4275d = z12 ? C4272a.f14516b : C4272a.f14515a;
            int i13 = i12 & 14;
            boolean zMo31813c = ((i12 & 112) == 32) | (i13 == 4 || ((i12 & 8) != 0 && c25613qMo31819i.mo31797C(interfaceC21356r))) | c25613qMo31819i.mo31813c(z12);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: p0.e
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                        long jMo13967a = interfaceC21356r.mo13967a();
                        interfaceC24253L.mo11527d(C21314S.f69236c, new C21313Q(z10 ? EnumC9597F0.SelectionStart : EnumC9597F0.SelectionEnd, jMo13967a, z12 ? EnumC21312P.Left : EnumC21312P.Right, (9223372034707292159L & jMo13967a) != 9205357640488583168L));
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i, false, (InterfaceC21233l) objMo31795A);
            final InterfaceC21475p1 interfaceC21475p1 = (InterfaceC21475p1) c25613qMo31819i.mo31835y(C21471o0.f69662s);
            final boolean z13 = z12;
            final long j12 = j11;
            m28088a(interfaceC21356r, c4275d, C1853i.m3073c(1365123137, true, new InterfaceC21237p() { // from class: p0.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C25545P0 c25545p0Mo31680b = C21471o0.f69662s.mo31680b(interfaceC21475p1);
                        final InterfaceC4280i interfaceC4280i2 = interfaceC4280iM30493b;
                        final InterfaceC21356r interfaceC21356r2 = interfaceC21356r;
                        final long j13 = j12;
                        final boolean z14 = z13;
                        C25520F.m31681a(c25545p0Mo31680b, C1853i.m3073c(1260045569, true, new InterfaceC21237p() { // from class: p0.i
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj3, Object obj4) {
                                InterfaceC25604n interfaceC25604n3 = (InterfaceC25604n) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                if (interfaceC25604n3.mo31829s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    long j14 = j13;
                                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                                    boolean z15 = z14;
                                    InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
                                    InterfaceC21356r interfaceC21356r3 = interfaceC21356r2;
                                    if (j14 != 9205357640488583168L) {
                                        interfaceC25604n3.mo31810P(3458246);
                                        C5584e.e eVar = z15 ? C5584e.a.f18980b : C5584e.a.f18979a;
                                        InterfaceC4280i interfaceC4280iM8202m = C5589f1.m8202m(interfaceC4280i3, C4294h.m6477c(j14), C4294h.m6476b(j14), 0.0f, 0.0f, 12);
                                        C5574a1 c5574a1M8172a = C5569Y0.m8172a(eVar, InterfaceC4274c.a.f14529j, interfaceC25604n3, 0);
                                        int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8202m, interfaceC25604n3);
                                        InterfaceC21000g.f68439I.getClass();
                                        C20956E.a aVar = InterfaceC21000g.a.f68441b;
                                        if (interfaceC25604n3.mo31821k() == null) {
                                            C4060K.m6155g();
                                            throw null;
                                        }
                                        interfaceC25604n3.mo31801G();
                                        if (interfaceC25604n3.mo31817g()) {
                                            interfaceC25604n3.mo31802H(aVar);
                                        } else {
                                            interfaceC25604n3.mo31828r();
                                        }
                                        C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                                        C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                        C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                                        boolean zMo31797C = interfaceC25604n3.mo31797C(interfaceC21356r3);
                                        Object objMo31795A2 = interfaceC25604n3.mo31795A();
                                        if (zMo31797C || objMo31795A2 == c26305a) {
                                            objMo31795A2 = new C0658F(interfaceC21356r3, 7);
                                            interfaceC25604n3.mo31830t(objMo31795A2);
                                        }
                                        C21340j.m28090c(aVar2, (InterfaceC21222a) objMo31795A2, z15, interfaceC25604n3, 6);
                                        interfaceC25604n3.mo31831u();
                                        interfaceC25604n3.mo31804J();
                                    } else {
                                        interfaceC25604n3.mo31810P(4389176);
                                        boolean zMo31797C2 = interfaceC25604n3.mo31797C(interfaceC21356r3);
                                        Object objMo31795A3 = interfaceC25604n3.mo31795A();
                                        if (zMo31797C2 || objMo31795A3 == c26305a) {
                                            objMo31795A3 = new C0659G(interfaceC21356r3, 9);
                                            interfaceC25604n3.mo31830t(objMo31795A3);
                                        }
                                        C21340j.m28090c(interfaceC4280i3, (InterfaceC21222a) objMo31795A3, z15, interfaceC25604n3, 0);
                                        interfaceC25604n3.mo31804J();
                                    }
                                } else {
                                    interfaceC25604n3.mo31803I();
                                }
                                return Unit.f64582a;
                            }
                        }, interfaceC25604n2), interfaceC25604n2, 56);
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, i13 | C13449BR.showDescription);
            j11 = j12;
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final long j13 = j11;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: p0.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    C21340j.m28089b(interfaceC21356r, z10, enumC3075g, z11, j13, f10, interfaceC4280i2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m28090c(final InterfaceC4280i interfaceC4280i, final InterfaceC21222a<Boolean> interfaceC21222a, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2111672474);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128);
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C0953M.m1662c(C4279h.m6433a(C5589f1.m8205p(interfaceC4280i, C21314S.f69234a, C21314S.f69235b), C21390G0.f69483a, new InterfaceC21238q() { // from class: p0.a
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC4280i interfaceC4280i2 = (InterfaceC4280i) obj;
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                    ((Integer) obj3).getClass();
                    interfaceC25604n2.mo31810P(-196777734);
                    final long j10 = ((C21296A0) interfaceC25604n2.mo31835y(C21298B0.f69175a)).f69169a;
                    boolean zMo31816f = interfaceC25604n2.mo31816f(j10);
                    final InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    boolean zMo31809O = zMo31816f | interfaceC25604n2.mo31809O(interfaceC21222a2);
                    final boolean z11 = z10;
                    boolean zMo31813c = zMo31809O | interfaceC25604n2.mo31813c(z11);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new InterfaceC21233l() { // from class: p0.c
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj4) {
                                C5656f c5656f = (C5656f) obj4;
                                final InterfaceC6969O interfaceC6969OM28091d = C21340j.m28091d(c5656f, Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() >> 32)) / 2.0f);
                                final C7010r c7010r = new C7010r(j10, 5);
                                final InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                                final boolean z12 = z11;
                                return c5656f.m8254d(new InterfaceC21233l() { // from class: p0.d
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj5) {
                                        InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj5;
                                        interfaceC7566c.mo10035Z1();
                                        if (!((Boolean) interfaceC21222a3.invoke()).booleanValue()) {
                                            return Unit.f64582a;
                                        }
                                        InterfaceC6969O interfaceC6969O = interfaceC6969OM28091d;
                                        C7010r c7010r2 = c7010r;
                                        if (z12) {
                                            long jMo10052t = interfaceC7566c.mo10052t();
                                            C7564a.b bVarMo10004E1 = interfaceC7566c.mo10004E1();
                                            long jM10022d = bVarMo10004E1.m10022d();
                                            bVarMo10004E1.m10019a().save();
                                            try {
                                                bVarMo10004E1.f25717a.mo10028b(-1.0f, 1.0f, jMo10052t);
                                                InterfaceC7568e.m10041U0(interfaceC7566c, interfaceC6969O, 0L, 0.0f, c7010r2, 0, 46);
                                            } finally {
                                                C1787a.m3023i(bVarMo10004E1, jM10022d);
                                            }
                                        } else {
                                            InterfaceC7568e.m10041U0(interfaceC7566c, interfaceC6969O, 0L, 0.0f, c7010r2, 0, 46);
                                        }
                                        return Unit.f64582a;
                                    }
                                });
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    InterfaceC4280i interfaceC4280iM8257b = C5662l.m8257b(interfaceC4280i2, (InterfaceC21233l) objMo31795A);
                    interfaceC25604n2.mo31804J();
                    return interfaceC4280iM8257b;
                }
            }), c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: p0.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    boolean z11 = z10;
                    C21340j.m28090c(interfaceC4280i, interfaceC21222a2, z11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC6969O m28091d(C5656f c5656f, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        C6992g c6992gM16727b = C1417d.f4414b;
        C6982b c6982bM26720b = C1417d.f4415c;
        C7564a c7564a = C1417d.f4416d;
        if (c6992gM16727b == null || c6982bM26720b == null) {
            c6992gM16727b = C13017o.m16727b(iCeil, iCeil, 1);
            C1417d.f4414b = c6992gM16727b;
            c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
            C1417d.f4415c = c6982bM26720b;
        } else {
            Bitmap bitmap = c6992gM16727b.f23555a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c6992gM16727b = C13017o.m16727b(iCeil, iCeil, 1);
                C1417d.f4414b = c6992gM16727b;
                c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
                C1417d.f4415c = c6982bM26720b;
            }
        }
        C6992g c6992g = c6992gM16727b;
        C6982b c6982b = c6982bM26720b;
        if (c7564a == null) {
            c7564a = new C7564a();
            C1417d.f4416d = c7564a;
        }
        C7564a c7564a2 = c7564a;
        EnumC4300n layoutDirection = c5656f.f19163a.getLayoutDirection();
        Bitmap bitmap2 = c6992g.f23555a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        C7564a.a aVar = c7564a2.f25709a;
        InterfaceC4289c interfaceC4289c = aVar.f25713a;
        EnumC4300n enumC4300n = aVar.f25714b;
        InterfaceC7016x interfaceC7016x = aVar.f25715c;
        long j10 = aVar.f25716d;
        aVar.f25713a = c5656f;
        aVar.f25714b = layoutDirection;
        aVar.f25715c = c6982b;
        aVar.f25716d = jFloatToRawIntBits;
        c6982b.save();
        InterfaceC7568e.m10047u1(c7564a2, C7017y.f23605b, 0L, c7564a2.mo10050c(), 0.0f, 0, 58);
        InterfaceC7568e.m10047u1(c7564a2, C1255m.m2191e(4278190080L), 0L, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), 0.0f, 0, 120);
        InterfaceC7568e.m10045k1(c7564a2, C1255m.m2191e(4278190080L), f10, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), null, null, 0, 120);
        c6982b.mo9412g();
        aVar.f25713a = interfaceC4289c;
        aVar.f25714b = enumC4300n;
        aVar.f25715c = interfaceC7016x;
        aVar.f25716d = j10;
        return c6992g;
    }
}
