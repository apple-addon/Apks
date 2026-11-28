package p920w0;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19991v;
import kotlin.jvm.internal.InterfaceC19977h;
import p089E1.C0964Y;
import p089E1.InterfaceC0965Z;
import p134G4.C1516L;
import p150H.C1780W0;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5559T0;
import p377S.C5605l;
import p378S0.C5662l;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p438V0.InterfaceC6991f0;
import p548a9.C8446c;
import p803oi.InterfaceC21237p;
import p807p0.C21296A0;
import p807p0.C21298B0;
import p941x0.C24777G0;
import p941x0.EnumC24779H0;
import p963y0.C25264t;
import p963y0.EnumC25222A;
import p963y0.EnumC25257m;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: w0.B5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23877B5 {

    /* JADX INFO: renamed from: a */
    public static final C23877B5 f79771a = new C23877B5();

    /* JADX INFO: renamed from: b */
    public static final float f79772b = 56;

    /* JADX INFO: renamed from: c */
    public static final float f79773c = C13449BR.margin;

    /* JADX INFO: renamed from: d */
    public static final float f79774d = 1;

    /* JADX INFO: renamed from: e */
    public static final float f79775e = 2;

    /* JADX INFO: renamed from: w0.B5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC6957C, InterfaceC19977h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19991v f79776a;

        public a(C19991v c19991v) {
            this.f79776a = c19991v;
        }

        @Override // p438V0.InterfaceC6957C
        /* JADX INFO: renamed from: a */
        public final long mo9332a() {
            return ((C7017y) this.f79776a.get()).f23614a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC6957C) && (obj instanceof InterfaceC19977h)) {
                return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC19977h
        public final InterfaceC8529f<?> getFunctionDelegate() {
            return this.f79776a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: renamed from: c */
    public static C24206u5 m30263c(InterfaceC25604n interfaceC25604n) {
        return m30266f((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a), (C21296A0) interfaceC25604n.mo31835y(C21298B0.f69175a));
    }

    /* JADX INFO: renamed from: d */
    public static C24206u5 m30264d(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        long j27 = (i10 & 1) != 0 ? C7017y.f23612i : j10;
        long j28 = (i10 & 2) != 0 ? C7017y.f23612i : j11;
        long j29 = C7017y.f23612i;
        return m30266f((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a), (C21296A0) interfaceC25604n.mo31835y(C21298B0.f69175a)).m30436a(j27, j28, j29, j29, j12, j13, (i10 & 64) != 0 ? j29 : j14, (i10 & 128) != 0 ? j29 : j15, (i10 & 256) != 0 ? j29 : j16, j29, null, j17, j18, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? j29 : j19, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? j29 : j20, j29, j29, j29, j29, j29, j29, j29, j29, (8388608 & i10) != 0 ? j29 : j21, (16777216 & i10) != 0 ? j29 : j22, j29, j29, (134217728 & i10) != 0 ? j29 : j23, (i10 & 268435456) != 0 ? j29 : j24, j29, j29, j29, j29, j29, j29, (i11 & 16) != 0 ? j29 : j25, (i11 & 32) != 0 ? j29 : j26, j29, j29, j29, j29, j29, j29);
    }

    /* JADX INFO: renamed from: e */
    public static C5559T0 m30265e(C23877B5 c23877b5) {
        float f10 = C24777G0.f84356a;
        c23877b5.getClass();
        return new C5559T0(f10, f10, f10, f10);
    }

    /* JADX INFO: renamed from: f */
    public static C24206u5 m30266f(C24158o0 c24158o0, C21296A0 c21296a0) {
        C24206u5 c24206u5 = c24158o0.f81341l0;
        if (c24206u5 != null) {
            if (C19981l.m26521c(c24206u5.f81662k, c21296a0)) {
                return c24206u5;
            }
            C24206u5 c24206u5M30436a = c24206u5.m30436a(((-1025) & 1) != 0 ? c24206u5.f81652a : 0L, c24206u5.f81653b, c24206u5.f81654c, c24206u5.f81655d, c24206u5.f81656e, c24206u5.f81657f, c24206u5.f81658g, c24206u5.f81659h, c24206u5.f81660i, c24206u5.f81661j, ((-1025) & 1024) != 0 ? c24206u5.f81662k : c21296a0, c24206u5.f81663l, c24206u5.f81664m, c24206u5.f81665n, c24206u5.f81666o, c24206u5.f81667p, c24206u5.f81668q, c24206u5.f81669r, c24206u5.f81670s, c24206u5.f81671t, c24206u5.f81672u, c24206u5.f81673v, c24206u5.f81674w, c24206u5.f81675x, c24206u5.f81676y, c24206u5.f81677z, c24206u5.f81635A, c24206u5.f81636B, c24206u5.f81637C, c24206u5.f81638D, c24206u5.f81639E, c24206u5.f81640F, c24206u5.f81641G, c24206u5.f81642H, c24206u5.f81643I, c24206u5.f81644J, c24206u5.f81645K, c24206u5.f81646L, c24206u5.f81647M, c24206u5.f81648N, c24206u5.f81649O, c24206u5.f81650P, c24206u5.f81651Q);
            c24158o0.f81341l0 = c24206u5M30436a;
            return c24206u5M30436a;
        }
        long jM30425d = C24173q0.m30425d(c24158o0, C25264t.f86619y);
        long jM30425d2 = C24173q0.m30425d(c24158o0, C25264t.f86587D);
        EnumC25257m enumC25257m = C25264t.f86601g;
        long jM30425d3 = C24173q0.m30425d(c24158o0, enumC25257m);
        float f10 = C25264t.f86602h;
        long jM9469b = C7017y.m9469b(jM30425d3, f10);
        long jM30425d4 = C24173q0.m30425d(c24158o0, C25264t.f86613s);
        EnumC25257m enumC25257m2 = C25264t.f86597c;
        long jM30425d5 = C24173q0.m30425d(c24158o0, enumC25257m2);
        long jM30425d6 = C24173q0.m30425d(c24158o0, enumC25257m2);
        long jM30425d7 = C24173q0.m30425d(c24158o0, enumC25257m2);
        long jM30425d8 = C24173q0.m30425d(c24158o0, enumC25257m2);
        long jM30425d9 = C24173q0.m30425d(c24158o0, C25264t.f86596b);
        long jM30425d10 = C24173q0.m30425d(c24158o0, C25264t.f86612r);
        long jM30425d11 = C24173q0.m30425d(c24158o0, C25264t.f86618x);
        long jM30425d12 = C24173q0.m30425d(c24158o0, C25264t.f86595a);
        long jM9469b2 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25264t.f86599e), C25264t.f86600f);
        long jM30425d13 = C24173q0.m30425d(c24158o0, C25264t.f86611q);
        long jM30425d14 = C24173q0.m30425d(c24158o0, C25264t.f86584A);
        long jM30425d15 = C24173q0.m30425d(c24158o0, C25264t.f86592I);
        long jM9469b3 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25264t.f86605k), C25264t.f86606l);
        long jM30425d16 = C24173q0.m30425d(c24158o0, C25264t.f86615u);
        long jM30425d17 = C24173q0.m30425d(c24158o0, C25264t.f86586C);
        long jM30425d18 = C24173q0.m30425d(c24158o0, C25264t.f86594K);
        long jM9469b4 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25264t.f86609o), C25264t.f86610p);
        long jM30425d19 = C24173q0.m30425d(c24158o0, C25264t.f86617w);
        long jM30425d20 = C24173q0.m30425d(c24158o0, C25264t.f86620z);
        long jM30425d21 = C24173q0.m30425d(c24158o0, C25264t.f86591H);
        long jM9469b5 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25264t.f86603i), C25264t.f86604j);
        long jM30425d22 = C24173q0.m30425d(c24158o0, C25264t.f86614t);
        EnumC25257m enumC25257m3 = C25264t.f86588E;
        long jM30425d23 = C24173q0.m30425d(c24158o0, enumC25257m3);
        long jM30425d24 = C24173q0.m30425d(c24158o0, enumC25257m3);
        long jM9469b6 = C7017y.m9469b(C24173q0.m30425d(c24158o0, enumC25257m), f10);
        long jM30425d25 = C24173q0.m30425d(c24158o0, enumC25257m3);
        long jM30425d26 = C24173q0.m30425d(c24158o0, C25264t.f86585B);
        long jM30425d27 = C24173q0.m30425d(c24158o0, C25264t.f86593J);
        long jM9469b7 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25264t.f86607m), C25264t.f86608n);
        long jM30425d28 = C24173q0.m30425d(c24158o0, C25264t.f86616v);
        EnumC25257m enumC25257m4 = C25264t.f86589F;
        long jM30425d29 = C24173q0.m30425d(c24158o0, enumC25257m4);
        long jM30425d30 = C24173q0.m30425d(c24158o0, enumC25257m4);
        long jM9469b8 = C7017y.m9469b(C24173q0.m30425d(c24158o0, enumC25257m4), f10);
        long jM30425d31 = C24173q0.m30425d(c24158o0, enumC25257m4);
        EnumC25257m enumC25257m5 = C25264t.f86590G;
        C24206u5 c24206u6 = new C24206u5(jM30425d, jM30425d2, jM9469b, jM30425d4, jM30425d5, jM30425d6, jM30425d7, jM30425d8, jM30425d9, jM30425d10, c21296a0, jM30425d11, jM30425d12, jM9469b2, jM30425d13, jM30425d14, jM30425d15, jM9469b3, jM30425d16, jM30425d17, jM30425d18, jM9469b4, jM30425d19, jM30425d20, jM30425d21, jM9469b5, jM30425d22, jM30425d23, jM30425d24, jM9469b6, jM30425d25, jM30425d26, jM30425d27, jM9469b7, jM30425d28, jM30425d29, jM30425d30, jM9469b8, jM30425d31, C24173q0.m30425d(c24158o0, enumC25257m5), C24173q0.m30425d(c24158o0, enumC25257m5), C7017y.m9469b(C24173q0.m30425d(c24158o0, enumC25257m5), f10), C24173q0.m30425d(c24158o0, enumC25257m5));
        c24158o0.f81341l0 = c24206u6;
        return c24206u6;
    }

    /* JADX INFO: renamed from: g */
    public static C5559T0 m30267g() {
        float f10 = C24777G0.f84356a;
        return new C5559T0(f10, C24777G0.f84359d, f10, 0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2 A[PHI: r9 r13 r14
      0x00e2: PHI (r9v21 int) = (r9v15 int), (r9v22 int), (r9v23 int) binds: [B:79:0x00f6, B:70:0x00df, B:71:0x00e1] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r13v7 O0.i$a) = (r13v4 O0.i$a), (r13v2 O0.i$a), (r13v2 O0.i$a) binds: [B:79:0x00f6, B:70:0x00df, B:71:0x00e1] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r14v17 float) = (r14v14 float), (r14v13 float), (r14v13 float) binds: [B:79:0x00f6, B:70:0x00df, B:71:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117  */
    /* JADX WARN: Code duplicated, block: B:84:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0124  */
    /* JADX WARN: Code duplicated, block: B:91:0x0167  */
    /* JADX WARN: Code duplicated, block: B:94:0x0174  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m30268a(final boolean z10, final boolean z11, final InterfaceC4709k interfaceC4709k, InterfaceC4280i.a aVar, final C24206u5 c24206u5, final InterfaceC6991f0 interfaceC6991f0, float f10, float f11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i.a aVar2;
        int i12;
        int i13;
        int i14;
        float f12;
        float f13;
        boolean z12;
        final float f14;
        final float f15;
        final InterfaceC4280i.a aVar3;
        C25550S0 c25550s0M31919a0;
        float f16;
        boolean zBooleanValue;
        long j10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-818661242);
        int i15 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z11) ? 32 : 16) | (c25613qMo31819i.mo31809O(interfaceC4709k) ? 256 : 128);
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                aVar2 = aVar;
                i15 |= c25613qMo31819i.mo31809O(aVar2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if (c25613qMo31819i.mo31809O(c24206u5)) {
                i12 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i12 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            int i17 = i15 | i12;
            if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                i13 = 131072;
            } else {
                i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i14 = i17 | i13;
            if ((1572864 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    f12 = f10;
                    int i18 = c25613qMo31819i.mo31814d(f12) ? 1048576 : 524288;
                    i14 |= i18;
                } else {
                    f12 = f10;
                }
                i14 |= i18;
            } else {
                f12 = f10;
            }
            if ((12582912 & i10) == 0) {
                if ((i11 & 128) == 0) {
                    f13 = f11;
                    int i19 = c25613qMo31819i.mo31814d(f13) ? 8388608 : 4194304;
                    i14 |= i19;
                } else {
                    f13 = f11;
                }
                i14 |= i19;
            } else {
                f13 = f11;
            }
            if ((i14 & 38347923) != 38347922) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i14 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i16 != 0) {
                        aVar2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 64) != 0) {
                        i14 &= -3670017;
                        f12 = f79775e;
                    }
                    if ((128 & i11) != 0) {
                        i14 &= -29360129;
                        f16 = f79774d;
                    }
                    c25613qMo31819i.m31918Z();
                    zBooleanValue = ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, (i14 >> 6) & 14).getValue()).booleanValue();
                    if (!z10) {
                        j10 = c24206u5.f81658g;
                    } else if (z11) {
                        j10 = c24206u5.f81659h;
                    } else if (zBooleanValue) {
                        j10 = c24206u5.f81656e;
                    } else {
                        j10 = c24206u5.f81657f;
                    }
                    a aVar4 = new a(new C24227x5(C1780W0.m3012a(j10, C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i), c25613qMo31819i), InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0));
                    float f17 = C24777G0.f84356a;
                    float f18 = f12;
                    C5605l.m8222a(C5662l.m8257b(aVar2, new C8446c(interfaceC6991f0, 2, aVar4)).mo6436d1(new C23991S1(z10, z11, interfaceC4709k, c24206u5, interfaceC6991f0, f18, f16)), c25613qMo31819i, 0);
                    f15 = f16;
                    f14 = f18;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 64) != 0) {
                        i14 &= -3670017;
                    }
                    if ((128 & i11) != 0) {
                        i14 &= -29360129;
                    }
                }
                f16 = f13;
                c25613qMo31819i.m31918Z();
                zBooleanValue = ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, (i14 >> 6) & 14).getValue()).booleanValue();
                if (!z10) {
                    j10 = c24206u5.f81658g;
                } else if (z11) {
                    j10 = c24206u5.f81659h;
                } else if (zBooleanValue) {
                    j10 = c24206u5.f81656e;
                } else {
                    j10 = c24206u5.f81657f;
                }
                a aVar5 = new a(new C24227x5(C1780W0.m3012a(j10, C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i), c25613qMo31819i), InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0));
                float f19 = C24777G0.f84356a;
                float f110 = f12;
                C5605l.m8222a(C5662l.m8257b(aVar2, new C8446c(interfaceC6991f0, 2, aVar5)).mo6436d1(new C23991S1(z10, z11, interfaceC4709k, c24206u5, interfaceC6991f0, f110, f16)), c25613qMo31819i, 0);
                f15 = f16;
                f14 = f110;
            } else {
                c25613qMo31819i.mo31803I();
                f14 = f12;
                f15 = f13;
            }
            aVar3 = aVar2;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v5
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        float f20 = f15;
                        this.f81703a.m30268a(z10, z11, interfaceC4709k, aVar3, c24206u5, interfaceC6991f0, f14, f20, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 3072;
        aVar2 = aVar;
        if (c25613qMo31819i.mo31809O(c24206u5)) {
            i12 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        } else {
            i12 = C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i110 = i15 | i12;
        if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
            i13 = 131072;
        } else {
            i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        i14 = i110 | i13;
        if ((1572864 & i10) == 0) {
            if ((i11 & 64) == 0) {
                f12 = f10;
                if (c25613qMo31819i.mo31814d(f12)) {
                }
                i14 |= i18;
            } else {
                f12 = f10;
            }
            i14 |= i18;
        } else {
            f12 = f10;
        }
        if ((12582912 & i10) == 0) {
            if ((i11 & 128) == 0) {
                f13 = f11;
                if (c25613qMo31819i.mo31814d(f13)) {
                }
                i14 |= i19;
            } else {
                f13 = f11;
            }
            i14 |= i19;
        } else {
            f13 = f11;
        }
        if ((i14 & 38347923) != 38347922) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c25613qMo31819i.mo31829s(i14 & 1, z12)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    aVar2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 64) != 0) {
                    i14 &= -3670017;
                    f12 = f79775e;
                }
                if ((128 & i11) != 0) {
                    i14 &= -29360129;
                    f16 = f79774d;
                } else {
                    f16 = f13;
                }
            } else {
                if (i16 != 0) {
                    aVar2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 64) != 0) {
                    i14 &= -3670017;
                    f12 = f79775e;
                }
                if ((128 & i11) != 0) {
                    i14 &= -29360129;
                    f16 = f79774d;
                } else {
                    f16 = f13;
                }
            }
            c25613qMo31819i.m31918Z();
            zBooleanValue = ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, (i14 >> 6) & 14).getValue()).booleanValue();
            if (!z10) {
                j10 = c24206u5.f81658g;
            } else if (z11) {
                j10 = c24206u5.f81659h;
            } else if (zBooleanValue) {
                j10 = c24206u5.f81656e;
            } else {
                j10 = c24206u5.f81657f;
            }
            a aVar6 = new a(new C24227x5(C1780W0.m3012a(j10, C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i), c25613qMo31819i), InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0));
            float f111 = C24777G0.f84356a;
            float f112 = f12;
            C5605l.m8222a(C5662l.m8257b(aVar2, new C8446c(interfaceC6991f0, 2, aVar6)).mo6436d1(new C23991S1(z10, z11, interfaceC4709k, c24206u5, interfaceC6991f0, f112, f16)), c25613qMo31819i, 0);
            f15 = f16;
            f14 = f112;
        } else {
            c25613qMo31819i.mo31803I();
            f14 = f12;
            f15 = f13;
        }
        aVar3 = aVar2;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f20 = f15;
                    this.f81703a.m30268a(z10, z11, interfaceC4709k, aVar3, c24206u5, interfaceC6991f0, f14, f20, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30269b(final String str, final InterfaceC21237p interfaceC21237p, final boolean z10, final boolean z11, final InterfaceC0965Z interfaceC0965Z, final InterfaceC4709k interfaceC4709k, boolean z12, C1852h c1852h, InterfaceC21237p interfaceC21237p2, C1852h c1852h2, InterfaceC21237p interfaceC21237p3, InterfaceC21237p interfaceC21237p4, InterfaceC6991f0 interfaceC6991f0, final C24206u5 c24206u5, C5559T0 c5559t0, C1852h c1852h3, InterfaceC25604n interfaceC25604n, final int i10, final int i11, final int i12) {
        int i13;
        InterfaceC21237p interfaceC21237p5;
        boolean z13;
        boolean z14;
        C1852h c1852h4;
        InterfaceC21237p interfaceC21237p6;
        int i14;
        int i15;
        int i16;
        int i17;
        C25613q c25613q;
        final C1852h c1852h5;
        final InterfaceC21237p interfaceC21237p7;
        final InterfaceC6991f0 interfaceC6991f1;
        final C5559T0 c5559t1;
        final C1852h c1852h6;
        final boolean z15;
        final InterfaceC21237p interfaceC21237p8;
        final C1852h c1852h7;
        final InterfaceC21237p interfaceC21237p9;
        InterfaceC21237p interfaceC21237p10;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        C5559T0 c5559t2;
        C1852h c1852hM3073c;
        C5559T0 c5559t3;
        InterfaceC21237p interfaceC21237p11;
        C1852h c1852h8;
        C1852h c1852h9;
        InterfaceC21237p interfaceC21237p12;
        C1852h c1852h10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1806980801);
        if ((i10 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            interfaceC21237p5 = interfaceC21237p;
            i13 |= c25613qMo31819i.mo31797C(interfaceC21237p5) ? 32 : 16;
        } else {
            interfaceC21237p5 = interfaceC21237p;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            z13 = z10;
            i13 |= c25613qMo31819i.mo31813c(z13) ? 256 : 128;
        } else {
            z13 = z10;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i18 = i10 & 24576;
        int i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i18 == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC0965Z) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192;
        }
        if ((196608 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC4709k) ? 131072 : 65536;
        }
        int i20 = i12 & 64;
        int i21 = 524288;
        if (i20 != 0) {
            i13 |= 1572864;
            z14 = z12;
        } else {
            z14 = z12;
            if ((i10 & 1572864) == 0) {
                i13 |= c25613qMo31819i.mo31813c(z14) ? 1048576 : 524288;
            }
        }
        int i22 = i12 & 128;
        if (i22 != 0) {
            i13 |= 12582912;
            c1852h4 = c1852h;
        } else {
            c1852h4 = c1852h;
            if ((i10 & 12582912) == 0) {
                i13 |= c25613qMo31819i.mo31797C(c1852h4) ? 8388608 : 4194304;
            }
        }
        int i23 = i12 & 256;
        if (i23 != 0) {
            i13 |= 100663296;
            interfaceC21237p6 = interfaceC21237p2;
        } else {
            interfaceC21237p6 = interfaceC21237p2;
            if ((i10 & 100663296) == 0) {
                i13 |= c25613qMo31819i.mo31797C(interfaceC21237p6) ? 67108864 : 33554432;
            }
        }
        int i24 = i12 & 512;
        if (i24 != 0) {
            i13 |= C16311C.ENCODING_PCM_32BIT;
        } else if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h2) ? 536870912 : 268435456;
        }
        int i25 = i12 & 1024;
        if (i25 != 0) {
            i14 = 100663302;
        } else if ((i11 & 6) == 0) {
            i14 = i11 | (c25613qMo31819i.mo31797C(interfaceC21237p3) ? 4 : 2);
        } else {
            i14 = i11;
        }
        int i26 = i12 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i26 != 0) {
            i15 = i14 | 48;
        } else {
            i15 = i14 | (c25613qMo31819i.mo31797C(interfaceC21237p4) ? 32 : 16);
        }
        int i27 = i15;
        if ((i12 & 4096) != 0) {
            i16 = i27 | C13449BR.showDescription;
        } else {
            i16 = i27 | (c25613qMo31819i.mo31797C(null) ? 256 : 128);
        }
        if ((i12 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            i17 = i16 | 3072;
        } else {
            i17 = i16 | (c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 && c25613qMo31819i.mo31809O(interfaceC6991f0)) {
            i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        int i28 = i17 | i19 | (c25613qMo31819i.mo31809O(c24206u5) ? 131072 : 65536);
        if ((i12 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 && c25613qMo31819i.mo31809O(c5559t0)) {
            i21 = 1048576;
        }
        int i29 = i28 | i21 | 12582912;
        if (c25613qMo31819i.mo31829s(i13 & 1, ((i13 & 306783379) == 306783378 && (i29 & 38347923) == 38347922) ? false : true)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if (i20 != 0) {
                    z14 = false;
                }
                if (i22 != 0) {
                    c1852h4 = null;
                }
                if (i23 != 0) {
                    interfaceC21237p6 = null;
                }
                C1852h c1852h11 = i24 != 0 ? null : c1852h2;
                InterfaceC21237p interfaceC21237p13 = i25 != 0 ? null : interfaceC21237p3;
                interfaceC21237p10 = i26 != 0 ? null : interfaceC21237p4;
                if ((i12 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25264t.f86598d, c25613qMo31819i);
                    i29 &= -57345;
                } else {
                    interfaceC6991f0M30368b = interfaceC6991f0;
                }
                if ((i12 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    if (c1852h4 == null) {
                        c5559t2 = m30265e(this);
                    } else {
                        float f10 = C24777G0.f84356a;
                        float f11 = C23926I5.f80065a;
                        c5559t2 = new C5559T0(f10, f11, f10, f11);
                    }
                    i29 &= -3670017;
                } else {
                    c1852h11 = c1852h11;
                    c5559t2 = c5559t0;
                }
                boolean z16 = z14;
                c1852hM3073c = C1853i.m3073c(417908150, true, new C24234y5(z13, z16, interfaceC4709k, c24206u5, interfaceC6991f0M30368b), c25613qMo31819i);
                c5559t3 = c5559t2;
                z14 = z16;
                interfaceC21237p11 = interfaceC21237p13;
                c1852h8 = c1852h4;
                c1852h9 = c1852h11;
                interfaceC21237p12 = interfaceC21237p6;
            } else {
                c25613qMo31819i.mo31803I();
                if ((i12 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    i29 &= -57345;
                }
                if ((i12 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    i29 &= -3670017;
                }
                interfaceC21237p11 = interfaceC21237p3;
                interfaceC21237p10 = interfaceC21237p4;
                interfaceC6991f0M30368b = interfaceC6991f0;
                c5559t3 = c5559t0;
                c1852hM3073c = c1852h3;
                interfaceC21237p12 = interfaceC21237p6;
                c1852h8 = c1852h4;
                c1852h9 = c1852h2;
            }
            c25613qMo31819i.m31918Z();
            boolean z17 = ((57344 & i13) == 16384) | ((i13 & 14) == 4);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z17 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = interfaceC0965Z.mo12a(new C25672c(str));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            String str2 = ((C0964Y) objMo31795A).f3108a.f88265b;
            EnumC24779H0 enumC24779H0 = EnumC24779H0.Filled;
            boolean z18 = z14;
            AbstractC23933J5.b bVar = new AbstractC23933J5.b(0);
            if (c1852h8 == null) {
                c25613qMo31819i.mo31810P(-1353131191);
                c25613qMo31819i.m31917Y(false);
                c1852h10 = null;
            } else {
                c25613qMo31819i.mo31810P(-1353131190);
                C1852h c1852hM3073c2 = C1853i.m3073c(1110058497, true, new C24241z5(c1852h8), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h10 = c1852hM3073c2;
            }
            int i30 = i13 >> 9;
            int i31 = i29 << 21;
            c25613q = c25613qMo31819i;
            C24777G0.m30850a(enumC24779H0, str2, interfaceC21237p5, bVar, c1852h10, interfaceC21237p12, c1852h9, interfaceC21237p11, interfaceC21237p10, null, z11, z10, z18, interfaceC4709k, c5559t3, c24206u5, c1852hM3073c, c25613q, ((i13 << 3) & 896) | 6 | (i30 & 458752) | (i30 & 3670016) | (i31 & 29360128) | (i31 & 234881024) | (i31 & 1879048192), ((i29 >> 9) & 14) | ((i13 >> 6) & 112) | (i13 & 896) | (i30 & 7168) | ((i13 >> 3) & 57344) | ((i29 >> 3) & 458752) | ((i29 << 3) & 3670016) | 12582912);
            c1852h7 = c1852h8;
            interfaceC21237p8 = interfaceC21237p12;
            c1852h5 = c1852h9;
            interfaceC21237p7 = interfaceC21237p11;
            interfaceC21237p9 = interfaceC21237p10;
            z15 = z18;
            c5559t1 = c5559t3;
            c1852h6 = c1852hM3073c;
            interfaceC6991f1 = interfaceC6991f0M30368b;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            c1852h5 = c1852h2;
            interfaceC21237p7 = interfaceC21237p3;
            interfaceC6991f1 = interfaceC6991f0;
            c5559t1 = c5559t0;
            c1852h6 = c1852h3;
            z15 = z14;
            interfaceC21237p8 = interfaceC21237p6;
            c1852h7 = c1852h4;
            interfaceC21237p9 = interfaceC21237p4;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.w5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C1852h c1852h12 = c1852h6;
                    int i32 = i12;
                    this.f81755a.m30269b(str, interfaceC21237p, z10, z11, interfaceC0965Z, interfaceC4709k, z15, c1852h7, interfaceC21237p8, c1852h5, interfaceC21237p7, interfaceC21237p9, interfaceC6991f1, c24206u5, c5559t1, c1852h12, (InterfaceC25604n) obj, iM16738m, iM16738m2, i32);
                    return Unit.f64582a;
                }
            };
        }
    }
}
