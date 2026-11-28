package Ck;

import I.C1231c;
import I.C1250l0;
import I.C1251m;
import I.C1257p;
import I.i1;
import Nj.S0;
import O.D0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p506z0.C0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class K<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1029n<T> f2218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f2219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC7000t0 f2220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1015a f2222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u0 f2223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t0 f2224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O1.n f2225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p308oi.p<U0.d, U0.d, Boolean> f2226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Zj.c f2227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f2228k;
    public final p506z0.M l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0 f2229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0 f2230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0 f2231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0 f2232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f2233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashSet<Object> f2234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0 f2235s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C1231c<U0.c, C1257p> f2236t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Qj.m0 f2237u;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f2239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f2240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f2241d;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2238a = iArr;
            int[] iArr2 = new int[O1.n.values().length];
            try {
                iArr2[O1.n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[O1.n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f2239b = iArr2;
            int[] iArr3 = new int[u0.a.values().length];
            try {
                iArr3[u0.a.FORWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[u0.a.BACKWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f2240c = iArr3;
            int[] iArr4 = new int[t0.values().length];
            try {
                iArr4[t0.SWAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[t0.INSERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f2241d = iArr4;
        }
    }

    public K(InterfaceC1029n interfaceC1029n, Nj.G g10, InterfaceC7000t0 interfaceC7000t0, float f10, C1015a c1015a, u0 u0Var, t0 scrollMoveMode, O1.n nVar, p308oi.p pVar, int i10) {
        scrollMoveMode = (i10 & 64) != 0 ? t0.SWAP : scrollMoveMode;
        pVar = (i10 & 512) != 0 ? new B(0) : pVar;
        kotlin.jvm.internal.l.g(scrollMoveMode, "scrollMoveMode");
        this.f2218a = interfaceC1029n;
        this.f2219b = g10;
        this.f2220c = interfaceC7000t0;
        this.f2221d = f10;
        this.f2222e = c1015a;
        this.f2223f = u0Var;
        this.f2224g = scrollMoveMode;
        this.f2225h = nVar;
        this.f2226i = pVar;
        this.f2227j = Zj.d.a();
        this.f2228k = C4.f.h(null);
        this.l = C4.f.f(new C(this, 0));
        this.f2229m = C4.f.h(new U0.c(0L));
        this.f2230n = C4.f.h(new O1.j(0L));
        this.f2231o = C4.f.h(null);
        this.f2232p = C4.f.h(null);
        this.f2233q = 0L;
        this.f2234r = new HashSet<>();
        this.f2235s = C4.f.h(null);
        this.f2236t = new C1231c<>(new U0.c(0L), i1.f6773f, null, 12);
        this.f2237u = C4.f.l(new D(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ff, code lost:
    
        if (r4.getIndex() < r1.getIndex()) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0212, code lost:
    
        if (r4.getIndex() > r1.getIndex()) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0214, code lost:
    
        r0 = Nj.C1699g.c(r7.f2219b, null, null, new Ck.M(r7, r1, r4, null), 3);
        r13.b(null);
        r2.f2242a = null;
        r2.f2243b = null;
        r2.f2246e = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x022f, code lost:
    
        if (r0.L(r2) != r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0235, code lost:
    
        r13.b(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x023a, code lost:
    
        return kotlin.Unit.f62964a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r1.getIndex() == r9.u()) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (r1.getIndex() == r8.getIndex()) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
    
        r13.b(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
    
        return kotlin.Unit.f62964a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(Ck.K r19, Ck.u0.a r20, p150gi.c r21) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.K.a(Ck.K, Ck.u0$a, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:61:0x012b, B:63:0x0135, B:65:0x017a, B:64:0x0171, B:57:0x00f9, B:40:0x00a9, B:43:0x00b9, B:48:0x00c3, B:50:0x00cd, B:52:0x00d7), top: B:80:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0171 A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:61:0x012b, B:63:0x0135, B:65:0x017a, B:64:0x0171, B:57:0x00f9, B:40:0x00a9, B:43:0x00b9, B:48:0x00c3, B:50:0x00cd, B:52:0x00d7), top: B:80:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0197  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    public static final Object b(K k10, InterfaceC1027l interfaceC1027l, InterfaceC1027l interfaceC1027l2, p150gi.c cVar) throws Throwable {
        N n10;
        Zj.a aVar;
        InterfaceC1027l interfaceC1027l3;
        InterfaceC1027l interfaceC1027l4;
        K k11;
        K k12;
        InterfaceC1027l interfaceC1027l5;
        Zj.a aVar2;
        InterfaceC1027l interfaceC1027l6;
        ?? r10;
        Throwable th2;
        InterfaceC1027l interfaceC1027l7;
        O1.j jVar;
        O o10;
        p308oi.r rVar;
        Nj.G g10;
        Object data;
        Object data2;
        k10.getClass();
        if (cVar instanceof N) {
            n10 = (N) cVar;
            int i10 = n10.f2257g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n10.f2257g = i10 - Integer.MIN_VALUE;
            } else {
                n10 = new N(k10, cVar);
            }
        } else {
            n10 = new N(k10, cVar);
        }
        Object obj = n10.f2255e;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = n10.f2257g;
        try {
            try {
                if (r11 == 0) {
                    p020ai.r.b(obj);
                    if (interfaceC1027l.getIndex() == interfaceC1027l2.getIndex()) {
                        return Unit.f62964a;
                    }
                    aVar = k10.f2227j;
                    n10.f2251a = k10;
                    interfaceC1027l3 = interfaceC1027l;
                    n10.f2252b = interfaceC1027l3;
                    interfaceC1027l4 = interfaceC1027l2;
                    n10.f2253c = interfaceC1027l4;
                    n10.f2254d = aVar;
                    n10.f2257g = 1;
                    if (aVar.a(n10) != aVar3) {
                        k11 = k10;
                    }
                    return aVar3;
                }
                if (r11 != 1) {
                    try {
                        if (r11 == 2) {
                            aVar2 = n10.f2254d;
                            interfaceC1027l6 = n10.f2253c;
                            interfaceC1027l5 = (InterfaceC1027l) n10.f2252b;
                            k12 = n10.f2251a;
                            p020ai.r.b(obj);
                            interfaceC1027l4 = interfaceC1027l6;
                            aVar = aVar2;
                            interfaceC1027l3 = interfaceC1027l5;
                            k11 = k12;
                            k11.f2231o.setValue(new Integer(interfaceC1027l3.getIndex()));
                            rVar = (p308oi.r) k11.f2220c.getValue();
                            g10 = k11.f2219b;
                            data = interfaceC1027l3.getData();
                            data2 = interfaceC1027l4.getData();
                            n10.f2251a = k11;
                            n10.f2252b = interfaceC1027l3;
                            n10.f2253c = interfaceC1027l4;
                            n10.f2254d = aVar;
                            n10.f2257g = 3;
                            if (rVar.invoke(g10, data, data2, n10) != aVar3) {
                                interfaceC1027l7 = interfaceC1027l3;
                                if (interfaceC1027l4.getIndex() > interfaceC1027l7.getIndex()) {
                                    long jD = interfaceC1027l4.d();
                                    long jA = interfaceC1027l4.a();
                                    int i11 = ((int) (jD >> 32)) + ((int) (jA >> 32));
                                    long j10 = (((long) (((int) (jD & 4294967295L)) + ((int) (jA & 4294967295L)))) & 4294967295L) | (((long) i11) << 32);
                                    long jA2 = interfaceC1027l7.a();
                                    int i12 = ((int) (j10 >> 32)) - ((int) (jA2 >> 32));
                                    int i13 = ((int) (j10 & 4294967295L)) - ((int) (jA2 & 4294967295L));
                                    jVar = new O1.j((((long) i13) & 4294967295L) | (((long) i12) << 32));
                                } else {
                                    jVar = new O1.j(interfaceC1027l4.d());
                                }
                                k11.f2232p.setValue(jVar);
                                o10 = new O(k11, null);
                                n10.f2251a = k11;
                                n10.f2252b = aVar;
                                n10.f2253c = null;
                                n10.f2254d = null;
                                n10.f2257g = 4;
                                if (S0.b(1000L, o10, n10) != aVar3) {
                                    r10 = aVar;
                                    k11.f2231o.setValue(null);
                                    k11.f2232p.setValue(null);
                                    Unit unit = Unit.f62964a;
                                    r10.b(null);
                                    return Unit.f62964a;
                                }
                            }
                            return aVar3;
                        }
                        if (r11 != 3) {
                            if (r11 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r10 = (Zj.a) n10.f2252b;
                            k11 = n10.f2251a;
                            try {
                                p020ai.r.b(obj);
                                r10 = r10;
                                k11.f2231o.setValue(null);
                                k11.f2232p.setValue(null);
                                Unit unit2 = Unit.f62964a;
                                r10.b(null);
                                return Unit.f62964a;
                            } catch (Throwable th3) {
                                th2 = th3;
                                r10.b(null);
                                throw th2;
                            }
                        }
                        Zj.a aVar4 = n10.f2254d;
                        InterfaceC1027l interfaceC1027l8 = n10.f2253c;
                        interfaceC1027l7 = (InterfaceC1027l) n10.f2252b;
                        K k13 = n10.f2251a;
                        p020ai.r.b(obj);
                        interfaceC1027l4 = interfaceC1027l8;
                        aVar = aVar4;
                        k11 = k13;
                        if (interfaceC1027l4.getIndex() > interfaceC1027l7.getIndex()) {
                            long jD2 = interfaceC1027l4.d();
                            long jA3 = interfaceC1027l4.a();
                            int i14 = ((int) (jD2 >> 32)) + ((int) (jA3 >> 32));
                            long j11 = (((long) (((int) (jD2 & 4294967295L)) + ((int) (jA3 & 4294967295L)))) & 4294967295L) | (((long) i14) << 32);
                            long jA4 = interfaceC1027l7.a();
                            int i15 = ((int) (j11 >> 32)) - ((int) (jA4 >> 32));
                            int i16 = ((int) (j11 & 4294967295L)) - ((int) (jA4 & 4294967295L));
                            jVar = new O1.j((((long) i16) & 4294967295L) | (((long) i15) << 32));
                        } else {
                            jVar = new O1.j(interfaceC1027l4.d());
                        }
                        k11.f2232p.setValue(jVar);
                        o10 = new O(k11, null);
                        n10.f2251a = k11;
                        n10.f2252b = aVar;
                        n10.f2253c = null;
                        n10.f2254d = null;
                        n10.f2257g = 4;
                        if (S0.b(1000L, o10, n10) != aVar3) {
                            r10 = aVar;
                            k11.f2231o.setValue(null);
                            k11.f2232p.setValue(null);
                            Unit unit3 = Unit.f62964a;
                            r10.b(null);
                            return Unit.f62964a;
                        }
                        return aVar3;
                    } catch (Throwable th4) {
                        th2 = th4;
                        r10 = r11;
                        r10.b(null);
                        throw th2;
                    }
                }
                Zj.a aVar5 = n10.f2254d;
                InterfaceC1027l interfaceC1027l9 = n10.f2253c;
                InterfaceC1027l interfaceC1027l10 = (InterfaceC1027l) n10.f2252b;
                K k14 = n10.f2251a;
                p020ai.r.b(obj);
                aVar = aVar5;
                k11 = k14;
                interfaceC1027l4 = interfaceC1027l9;
                interfaceC1027l3 = interfaceC1027l10;
                boolean zBooleanValue = ((Boolean) k11.l.getValue()).booleanValue();
                InterfaceC1029n<T> interfaceC1029n = k11.f2218a;
                if (!zBooleanValue) {
                    Unit unit4 = Unit.f62964a;
                    aVar.b(null);
                    return unit4;
                }
                if (interfaceC1027l3.getIndex() == interfaceC1029n.u() || interfaceC1027l4.getIndex() == interfaceC1029n.u()) {
                    int iU = interfaceC1029n.u();
                    int iT = interfaceC1029n.t();
                    n10.f2251a = k11;
                    n10.f2252b = interfaceC1027l3;
                    n10.f2253c = interfaceC1027l4;
                    n10.f2254d = aVar;
                    n10.f2257g = 2;
                    if (interfaceC1029n.y(iU, iT) != aVar3) {
                        k12 = k11;
                        interfaceC1027l5 = interfaceC1027l3;
                        interfaceC1027l6 = interfaceC1027l4;
                        aVar2 = aVar;
                        interfaceC1027l4 = interfaceC1027l6;
                        aVar = aVar2;
                        interfaceC1027l3 = interfaceC1027l5;
                        k11 = k12;
                        k11.f2231o.setValue(new Integer(interfaceC1027l3.getIndex()));
                        rVar = (p308oi.r) k11.f2220c.getValue();
                        g10 = k11.f2219b;
                        data = interfaceC1027l3.getData();
                        data2 = interfaceC1027l4.getData();
                        n10.f2251a = k11;
                        n10.f2252b = interfaceC1027l3;
                        n10.f2253c = interfaceC1027l4;
                        n10.f2254d = aVar;
                        n10.f2257g = 3;
                        if (rVar.invoke(g10, data, data2, n10) != aVar3) {
                            interfaceC1027l7 = interfaceC1027l3;
                            if (interfaceC1027l4.getIndex() > interfaceC1027l7.getIndex()) {
                                long jD3 = interfaceC1027l4.d();
                                long jA5 = interfaceC1027l4.a();
                                int i17 = ((int) (jD3 >> 32)) + ((int) (jA5 >> 32));
                                long j12 = (((long) (((int) (jD3 & 4294967295L)) + ((int) (jA5 & 4294967295L)))) & 4294967295L) | (((long) i17) << 32);
                                long jA6 = interfaceC1027l7.a();
                                int i18 = ((int) (j12 >> 32)) - ((int) (jA6 >> 32));
                                int i19 = ((int) (j12 & 4294967295L)) - ((int) (jA6 & 4294967295L));
                                jVar = new O1.j((((long) i19) & 4294967295L) | (((long) i18) << 32));
                            } else {
                                jVar = new O1.j(interfaceC1027l4.d());
                            }
                            k11.f2232p.setValue(jVar);
                            o10 = new O(k11, null);
                            n10.f2251a = k11;
                            n10.f2252b = aVar;
                            n10.f2253c = null;
                            n10.f2254d = null;
                            n10.f2257g = 4;
                            if (S0.b(1000L, o10, n10) != aVar3) {
                                r10 = aVar;
                                k11.f2231o.setValue(null);
                                k11.f2232p.setValue(null);
                                Unit unit5 = Unit.f62964a;
                                r10.b(null);
                                return Unit.f62964a;
                            }
                        }
                    }
                } else {
                    k11.f2231o.setValue(new Integer(interfaceC1027l3.getIndex()));
                    rVar = (p308oi.r) k11.f2220c.getValue();
                    g10 = k11.f2219b;
                    data = interfaceC1027l3.getData();
                    data2 = interfaceC1027l4.getData();
                    n10.f2251a = k11;
                    n10.f2252b = interfaceC1027l3;
                    n10.f2253c = interfaceC1027l4;
                    n10.f2254d = aVar;
                    n10.f2257g = 3;
                    if (rVar.invoke(g10, data, data2, n10) != aVar3) {
                        interfaceC1027l7 = interfaceC1027l3;
                        if (interfaceC1027l4.getIndex() > interfaceC1027l7.getIndex()) {
                            long jD4 = interfaceC1027l4.d();
                            long jA7 = interfaceC1027l4.a();
                            int i110 = ((int) (jD4 >> 32)) + ((int) (jA7 >> 32));
                            long j13 = (((long) (((int) (jD4 & 4294967295L)) + ((int) (jA7 & 4294967295L)))) & 4294967295L) | (((long) i110) << 32);
                            long jA8 = interfaceC1027l7.a();
                            int i111 = ((int) (j13 >> 32)) - ((int) (jA8 >> 32));
                            int i112 = ((int) (j13 & 4294967295L)) - ((int) (jA8 & 4294967295L));
                            jVar = new O1.j((((long) i112) & 4294967295L) | (((long) i111) << 32));
                        } else {
                            jVar = new O1.j(interfaceC1027l4.d());
                        }
                        k11.f2232p.setValue(jVar);
                        o10 = new O(k11, null);
                        n10.f2251a = k11;
                        n10.f2252b = aVar;
                        n10.f2253c = null;
                        n10.f2254d = null;
                        n10.f2257g = 4;
                        if (S0.b(1000L, o10, n10) != aVar3) {
                            r10 = aVar;
                            k11.f2231o.setValue(null);
                            k11.f2232p.setValue(null);
                            Unit unit6 = Unit.f62964a;
                            r10.b(null);
                            return Unit.f62964a;
                        }
                    }
                }
                return aVar3;
            } catch (Throwable th5) {
                th2 = th5;
                r10 = aVar;
                r10.b(null);
                throw th2;
            }
        } catch (CancellationException unused) {
        }
    }

    public static InterfaceC1027l c(K k10, U0.d dVar, List list, u0.a aVar, H h3, int i10) {
        if ((i10 & 4) != 0) {
            aVar = u0.a.FORWARD;
        }
        Object j10 = h3;
        if ((i10 & 8) != 0) {
            j10 = new J(0);
        }
        k10.getClass();
        A a10 = new A(k10, dVar, j10, 0);
        int i11 = a.f2240c[aVar.ordinal()];
        Object obj = null;
        if (i11 == 1) {
            for (T t9 : list) {
                if (((Boolean) a10.invoke(t9)).booleanValue()) {
                    obj = t9;
                    break;
                }
            }
            return (InterfaceC1027l) obj;
        }
        if (i11 != 2) {
            throw new p020ai.n();
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (((Boolean) a10.invoke(objPrevious)).booleanValue()) {
                obj = objPrevious;
                break;
            }
        }
        return (InterfaceC1027l) obj;
    }

    public final InterfaceC1027l<T> d() {
        T value = this.f2228k.getValue();
        T t9 = null;
        if (value == null) {
            return null;
        }
        for (T t10 : this.f2218a.n0().h()) {
            if (kotlin.jvm.internal.l.c(((InterfaceC1027l) t10).getKey(), value)) {
                t9 = t10;
                break;
            }
        }
        return (InterfaceC1027l) t9;
    }

    public final long e() {
        long jD;
        InterfaceC1027l<T> interfaceC1027lD = d();
        if (interfaceC1027lD == null) {
            return 0L;
        }
        int index = interfaceC1027lD.getIndex();
        C0 c10 = this.f2231o;
        Integer num = (Integer) c10.getValue();
        C0 c11 = this.f2232p;
        if (num == null || index != num.intValue() || ((Integer) c10.getValue()) == null) {
            c10.setValue(null);
            c11.setValue(null);
            jD = interfaceC1027lD.d();
        } else {
            O1.j jVar = (O1.j) c11.getValue();
            jD = jVar != null ? jVar.f14400a : interfaceC1027lD.d();
        }
        long j10 = ((U0.c) this.f2229m.getValue()).f21743a;
        long j11 = ((O1.j) this.f2230n.getValue()).f14400a;
        long jH = h(U0.c.e((((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j11 >> 32))) << 32), (((long) Float.floatToRawIntBits((int) (jD & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jD >> 32))) << 32)));
        i(jH);
        return U0.c.f(j10, jH);
    }

    public final D0 f() {
        return this.f2218a.n0().a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(Object obj, long j10, p150gi.c cVar) {
        T t9;
        T next;
        InterfaceC1027l interfaceC1027l;
        long j11;
        if (cVar instanceof T) {
            t9 = (T) cVar;
            int i10 = t9.f2275h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                t9.f2275h = i10 - Integer.MIN_VALUE;
            } else {
                t9 = new T(this, cVar);
            }
        } else {
            t9 = new T(this, cVar);
        }
        Object obj2 = t9.f2273f;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = t9.f2275h;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            InterfaceC1029n<T> interfaceC1029n = this.f2218a;
            Iterator<T> it = interfaceC1029n.n0().h().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.l.c(((InterfaceC1027l) next).getKey(), obj));
            interfaceC1027l = (InterfaceC1027l) next;
            if (interfaceC1027l != null) {
                long jD = interfaceC1027l.d();
                D0 orientation = f();
                kotlin.jvm.internal.l.g(orientation, "orientation");
                int i12 = A0.a.f2199a[orientation.ordinal()];
                if (i12 == 1) {
                    j11 = jD & 4294967295L;
                } else {
                    if (i12 != 2) {
                        throw new p020ai.n();
                    }
                    j11 = jD >> 32;
                }
                int i13 = (int) j11;
                if (i13 < 0) {
                    C1250l0 c1250l0E = C1251m.e(0.0f, 0.0f, null, 7);
                    t9.f2268a = this;
                    t9.f2269b = obj;
                    t9.f2270c = interfaceC1027l;
                    t9.f2271d = interfaceC1027l;
                    t9.f2272e = j10;
                    t9.f2275h = 1;
                    if (interfaceC1029n.U(i13, c1250l0E, t9) == aVar) {
                        return aVar;
                    }
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j10 = t9.f2272e;
        InterfaceC1027l interfaceC1027l2 = t9.f2271d;
        obj = t9.f2269b;
        K<T> k10 = t9.f2268a;
        p020ai.r.b(obj2);
        interfaceC1027l = interfaceC1027l2;
        this = k10;
        this.f2228k.setValue(obj);
        this.f2230n.setValue(new O1.j(interfaceC1027l.d()));
        this.f2233q = j10;
        return Unit.f62964a;
    }

    public final long h(long j10) {
        boolean zB = this.f2218a.n0().b();
        if (zB) {
            j10 = A0.d(j10, f());
        } else if (zB) {
            throw new p020ai.n();
        }
        int i10 = a.f2238a[f().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new p020ai.n();
            }
            int i11 = a.f2239b[this.f2225h.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return A0.d(j10, D0.Horizontal);
                }
                throw new p020ai.n();
            }
        }
        return j10;
    }

    public final long i(long j10) {
        int i10 = a.f2239b[this.f2225h.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return j10;
        }
        throw new p020ai.n();
    }
}
