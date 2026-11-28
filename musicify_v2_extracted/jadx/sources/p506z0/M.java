package p506z0;

import B0.c;
import C4.f;
import F.G;
import F.O;
import H0.j;
import H0.p;
import M0.g;
import M0.n;
import M0.w;
import M0.x;
import M0.y;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M<T> extends x implements N<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<T> f85896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t1<T> f85897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a<T> f85898d = new a<>(n.j().g());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends y {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f85899h = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f85900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public G f85902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f85903f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f85904g;

        public a(long j10) {
            super(j10);
            G<Object> g10 = O.f3525a;
            l.e(g10, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.f85902e = g10;
            this.f85903f = f85899h;
        }

        @Override // M0.y
        public final void a(y yVar) {
            l.e(yVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) yVar;
            this.f85902e = aVar.f85902e;
            this.f85903f = aVar.f85903f;
            this.f85904g = aVar.f85904g;
        }

        @Override // M0.y
        public final y b() {
            return new a(n.j().g());
        }

        @Override // M0.y
        public final y c(long j10) {
            return new a(j10);
        }

        public final boolean d(M m10, g gVar) {
            boolean z10;
            boolean z11;
            Object obj = n.f11908c;
            synchronized (obj) {
                z10 = true;
                z11 = (this.f85900c == gVar.g() && this.f85901d == gVar.h()) ? false : true;
            }
            if (this.f85903f == f85899h || (z11 && this.f85904g != e(m10, gVar))) {
                z10 = false;
            }
            if (!z10 || !z11) {
                return z10;
            }
            synchronized (obj) {
                this.f85900c = gVar.g();
                this.f85901d = gVar.h();
                Unit unit = Unit.f62964a;
            }
            return z10;
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00e3 A[LOOP:4: B:52:0x00e1->B:53:0x00e3, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v2, types: [int] */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r16v11, types: [int] */
        public final int e(M m10, g gVar) throws Throwable {
            G g10;
            int iIdentityHashCode;
            T[] tArr;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            y yVarI;
            int i16 = 1;
            synchronized (n.f11908c) {
                g10 = this.f85902e;
            }
            boolean z10 = false;
            int i17 = 7;
            if (!(g10.f3524e != 0)) {
                return 7;
            }
            c cVarE = f.e();
            T[] tArr2 = cVarE.f755a;
            int i18 = cVarE.f757c;
            for (int i19 = 0; i19 < i18; i19++) {
                ((O) tArr2[i19]).start();
            }
            try {
                Object[] objArr = g10.f3521b;
                int[] iArr = g10.f3522c;
                long[] jArr = g10.f3520a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i20 = 0;
                    iIdentityHashCode = 7;
                    while (true) {
                        long j10 = jArr[i20];
                        if ((((~j10) << i17) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i21 = 8;
                            int i22 = 8 - ((~(i20 - length)) >>> 31);
                            for (?? r15 = z10; r15 < i22; r15++) {
                                if ((j10 & 255) < 128) {
                                    ?? r16 = (i20 << 3) + r15;
                                    i14 = i17;
                                    i15 = i21;
                                    w wVar = (w) objArr[r16];
                                    if (iArr[r16] != i16) {
                                        i16 = i16;
                                    } else {
                                        if (wVar instanceof M) {
                                            M m11 = (M) wVar;
                                            yVarI = m11.n((a) n.i(m11.f85898d, gVar), gVar, z10, m11.f85896b);
                                        } else {
                                            yVarI = n.i(wVar.L(), gVar);
                                        }
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(yVarI)) * 31) + Long.hashCode(yVarI.f11955a);
                                    }
                                } else {
                                    i16 = i16;
                                    i14 = i17;
                                    i15 = i21;
                                }
                                try {
                                    j10 >>= i15;
                                    i17 = i14;
                                    i21 = i15;
                                    i16 = i16;
                                    z10 = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    T[] tArr3 = cVarE.f755a;
                                    int i23 = cVarE.f757c;
                                    for (int i24 = 0; i24 < i23; i24++) {
                                        ((O) tArr3[i24]).a();
                                    }
                                    throw th;
                                }
                            }
                            i12 = i16;
                            i13 = i17;
                            if (i22 != i21) {
                                break;
                            }
                        } else {
                            i12 = i16;
                            i13 = i17;
                        }
                        if (i20 != length) {
                            i20++;
                            i17 = i13;
                            i16 = i12;
                            z10 = false;
                        } else {
                            i17 = iIdentityHashCode;
                        }
                    }
                    Unit unit = Unit.f62964a;
                    tArr = cVarE.f755a;
                    i10 = cVarE.f757c;
                    for (i11 = 0; i11 < i10; i11++) {
                        ((O) tArr[i11]).a();
                    }
                    return iIdentityHashCode;
                }
                iIdentityHashCode = i17;
                Unit unit2 = Unit.f62964a;
                tArr = cVarE.f755a;
                i10 = cVarE.f757c;
                while (i11 < i10) {
                    ((O) tArr[i11]).a();
                }
                return iIdentityHashCode;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public M(p308oi.a<? extends T> aVar, t1<T> t1Var) {
        this.f85896b = aVar;
        this.f85897c = t1Var;
    }

    @Override // M0.w
    public final y L() {
        return this.f85898d;
    }

    @Override // p506z0.N
    public final t1<T> b() {
        return this.f85897c;
    }

    @Override // M0.w
    public final void d(y yVar) {
        this.f85898d = (a) yVar;
    }

    @Override // p506z0.D1
    public final T getValue() {
        p308oi.l<Object, Unit> lVarE = n.j().e();
        if (lVarE != null) {
            lVarE.invoke(this);
        }
        g gVarJ = n.j();
        return (T) n((a) n.i(this.f85898d, gVarJ), gVarJ, true, this.f85896b).f85903f;
    }

    public final a<T> n(a<T> aVar, g gVar, boolean z10, p308oi.a<? extends T> aVar2) throws Throwable {
        int i10;
        a<T> aVar3;
        t1<T> t1Var;
        int i11;
        boolean z11 = true;
        int i12 = 0;
        if (aVar.d(this, gVar)) {
            if (z10) {
                c cVarE = f.e();
                T[] tArr = cVarE.f755a;
                int i13 = cVarE.f757c;
                for (int i14 = 0; i14 < i13; i14++) {
                    ((O) tArr[i14]).start();
                }
                try {
                    G g10 = aVar.f85902e;
                    p<j> pVar = u1.f86187a;
                    j jVarA = pVar.a();
                    if (jVarA == null) {
                        jVarA = new j(0);
                        pVar.b(jVarA);
                    }
                    int i15 = jVarA.f5946a;
                    Object[] objArr = g10.f3521b;
                    int[] iArr = g10.f3522c;
                    long[] jArr = g10.f3520a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i16 = 0;
                        while (true) {
                            long j10 = jArr[i16];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8;
                                int i18 = 8 - ((~(i16 - length)) >>> 31);
                                int i19 = i12;
                                while (i19 < i18) {
                                    if ((j10 & 255) < 128) {
                                        int i20 = (i16 << 3) + i19;
                                        try {
                                            w wVar = (w) objArr[i20];
                                            i11 = i17;
                                            jVarA.f5946a = i15 + iArr[i20];
                                            p308oi.l<Object, Unit> lVarE = gVar.e();
                                            if (lVarE != null) {
                                                lVarE.invoke(wVar);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            T[] tArr2 = cVarE.f755a;
                                            int i21 = cVarE.f757c;
                                            for (int i22 = 0; i22 < i21; i22++) {
                                                ((O) tArr2[i22]).a();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        i11 = i17;
                                    }
                                    j10 >>= i11;
                                    i19++;
                                    i17 = i11;
                                }
                                if (i18 != i17) {
                                    break;
                                }
                            }
                            if (i16 == length) {
                                break;
                            }
                            i16++;
                            z11 = z11;
                            i12 = 0;
                        }
                    }
                    jVarA.f5946a = i15;
                    Unit unit = Unit.f62964a;
                    T[] tArr3 = cVarE.f755a;
                    int i23 = cVarE.f757c;
                    for (int i24 = 0; i24 < i23; i24++) {
                        ((O) tArr3[i24]).a();
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            return aVar;
        }
        G g11 = new G((Object) null);
        p<j> pVar2 = u1.f86187a;
        j jVarA2 = pVar2.a();
        if (jVarA2 == null) {
            i10 = 0;
            jVarA2 = new j(0);
            pVar2.b(jVarA2);
        } else {
            i10 = 0;
        }
        int i25 = jVarA2.f5946a;
        c cVarE2 = f.e();
        T[] tArr4 = cVarE2.f755a;
        int i26 = cVarE2.f757c;
        for (int i27 = i10; i27 < i26; i27++) {
            ((O) tArr4[i27]).start();
        }
        try {
            jVarA2.f5946a = i25 + 1;
            Object objC = g.a.c(new J0(this, jVarA2, g11, i25, 1), aVar2);
            jVarA2.f5946a = i25;
            T[] tArr5 = cVarE2.f755a;
            int i28 = cVarE2.f757c;
            for (int i29 = i10; i29 < i28; i29++) {
                ((O) tArr5[i29]).a();
            }
            Object obj = n.f11908c;
            synchronized (obj) {
                try {
                    g gVarJ = n.j();
                    Object obj2 = aVar.f85903f;
                    if (obj2 == a.f85899h || (t1Var = this.f85897c) == null || !t1Var.a((T) objC, (T) obj2)) {
                        a<T> aVar4 = this.f85898d;
                        synchronized (obj) {
                            y yVarM = n.m(aVar4, this);
                            yVarM.a(aVar4);
                            yVarM.f11955a = gVarJ.g();
                            aVar3 = (a) yVarM;
                            aVar3.f85902e = g11;
                            aVar3.f85904g = aVar3.e(this, gVarJ);
                            aVar3.f85903f = objC;
                        }
                        return aVar3;
                    }
                    aVar.f85902e = g11;
                    aVar.f85904g = aVar.e(this, gVarJ);
                    aVar3 = aVar;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            j jVarA3 = u1.f86187a.a();
            if (jVarA3 == null || jVarA3.f5946a != 0) {
                return aVar3;
            }
            n.j().m();
            synchronized (obj) {
                g gVarJ2 = n.j();
                aVar3.f85900c = gVarJ2.g();
                aVar3.f85901d = gVarJ2.h();
                Unit unit2 = Unit.f62964a;
                return aVar3;
            }
        } catch (Throwable th5) {
            T[] tArr6 = cVarE2.f755a;
            int i30 = cVarE2.f757c;
            for (int i31 = i10; i31 < i30; i31++) {
                ((O) tArr6[i31]).a();
            }
            throw th5;
        }
    }

    @Override // p506z0.N
    public final a t() {
        g gVarJ = n.j();
        return n((a) n.i(this.f85898d, gVarJ), gVarJ, false, this.f85896b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        a aVar = (a) n.h(this.f85898d);
        sb2.append(aVar.d(this, n.j()) ? String.valueOf(aVar.f85903f) : "<Not calculated>");
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
