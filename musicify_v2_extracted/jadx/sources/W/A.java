package W;

import I.C1250l0;
import I.Q0;
import Nj.C1699g;
import W.Y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.Unit;
import p242la.C5335f0;
import p291o1.C5583s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A<T extends Y> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N f24344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24345c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f24352j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.K<Object, A<T>.c> f24343a = F.W.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.L<Object> f24346d = F.Y.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f24347e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f24348f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f24349g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f24350h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f24351i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O0.i f24353k = new a(this);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/A$a;", "Lo1/Y;", "LW/A$b;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class a extends p291o1.Y<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A<?> f24354a;

        public a(A<?> a10) {
            this.f24354a = a10;
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
            b bVar = new b();
            bVar.f24355L = this.f24354a;
            return bVar;
        }

        @Override // p291o1.Y
        public final void c(O0.i.c cVar) {
            b bVar = (b) cVar;
            A<?> a10 = bVar.f24355L;
            A<?> a11 = this.f24354a;
            if (kotlin.jvm.internal.l.c(a10, a11) || !bVar.f14367a.f14366H) {
                return;
            }
            A<?> a12 = bVar.f24355L;
            a12.e();
            a12.f24344b = null;
            a12.f24345c = -1;
            a11.f24352j = bVar;
            bVar.f24355L = a11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f24354a, ((a) obj).f24354a);
        }

        public final int hashCode() {
            return this.f24354a.hashCode();
        }

        public final String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.f24354a + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends O0.i.c implements p291o1.r {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public A<?> f24355L;

        public b() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.l.c(this.f24355L, ((b) obj).f24355L);
        }

        public final int hashCode() {
            return this.f24355L.hashCode();
        }

        @Override // p291o1.r
        public final void i(p291o1.H h3) {
            ArrayList arrayList = this.f24355L.f24351i;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C2659s c2659s = (C2659s) arrayList.get(i10);
                Y0.e eVar = c2659s.f24592n;
                if (eVar != null) {
                    long j10 = c2659s.f24591m;
                    long j11 = eVar.f26560t;
                    float f10 = ((int) (j10 >> 32)) - ((int) (j11 >> 32));
                    float f11 = ((int) (j10 & 4294967295L)) - ((int) (4294967295L & j11));
                    X0.a aVar = h3.f66522a;
                    aVar.f25367b.f25374a.a(f10, f11);
                    try {
                        Y0.g.a(h3, eVar);
                        aVar.f25367b.f25374a.a(-f10, -f11);
                    } catch (Throwable th2) {
                        aVar.f25367b.f25374a.a(-f10, -f11);
                        throw th2;
                    }
                }
            }
            h3.Z1();
        }

        @Override // O0.i.c
        public final void j2() {
            this.f24355L.f24352j = this;
        }

        @Override // O0.i.c
        public final void k2() {
            A<?> a10 = this.f24355L;
            a10.e();
            a10.f24344b = null;
            a10.f24345c = -1;
        }

        public final String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.f24355L + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public O1.a f24357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24359d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f24361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f24362g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C2659s[] f24356a = E.f24397a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f24360e = 1;

        public c() {
        }

        public static void b(c cVar, Y y10, Nj.G g10, V0.I i10, int i11, int i12) {
            A.this.getClass();
            long jM = y10.m(0);
            cVar.a(y10, g10, i10, i11, i12, (int) (!y10.g() ? jM & 4294967295L : jM >> 32));
        }

        public final void a(T t9, Nj.G g10, V0.I i10, int i11, int i12, int i13) {
            C2659s[] c2659sArr = this.f24356a;
            int length = c2659sArr.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    this.f24361f = i11;
                    this.f24362g = i12;
                    break;
                } else {
                    C2659s c2659s = c2659sArr[i14];
                    if (c2659s != null && c2659s.f24586g) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            int length2 = this.f24356a.length;
            for (int iB = t9.b(); iB < length2; iB++) {
                C2659s c2659s2 = this.f24356a[iB];
                if (c2659s2 != null) {
                    c2659s2.c();
                }
            }
            if (this.f24356a.length != t9.b()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.f24356a, t9.b());
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                this.f24356a = (C2659s[]) objArrCopyOf;
            }
            this.f24357b = new O1.a(t9.c());
            this.f24358c = i13;
            this.f24359d = t9.n();
            this.f24360e = t9.e();
            int iB2 = t9.b();
            for (int i15 = 0; i15 < iB2; i15++) {
                Object objK = t9.k(i15);
                C2647j c2647j = objK instanceof C2647j ? (C2647j) objK : null;
                if (c2647j == null) {
                    C2659s c2659s3 = this.f24356a[i15];
                    if (c2659s3 != null) {
                        c2659s3.c();
                    }
                    this.f24356a[i15] = null;
                } else {
                    C2659s c2659s4 = this.f24356a[i15];
                    if (c2659s4 == null) {
                        c2659s4 = new C2659s(g10, i10, new N5.P(A.this, 1));
                        this.f24356a[i15] = c2659s4;
                    }
                    c2659s4.f24583d = c2647j.f24517L;
                    c2659s4.f24584e = c2647j.f24518M;
                    c2659s4.f24585f = c2647j.f24519Q;
                }
            }
        }
    }

    public static void c(Y y10, int i10, c cVar) {
        int i11 = 0;
        long jM = y10.m(0);
        long jA = y10.g() ? O1.j.a(0, i10, jM, 1) : O1.j.a(i10, 0, jM, 2);
        C2659s[] c2659sArr = cVar.f24356a;
        int length = c2659sArr.length;
        int i12 = 0;
        while (i11 < length) {
            C2659s c2659s = c2659sArr[i11];
            int i13 = i12 + 1;
            if (c2659s != null) {
                c2659s.l = O1.j.d(jA, O1.j.c(y10.m(i12), jM));
            }
            i11++;
            i12 = i13;
        }
    }

    public static int h(int[] iArr, Y y10) {
        int iN = y10.n();
        int iE = y10.e() + iN;
        int iMax = 0;
        while (iN < iE) {
            int iJ = y10.j() + iArr[iN];
            iArr[iN] = iJ;
            iMax = Math.max(iMax, iJ);
            iN++;
        }
        return iMax;
    }

    public final C2659s a(int i10, Object obj) {
        C2659s[] c2659sArr;
        A<T>.c cVarD = this.f24343a.d(obj);
        if (cVarD == null || (c2659sArr = cVarD.f24356a) == null) {
            return null;
        }
        return c2659sArr[i10];
    }

    public final long b() {
        ArrayList arrayList = this.f24351i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C2659s c2659s = (C2659s) arrayList.get(i10);
            Y0.e eVar = c2659s.f24592n;
            if (eVar != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (c2659s.l >> 32)) + ((int) (eVar.f26561u >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (c2659s.l & 4294967295L)) + ((int) (eVar.f26561u & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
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
    public final void d(int i10, int i11, int i12, ArrayList arrayList, N n10, Q0 q2, boolean z10, boolean z11, int i13, boolean z12, int i14, int i15, Nj.G g10, V0.I i16) {
        F.K<Object, A<T>.c> k10;
        int i17;
        Object obj;
        int i18;
        long j10;
        long j11;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr;
        ArrayList arrayList5;
        ArrayList arrayList6;
        F.L<Object> l;
        int i19;
        int i20;
        N n11;
        int i21;
        int[] iArr2;
        int i22;
        Object[] objArr;
        long[] jArr;
        int[] iArr3;
        int i23;
        long j12;
        Object[] objArr2;
        long[] jArr2;
        int i24;
        int i25;
        Y y10;
        int i26;
        C2659s[] c2659sArr;
        int i27;
        int i28;
        b bVar;
        int i29;
        int i30;
        int i31;
        F.L<Object> l10;
        int i32;
        F.L<Object> l11;
        N n12 = this.f24344b;
        this.f24344b = n10;
        int size = arrayList.size();
        int i33 = 0;
        loop0: while (true) {
            k10 = this.f24343a;
            if (i33 >= size) {
                i17 = 3;
                obj = null;
                i18 = 1;
                if (!k10.e()) {
                    break;
                }
                e();
                return;
            }
            Y y11 = (Y) arrayList.get(i33);
            i17 = 3;
            int iB = y11.b();
            obj = null;
            for (int i34 = 0; i34 < iB; i34++) {
                i18 = 1;
                Object objK = y11.k(i34);
                if ((objK instanceof C2647j ? (C2647j) objK : null) != null) {
                    break loop0;
                }
            }
            i33++;
        }
        int i35 = this.f24345c;
        Y y12 = (Y) p042bi.v.d0(arrayList);
        this.f24345c = y12 != null ? y12.getIndex() : 0;
        if (z10) {
            j10 = 4294967295L;
            j11 = (((long) i10) & 4294967295L) | (((long) 0) << 32);
        } else {
            j10 = 4294967295L;
            j11 = (((long) i10) << 32) | (((long) 0) & 4294967295L);
        }
        int i36 = (z11 || !z12) ? i18 : 0;
        Object[] objArr3 = k10.f3548b;
        long[] jArr3 = k10.f3547a;
        int length = jArr3.length - 2;
        F.L<Object> l12 = this.f24346d;
        if (length >= 0) {
            int i37 = 0;
            while (true) {
                long j13 = jArr3[i37];
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i37 != length) {
                        break;
                        break;
                    }
                    i37++;
                } else {
                    int i38 = 8 - ((~(i37 - length)) >>> 31);
                    for (int i39 = 0; i39 < i38; i39++) {
                        if ((j13 & 255) < 128) {
                            l12.d(objArr3[(i37 << 3) + i39]);
                        }
                        j13 >>= 8;
                    }
                    if (i38 != 8) {
                        break;
                    } else if (i37 != length) {
                        break;
                    } else {
                        i37++;
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i40 = 0;
        while (true) {
            arrayList2 = this.f24351i;
            arrayList3 = this.f24348f;
            arrayList4 = this.f24347e;
            if (i40 >= size2) {
                break;
            }
            Y y13 = (Y) arrayList.get(i40);
            l12.l(y13.getKey());
            int iB2 = y13.b();
            int i41 = size2;
            int i42 = 0;
            while (true) {
                if (i42 >= iB2) {
                    i30 = i40;
                    i31 = i35;
                    l10 = l12;
                    f(y13.getKey());
                    Unit unit = Unit.f62964a;
                    break;
                }
                i30 = i40;
                Object objK2 = y13.k(i42);
                int i43 = i42;
                if ((objK2 instanceof C2647j ? (C2647j) objK2 : obj) != null) {
                    A<T>.c cVarD = k10.d(y13.getKey());
                    int iB3 = n12 != null ? n12.b(y13.getKey()) : -1;
                    int i44 = (iB3 != -1 || n12 == null) ? 0 : i18;
                    if (cVarD != null) {
                        if (i36 != 0) {
                            c.b(cVarD, y13, g10, i16, i14, i15);
                            C2659s[] c2659sArr2 = cVarD.f24356a;
                            int length2 = c2659sArr2.length;
                            int i45 = 0;
                            while (i45 < length2) {
                                int i46 = i44;
                                C2659s c2659s = c2659sArr2[i45];
                                C2659s[] c2659sArr3 = c2659sArr2;
                                int i47 = length2;
                                if (c2659s != null) {
                                    i32 = i35;
                                    l11 = l12;
                                    if (!O1.j.b(c2659s.l, C2659s.f24578s)) {
                                        c2659s.l = O1.j.d(c2659s.l, j11);
                                    }
                                } else {
                                    i32 = i35;
                                    l11 = l12;
                                }
                                i45++;
                                i44 = i46;
                                c2659sArr2 = c2659sArr3;
                                length2 = i47;
                                i35 = i32;
                                l12 = l11;
                            }
                            i31 = i35;
                            l10 = l12;
                            if (i44 != 0) {
                                for (C2659s c2659s2 : cVarD.f24356a) {
                                    if (c2659s2 != null) {
                                        if (c2659s2.b()) {
                                            arrayList2.remove(c2659s2);
                                            b bVar2 = this.f24352j;
                                            if (bVar2 != null) {
                                                C5583s.a(bVar2);
                                                Unit unit2 = Unit.f62964a;
                                            }
                                        }
                                        c2659s2.a();
                                    }
                                }
                            }
                            g(y13, false);
                        } else {
                            i31 = i35;
                            l10 = l12;
                        }
                        Unit unit3 = Unit.f62964a;
                        break;
                    }
                    A<T>.c cVar = new c();
                    c.b(cVar, y13, g10, i16, i14, i15);
                    k10.m(y13.getKey(), cVar);
                    if (y13.getIndex() == iB3 || iB3 == -1) {
                        long jM = y13.m(0);
                        c(y13, (int) (y13.g() ? jM & j10 : jM >> 32), cVar);
                        if (i44 != 0) {
                            C2659s[] c2659sArr4 = cVar.f24356a;
                            for (C2659s c2659s3 : c2659sArr4) {
                                if (c2659s3 != null) {
                                    c2659s3.a();
                                    Unit unit4 = Unit.f62964a;
                                }
                            }
                        }
                        Unit unit5 = Unit.f62964a;
                    } else if (iB3 < i35) {
                        arrayList4.add(y13);
                    } else {
                        arrayList3.add(y13);
                    }
                    i31 = i35;
                    l10 = l12;
                    break;
                }
                i42 = i43 + 1;
                i40 = i30;
            }
            i40 = i30 + 1;
            size2 = i41;
            i35 = i31;
            l12 = l10;
        }
        int i48 = i13;
        F.L<Object> l13 = l12;
        int[] iArr4 = new int[i48];
        if (i36 != 0 && n12 != null) {
            if (arrayList4.isEmpty()) {
                i29 = i18;
            } else {
                if (arrayList4.size() > i18) {
                    p042bi.s.P(arrayList4, new C(n12));
                }
                int size3 = arrayList4.size();
                for (int i49 = 0; i49 < size3; i49++) {
                    Y y14 = (Y) arrayList4.get(i49);
                    int iH = i14 - h(iArr4, y14);
                    A<T>.c cVarD2 = k10.d(y14.getKey());
                    kotlin.jvm.internal.l.d(cVarD2);
                    c(y14, iH, cVarD2);
                    g(y14, false);
                }
                i29 = 1;
                C5335f0.w(0, iArr4);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > i29) {
                    p042bi.s.P(arrayList3, new B(n12));
                }
                int size4 = arrayList3.size();
                for (int i50 = 0; i50 < size4; i50++) {
                    Y y15 = (Y) arrayList3.get(i50);
                    int iH2 = (h(iArr4, y15) + i15) - y15.j();
                    A<T>.c cVarD3 = k10.d(y15.getKey());
                    kotlin.jvm.internal.l.d(cVarD3);
                    c(y15, iH2, cVarD3);
                    g(y15, false);
                }
                C5335f0.w(0, iArr4);
            }
        }
        Object[] objArr4 = l13.f3555b;
        long[] jArr4 = l13.f3554a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList7 = this.f24350h;
        ArrayList arrayList8 = this.f24349g;
        if (length3 >= 0) {
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            l = l13;
            int i51 = 0;
            while (true) {
                long j14 = jArr4[i51];
                int i52 = i51;
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i53 = 8 - ((~(i52 - length3)) >>> 31);
                    int i54 = 0;
                    while (i54 < i53) {
                        if ((j14 & 255) < 128) {
                            i23 = i54;
                            Object obj2 = objArr4[(i52 << 3) + i54];
                            j12 = j14;
                            A<T>.c cVarD4 = k10.d(obj2);
                            if (cVarD4 == 0) {
                                iArr3 = iArr4;
                                objArr2 = objArr4;
                                jArr2 = jArr4;
                                i24 = length3;
                                i25 = i36;
                            } else {
                                objArr2 = objArr4;
                                int iB4 = n10.b(obj2);
                                jArr2 = jArr4;
                                int iMin = Math.min(i48, cVarD4.f24360e);
                                cVarD4.f24360e = iMin;
                                cVarD4.f24359d = Math.min(i48 - iMin, cVarD4.f24359d);
                                if (iB4 == -1) {
                                    C2659s[] c2659sArr5 = cVarD4.f24356a;
                                    int length4 = c2659sArr5.length;
                                    int i55 = 0;
                                    boolean z13 = false;
                                    int i56 = 0;
                                    while (i55 < length4) {
                                        int i57 = i55;
                                        C2659s c2659s4 = c2659sArr5[i57];
                                        int i58 = i56 + 1;
                                        if (c2659s4 != null) {
                                            if (c2659s4.b()) {
                                                Unit unit6 = Unit.f62964a;
                                                iArr4 = iArr4;
                                                c2659sArr = c2659sArr5;
                                                i27 = length4;
                                                i36 = i36;
                                                i28 = i17;
                                                z13 = true;
                                            } else {
                                                c2659sArr = c2659sArr5;
                                                if (((Boolean) c2659s4.f24590k.getValue()).booleanValue()) {
                                                    c2659s4.c();
                                                    cVarD4.f24356a[i56] = obj;
                                                    arrayList2.remove(c2659s4);
                                                    b bVar3 = this.f24352j;
                                                    if (bVar3 != null) {
                                                        C5583s.a(bVar3);
                                                        Unit unit7 = Unit.f62964a;
                                                    }
                                                } else {
                                                    Y0.e eVar = c2659s4.f24592n;
                                                    if (eVar != null) {
                                                        i27 = length4;
                                                        C1250l0 c1250l0 = c2659s4.f24585f;
                                                        if (!c2659s4.b() && c1250l0 != null) {
                                                            c2659s4.e(true);
                                                            iArr4 = iArr4;
                                                            ?? r10 = obj;
                                                            C2662v c2662v = new C2662v(c2659s4, c1250l0, eVar, r10);
                                                            i28 = i17;
                                                            C1699g.c(c2659s4.f24580a, r10, r10, c2662v, i28);
                                                        }
                                                        if (c2659s4.b()) {
                                                            arrayList2.add(c2659s4);
                                                            bVar = this.f24352j;
                                                            if (bVar != null) {
                                                                C5583s.a(bVar);
                                                                Unit unit8 = Unit.f62964a;
                                                            }
                                                            obj = null;
                                                            z13 = true;
                                                        } else {
                                                            c2659s4.c();
                                                            obj = null;
                                                            cVarD4.f24356a[i56] = null;
                                                        }
                                                        Unit unit9 = Unit.f62964a;
                                                    } else {
                                                        i27 = length4;
                                                    }
                                                    i28 = i17;
                                                    if (c2659s4.b()) {
                                                        arrayList2.add(c2659s4);
                                                        bVar = this.f24352j;
                                                        if (bVar != null) {
                                                            C5583s.a(bVar);
                                                            Unit unit10 = Unit.f62964a;
                                                        }
                                                        obj = null;
                                                        z13 = true;
                                                    } else {
                                                        c2659s4.c();
                                                        obj = null;
                                                        cVarD4.f24356a[i56] = null;
                                                    }
                                                    Unit unit11 = Unit.f62964a;
                                                }
                                            }
                                            i55 = i57 + 1;
                                            i17 = i28;
                                            i56 = i58;
                                            c2659sArr5 = c2659sArr;
                                            length4 = i27;
                                            i36 = i36;
                                            iArr4 = iArr4;
                                        } else {
                                            c2659sArr = c2659sArr5;
                                        }
                                        i27 = length4;
                                        i36 = i36;
                                        i28 = i17;
                                        i55 = i57 + 1;
                                        i17 = i28;
                                        i56 = i58;
                                        c2659sArr5 = c2659sArr;
                                        length4 = i27;
                                        i36 = i36;
                                        iArr4 = iArr4;
                                    }
                                    iArr3 = iArr4;
                                    i25 = i36;
                                    if (!z13) {
                                        f(obj2);
                                    }
                                    Unit unit12 = Unit.f62964a;
                                    i24 = length3;
                                } else {
                                    iArr3 = iArr4;
                                    i25 = i36;
                                    O1.a aVar = cVarD4.f24357b;
                                    kotlin.jvm.internal.l.d(aVar);
                                    i24 = length3;
                                    Y yS = q2.s(iB4, cVarD4.f24359d, aVar.f14391a, cVarD4.f24360e);
                                    yS.l();
                                    C2659s[] c2659sArr6 = cVarD4.f24356a;
                                    int length5 = c2659sArr6.length;
                                    int i59 = 0;
                                    while (true) {
                                        if (i59 >= length5) {
                                            y10 = yS;
                                            if (n12 != null && iB4 == n12.b(obj2)) {
                                                f(obj2);
                                                Unit unit13 = Unit.f62964a;
                                            }
                                        } else {
                                            C2659s c2659s5 = c2659sArr6[i59];
                                            if (c2659s5 != null) {
                                                y10 = yS;
                                                i26 = 1;
                                                if (((Boolean) c2659s5.f24587h.getValue()).booleanValue()) {
                                                }
                                            } else {
                                                y10 = yS;
                                                i26 = 1;
                                            }
                                            i59 += i26;
                                            yS = y10;
                                        }
                                        cVarD4.a(y10, g10, i16, i14, i15, cVarD4.f24358c);
                                        Y y16 = y10;
                                        if (iB4 < this.f24345c) {
                                            arrayList8.add(y16);
                                        } else {
                                            arrayList7.add(y16);
                                        }
                                    }
                                }
                            }
                        } else {
                            iArr3 = iArr4;
                            i23 = i54;
                            j12 = j14;
                            objArr2 = objArr4;
                            jArr2 = jArr4;
                            i24 = length3;
                            i25 = i36;
                        }
                        i48 = i13;
                        j14 = j12 >> 8;
                        i54 = i23 + 1;
                        length3 = i24;
                        objArr4 = objArr2;
                        jArr4 = jArr2;
                        i36 = i25;
                        iArr4 = iArr3;
                        i17 = 3;
                    }
                    n11 = n10;
                    iArr = iArr4;
                    objArr = objArr4;
                    jArr = jArr4;
                    int i60 = length3;
                    i19 = i36;
                    i20 = 1;
                    if (i53 != 8) {
                        break;
                    } else {
                        length3 = i60;
                    }
                } else {
                    n11 = n10;
                    iArr = iArr4;
                    objArr = objArr4;
                    jArr = jArr4;
                    i19 = i36;
                    i20 = 1;
                }
                if (i52 == length3) {
                    break;
                }
                i51 = i52 + 1;
                i48 = i13;
                objArr4 = objArr;
                jArr4 = jArr;
                i36 = i19;
                iArr4 = iArr;
                i17 = 3;
            }
        } else {
            iArr = iArr4;
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            l = l13;
            i19 = i36;
            i20 = 1;
            n11 = n10;
        }
        if (arrayList8.isEmpty()) {
            i21 = i20;
            iArr2 = iArr;
        } else {
            if (arrayList8.size() > i20) {
                p042bi.s.P(arrayList8, new D(n11));
            }
            int size5 = arrayList8.size();
            int i61 = 0;
            while (i61 < size5) {
                Y y17 = (Y) arrayList8.get(i61);
                A<T>.c cVarD5 = k10.d(y17.getKey());
                kotlin.jvm.internal.l.d(cVarD5);
                A<T>.c cVar2 = cVarD5;
                int[] iArr5 = iArr;
                int iH3 = h(iArr5, y17);
                if (z11) {
                    Y y18 = (Y) p042bi.v.b0(arrayList);
                    long jM2 = y18.m(0);
                    i22 = (int) (y18.g() ? jM2 & j10 : jM2 >> 32);
                } else {
                    i22 = cVar2.f24361f;
                }
                y17.i(i22 - iH3, cVar2.f24358c, i11, i12);
                if (i19 != 0) {
                    g(y17, true);
                }
                i61++;
                iArr = iArr5;
            }
            iArr2 = iArr;
            i21 = 1;
            C5335f0.w(0, iArr2);
        }
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > i21) {
                p042bi.s.P(arrayList7, new B0.a(n11, i21));
            }
            int size6 = arrayList7.size();
            for (int i62 = 0; i62 < size6; i62++) {
                Y y19 = (Y) arrayList7.get(i62);
                A<T>.c cVarD6 = k10.d(y19.getKey());
                kotlin.jvm.internal.l.d(cVarD6);
                A<T>.c cVar3 = cVarD6;
                y19.i((cVar3.f24362g - y19.j()) + h(iArr2, y19), cVar3.f24358c, i11, i12);
                if (i19 != 0) {
                    g(y19, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        Unit unit14 = Unit.f62964a;
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList6.clear();
        arrayList5.clear();
        arrayList8.clear();
        arrayList7.clear();
        l.e();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:7:0x0013->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[EDGE_INSN: B:26:0x005a->B:23:0x005a BREAK  A[LOOP:0: B:7:0x0013->B:22:0x0057], SYNTHETIC] */
    public final void e() {
        F.K<Object, A<T>.c> k10 = this.f24343a;
        if (k10.f()) {
            Object[] objArr = k10.f3549c;
            long[] jArr = k10.f3547a;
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
                                for (C2659s c2659s : ((c) objArr[(i10 << 3) + i12]).f24356a) {
                                    if (c2659s != null) {
                                        c2659s.c();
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
            k10.g();
        }
    }

    public final void f(Object obj) {
        C2659s[] c2659sArr;
        A<T>.c cVarK = this.f24343a.k(obj);
        if (cVarK == null || (c2659sArr = cVarK.f24356a) == null) {
            return;
        }
        for (C2659s c2659s : c2659sArr) {
            if (c2659s != null) {
                c2659s.c();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(T t9, boolean z10) {
        A<T>.c cVarD = this.f24343a.d(t9.getKey());
        kotlin.jvm.internal.l.d(cVarD);
        C2659s[] c2659sArr = cVarD.f24356a;
        int length = c2659sArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            C2659s c2659s = c2659sArr[i10];
            int i12 = i11 + 1;
            if (c2659s != null) {
                long jM = t9.m(i11);
                long j10 = c2659s.l;
                if (!O1.j.b(j10, C2659s.f24578s) && !O1.j.b(j10, jM)) {
                    long jC = O1.j.c(jM, j10);
                    C1250l0 c1250l0 = c2659s.f24584e;
                    if (c1250l0 != null) {
                        long jC2 = O1.j.c(((O1.j) c2659s.f24595q.getValue()).f14400a, jC);
                        c2659s.g(jC2);
                        c2659s.f(true);
                        c2659s.f24586g = z10;
                        C1699g.c(c2659s.f24580a, null, null, new C2664x(c2659s, c1250l0, jC2, null), 3);
                    }
                }
                c2659s.l = jM;
            }
            i10++;
            i11 = i12;
        }
    }
}
