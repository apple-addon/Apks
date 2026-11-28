package p457W;

import bi.C10080s;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p022B0.C0210a;
import p108F.C1184K;
import p108F.C1185L;
import p108F.C1195W;
import p108F.C1197Y;
import p170I.AbstractC2074Q0;
import p170I.C2126l0;
import p279N5.C3861P;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4296j;
import p438V0.InterfaceC6963I;
import p457W.InterfaceC7312Y;
import p478X0.C7564a;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p786o1.AbstractC20986Y;
import p786o1.C20962H;
import p786o1.C21024s;
import p786o1.InterfaceC21022r;

/* JADX INFO: renamed from: W.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7276A<T extends InterfaceC7312Y> {

    /* JADX INFO: renamed from: b */
    public InterfaceC7302N f24663b;

    /* JADX INFO: renamed from: c */
    public int f24664c;

    /* JADX INFO: renamed from: j */
    public b f24671j;

    /* JADX INFO: renamed from: a */
    public final C1184K<Object, C7276A<T>.c> f24662a = C1195W.m2076b();

    /* JADX INFO: renamed from: d */
    public final C1185L<Object> f24665d = C1197Y.m2083a();

    /* JADX INFO: renamed from: e */
    public final ArrayList f24666e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f24667f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f24668g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final ArrayList f24669h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final ArrayList f24670i = new ArrayList();

    /* JADX INFO: renamed from: k */
    public final InterfaceC4280i f24672k = new a(this);

    /* JADX INFO: renamed from: W.A$a */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LW/A$a;", "Lo1/Y;", "LW/A$b;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final /* data */ class a extends AbstractC20986Y<b> {

        /* JADX INFO: renamed from: a */
        public final C7276A<?> f24673a;

        public a(C7276A<?> c7276a) {
            this.f24673a = c7276a;
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: a */
        public final InterfaceC4280i.c mo3013a() {
            b bVar = new b();
            bVar.f24674L = this.f24673a;
            return bVar;
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: c */
        public final void mo3014c(InterfaceC4280i.c cVar) {
            b bVar = (b) cVar;
            C7276A<?> c7276a = bVar.f24674L;
            C7276A<?> c7276a2 = this.f24673a;
            if (C19981l.m26521c(c7276a, c7276a2) || !bVar.f14549a.f14548H) {
                return;
            }
            C7276A<?> c7276a3 = bVar.f24674L;
            c7276a3.m9732e();
            c7276a3.f24663b = null;
            c7276a3.f24664c = -1;
            c7276a2.f24671j = bVar;
            bVar.f24674L = c7276a2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f24673a, ((a) obj).f24673a);
        }

        public final int hashCode() {
            return this.f24673a.hashCode();
        }

        public final String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.f24673a + ')';
        }
    }

    /* JADX INFO: renamed from: W.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends InterfaceC4280i.c implements InterfaceC21022r {

        /* JADX INFO: renamed from: L */
        public C7276A<?> f24674L;

        public b() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f24674L, ((b) obj).f24674L);
        }

        public final int hashCode() {
            return this.f24674L.hashCode();
        }

        @Override // p786o1.InterfaceC21022r
        /* JADX INFO: renamed from: i */
        public final void mo4790i(C20962H c20962h) {
            ArrayList arrayList = this.f24674L.f24670i;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C7350s c7350s = (C7350s) arrayList.get(i10);
                C7880e c7880e = c7350s.f24914n;
                if (c7880e != null) {
                    long j10 = c7350s.f24913m;
                    long j11 = c7880e.f26915t;
                    float f10 = ((int) (j10 >> 32)) - ((int) (j11 >> 32));
                    float f11 = ((int) (j10 & 4294967295L)) - ((int) (4294967295L & j11));
                    C7564a c7564a = c20962h.f68192a;
                    c7564a.f25710b.f25717a.mo10027a(f10, f11);
                    try {
                        C7882g.m10332a(c20962h, c7880e);
                        c7564a.f25710b.f25717a.mo10027a(-f10, -f11);
                    } catch (Throwable th2) {
                        c7564a.f25710b.f25717a.mo10027a(-f10, -f11);
                        throw th2;
                    }
                }
            }
            c20962h.mo10035Z1();
        }

        @Override // p294O0.InterfaceC4280i.c
        /* JADX INFO: renamed from: j2 */
        public final void mo2987j2() {
            this.f24674L.f24671j = this;
        }

        @Override // p294O0.InterfaceC4280i.c
        /* JADX INFO: renamed from: k2 */
        public final void mo4791k2() {
            C7276A<?> c7276a = this.f24674L;
            c7276a.m9732e();
            c7276a.f24663b = null;
            c7276a.f24664c = -1;
        }

        public final String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.f24674L + ')';
        }
    }

    /* JADX INFO: renamed from: W.A$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: b */
        public C4287a f24676b;

        /* JADX INFO: renamed from: c */
        public int f24677c;

        /* JADX INFO: renamed from: d */
        public int f24678d;

        /* JADX INFO: renamed from: f */
        public int f24680f;

        /* JADX INFO: renamed from: g */
        public int f24681g;

        /* JADX INFO: renamed from: a */
        public C7350s[] f24675a = C7284E.f24717a;

        /* JADX INFO: renamed from: e */
        public int f24679e = 1;

        public c() {
        }

        /* JADX INFO: renamed from: b */
        public static void m9735b(c cVar, InterfaceC7312Y interfaceC7312Y, InterfaceC4052G interfaceC4052G, InterfaceC6963I interfaceC6963I, int i10, int i11) {
            C7276A.this.getClass();
            long jMo8739m = interfaceC7312Y.mo8739m(0);
            cVar.m9736a(interfaceC7312Y, interfaceC4052G, interfaceC6963I, i10, i11, (int) (!interfaceC7312Y.mo8733g() ? jMo8739m & 4294967295L : jMo8739m >> 32));
        }

        /* JADX INFO: renamed from: a */
        public final void m9736a(T t9, InterfaceC4052G interfaceC4052G, InterfaceC6963I interfaceC6963I, int i10, int i11, int i12) {
            C7350s[] c7350sArr = this.f24675a;
            int length = c7350sArr.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    this.f24680f = i10;
                    this.f24681g = i11;
                    break;
                } else {
                    C7350s c7350s = c7350sArr[i13];
                    if (c7350s != null && c7350s.f24907g) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            int length2 = this.f24675a.length;
            for (int iMo8728b = t9.mo8728b(); iMo8728b < length2; iMo8728b++) {
                C7350s c7350s2 = this.f24675a[iMo8728b];
                if (c7350s2 != null) {
                    c7350s2.m9800c();
                }
            }
            if (this.f24675a.length != t9.mo8728b()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.f24675a, t9.mo8728b());
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                this.f24675a = (C7350s[]) objArrCopyOf;
            }
            this.f24676b = new C4287a(t9.mo8729c());
            this.f24677c = i12;
            this.f24678d = t9.mo8740n();
            this.f24679e = t9.mo8731e();
            int iMo8728b2 = t9.mo8728b();
            for (int i14 = 0; i14 < iMo8728b2; i14++) {
                Object objMo8737k = t9.mo8737k(i14);
                C7332j c7332j = objMo8737k instanceof C7332j ? (C7332j) objMo8737k : null;
                if (c7332j == null) {
                    C7350s c7350s3 = this.f24675a[i14];
                    if (c7350s3 != null) {
                        c7350s3.m9800c();
                    }
                    this.f24675a[i14] = null;
                } else {
                    C7350s c7350s4 = this.f24675a[i14];
                    if (c7350s4 == null) {
                        c7350s4 = new C7350s(interfaceC4052G, interfaceC6963I, new C3861P(C7276A.this, 1));
                        this.f24675a[i14] = c7350s4;
                    }
                    c7350s4.f24904d = c7332j.f24837L;
                    c7350s4.f24905e = c7332j.f24838M;
                    c7350s4.f24906f = c7332j.f24839Q;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m9727c(InterfaceC7312Y interfaceC7312Y, int i10, c cVar) {
        int i11 = 0;
        long jMo8739m = interfaceC7312Y.mo8739m(0);
        long jM6481a = interfaceC7312Y.mo8733g() ? C4296j.m6481a(0, i10, jMo8739m, 1) : C4296j.m6481a(i10, 0, jMo8739m, 2);
        C7350s[] c7350sArr = cVar.f24675a;
        int length = c7350sArr.length;
        int i12 = 0;
        while (i11 < length) {
            C7350s c7350s = c7350sArr[i11];
            int i13 = i12 + 1;
            if (c7350s != null) {
                c7350s.f24912l = C4296j.m6484d(jM6481a, C4296j.m6483c(interfaceC7312Y.mo8739m(i12), jMo8739m));
            }
            i11++;
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m9728h(int[] iArr, InterfaceC7312Y interfaceC7312Y) {
        int iMo8740n = interfaceC7312Y.mo8740n();
        int iMo8731e = interfaceC7312Y.mo8731e() + iMo8740n;
        int iMax = 0;
        while (iMo8740n < iMo8731e) {
            int iMo8736j = interfaceC7312Y.mo8736j() + iArr[iMo8740n];
            iArr[iMo8740n] = iMo8736j;
            iMax = Math.max(iMax, iMo8736j);
            iMo8740n++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: a */
    public final C7350s m9729a(int i10, Object obj) {
        C7350s[] c7350sArr;
        C7276A<T>.c cVarM2072d = this.f24662a.m2072d(obj);
        if (cVarM2072d == null || (c7350sArr = cVarM2072d.f24675a) == null) {
            return null;
        }
        return c7350sArr[i10];
    }

    /* JADX INFO: renamed from: b */
    public final long m9730b() {
        ArrayList arrayList = this.f24670i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C7350s c7350s = (C7350s) arrayList.get(i10);
            C7880e c7880e = c7350s.f24914n;
            if (c7880e != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (c7350s.f24912l >> 32)) + ((int) (c7880e.f26916u >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (c7350s.f24912l & 4294967295L)) + ((int) (c7880e.f26916u & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:181:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:183:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:260:0x00df A[EDGE_INSN: B:260:0x00df->B:48:0x00df BREAK  A[LOOP:2: B:35:0x00a3->B:47:0x00da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00da A[LOOP:2: B:35:0x00a3->B:47:0x00da, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22, types: [Nj.I, ei.e, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: d */
    public final void m9731d(int i10, int i11, int i12, ArrayList arrayList, InterfaceC7302N interfaceC7302N, AbstractC2074Q0 abstractC2074Q0, boolean z10, boolean z11, int i13, boolean z12, int i14, int i15, InterfaceC4052G interfaceC4052G, InterfaceC6963I interfaceC6963I) {
        C1184K<Object, C7276A<T>.c> c1184k;
        int i16;
        Object obj;
        int i17;
        long j10;
        long j11;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr;
        ArrayList arrayList5;
        ArrayList arrayList6;
        C1185L<Object> c1185l;
        int i18;
        int i19;
        InterfaceC7302N interfaceC7302N2;
        int i20;
        int[] iArr2;
        int i21;
        Object[] objArr;
        long[] jArr;
        int[] iArr3;
        int i22;
        long j12;
        Object[] objArr2;
        long[] jArr2;
        int i23;
        int i24;
        InterfaceC7312Y interfaceC7312Y;
        int i25;
        C7350s[] c7350sArr;
        int i26;
        int i27;
        b bVar;
        int i28;
        int i29;
        int i30;
        C1185L<Object> c1185l2;
        int i31;
        C1185L<Object> c1185l3;
        InterfaceC7302N interfaceC7302N3 = this.f24663b;
        this.f24663b = interfaceC7302N;
        int size = arrayList.size();
        int i32 = 0;
        loop0: while (true) {
            c1184k = this.f24662a;
            if (i32 >= size) {
                i16 = 3;
                obj = null;
                i17 = 1;
                if (!c1184k.m2073e()) {
                    break;
                }
                m9732e();
                return;
            }
            InterfaceC7312Y interfaceC7312Y2 = (InterfaceC7312Y) arrayList.get(i32);
            i16 = 3;
            int iMo8728b = interfaceC7312Y2.mo8728b();
            obj = null;
            for (int i33 = 0; i33 < iMo8728b; i33++) {
                i17 = 1;
                Object objMo8737k = interfaceC7312Y2.mo8737k(i33);
                if ((objMo8737k instanceof C7332j ? (C7332j) objMo8737k : null) != null) {
                    break loop0;
                }
            }
            i32++;
        }
        int i34 = this.f24664c;
        InterfaceC7312Y interfaceC7312Y3 = (InterfaceC7312Y) C10083v.m14448d0(arrayList);
        this.f24664c = interfaceC7312Y3 != null ? interfaceC7312Y3.getIndex() : 0;
        if (z10) {
            j10 = 4294967295L;
            j11 = (((long) i10) & 4294967295L) | (((long) 0) << 32);
        } else {
            j10 = 4294967295L;
            j11 = (((long) i10) << 32) | (((long) 0) & 4294967295L);
        }
        int i35 = (z11 || !z12) ? i17 : 0;
        Object[] objArr3 = c1184k.f3558b;
        long[] jArr3 = c1184k.f3557a;
        int length = jArr3.length - 2;
        C1185L<Object> c1185l4 = this.f24665d;
        if (length >= 0) {
            int i36 = 0;
            while (true) {
                long j13 = jArr3[i36];
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i36 != length) {
                        break;
                        break;
                    }
                    i36++;
                } else {
                    int i37 = 8 - ((~(i36 - length)) >>> 31);
                    for (int i38 = 0; i38 < i37; i38++) {
                        if ((j13 & 255) < 128) {
                            c1185l4.m2047d(objArr3[(i36 << 3) + i38]);
                        }
                        j13 >>= 8;
                    }
                    if (i37 != 8) {
                        break;
                    } else if (i36 != length) {
                        break;
                    } else {
                        i36++;
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i39 = 0;
        while (true) {
            arrayList2 = this.f24670i;
            arrayList3 = this.f24667f;
            arrayList4 = this.f24666e;
            if (i39 >= size2) {
                break;
            }
            InterfaceC7312Y interfaceC7312Y4 = (InterfaceC7312Y) arrayList.get(i39);
            c1185l4.m2055l(interfaceC7312Y4.getKey());
            int iMo8728b2 = interfaceC7312Y4.mo8728b();
            int i40 = size2;
            int i41 = 0;
            while (true) {
                if (i41 >= iMo8728b2) {
                    i29 = i39;
                    i30 = i34;
                    c1185l2 = c1185l4;
                    m9733f(interfaceC7312Y4.getKey());
                    Unit unit = Unit.f64582a;
                    break;
                }
                i29 = i39;
                Object objMo8737k2 = interfaceC7312Y4.mo8737k(i41);
                int i42 = i41;
                if ((objMo8737k2 instanceof C7332j ? (C7332j) objMo8737k2 : obj) != null) {
                    C7276A<T>.c cVarM2072d = c1184k.m2072d(interfaceC7312Y4.getKey());
                    int iMo9768b = interfaceC7302N3 != null ? interfaceC7302N3.mo9768b(interfaceC7312Y4.getKey()) : -1;
                    int i43 = (iMo9768b != -1 || interfaceC7302N3 == null) ? 0 : i17;
                    if (cVarM2072d != null) {
                        if (i35 != 0) {
                            c.m9735b(cVarM2072d, interfaceC7312Y4, interfaceC4052G, interfaceC6963I, i14, i15);
                            C7350s[] c7350sArr2 = cVarM2072d.f24675a;
                            int length2 = c7350sArr2.length;
                            int i44 = 0;
                            while (i44 < length2) {
                                int i45 = i43;
                                C7350s c7350s = c7350sArr2[i44];
                                C7350s[] c7350sArr3 = c7350sArr2;
                                int i46 = length2;
                                if (c7350s != null) {
                                    i31 = i34;
                                    c1185l3 = c1185l4;
                                    if (!C4296j.m6482b(c7350s.f24912l, C7350s.f24899s)) {
                                        c7350s.f24912l = C4296j.m6484d(c7350s.f24912l, j11);
                                    }
                                } else {
                                    i31 = i34;
                                    c1185l3 = c1185l4;
                                }
                                i44++;
                                i43 = i45;
                                c7350sArr2 = c7350sArr3;
                                length2 = i46;
                                i34 = i31;
                                c1185l4 = c1185l3;
                            }
                            i30 = i34;
                            c1185l2 = c1185l4;
                            if (i43 != 0) {
                                for (C7350s c7350s2 : cVarM2072d.f24675a) {
                                    if (c7350s2 != null) {
                                        if (c7350s2.m9799b()) {
                                            arrayList2.remove(c7350s2);
                                            b bVar2 = this.f24671j;
                                            if (bVar2 != null) {
                                                C21024s.m27795a(bVar2);
                                                Unit unit2 = Unit.f64582a;
                                            }
                                        }
                                        c7350s2.m9798a();
                                    }
                                }
                            }
                            m9734g(interfaceC7312Y4, false);
                        } else {
                            i30 = i34;
                            c1185l2 = c1185l4;
                        }
                        Unit unit3 = Unit.f64582a;
                        break;
                    }
                    C7276A<T>.c cVar = new c();
                    c.m9735b(cVar, interfaceC7312Y4, interfaceC4052G, interfaceC6963I, i14, i15);
                    c1184k.m2046m(interfaceC7312Y4.getKey(), cVar);
                    if (interfaceC7312Y4.getIndex() == iMo9768b || iMo9768b == -1) {
                        long jMo8739m = interfaceC7312Y4.mo8739m(0);
                        m9727c(interfaceC7312Y4, (int) (interfaceC7312Y4.mo8733g() ? jMo8739m & j10 : jMo8739m >> 32), cVar);
                        if (i43 != 0) {
                            C7350s[] c7350sArr4 = cVar.f24675a;
                            for (C7350s c7350s3 : c7350sArr4) {
                                if (c7350s3 != null) {
                                    c7350s3.m9798a();
                                    Unit unit4 = Unit.f64582a;
                                }
                            }
                        }
                        Unit unit5 = Unit.f64582a;
                    } else if (iMo9768b < i34) {
                        arrayList4.add(interfaceC7312Y4);
                    } else {
                        arrayList3.add(interfaceC7312Y4);
                    }
                    i30 = i34;
                    c1185l2 = c1185l4;
                    break;
                }
                i41 = i42 + 1;
                i39 = i29;
            }
            i39 = i29 + 1;
            size2 = i40;
            i34 = i30;
            c1185l4 = c1185l2;
        }
        int i47 = i13;
        C1185L<Object> c1185l5 = c1185l4;
        int[] iArr4 = new int[i47];
        if (i35 != 0 && interfaceC7302N3 != null) {
            if (arrayList4.isEmpty()) {
                i28 = i17;
            } else {
                if (arrayList4.size() > i17) {
                    C10080s.m14412P(arrayList4, new C7280C(interfaceC7302N3));
                }
                int size3 = arrayList4.size();
                for (int i48 = 0; i48 < size3; i48++) {
                    InterfaceC7312Y interfaceC7312Y5 = (InterfaceC7312Y) arrayList4.get(i48);
                    int iM9728h = i14 - m9728h(iArr4, interfaceC7312Y5);
                    C7276A<T>.c cVarM2072d2 = c1184k.m2072d(interfaceC7312Y5.getKey());
                    C19981l.m26522d(cVarM2072d2);
                    m9727c(interfaceC7312Y5, iM9728h, cVarM2072d2);
                    m9734g(interfaceC7312Y5, false);
                }
                i28 = 1;
                C20236f0.m26741w(0, iArr4);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > i28) {
                    C10080s.m14412P(arrayList3, new C7278B(interfaceC7302N3));
                }
                int size4 = arrayList3.size();
                for (int i49 = 0; i49 < size4; i49++) {
                    InterfaceC7312Y interfaceC7312Y6 = (InterfaceC7312Y) arrayList3.get(i49);
                    int iM9728h2 = (m9728h(iArr4, interfaceC7312Y6) + i15) - interfaceC7312Y6.mo8736j();
                    C7276A<T>.c cVarM2072d3 = c1184k.m2072d(interfaceC7312Y6.getKey());
                    C19981l.m26522d(cVarM2072d3);
                    m9727c(interfaceC7312Y6, iM9728h2, cVarM2072d3);
                    m9734g(interfaceC7312Y6, false);
                }
                C20236f0.m26741w(0, iArr4);
            }
        }
        Object[] objArr4 = c1185l5.f3565b;
        long[] jArr4 = c1185l5.f3564a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList7 = this.f24669h;
        ArrayList arrayList8 = this.f24668g;
        if (length3 >= 0) {
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            c1185l = c1185l5;
            int i50 = 0;
            while (true) {
                long j14 = jArr4[i50];
                int i51 = i50;
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i52 = 8 - ((~(i51 - length3)) >>> 31);
                    int i53 = 0;
                    while (i53 < i52) {
                        if ((j14 & 255) < 128) {
                            i22 = i53;
                            Object obj2 = objArr4[(i51 << 3) + i53];
                            j12 = j14;
                            C7276A<T>.c cVarM2072d4 = c1184k.m2072d(obj2);
                            if (cVarM2072d4 == 0) {
                                iArr3 = iArr4;
                                objArr2 = objArr4;
                                jArr2 = jArr4;
                                i23 = length3;
                                i24 = i35;
                            } else {
                                objArr2 = objArr4;
                                int iMo9768b2 = interfaceC7302N.mo9768b(obj2);
                                jArr2 = jArr4;
                                int iMin = Math.min(i47, cVarM2072d4.f24679e);
                                cVarM2072d4.f24679e = iMin;
                                cVarM2072d4.f24678d = Math.min(i47 - iMin, cVarM2072d4.f24678d);
                                if (iMo9768b2 == -1) {
                                    C7350s[] c7350sArr5 = cVarM2072d4.f24675a;
                                    int length4 = c7350sArr5.length;
                                    int i54 = 0;
                                    boolean z13 = false;
                                    int i55 = 0;
                                    while (i54 < length4) {
                                        int i56 = i54;
                                        C7350s c7350s4 = c7350sArr5[i56];
                                        int i57 = i55 + 1;
                                        if (c7350s4 != null) {
                                            if (c7350s4.m9799b()) {
                                                Unit unit6 = Unit.f64582a;
                                                iArr4 = iArr4;
                                                c7350sArr = c7350sArr5;
                                                i26 = length4;
                                                i35 = i35;
                                                i27 = i16;
                                                z13 = true;
                                            } else {
                                                c7350sArr = c7350sArr5;
                                                if (((Boolean) c7350s4.f24911k.getValue()).booleanValue()) {
                                                    c7350s4.m9800c();
                                                    cVarM2072d4.f24675a[i55] = obj;
                                                    arrayList2.remove(c7350s4);
                                                    b bVar3 = this.f24671j;
                                                    if (bVar3 != null) {
                                                        C21024s.m27795a(bVar3);
                                                        Unit unit7 = Unit.f64582a;
                                                    }
                                                } else {
                                                    C7880e c7880e = c7350s4.f24914n;
                                                    if (c7880e != null) {
                                                        i26 = length4;
                                                        C2126l0 c2126l0 = c7350s4.f24906f;
                                                        if (!c7350s4.m9799b() && c2126l0 != null) {
                                                            c7350s4.m9802e(true);
                                                            iArr4 = iArr4;
                                                            ?? r10 = obj;
                                                            C7356v c7356v = new C7356v(c7350s4, c2126l0, c7880e, r10);
                                                            i27 = i16;
                                                            C4101g.m6221c(c7350s4.f24901a, r10, r10, c7356v, i27);
                                                        }
                                                        if (c7350s4.m9799b()) {
                                                            arrayList2.add(c7350s4);
                                                            bVar = this.f24671j;
                                                            if (bVar != null) {
                                                                C21024s.m27795a(bVar);
                                                                Unit unit8 = Unit.f64582a;
                                                            }
                                                            obj = null;
                                                            z13 = true;
                                                        } else {
                                                            c7350s4.m9800c();
                                                            obj = null;
                                                            cVarM2072d4.f24675a[i55] = null;
                                                        }
                                                        Unit unit9 = Unit.f64582a;
                                                    } else {
                                                        i26 = length4;
                                                    }
                                                    i27 = i16;
                                                    if (c7350s4.m9799b()) {
                                                        arrayList2.add(c7350s4);
                                                        bVar = this.f24671j;
                                                        if (bVar != null) {
                                                            C21024s.m27795a(bVar);
                                                            Unit unit10 = Unit.f64582a;
                                                        }
                                                        obj = null;
                                                        z13 = true;
                                                    } else {
                                                        c7350s4.m9800c();
                                                        obj = null;
                                                        cVarM2072d4.f24675a[i55] = null;
                                                    }
                                                    Unit unit11 = Unit.f64582a;
                                                }
                                            }
                                            i54 = i56 + 1;
                                            i16 = i27;
                                            i55 = i57;
                                            c7350sArr5 = c7350sArr;
                                            length4 = i26;
                                            i35 = i35;
                                            iArr4 = iArr4;
                                        } else {
                                            c7350sArr = c7350sArr5;
                                        }
                                        i26 = length4;
                                        i35 = i35;
                                        i27 = i16;
                                        i54 = i56 + 1;
                                        i16 = i27;
                                        i55 = i57;
                                        c7350sArr5 = c7350sArr;
                                        length4 = i26;
                                        i35 = i35;
                                        iArr4 = iArr4;
                                    }
                                    iArr3 = iArr4;
                                    i24 = i35;
                                    if (!z13) {
                                        m9733f(obj2);
                                    }
                                    Unit unit12 = Unit.f64582a;
                                    i23 = length3;
                                } else {
                                    iArr3 = iArr4;
                                    i24 = i35;
                                    C4287a c4287a = cVarM2072d4.f24676b;
                                    C19981l.m26522d(c4287a);
                                    i23 = length3;
                                    InterfaceC7312Y interfaceC7312YMo3456s = abstractC2074Q0.mo3456s(iMo9768b2, cVarM2072d4.f24678d, c4287a.f14574a, cVarM2072d4.f24679e);
                                    interfaceC7312YMo3456s.mo8738l();
                                    C7350s[] c7350sArr6 = cVarM2072d4.f24675a;
                                    int length5 = c7350sArr6.length;
                                    int i58 = 0;
                                    while (true) {
                                        if (i58 >= length5) {
                                            interfaceC7312Y = interfaceC7312YMo3456s;
                                            if (interfaceC7302N3 != null && iMo9768b2 == interfaceC7302N3.mo9768b(obj2)) {
                                                m9733f(obj2);
                                                Unit unit13 = Unit.f64582a;
                                            }
                                        } else {
                                            C7350s c7350s5 = c7350sArr6[i58];
                                            if (c7350s5 != null) {
                                                interfaceC7312Y = interfaceC7312YMo3456s;
                                                i25 = 1;
                                                if (((Boolean) c7350s5.f24908h.getValue()).booleanValue()) {
                                                }
                                            } else {
                                                interfaceC7312Y = interfaceC7312YMo3456s;
                                                i25 = 1;
                                            }
                                            i58 += i25;
                                            interfaceC7312YMo3456s = interfaceC7312Y;
                                        }
                                        cVarM2072d4.m9736a(interfaceC7312Y, interfaceC4052G, interfaceC6963I, i14, i15, cVarM2072d4.f24677c);
                                        InterfaceC7312Y interfaceC7312Y7 = interfaceC7312Y;
                                        if (iMo9768b2 < this.f24664c) {
                                            arrayList8.add(interfaceC7312Y7);
                                        } else {
                                            arrayList7.add(interfaceC7312Y7);
                                        }
                                    }
                                }
                            }
                        } else {
                            iArr3 = iArr4;
                            i22 = i53;
                            j12 = j14;
                            objArr2 = objArr4;
                            jArr2 = jArr4;
                            i23 = length3;
                            i24 = i35;
                        }
                        i47 = i13;
                        j14 = j12 >> 8;
                        i53 = i22 + 1;
                        length3 = i23;
                        objArr4 = objArr2;
                        jArr4 = jArr2;
                        i35 = i24;
                        iArr4 = iArr3;
                        i16 = 3;
                    }
                    interfaceC7302N2 = interfaceC7302N;
                    iArr = iArr4;
                    objArr = objArr4;
                    jArr = jArr4;
                    int i59 = length3;
                    i18 = i35;
                    i19 = 1;
                    if (i52 != 8) {
                        break;
                    } else {
                        length3 = i59;
                    }
                } else {
                    interfaceC7302N2 = interfaceC7302N;
                    iArr = iArr4;
                    objArr = objArr4;
                    jArr = jArr4;
                    i18 = i35;
                    i19 = 1;
                }
                if (i51 == length3) {
                    break;
                }
                i50 = i51 + 1;
                i47 = i13;
                objArr4 = objArr;
                jArr4 = jArr;
                i35 = i18;
                iArr4 = iArr;
                i16 = 3;
            }
        } else {
            iArr = iArr4;
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            c1185l = c1185l5;
            i18 = i35;
            i19 = 1;
            interfaceC7302N2 = interfaceC7302N;
        }
        if (arrayList8.isEmpty()) {
            i20 = i19;
            iArr2 = iArr;
        } else {
            if (arrayList8.size() > i19) {
                C10080s.m14412P(arrayList8, new C7282D(interfaceC7302N2));
            }
            int size5 = arrayList8.size();
            int i60 = 0;
            while (i60 < size5) {
                InterfaceC7312Y interfaceC7312Y8 = (InterfaceC7312Y) arrayList8.get(i60);
                C7276A<T>.c cVarM2072d5 = c1184k.m2072d(interfaceC7312Y8.getKey());
                C19981l.m26522d(cVarM2072d5);
                C7276A<T>.c cVar2 = cVarM2072d5;
                int[] iArr5 = iArr;
                int iM9728h3 = m9728h(iArr5, interfaceC7312Y8);
                if (z11) {
                    InterfaceC7312Y interfaceC7312Y9 = (InterfaceC7312Y) C10083v.m14446b0(arrayList);
                    long jMo8739m2 = interfaceC7312Y9.mo8739m(0);
                    i21 = (int) (interfaceC7312Y9.mo8733g() ? jMo8739m2 & j10 : jMo8739m2 >> 32);
                } else {
                    i21 = cVar2.f24680f;
                }
                interfaceC7312Y8.mo8735i(i21 - iM9728h3, cVar2.f24677c, i11, i12);
                if (i18 != 0) {
                    m9734g(interfaceC7312Y8, true);
                }
                i60++;
                iArr = iArr5;
            }
            iArr2 = iArr;
            i20 = 1;
            C20236f0.m26741w(0, iArr2);
        }
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > i20) {
                C10080s.m14412P(arrayList7, new C0210a(interfaceC7302N2, i20));
            }
            int size6 = arrayList7.size();
            for (int i61 = 0; i61 < size6; i61++) {
                InterfaceC7312Y interfaceC7312Y10 = (InterfaceC7312Y) arrayList7.get(i61);
                C7276A<T>.c cVarM2072d6 = c1184k.m2072d(interfaceC7312Y10.getKey());
                C19981l.m26522d(cVarM2072d6);
                C7276A<T>.c cVar3 = cVarM2072d6;
                interfaceC7312Y10.mo8735i((cVar3.f24681g - interfaceC7312Y10.mo8736j()) + m9728h(iArr2, interfaceC7312Y10), cVar3.f24677c, i11, i12);
                if (i18 != 0) {
                    m9734g(interfaceC7312Y10, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        Unit unit14 = Unit.f64582a;
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList6.clear();
        arrayList5.clear();
        arrayList8.clear();
        arrayList7.clear();
        c1185l.m2048e();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:7:0x0013->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[EDGE_INSN: B:26:0x005a->B:23:0x005a BREAK  A[LOOP:0: B:7:0x0013->B:22:0x0057], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m9732e() {
        C1184K<Object, C7276A<T>.c> c1184k = this.f24662a;
        if (c1184k.m2074f()) {
            Object[] objArr = c1184k.f3559c;
            long[] jArr = c1184k.f3557a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                for (C7350s c7350s : ((c) objArr[(i10 << 3) + i12]).f24675a) {
                                    if (c7350s != null) {
                                        c7350s.m9800c();
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            c1184k.m2040g();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9733f(Object obj) {
        C7350s[] c7350sArr;
        C7276A<T>.c cVarM2044k = this.f24662a.m2044k(obj);
        if (cVarM2044k == null || (c7350sArr = cVarM2044k.f24675a) == null) {
            return;
        }
        for (C7350s c7350s : c7350sArr) {
            if (c7350s != null) {
                c7350s.m9800c();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m9734g(T t9, boolean z10) {
        C7276A<T>.c cVarM2072d = this.f24662a.m2072d(t9.getKey());
        C19981l.m26522d(cVarM2072d);
        C7350s[] c7350sArr = cVarM2072d.f24675a;
        int length = c7350sArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            C7350s c7350s = c7350sArr[i10];
            int i12 = i11 + 1;
            if (c7350s != null) {
                long jMo8739m = t9.mo8739m(i11);
                long j10 = c7350s.f24912l;
                if (!C4296j.m6482b(j10, C7350s.f24899s) && !C4296j.m6482b(j10, jMo8739m)) {
                    long jM6483c = C4296j.m6483c(jMo8739m, j10);
                    C2126l0 c2126l0 = c7350s.f24905e;
                    if (c2126l0 != null) {
                        long jM6483c2 = C4296j.m6483c(((C4296j) c7350s.f24917q.getValue()).f14583a, jM6483c);
                        c7350s.m9804g(jM6483c2);
                        c7350s.m9803f(true);
                        c7350s.f24907g = z10;
                        C4101g.m6221c(c7350s.f24901a, null, null, new C7360x(c7350s, c2126l0, jM6483c2, null), 3);
                    }
                }
                c7350s.f24912l = jMo8739m;
            }
            i10++;
            i11 = i12;
        }
    }
}
