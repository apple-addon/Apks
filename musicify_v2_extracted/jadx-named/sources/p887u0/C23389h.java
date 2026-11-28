package p887u0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1356b;
import p118F9.C1360f;
import p150H.C1787a;
import p150H.C1816l0;
import p151H0.C1853i;
import p152H1.C1878n;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2081U0;
import p170I.C2087X0;
import p170I.C2110g;
import p170I.C2128m;
import p194J2.C2443a;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p298O4.C4344A;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p378S0.C5673w;
import p419U0.C6544d;
import p424U5.C6630N;
import p438V0.C6966L;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.C7017y;
import p438V0.InterfaceC6977X;
import p478X0.C7564a;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p539a0.C8364g;
import p539a0.C8365h;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p822q0.C21761Q;
import p822q0.C21817o;
import p822q0.C21818o0;
import p822q0.C21819p;
import p822q0.InterfaceC21759P;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: u0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23389h {

    /* JADX INFO: renamed from: a */
    public static final float f78104a = 40;

    /* JADX INFO: renamed from: b */
    public static final C8364g f78105b = C8365h.f29043a;

    /* JADX INFO: renamed from: c */
    public static final float f78106c = (float) 7.5d;

    /* JADX INFO: renamed from: d */
    public static final float f78107d = (float) 2.5d;

    /* JADX INFO: renamed from: e */
    public static final float f78108e = 10;

    /* JADX INFO: renamed from: f */
    public static final float f78109f = 5;

    /* JADX INFO: renamed from: g */
    public static final float f78110g = 6;

    /* JADX INFO: renamed from: h */
    public static final C2075R0<Float> f78111h = C2128m.m3509f(C13449BR.negativeOptionDrawable, 0, C2047D.f6662d, 2);

    /* JADX INFO: renamed from: a */
    public static final void m29685a(final C23394m c23394m, final long j10, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i interfaceC4280i2;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-486016981);
        int i11 = i10 | (c25613qMo31819i.mo31797C(c23394m) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            Object obj = objMo31795A;
            if (objMo31795A == c26305a) {
                C7000k c7000kM9449a = C7004m.m9449a();
                c7000kM9449a.mo9401y(1);
                c25613qMo31819i.mo31830t(c7000kM9449a);
                obj = c7000kM9449a;
            }
            final InterfaceC6977X interfaceC6977X = (InterfaceC6977X) obj;
            boolean zMo31809O = c25613qMo31819i.mo31809O(c23394m);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1091f(new C4344A(c23394m, 8));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(((Number) ((InterfaceC25516D1) objMo31795A2).getValue()).floatValue(), f78111h, null, c25613qMo31819i, 48, 28);
            C25613q c25613q2 = c25613qMo31819i;
            Object objMo31795A3 = c25613q2.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C2081U0(8);
                c25613q2.mo31830t(objMo31795A3);
            }
            interfaceC4280i2 = interfaceC4280i;
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i2, false, (InterfaceC21233l) objMo31795A3);
            boolean zMo31797C = c25613q2.mo31797C(c23394m) | c25613q2.mo31809O(interfaceC25516D1M3487b) | ((i11 & 112) == 32) | c25613q2.mo31797C(interfaceC6977X);
            Object objMo31795A4 = c25613q2.mo31795A();
            if (zMo31797C || objMo31795A4 == c26305a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: u0.f
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) throws Throwable {
                        C7564a.b bVar;
                        long j11;
                        long j12 = j10;
                        InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj2;
                        C23394m c23394m2 = c23394m;
                        float fM29688a = c23394m2.m29688a() / c23394m2.f78130g.mo31756a();
                        float fMax = (Math.max(Math.min(1.0f, fM29688a) - 0.4f, 0.0f) * 5) / 3;
                        float fAbs = Math.abs(fM29688a) - 1.0f;
                        float f10 = fAbs >= 0.0f ? fAbs : 0.0f;
                        if (f10 > 2.0f) {
                            f10 = 2.0f;
                        }
                        float fPow = (((0.4f * fMax) - 0.25f) + (f10 - (((float) Math.pow(f10, 2)) / 4))) * 0.5f;
                        float f11 = C13449BR.repeatActionAllowed;
                        float f12 = fPow * f11;
                        float f13 = ((0.8f * fMax) + fPow) * f11;
                        C23382a c23382a = new C23382a(fPow, f12, f13, Math.min(1.0f, fMax));
                        float fFloatValue = ((Number) interfaceC25516D1M3487b.getValue()).floatValue();
                        long jMo10052t = interfaceC7568e.mo10052t();
                        C7564a.b bVarMo10004E1 = interfaceC7568e.mo10004E1();
                        long jM10022d = bVarMo10004E1.m10022d();
                        bVarMo10004E1.m10019a().save();
                        try {
                            bVarMo10004E1.f25717a.mo10030d(jMo10052t, fPow);
                            float fMo6312A1 = interfaceC7568e.mo6312A1(C23389h.f78106c);
                            float f14 = C23389h.f78107d;
                            float fMo6312A2 = (interfaceC7568e.mo6312A1(f14) / 2.0f) + fMo6312A1;
                            try {
                                C6544d c6544d = new C6544d(Float.intBitsToFloat((int) (C2443a.m3844g(interfaceC7568e.mo10050c()) >> 32)) - fMo6312A2, Float.intBitsToFloat((int) (C2443a.m3844g(interfaceC7568e.mo10050c()) & 4294967295L)) - fMo6312A2, Float.intBitsToFloat((int) (C2443a.m3844g(interfaceC7568e.mo10050c()) >> 32)) + fMo6312A2, Float.intBitsToFloat((int) (C2443a.m3844g(interfaceC7568e.mo10050c()) & 4294967295L)) + fMo6312A2);
                                bVar = bVarMo10004E1;
                                try {
                                    InterfaceC7568e.m10049w1(interfaceC7568e, j12, f12, f13 - f12, false, c6544d.m8824f(), c6544d.m8823e(), fFloatValue, new C7573j(2, 0, interfaceC7568e.mo6312A1(f14), 0.0f, 26), 0, 768);
                                    C23389h.m29687c(interfaceC7568e, interfaceC6977X2, c6544d, j12, fFloatValue, c23382a);
                                    C1787a.m3023i(bVar, jM10022d);
                                    return Unit.f64582a;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j11 = jM10022d;
                                    C1787a.m3023i(bVar, j11);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bVar = bVarMo10004E1;
                                j11 = jM10022d;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            bVar = bVarMo10004E1;
                            j11 = jM10022d;
                        }
                    }
                };
                c25613q2.mo31830t(interfaceC21233l);
                objMo31795A4 = interfaceC21233l;
            }
            C1878n.m3120c(interfaceC4280iM30493b, (InterfaceC21233l) objMo31795A4, c25613q2, 0);
            c25613q = c25613q2;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            C25613q c25613q3 = c25613qMo31819i;
            c25613q3.mo31803I();
            c25613q = c25613q3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, interfaceC4280i3, i10) { // from class: u0.g

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f78102b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i f78103c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    long j11 = this.f78102b;
                    InterfaceC4280i interfaceC4280i4 = this.f78103c;
                    C23389h.m29685a(this.f78101a, j11, interfaceC4280i4, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m29686b(final boolean z10, final C23394m c23394m, final InterfaceC4280i interfaceC4280i, long j10, long j11, InterfaceC25604n interfaceC25604n, final int i10) {
        final long j12;
        final long j13;
        int i11;
        long j14;
        long jM28500a;
        C7017y c7017y;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(308716636);
        int i12 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31797C(c23394m) ? 32 : 16) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128) | 205824;
        if (c25613qMo31819i.mo31829s(i12 & 1, (74899 & i12) != 74898)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                long jM28496c = ((C21817o) c25613qMo31819i.mo31835y(C21819p.f70954a)).m28496c();
                i11 = i12 & (-64513);
                j14 = jM28496c;
                jM28500a = C21819p.m28500a(jM28496c, c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
                i11 = i12 & (-64513);
                j14 = j10;
                jM28500a = j11;
            }
            c25613qMo31819i.m31918Z();
            int i13 = i11 & 14;
            boolean zMo31809O = (i13 == 4) | c25613qMo31819i.mo31809O(c23394m);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C0558f.m1091f(new InterfaceC21222a() { // from class: u0.c
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return Boolean.valueOf(z10 || c23394m.f78128e.mo31756a() > 0.5f);
                    }
                });
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
            InterfaceC21759P interfaceC21759P = (InterfaceC21759P) c25613qMo31819i.mo31835y(C21761Q.f70695a);
            if (interfaceC21759P == null) {
                c25613qMo31819i.mo31810P(1453038224);
                c25613qMo31819i.m31917Y(false);
                c7017y = null;
            } else {
                c25613qMo31819i.mo31810P(323966865);
                long jMo28461a = interfaceC21759P.mo28461a(j14, f78110g, c25613qMo31819i, 48);
                c25613qMo31819i.m31917Y(false);
                c7017y = new C7017y(jMo28461a);
            }
            long j15 = c7017y != null ? c7017y.f23614a : j14;
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(C5662l.m8258c(C5589f1.m8203n(interfaceC4280i, f78104a), new C2087X0(5)), new C6630N(c23394m, 7));
            float f10 = ((Boolean) interfaceC25516D1.getValue()).booleanValue() ? f78110g : 0;
            C8364g c8364g = f78105b;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5673w.m8268a(interfaceC4280iM9336a, f10, c8364g, true, 0L, 24), j15, c8364g);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            final long j16 = jM28500a;
            C1816l0.m3037b(Boolean.valueOf(z10), null, C2128m.m3509f(100, 0, null, 6), null, C1853i.m3073c(1853731063, true, new InterfaceC21238q() { // from class: u0.d
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC25604n interfaceC25604n2;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    InterfaceC25604n interfaceC25604n3 = (InterfaceC25604n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= interfaceC25604n3.mo31813c(zBooleanValue) ? 4 : 2;
                    }
                    if (interfaceC25604n3.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar2, 1.0f);
                        InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                        int iM31805K2 = interfaceC25604n3.m31805K();
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n3);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n3.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n3.mo31801G();
                        if (interfaceC25604n3.mo31817g()) {
                            interfaceC25604n3.mo31802H(aVar3);
                        } else {
                            interfaceC25604n3.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                        InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
                        if (interfaceC25604n3.mo31817g() || !C19981l.m26521c(interfaceC25604n3.mo31795A(), Integer.valueOf(iM31805K2))) {
                            C1360f.m2288d(iM31805K2, interfaceC25604n3, iM31805K2, bVar2);
                        }
                        C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                        float f11 = C23389h.f78106c;
                        float f12 = C23389h.f78107d;
                        float f13 = (f11 + f12) * 2;
                        long j17 = j16;
                        if (zBooleanValue) {
                            interfaceC25604n3.mo31810P(-1916589279);
                            interfaceC25604n2 = interfaceC25604n3;
                            C21818o0.m28498a(C5589f1.m8203n(aVar2, f13), j17, f12, 0L, 0, interfaceC25604n2, C13449BR.showMoreOptionsButton);
                            interfaceC25604n2.mo31804J();
                        } else {
                            interfaceC25604n2 = interfaceC25604n3;
                            interfaceC25604n2.mo31810P(-1916362142);
                            C23389h.m29685a(c23394m, j17, C5589f1.m8203n(aVar2, f13), interfaceC25604n3, C13449BR.showDescription);
                            interfaceC25604n2.mo31804J();
                        }
                        interfaceC25604n2.mo31831u();
                    } else {
                        interfaceC25604n3.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, i13 | 24960, 10);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            j13 = j16;
            j12 = j14;
        } else {
            c25613qMo31819i.mo31803I();
            j12 = j10;
            j13 = j11;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, c23394m, interfaceC4280i, j12, j13, i10) { // from class: u0.e

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f78092a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C23394m f78093b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i f78094c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f78095d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f78096e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(65);
                    long j17 = this.f78095d;
                    long j18 = this.f78096e;
                    C23389h.m29686b(this.f78092a, this.f78093b, this.f78094c, j17, j18, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29687c(InterfaceC7568e interfaceC7568e, InterfaceC6977X interfaceC6977X, C6544d c6544d, long j10, float f10, C23382a c23382a) {
        interfaceC6977X.reset();
        interfaceC6977X.mo9392J(0.0f, 0.0f);
        float f11 = f78108e;
        float fMo6312A1 = interfaceC7568e.mo6312A1(f11);
        float f12 = c23382a.f78085b;
        interfaceC6977X.mo9395M(fMo6312A1 * f12, 0.0f);
        interfaceC6977X.mo9395M((interfaceC7568e.mo6312A1(f11) * f12) / 2, interfaceC7568e.mo6312A1(f78109f) * f12);
        interfaceC6977X.mo9387C((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (c6544d.m8822d() >> 32)) + (Math.min(c6544d.f22023c - c6544d.f22021a, c6544d.f22024d - c6544d.f22022b) / 2.0f)) - ((interfaceC7568e.mo6312A1(f11) * f12) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits((interfaceC7568e.mo6312A1(f78107d) / 2.0f) + Float.intBitsToFloat((int) (c6544d.m8822d() & 4294967295L)))) & 4294967295L));
        interfaceC6977X.close();
        float f13 = c23382a.f78084a;
        long jMo10052t = interfaceC7568e.mo10052t();
        C7564a.b bVarMo10004E1 = interfaceC7568e.mo10004E1();
        long jM10022d = bVarMo10004E1.m10022d();
        bVarMo10004E1.m10019a().save();
        try {
            bVarMo10004E1.f25717a.mo10030d(jMo10052t, f13);
            InterfaceC7568e.m10044g0(interfaceC7568e, interfaceC6977X, j10, f10, null, 56);
        } finally {
            C1787a.m3023i(bVarMo10004E1, jM10022d);
        }
    }
}
