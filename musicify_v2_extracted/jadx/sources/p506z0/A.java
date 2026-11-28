package p506z0;

import A0.a;
import B0.e;
import B0.f;
import F.B;
import F.G;
import F.K;
import F.L;
import F.M;
import F.W;
import F.X;
import H0.o;
import M0.w;
import M0.x;
import N0.h;
import Rb.r;
import android.os.Trace;
import com.apple.android.music.browse.i;
import com.google.android.gms.internal.measurement.C4694t2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.z;
import p308oi.p;
import p310p.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements L, InterfaceC6970f1, T0, D0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public K<Object, Object> f85818H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f85819L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public InterfaceC6979i1 f85820M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public G0 f85821Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public A f85822T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f85823U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C4694t2 f85824V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final o f85825W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final C6994q f85826X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f85827Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p<? super InterfaceC6988n, ? super Integer, Unit> f85828Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC7007x f85829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f85830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<Object> f85831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f85832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M f85833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f85834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K<Object, Object> f85835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L<S0> f85836h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final L<S0> f85837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final K<Object, Object> f85838k;
    public final a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f85839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K<Object, Object> f85840y;

    public A() {
        throw null;
    }

    public A(AbstractC7007x abstractC7007x, b bVar) {
        this.f85829a = abstractC7007x;
        this.f85830b = bVar;
        this.f85831c = new AtomicReference<>(null);
        this.f85832d = new Object();
        M m10 = new M(new L((Object) null));
        this.f85833e = m10;
        l1 l1Var = new l1();
        if (abstractC7007x.e()) {
            l1Var.l = new B<>();
        }
        if (abstractC7007x.g()) {
            l1Var.e();
        }
        this.f85834f = l1Var;
        this.f85835g = W.b();
        this.f85836h = new L<>((Object) null);
        this.f85837j = new L<>((Object) null);
        this.f85838k = W.b();
        a aVar = new a();
        this.l = aVar;
        a aVar2 = new a();
        this.f85839x = aVar2;
        this.f85840y = W.b();
        this.f85818H = W.b();
        C4694t2 c4694t2 = new C4694t2();
        c4694t2.f53883a = abstractC7007x;
        this.f85824V = c4694t2;
        this.f85825W = new o();
        C6994q c6994q = new C6994q(bVar, abstractC7007x, l1Var, m10, aVar, aVar2, c4694t2, this);
        abstractC7007x.r(c6994q);
        this.f85826X = c6994q;
        boolean z10 = abstractC7007x instanceof U0;
        this.f85828Z = C6977i.f86038a;
    }

    @Override // p506z0.L
    public final void A() {
        synchronized (this.f85832d) {
            try {
                for (Object obj : this.f85834f.f86069c) {
                    S0 s10 = obj instanceof S0 ? (S0) obj : null;
                    if (s10 != null) {
                        s10.invalidate();
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p506z0.L
    public final <R> R B(L l, int i10, p308oi.a<? extends R> aVar) {
        if (l == null || l.equals(this) || i10 < 0) {
            return aVar.invoke();
        }
        this.f85822T = (A) l;
        this.f85823U = i10;
        try {
            return aVar.invoke();
        } finally {
            this.f85822T = null;
            this.f85823U = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x01f5 A[Catch: all -> 0x01fd, TryCatch #8 {all -> 0x01fd, blocks: (B:133:0x01ed, B:135:0x01f5, B:137:0x01f9), top: B:160:0x01ed }] */
    /* JADX WARN: Code duplicated, block: B:173:0x014a A[EDGE_INSN: B:173:0x014a->B:84:0x014a BREAK  A[LOOP:2: B:62:0x00f2->B:80:0x0136], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0136 A[Catch: all -> 0x0126, LOOP:2: B:62:0x00f2->B:80:0x0136, LOOP_END, TryCatch #3 {all -> 0x0126, blocks: (B:70:0x0118, B:72:0x0122, B:76:0x012b, B:84:0x014a, B:90:0x016a, B:93:0x017d, B:80:0x0136, B:85:0x014f, B:99:0x019d, B:101:0x01aa), top: B:151:0x0118 }] */
    public final void C(a aVar) throws Throwable {
        InterfaceC6959c interfaceC6959c;
        o oVar;
        a aVar2;
        a aVar3;
        boolean z10;
        long[] jArr;
        int i10;
        a aVar4;
        long[] jArr2;
        char c10;
        long j10;
        long j11;
        int i11;
        boolean zB;
        int i12;
        boolean z11 = true;
        a aVar5 = this.f85839x;
        C6994q c6994q = this.f85826X;
        h hVarH0 = c6994q.h0();
        o oVar2 = this.f85825W;
        oVar2.g(this.f85833e, hVarH0);
        try {
            if (aVar.f49b.j1()) {
                try {
                    if (aVar5.f49b.j1() && this.f85821Q == null) {
                        oVar2.b();
                    }
                    return;
                } finally {
                    oVar2.a();
                }
            }
            G0 g10 = this.f85821Q;
            if (g10 == null || (interfaceC6959c = g10.l) == null) {
                interfaceC6959c = this.f85830b;
            }
            Trace.beginSection(l.c(interfaceC6959c, g10 != null ? g10.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
            try {
                G0 g11 = this.f85821Q;
                if (g11 == null || (oVar = g11.f85884k) == null) {
                    oVar = oVar2;
                }
                interfaceC6959c.getClass();
                o1 o1VarG = this.f85834f.g();
                int i13 = 0;
                try {
                    aVar.h1(interfaceC6959c, o1VarG, oVar, c6994q.h0());
                    Unit unit = Unit.f62964a;
                    o1VarG.e(true);
                    interfaceC6959c.g();
                    Trace.endSection();
                    oVar2.c();
                    oVar2.d();
                    if (this.f85819L) {
                        try {
                            try {
                                Trace.beginSection("Compose:unobserve");
                                try {
                                    this.f85819L = false;
                                    K<Object, Object> k10 = this.f85835g;
                                    long[] jArr3 = k10.f3547a;
                                    int length = jArr3.length - 2;
                                    if (length >= 0) {
                                        int i14 = 0;
                                        while (true) {
                                            long j12 = jArr3[i14];
                                            char c11 = 7;
                                            long j13 = -9187201950435737472L;
                                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i15 = 8;
                                                int i16 = 8 - ((~(i14 - length)) >>> 31);
                                                z10 = z11;
                                                int i17 = i13;
                                                while (i17 < i16) {
                                                    if ((j12 & 255) < 128) {
                                                        c10 = c11;
                                                        int i18 = (i14 << 3) + i17;
                                                        j11 = j13;
                                                        Object obj = k10.f3548b[i18];
                                                        Object obj2 = k10.f3549c[i18];
                                                        if (obj2 instanceof L) {
                                                            l.e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                            L l = (L) obj2;
                                                            Object[] objArr = l.f3555b;
                                                            long[] jArr4 = l.f3554a;
                                                            int i19 = i15;
                                                            int length2 = jArr4.length - 2;
                                                            i10 = i17;
                                                            if (length2 >= 0) {
                                                                j10 = j12;
                                                                int i20 = 0;
                                                                while (true) {
                                                                    long j14 = jArr4[i20];
                                                                    aVar4 = aVar5;
                                                                    jArr2 = jArr3;
                                                                    if ((((~j14) << c10) & j14 & j11) == j11) {
                                                                        if (i20 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i20++;
                                                                        aVar5 = aVar4;
                                                                        jArr3 = jArr2;
                                                                        i19 = 8;
                                                                    } else {
                                                                        int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                                                        int i22 = 0;
                                                                        while (i22 < i21) {
                                                                            if ((j14 & 255) < 128) {
                                                                                i12 = i22;
                                                                                int i23 = (i20 << 3) + i12;
                                                                                try {
                                                                                    if (!((S0) objArr[i23]).b()) {
                                                                                        l.m(i23);
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    Trace.endSection();
                                                                                    throw th;
                                                                                }
                                                                            } else {
                                                                                i12 = i22;
                                                                            }
                                                                            j14 >>= i19;
                                                                            i22 = i12 + 1;
                                                                        }
                                                                        if (i21 != i19) {
                                                                            break;
                                                                        }
                                                                        if (i20 != length2) {
                                                                            break;
                                                                        }
                                                                        i20++;
                                                                        aVar5 = aVar4;
                                                                        jArr3 = jArr2;
                                                                        i19 = 8;
                                                                    }
                                                                }
                                                            } else {
                                                                aVar4 = aVar5;
                                                                jArr2 = jArr3;
                                                                j10 = j12;
                                                            }
                                                            zB = l.b();
                                                        } else {
                                                            i10 = i17;
                                                            aVar4 = aVar5;
                                                            jArr2 = jArr3;
                                                            j10 = j12;
                                                            l.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                            zB = !((S0) obj2).b() ? z10 : false;
                                                        }
                                                        if (zB) {
                                                            k10.l(i18);
                                                        }
                                                        i11 = 8;
                                                    } else {
                                                        i10 = i17;
                                                        aVar4 = aVar5;
                                                        jArr2 = jArr3;
                                                        c10 = c11;
                                                        j10 = j12;
                                                        j11 = j13;
                                                        i11 = i15;
                                                    }
                                                    j12 = j10 >> i11;
                                                    i17 = i10 + 1;
                                                    c11 = c10;
                                                    i15 = i11;
                                                    j13 = j11;
                                                    aVar5 = aVar4;
                                                    jArr3 = jArr2;
                                                }
                                                aVar2 = aVar5;
                                                jArr = jArr3;
                                                if (i16 != i15) {
                                                    break;
                                                }
                                            } else {
                                                z10 = z11;
                                                aVar2 = aVar5;
                                                jArr = jArr3;
                                            }
                                            if (i14 == length) {
                                                break;
                                            }
                                            i14++;
                                            z11 = z10;
                                            aVar5 = aVar2;
                                            jArr3 = jArr;
                                            i13 = 0;
                                        }
                                    } else {
                                        aVar2 = aVar5;
                                    }
                                    D();
                                    Unit unit2 = Unit.f62964a;
                                    Trace.endSection();
                                    aVar3 = aVar2;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                aVar5 = aVar5;
                                if (aVar5.f49b.j1()) {
                                    oVar2.b();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            aVar5 = aVar5;
                            if (aVar5.f49b.j1()) {
                                oVar2.b();
                            }
                            throw th;
                        }
                    } else {
                        aVar3 = aVar5;
                    }
                    try {
                        if (aVar3.f49b.j1() && this.f85821Q == null) {
                            oVar2.b();
                        }
                        return;
                    } finally {
                        oVar2.a();
                    }
                } catch (Throwable th6) {
                    try {
                        o1VarG.e(false);
                        throw th6;
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            aVar5 = aVar5;
        }
        try {
            if (aVar5.f49b.j1() && this.f85821Q == null) {
                oVar2.b();
            }
            throw th;
        } finally {
            oVar2.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[LOOP:2: B:16:0x005f->B:30:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b5 A[EDGE_INSN: B:83:0x00b5->B:32:0x00b5 BREAK  A[LOOP:2: B:16:0x005f->B:30:0x00a6], SYNTHETIC] */
    public final void D() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        int i10;
        long j13;
        char c11;
        long j14;
        long j15;
        int i11;
        boolean zB;
        int i12;
        long j16;
        K<Object, Object> k10 = this.f85838k;
        long[] jArr3 = k10.f3547a;
        int length = jArr3.length - 2;
        char c12 = 7;
        long j17 = -9187201950435737472L;
        int i13 = 8;
        if (length >= 0) {
            int i14 = 0;
            long j18 = 128;
            while (true) {
                long j19 = jArr3[i14];
                j11 = 255;
                if ((((~j19) << c12) & j19 & j17) != j17) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j19 & 255) < j18) {
                            c11 = c12;
                            int i17 = (i14 << 3) + i16;
                            j14 = j17;
                            Object obj = k10.f3548b[i17];
                            Object obj2 = k10.f3549c[i17];
                            boolean z10 = obj2 instanceof L;
                            K<Object, Object> k11 = this.f85835g;
                            if (z10) {
                                l.e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                L l = (L) obj2;
                                Object[] objArr = l.f3555b;
                                long[] jArr4 = l.f3554a;
                                j15 = j18;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j13 = j19;
                                    int i18 = i13;
                                    int i19 = 0;
                                    while (true) {
                                        long j20 = jArr4[i19];
                                        jArr2 = jArr3;
                                        i10 = length;
                                        if ((((~j20) << c11) & j20 & j14) == j14) {
                                            if (i19 != length2) {
                                                break;
                                                break;
                                            }
                                            i19++;
                                            jArr3 = jArr2;
                                            length = i10;
                                            i18 = 8;
                                        } else {
                                            int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                if ((j20 & 255) < j15) {
                                                    i12 = i21;
                                                    int i22 = (i19 << 3) + i12;
                                                    j16 = j20;
                                                    if (!k11.b((N) objArr[i22])) {
                                                        l.m(i22);
                                                    }
                                                } else {
                                                    i12 = i21;
                                                    j16 = j20;
                                                }
                                                j20 = j16 >> i18;
                                                i21 = i12 + 1;
                                            }
                                            if (i20 != i18) {
                                                break;
                                            }
                                            if (i19 != length2) {
                                                break;
                                            }
                                            i19++;
                                            jArr3 = jArr2;
                                            length = i10;
                                            i18 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i10 = length;
                                    j13 = j19;
                                }
                                zB = l.b();
                            } else {
                                jArr2 = jArr3;
                                i10 = length;
                                j13 = j19;
                                j15 = j18;
                                l.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zB = !k11.b((N) obj2);
                            }
                            if (zB) {
                                k10.l(i17);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr3;
                            i10 = length;
                            j13 = j19;
                            c11 = c12;
                            j14 = j17;
                            j15 = j18;
                            i11 = i13;
                        }
                        j19 = j13 >> i11;
                        i16++;
                        i13 = i11;
                        c12 = c11;
                        j17 = j14;
                        j18 = j15;
                        jArr3 = jArr2;
                        length = i10;
                    }
                    jArr = jArr3;
                    int i23 = length;
                    c10 = c12;
                    j10 = j17;
                    j12 = j18;
                    if (i15 != i13) {
                        break;
                    } else {
                        length = i23;
                    }
                } else {
                    jArr = jArr3;
                    c10 = c12;
                    j10 = j17;
                    j12 = j18;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                c12 = c10;
                j17 = j10;
                j18 = j12;
                jArr3 = jArr;
                i13 = 8;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        L<S0> l10 = this.f85837j;
        if (!l10.c()) {
            return;
        }
        Object[] objArr2 = l10.f3555b;
        long[] jArr5 = l10.f3554a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j21 = jArr5[i24];
            if ((((~j21) << c10) & j21 & j10) != j10) {
                int i25 = 8 - ((~(i24 - length3)) >>> 31);
                for (int i26 = 0; i26 < i25; i26++) {
                    if ((j21 & j11) < j12) {
                        int i27 = (i24 << 3) + i26;
                        if (!(((S0) objArr2[i27]).f85924g != null)) {
                            l10.m(i27);
                        }
                    }
                    j21 >>= 8;
                }
                if (i25 != 8) {
                    return;
                }
            }
            if (i24 == length3) {
                return;
            } else {
                i24++;
            }
        }
    }

    public final boolean E() {
        boolean z10;
        synchronized (this.f85832d) {
            z10 = true;
            if (this.f85827Y != 1) {
                z10 = false;
            }
            if (z10) {
                this.f85827Y = 0;
            }
        }
        return z10;
    }

    public final G0 F(boolean z10, p pVar) {
        if (this.f85821Q != null) {
            K0.b("A pausable composition is in progress");
        }
        Object obj = this.f85832d;
        G0 g10 = new G0(this, this.f85829a, this.f85826X, this.f85833e, pVar, z10, this.f85830b, obj);
        this.f85821Q = g10;
        return g10;
    }

    public final void G() {
        AtomicReference<Object> atomicReference = this.f85831c;
        Object obj = B.f85849a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C7003v.b("pending composition has not been applied");
                throw new p020ai.h();
            }
            if (andSet instanceof Set) {
                u((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C7003v.b("corrupt pendingModifications drain: " + atomicReference);
                throw new p020ai.h();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                u(set, true);
            }
        }
    }

    public final void H() {
        AtomicReference<Object> atomicReference = this.f85831c;
        Object andSet = atomicReference.getAndSet(null);
        if (l.c(andSet, B.f85849a)) {
            return;
        }
        if (andSet instanceof Set) {
            u((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                u(set, false);
            }
            return;
        }
        if (andSet != null) {
            C7003v.b("corrupt pendingModifications drain: " + atomicReference);
            throw new p020ai.h();
        }
        if (this.f85821Q == null) {
            C7003v.a("calling recordModificationsOf and applyChanges concurrently is not supported");
        }
    }

    public final void I() {
        AtomicReference<Object> atomicReference = this.f85831c;
        Object andSet = atomicReference.getAndSet(z.f36260a);
        if (l.c(andSet, B.f85849a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            u((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            C7003v.b("corrupt pendingModifications drain: " + atomicReference);
            throw new p020ai.h();
        }
        for (Set<? extends Object> set : (Set[]) andSet) {
            u(set, false);
        }
    }

    public final void J() {
        String str;
        int i10 = this.f85827Y;
        if (i10 != 0) {
            if (i10 == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i10 != 2) {
                str = i10 != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            K0.b(str);
        }
        if (this.f85821Q == null) {
            return;
        }
        K0.b("A pausable composition is in progress");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd A[Catch: all -> 0x0042, LOOP:0: B:47:0x008c->B:61:0x00cd, LOOP_END, TryCatch #0 {all -> 0x0042, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0047, B:27:0x004d, B:32:0x0058, B:36:0x005e, B:37:0x0067, B:39:0x006b, B:40:0x0074, B:42:0x007c, B:44:0x0080, B:47:0x008c, B:49:0x009c, B:51:0x00a8, B:53:0x00b2, B:57:0x00c1, B:61:0x00cd, B:62:0x00d0, B:65:0x00d5), top: B:78:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5 A[Catch: all -> 0x0042, EDGE_INSN: B:65:0x00d5->B:66:0x00da BREAK  A[LOOP:0: B:47:0x008c->B:61:0x00cd], TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0047, B:27:0x004d, B:32:0x0058, B:36:0x005e, B:37:0x0067, B:39:0x006b, B:40:0x0074, B:42:0x007c, B:44:0x0080, B:47:0x008c, B:49:0x009c, B:51:0x00a8, B:53:0x00b2, B:57:0x00c1, B:61:0x00cd, B:62:0x00d0, B:65:0x00d5), top: B:78:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5 A[SYNTHETIC] */
    public final EnumC6960c0 K(S0 s10, C6953a c6953a, Object obj) {
        synchronized (this.f85832d) {
            try {
                A a10 = this.f85822T;
                A a11 = null;
                if (a10 != null) {
                    l1 l1Var = this.f85834f;
                    int i10 = this.f85823U;
                    if (l1Var.f86073g) {
                        C7003v.a("Writer is active");
                    }
                    if (i10 < 0 || i10 >= l1Var.f86068b) {
                        C7003v.a("Invalid group index");
                    }
                    if (l1Var.q(c6953a)) {
                        int i11 = l1Var.f86067a[(i10 * 5) + 3] + i10;
                        int i12 = c6953a.f85995a;
                        if (i10 > i12 || i12 >= i11) {
                            a10 = null;
                        }
                    } else {
                        a10 = null;
                    }
                    a11 = a10;
                }
                if (a11 == null) {
                    C6994q c6994q = this.f85826X;
                    if (c6994q.f86126F && c6994q.D0(s10, obj)) {
                        return EnumC6960c0.IMMINENT;
                    }
                    if (obj != null && (obj instanceof N)) {
                        Object objD = this.f85818H.d(s10);
                        if (objD != null) {
                            if (!(objD instanceof L)) {
                                if (objD != C6976h1.f86037a) {
                                    f.a(this.f85818H, s10, obj);
                                    break;
                                }
                            } else {
                                L l = (L) objD;
                                Object[] objArr = l.f3555b;
                                long[] jArr = l.f3554a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    f.a(this.f85818H, s10, obj);
                                    break;
                                }
                                int i13 = 0;
                                loop0: while (true) {
                                    long j10 = jArr[i13];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i13 == length) {
                                            f.a(this.f85818H, s10, obj);
                                            break;
                                        }
                                        i13++;
                                    } else {
                                        int i14 = 8;
                                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j10 & 255) < 128 && objArr[(i13 << 3) + i16] == C6976h1.f86037a) {
                                                break loop0;
                                            }
                                            j10 >>= i14;
                                            i16++;
                                            i14 = i14;
                                        }
                                        if (i15 == i14) {
                                            if (i13 == length) {
                                                i13++;
                                            }
                                        }
                                        f.a(this.f85818H, s10, obj);
                                        break;
                                    }
                                }
                            }
                        } else {
                            f.a(this.f85818H, s10, obj);
                            break;
                        }
                    } else {
                        this.f85818H.m(s10, C6976h1.f86037a);
                    }
                }
                if (a11 != null) {
                    return a11.K(s10, c6953a, obj);
                }
                this.f85829a.m(this);
                return this.f85826X.f86126F ? EnumC6960c0.DEFERRED : EnumC6960c0.SCHEDULED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void L(Object obj) {
        Object objD = this.f85835g.d(obj);
        if (objD == null) {
            return;
        }
        boolean z10 = objD instanceof L;
        K<Object, Object> k10 = this.f85840y;
        if (!z10) {
            S0 s10 = (S0) objD;
            if (s10.c(obj) == EnumC6960c0.IMMINENT) {
                f.a(k10, obj, s10);
                return;
            }
            return;
        }
        L l = (L) objD;
        Object[] objArr = l.f3555b;
        long[] jArr = l.f3554a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        S0 s11 = (S0) objArr[(i10 << 3) + i12];
                        if (s11.c(obj) == EnumC6960c0.IMMINENT) {
                            f.a(k10, obj, s11);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca A[LOOP:0: B:30:0x0078->B:45:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce A[EDGE_INSN: B:52:0x00ce->B:46:0x00ce BREAK  A[LOOP:0: B:30:0x0078->B:45:0x00ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // p506z0.L, p506z0.T0
    public final void a(Object obj) {
        S0 s0F0;
        int i10;
        boolean z10;
        C6994q c6994q = this.f85826X;
        if (c6994q.f86121A <= 0 && (s0F0 = c6994q.f0()) != null) {
            int i11 = s0F0.f85919b | 1;
            s0F0.f85919b = i11;
            if ((i11 & 32) == 0) {
                G<Object> g10 = s0F0.f85923f;
                if (g10 == null) {
                    g10 = new G<>((Object) null);
                    s0F0.f85923f = g10;
                }
                int i12 = s0F0.f85922e;
                int iE = g10.e(obj);
                if (iE < 0) {
                    iE = ~iE;
                    i10 = -1;
                } else {
                    i10 = g10.f3522c[iE];
                }
                g10.f3521b[iE] = obj;
                g10.f3522c[iE] = i12;
                if (i10 == s0F0.f85922e) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            this.f85824V.a();
            if (z10) {
                return;
            }
            if (obj instanceof x) {
                ((x) obj).j(1);
            }
            f.a(this.f85835g, obj, s0F0);
            if (obj instanceof N) {
                N<?> n10 = (N) obj;
                M.a aVarT = n10.t();
                K<Object, Object> k10 = this.f85838k;
                f.c(k10, obj);
                G g11 = aVarT.f85902e;
                Object[] objArr = g11.f3521b;
                long[] jArr = g11.f3520a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j10 = jArr[i13];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                                break;
                            }
                            i13++;
                        } else {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j10 & 255) < 128) {
                                    w wVar = (w) objArr[(i13 << 3) + i16];
                                    if (wVar instanceof x) {
                                        ((x) wVar).j(1);
                                    }
                                    f.a(k10, wVar, obj);
                                }
                                j10 >>= i14;
                                i16++;
                                i14 = i14;
                            }
                            if (i15 != i14) {
                                break;
                            } else if (i13 != length) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                Object obj2 = aVarT.f85903f;
                K<N<?>, Object> k11 = s0F0.f85924g;
                if (k11 == null) {
                    k11 = new K<>((Object) null);
                    s0F0.f85924g = k11;
                }
                k11.m(n10, obj2);
            }
        }
    }

    @Override // p506z0.InterfaceC6970f1
    public final void b(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        E();
        J();
        C6994q c6994q = this.f85826X;
        c6994q.f86165z = 100;
        c6994q.f86164y = true;
        this.f85828Z = pVar;
        this.f85829a.a(this, pVar);
        c6994q.b0();
    }

    @Override // p506z0.InterfaceC7005w
    public final void c(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        boolean zE = E();
        J();
        AbstractC7007x abstractC7007x = this.f85829a;
        if (!zE) {
            this.f85828Z = pVar;
            abstractC7007x.a(this, pVar);
            return;
        }
        C6994q c6994q = this.f85826X;
        c6994q.f86165z = 100;
        c6994q.f86164y = true;
        this.f85828Z = pVar;
        abstractC7007x.a(this, pVar);
        c6994q.b0();
    }

    @Override // p506z0.T0
    public final void d() {
        this.f85819L = true;
        this.f85824V.a();
    }

    @Override // p506z0.InterfaceC7005w
    public final void dispose() {
        int i10 = 3;
        synchronized (this.f85832d) {
            try {
                if (this.f85826X.f86126F) {
                    K0.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f85827Y != 3) {
                    this.f85827Y = 3;
                    this.f85828Z = C6977i.f86039b;
                    a aVar = this.f85826X.f86132L;
                    if (aVar != null) {
                        C(aVar);
                    }
                    boolean z10 = this.f85834f.f86068b > 0;
                    if (z10 || !this.f85833e.f3560a.b()) {
                        o oVar = this.f85825W;
                        try {
                            oVar.g(this.f85833e, this.f85826X.h0());
                            if (z10) {
                                this.f85830b.getClass();
                                o1 o1VarG = this.f85834f.g();
                                try {
                                    o1VarG.n(o1VarG.f86105t, new i(this.f85825W, i10));
                                    o1VarG.J();
                                    Unit unit = Unit.f62964a;
                                    o1VarG.e(true);
                                    this.f85830b.clear();
                                    this.f85830b.g();
                                    oVar.c();
                                } catch (Throwable th2) {
                                    o1VarG.e(false);
                                    throw th2;
                                }
                            }
                            oVar.b();
                            oVar.a();
                        } catch (Throwable th3) {
                            oVar.a();
                            throw th3;
                        }
                    }
                    C6994q c6994q = this.f85826X;
                    c6994q.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c6994q.f86143b.w(c6994q);
                        c6994q.f86125E.clear();
                        c6994q.f86159s.clear();
                        c6994q.f86146e.f49b.h1();
                        c6994q.f86162v = null;
                        c6994q.f86142a.clear();
                        Unit unit2 = Unit.f62964a;
                        Trace.endSection();
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
                Unit unit3 = Unit.f62964a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
        this.f85829a.x(this);
    }

    @Override // p506z0.InterfaceC7005w
    public final boolean e() {
        return this.f85827Y == 3;
    }

    @Override // p506z0.L
    public final void f() {
        synchronized (this.f85832d) {
            try {
                if (this.f85839x.f49b.k1()) {
                    C(this.f85839x);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                try {
                    if (!this.f85833e.f3560a.b()) {
                        o oVar = this.f85825W;
                        try {
                            oVar.g(this.f85833e, this.f85826X.h0());
                            oVar.b();
                        } finally {
                            oVar.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    y();
                    throw th3;
                }
            }
        }
    }

    @Override // p506z0.L
    public final void g(r rVar) {
        C6994q c6994q = this.f85826X;
        if (c6994q.f86126F) {
            C7003v.a("Preparing a composition while composing is not supported");
        }
        c6994q.f86126F = true;
        try {
            rVar.invoke();
        } finally {
            c6994q.f86126F = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.L
    public final void h(e eVar) {
        Object obj;
        while (true) {
            Object obj2 = this.f85831c.get();
            if (obj2 == null || obj2.equals(B.f85849a)) {
                obj = eVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, eVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f85831c).toString());
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = eVar;
                obj = objArrCopyOf;
            }
            AtomicReference<Object> atomicReference = this.f85831c;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f85832d) {
                            H();
                            Unit unit = Unit.f62964a;
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    @Override // p506z0.T0
    public final EnumC6960c0 i(S0 s10, Object obj) {
        A a10;
        int i10 = s10.f85919b;
        if ((i10 & 2) != 0) {
            s10.f85919b = i10 | 4;
        }
        C6953a c6953a = s10.f85920c;
        if (c6953a == null || !c6953a.a()) {
            return EnumC6960c0.IGNORED;
        }
        if (this.f85834f.q(c6953a)) {
            if (s10.f85921d == null) {
                return EnumC6960c0.IGNORED;
            }
            EnumC6960c0 enumC6960c0K = K(s10, c6953a, obj);
            if (enumC6960c0K != EnumC6960c0.IGNORED) {
                this.f85824V.a();
            }
            return enumC6960c0K;
        }
        synchronized (this.f85832d) {
            a10 = this.f85822T;
        }
        if (a10 != null) {
            C6994q c6994q = a10.f85826X;
            if (c6994q.f86126F && c6994q.D0(s10, obj)) {
                return EnumC6960c0.IMMINENT;
            }
        }
        return EnumC6960c0.IGNORED;
    }

    @Override // p506z0.L
    public final void j(C6991o0 c6991o0) {
        o oVar = this.f85825W;
        try {
            oVar.g(this.f85833e, this.f85826X.h0());
            o1 o1VarG = c6991o0.f86086a.g();
            try {
                o1VarG.n(o1VarG.f86105t, new i(oVar, 3));
                o1VarG.J();
                Unit unit = Unit.f62964a;
                o1VarG.e(true);
                oVar.c();
                oVar.a();
            } catch (Throwable th2) {
                o1VarG.e(false);
                throw th2;
            }
        } catch (Throwable th3) {
            oVar.a();
            throw th3;
        }
    }

    @Override // p506z0.D0
    public final G0 k(p pVar) {
        E();
        J();
        return F(true, pVar);
    }

    @Override // p506z0.L
    public final boolean l() {
        synchronized (this.f85832d) {
            G0 g10 = this.f85821Q;
            boolean zK1 = false;
            if (g10 != null && (g10.f85881h.get() != H0.Recomposing || g10.f85882i != F2.a.e())) {
                AtomicReference<H0> atomicReference = g10.f85881h;
                H0 h3 = H0.ApplyPending;
                H0 h10 = H0.RecomposePending;
                while (!atomicReference.compareAndSet(h3, h10) && atomicReference.get() == h3) {
                }
                g10.l.f85992a.e(9);
                return false;
            }
            G();
            try {
                K<Object, Object> k10 = this.f85818H;
                this.f85818H = W.b();
                try {
                    C6994q c6994q = this.f85826X;
                    InterfaceC6979i1 interfaceC6979i1 = this.f85820M;
                    A0.h hVar = c6994q.f86146e.f49b;
                    if (!hVar.j1()) {
                        C7003v.a("Expected applyChanges() to have been called");
                    }
                    if (k10.f3551e > 0 || !c6994q.f86159s.isEmpty()) {
                        c6994q.f86136P = interfaceC6979i1;
                        try {
                            c6994q.W(k10, null);
                            c6994q.f86136P = null;
                            zK1 = hVar.k1();
                        } catch (Throwable th2) {
                            c6994q.f86136P = null;
                            throw th2;
                        }
                    }
                    if (!zK1) {
                        H();
                    }
                    return zK1;
                } catch (Throwable th3) {
                    this.f85818H = k10;
                    throw th3;
                }
            } catch (Throwable th4) {
                try {
                    if (!this.f85833e.f3560a.b()) {
                        o oVar = this.f85825W;
                        try {
                            oVar.g(this.f85833e, this.f85826X.h0());
                            oVar.b();
                        } finally {
                            oVar.a();
                        }
                    }
                    throw th4;
                } catch (Throwable th5) {
                    y();
                    throw th5;
                }
            }
        }
    }

    public final void m(Object obj, boolean z10) {
        Object objD = this.f85835g.d(obj);
        if (objD == null) {
            return;
        }
        boolean z11 = objD instanceof L;
        L<S0> l = this.f85836h;
        L<S0> l10 = this.f85837j;
        K<Object, Object> k10 = this.f85840y;
        if (!z11) {
            S0 s10 = (S0) objD;
            if (f.b(k10, obj, s10) || s10.c(obj) == EnumC6960c0.IGNORED) {
                return;
            }
            if (s10.f85924g == null || z10) {
                l.d(s10);
                return;
            } else {
                l10.d(s10);
                return;
            }
        }
        L l11 = (L) objD;
        Object[] objArr = l11.f3555b;
        long[] jArr = l11.f3554a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        S0 s11 = (S0) objArr[(i10 << 3) + i12];
                        if (!f.b(k10, obj, s11) && s11.c(obj) != EnumC6960c0.IGNORED) {
                            if (s11.f85924g == null || z10) {
                                l.d(s11);
                            } else {
                                l10.d(s11);
                            }
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    @Override // p506z0.L
    public final boolean n(Set<? extends Object> set) {
        boolean z10 = set instanceof e;
        K<Object, Object> k10 = this.f85838k;
        K<Object, Object> k11 = this.f85835g;
        if (z10) {
            X<T> x10 = ((e) set).f764a;
            Object[] objArr = x10.f3555b;
            long[] jArr = x10.f3554a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj = objArr[(i10 << 3) + i12];
                                if (k11.b(obj) || k10.b(obj)) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 == 8) {
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    } else if (i10 != length) {
                        i10++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (k11.b(obj2) || k10.b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p506z0.L
    public final void o(ArrayList arrayList) {
        C6994q c6994q = this.f85826X;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!l.c(((C6993p0) ((Pair) arrayList.get(i10)).getFirst()).f86113c, this)) {
                C7003v.a("Check failed");
                break;
            }
        }
        try {
            c6994q.getClass();
            try {
                c6994q.i0(arrayList);
                c6994q.S();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                c6994q.Q();
                throw th2;
            }
        } catch (Throwable th3) {
            M m10 = this.f85833e;
            try {
                if (!m10.f3560a.b()) {
                    o oVar = this.f85825W;
                    try {
                        oVar.g(m10, c6994q.h0());
                        oVar.b();
                    } finally {
                        oVar.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                y();
                throw th4;
            }
        }
    }

    @Override // p506z0.D0
    public final G0 p(p pVar) {
        return F(E(), pVar);
    }

    @Override // p506z0.L
    public final InterfaceC6979i1 q(InterfaceC6979i1 interfaceC6979i1) {
        InterfaceC6979i1 interfaceC6979i2 = this.f85820M;
        this.f85820M = interfaceC6979i1;
        return interfaceC6979i2;
    }

    @Override // p506z0.L
    public final void r() {
        synchronized (this.f85832d) {
            try {
                C(this.l);
                H();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                try {
                    if (!this.f85833e.f3560a.b()) {
                        o oVar = this.f85825W;
                        try {
                            oVar.g(this.f85833e, this.f85826X.h0());
                            oVar.b();
                        } finally {
                            oVar.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    y();
                    throw th3;
                }
            }
        }
    }

    @Override // p506z0.L
    public final void s(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        try {
            synchronized (this.f85832d) {
                G();
                K<Object, Object> k10 = this.f85818H;
                this.f85818H = W.b();
                try {
                    C6994q c6994q = this.f85826X;
                    InterfaceC6979i1 interfaceC6979i1 = this.f85820M;
                    if (!c6994q.f86146e.f49b.j1()) {
                        C7003v.a("Expected applyChanges() to have been called");
                    }
                    c6994q.f86136P = interfaceC6979i1;
                    try {
                        c6994q.W(k10, pVar);
                        c6994q.f86136P = null;
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        c6994q.f86136P = null;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    this.f85818H = k10;
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (!this.f85833e.f3560a.b()) {
                    o oVar = this.f85825W;
                    try {
                        oVar.g(this.f85833e, this.f85826X.h0());
                        oVar.b();
                    } finally {
                        oVar.a();
                    }
                }
                throw th4;
            } catch (Throwable th5) {
                y();
                throw th5;
            }
        }
    }

    @Override // p506z0.L
    public final boolean t() {
        return this.f85826X.f86126F;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0230 A[LOOP:6: B:94:0x01dc->B:111:0x0230, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x00cb A[EDGE_INSN: B:196:0x00cb->B:38:0x00cb BREAK  A[LOOP:2: B:23:0x0076->B:35:0x00b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x023d A[EDGE_INSN: B:204:0x023d->B:113:0x023d BREAK  A[LOOP:6: B:94:0x01dc->B:111:0x0230], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x017d A[EDGE_INSN: B:219:0x017d->B:75:0x017d BREAK  A[LOOP:13: B:62:0x0141->B:73:0x0175], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4 A[LOOP:2: B:23:0x0076->B:35:0x00b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0175 A[LOOP:13: B:62:0x0141->B:73:0x0175, LOOP_END] */
    public final void u(Set<? extends Object> set, boolean z10) {
        boolean z11;
        long j10;
        long j11;
        long j12;
        char c10;
        long[] jArr;
        String str;
        String str2;
        long j13;
        boolean zA;
        String str3;
        long j14;
        long[] jArr2;
        int i10;
        long[] jArr3;
        int i11;
        int i12;
        long j15;
        boolean zB;
        int i13;
        long j16;
        char c11;
        long j17;
        int i14;
        int i15;
        boolean z12 = set instanceof e;
        K<Object, Object> k10 = this.f85838k;
        Object obj = null;
        int i16 = 8;
        if (z12) {
            X<T> x10 = ((e) set).f764a;
            Object[] objArr = x10.f3555b;
            long[] jArr4 = x10.f3554a;
            z11 = true;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i17 = 0;
                j10 = 128;
                j11 = 255;
                while (true) {
                    long j18 = jArr4[i17];
                    char c12 = 7;
                    j12 = -9187201950435737472L;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i18 = 8 - ((~(i17 - length)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j18 & 255) < 128) {
                                Object obj2 = objArr[(i17 << 3) + i19];
                                c11 = c12;
                                if (obj2 instanceof S0) {
                                    ((S0) obj2).c(obj);
                                    j17 = j18;
                                    i14 = i19;
                                } else {
                                    m(obj2, z10);
                                    Object objD = k10.d(obj2);
                                    if (objD == null) {
                                        j17 = j18;
                                        i14 = i19;
                                    } else if (objD instanceof L) {
                                        L l = (L) objD;
                                        Object[] objArr2 = l.f3555b;
                                        long[] jArr5 = l.f3554a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            j17 = j18;
                                            int i20 = 0;
                                            while (true) {
                                                long j19 = jArr5[i20];
                                                i14 = i19;
                                                Object[] objArr3 = objArr2;
                                                if ((((~j19) << c11) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i20 != length2) {
                                                        break;
                                                        break;
                                                    }
                                                    i20++;
                                                    i19 = i14;
                                                    objArr2 = objArr3;
                                                    i16 = 8;
                                                } else {
                                                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                                    int i22 = 0;
                                                    while (i22 < i21) {
                                                        if ((j19 & 255) < 128) {
                                                            m((N) objArr3[(i20 << 3) + i22], z10);
                                                        }
                                                        j19 >>= i16;
                                                        i22++;
                                                        i16 = i16;
                                                    }
                                                    if (i21 != i16) {
                                                        break;
                                                    }
                                                    if (i20 != length2) {
                                                        break;
                                                    }
                                                    i20++;
                                                    i19 = i14;
                                                    objArr2 = objArr3;
                                                    i16 = 8;
                                                }
                                            }
                                        } else {
                                            j17 = j18;
                                            i14 = i19;
                                        }
                                    } else {
                                        j17 = j18;
                                        i14 = i19;
                                        m((N) objD, z10);
                                    }
                                    Unit unit = Unit.f62964a;
                                }
                                i15 = 8;
                            } else {
                                c11 = c12;
                                j17 = j18;
                                i14 = i19;
                                i15 = i16;
                            }
                            j18 = j17 >> i15;
                            i19 = i14 + 1;
                            i16 = i15;
                            c12 = c11;
                            obj = null;
                        }
                        c10 = c12;
                        if (i18 != i16) {
                            break;
                        }
                    } else {
                        c10 = 7;
                    }
                    if (i17 == length) {
                        break;
                    }
                    i17++;
                    obj = null;
                    i16 = 8;
                }
            } else {
                j10 = 128;
                j11 = 255;
                j12 = -9187201950435737472L;
                c10 = 7;
            }
        } else {
            z11 = true;
            j10 = 128;
            j11 = 255;
            j12 = -9187201950435737472L;
            c10 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof S0) {
                    ((S0) obj3).c(null);
                } else {
                    m(obj3, z10);
                    Object objD2 = k10.d(obj3);
                    if (objD2 != null) {
                        if (objD2 instanceof L) {
                            L l10 = (L) objD2;
                            Object[] objArr4 = l10.f3555b;
                            long[] jArr6 = l10.f3554a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j20 = jArr6[i23];
                                    if ((((~j20) << 7) & j20 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i23 != length3) {
                                            break;
                                            break;
                                        }
                                        i23++;
                                    } else {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            if ((j20 & 255) < 128) {
                                                m((N) objArr4[(i23 << 3) + i25], z10);
                                            }
                                            j20 >>= 8;
                                        }
                                        if (i24 != 8) {
                                            break;
                                        } else if (i23 != length3) {
                                            break;
                                        } else {
                                            i23++;
                                        }
                                    }
                                }
                            }
                        } else {
                            m((N) objD2, z10);
                        }
                    }
                    Unit unit2 = Unit.f62964a;
                }
            }
        }
        String str4 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        K<Object, Object> k11 = this.f85835g;
        L<S0> l11 = this.f85836h;
        if (z10) {
            L<S0> l12 = this.f85837j;
            if (l12.c()) {
                long[] jArr7 = k11.f3547a;
                int length4 = jArr7.length - 2;
                if (length4 >= 0) {
                    int i26 = 0;
                    while (true) {
                        long j21 = jArr7[i26];
                        if ((((~j21) << c10) & j21 & j12) != j12) {
                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                            int i28 = 0;
                            while (i28 < i27) {
                                if ((j21 & j11) < j10) {
                                    int i29 = (i26 << 3) + i28;
                                    Object obj4 = k11.f3548b[i29];
                                    Object obj5 = k11.f3549c[i29];
                                    if (obj5 instanceof L) {
                                        l.e(obj5, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        L l13 = (L) obj5;
                                        Object[] objArr5 = l13.f3555b;
                                        long[] jArr8 = l13.f3554a;
                                        jArr3 = jArr7;
                                        int length5 = jArr8.length - 2;
                                        if (length5 >= 0) {
                                            j15 = j21;
                                            int i30 = 0;
                                            while (true) {
                                                long j22 = jArr8[i30];
                                                i11 = length4;
                                                i12 = i26;
                                                if ((((~j22) << c10) & j22 & j12) != j12) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    for (int i32 = 0; i32 < i31; i32 = i13 + 1) {
                                                        if ((j22 & j11) < j10) {
                                                            i13 = i32;
                                                            int i33 = (i30 << 3) + i13;
                                                            j16 = j22;
                                                            S0 s10 = (S0) objArr5[i33];
                                                            if (l12.a(s10) || l11.a(s10)) {
                                                                l13.m(i33);
                                                            }
                                                        } else {
                                                            i13 = i32;
                                                            j16 = j22;
                                                        }
                                                        j22 = j16 >> 8;
                                                    }
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                    if (i30 != length5) {
                                                        break;
                                                    }
                                                    i30++;
                                                    length4 = i11;
                                                    i26 = i12;
                                                } else if (i30 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i30++;
                                                    length4 = i11;
                                                    i26 = i12;
                                                }
                                            }
                                        } else {
                                            i11 = length4;
                                            i12 = i26;
                                            j15 = j21;
                                        }
                                        zB = l13.b();
                                    } else {
                                        jArr3 = jArr7;
                                        i11 = length4;
                                        i12 = i26;
                                        j15 = j21;
                                        l.e(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        S0 s11 = (S0) obj5;
                                        zB = (l12.a(s11) || l11.a(s11)) ? z11 : false;
                                    }
                                    if (zB) {
                                        k11.l(i29);
                                    }
                                } else {
                                    jArr3 = jArr7;
                                    i11 = length4;
                                    i12 = i26;
                                    j15 = j21;
                                }
                                j21 = j15 >> 8;
                                i28++;
                                jArr7 = jArr3;
                                length4 = i11;
                                i26 = i12;
                            }
                            jArr2 = jArr7;
                            int i34 = length4;
                            int i35 = i26;
                            if (i27 != 8) {
                                break;
                            }
                            length4 = i34;
                            i10 = i35;
                        } else {
                            jArr2 = jArr7;
                            i10 = i26;
                        }
                        if (i10 == length4) {
                            break;
                        }
                        i26 = i10 + 1;
                        jArr7 = jArr2;
                    }
                }
                l12.e();
                D();
                return;
            }
        }
        if (l11.c()) {
            long[] jArr9 = k11.f3547a;
            int length6 = jArr9.length - 2;
            if (length6 >= 0) {
                int i36 = 0;
                while (true) {
                    long j23 = jArr9[i36];
                    if ((((~j23) << c10) & j23 & j12) != j12) {
                        int i37 = 8 - ((~(i36 - length6)) >>> 31);
                        int i38 = 0;
                        while (i38 < i37) {
                            if ((j23 & j11) < j10 ? z11 : false) {
                                int i39 = (i36 << 3) + i38;
                                Object obj6 = k11.f3548b[i39];
                                Object obj7 = k11.f3549c[i39];
                                if (obj7 instanceof L) {
                                    l.e(obj7, str4);
                                    L l14 = (L) obj7;
                                    Object[] objArr6 = l14.f3555b;
                                    long[] jArr10 = l14.f3554a;
                                    int length7 = jArr10.length - 2;
                                    if (length7 >= 0) {
                                        j13 = j23;
                                        int i40 = 0;
                                        while (true) {
                                            long j24 = jArr10[i40];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr11 = jArr10;
                                            if ((((~j24) << c10) & j24 & j12) != j12) {
                                                int i41 = 8 - ((~(i40 - length7)) >>> 31);
                                                int i42 = 0;
                                                while (i42 < i41) {
                                                    if ((j24 & j11) < j10 ? z11 : false) {
                                                        str3 = str4;
                                                        int i43 = (i40 << 3) + i42;
                                                        j14 = j24;
                                                        if (l11.a((S0) objArr7[i43])) {
                                                            l14.m(i43);
                                                        }
                                                    } else {
                                                        str3 = str4;
                                                        j14 = j24;
                                                    }
                                                    i42++;
                                                    str4 = str3;
                                                    j24 = j14 >> 8;
                                                }
                                                str2 = str4;
                                                if (i41 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str4;
                                            }
                                            if (i40 == length7) {
                                                break;
                                            }
                                            i40++;
                                            objArr6 = objArr7;
                                            jArr10 = jArr11;
                                            str4 = str2;
                                        }
                                    } else {
                                        str2 = str4;
                                        j13 = j23;
                                    }
                                    zA = l14.b();
                                } else {
                                    str2 = str4;
                                    j13 = j23;
                                    l.e(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                    zA = l11.a((S0) obj7);
                                }
                                if (zA) {
                                    k11.l(i39);
                                }
                            } else {
                                jArr9 = jArr9;
                                str2 = str4;
                                j13 = j23;
                            }
                            i38++;
                            j23 = j13 >> 8;
                            jArr9 = jArr9;
                            str4 = str2;
                        }
                        jArr = jArr9;
                        str = str4;
                        if (i37 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr9;
                        str = str4;
                    }
                    if (i36 == length6) {
                        break;
                    }
                    i36++;
                    jArr9 = jArr;
                    str4 = str;
                }
            }
            D();
            l11.e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c, B:25:0x0061), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[EDGE_INSN: B:33:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    @Override // p506z0.L
    public final void v(Object obj) {
        synchronized (this.f85832d) {
            try {
                L(obj);
                Object objD = this.f85838k.d(obj);
                if (objD != null) {
                    if (objD instanceof L) {
                        L l = (L) objD;
                        Object[] objArr = l.f3555b;
                        long[] jArr = l.f3554a;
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
                                            L((N) objArr[(i10 << 3) + i12]);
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
                    } else {
                        L((N) objD);
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p506z0.InterfaceC6970f1
    public final void w() {
        synchronized (this.f85832d) {
            try {
                if (this.f85821Q != null) {
                    K0.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z10 = this.f85834f.f86068b > 0;
                if (z10 || !this.f85833e.f3560a.b()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        o oVar = this.f85825W;
                        try {
                            oVar.g(this.f85833e, this.f85826X.h0());
                            if (z10) {
                                this.f85830b.getClass();
                                o1 o1VarG = this.f85834f.g();
                                try {
                                    o1VarG.n(o1VarG.f86105t, new C6999t(this.f85825W, o1VarG));
                                    Unit unit = Unit.f62964a;
                                    o1VarG.e(true);
                                    this.f85830b.g();
                                    oVar.c();
                                } catch (Throwable th2) {
                                    o1VarG.e(false);
                                    throw th2;
                                }
                            }
                            oVar.b();
                            oVar.a();
                            Unit unit2 = Unit.f62964a;
                            Trace.endSection();
                        } catch (Throwable th3) {
                            oVar.a();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
                this.f85835g.g();
                this.f85838k.g();
                this.f85818H.g();
                this.l.f49b.h1();
                this.f85839x.f49b.h1();
                C6994q c6994q = this.f85826X;
                c6994q.f86125E.clear();
                c6994q.f86159s.clear();
                c6994q.f86146e.f49b.h1();
                c6994q.f86162v = null;
                this.f85827Y = 1;
                Unit unit3 = Unit.f62964a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @Override // p506z0.InterfaceC7005w
    public final boolean x() {
        boolean z10;
        synchronized (this.f85832d) {
            z10 = this.f85818H.f3551e > 0;
        }
        return z10;
    }

    @Override // p506z0.L
    public final void y() {
        this.f85831c.set(null);
        this.l.f49b.h1();
        this.f85839x.f49b.h1();
        M m10 = this.f85833e;
        if (m10.f3560a.b()) {
            return;
        }
        o oVar = this.f85825W;
        try {
            oVar.g(m10, this.f85826X.h0());
            oVar.b();
        } finally {
            oVar.a();
        }
    }

    @Override // p506z0.L
    public final void z() {
        synchronized (this.f85832d) {
            try {
                this.f85826X.f86162v = null;
                if (!this.f85833e.f3560a.b()) {
                    o oVar = this.f85825W;
                    try {
                        oVar.g(this.f85833e, this.f85826X.h0());
                        oVar.b();
                        oVar.a();
                    } catch (Throwable th2) {
                        oVar.a();
                        throw th2;
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th3) {
                try {
                    if (!this.f85833e.f3560a.b()) {
                        o oVar2 = this.f85825W;
                        try {
                            oVar2.g(this.f85833e, this.f85826X.h0());
                            oVar2.b();
                        } finally {
                            oVar2.a();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    y();
                    throw th4;
                }
            }
        }
    }
}
