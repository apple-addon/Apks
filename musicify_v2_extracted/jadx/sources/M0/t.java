package M0;

import F.G;
import F.K;
import F.L;
import F.W;
import H.C1151a;
import I.N;
import J4.C1443o3;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.J;
import p291o1.s0;
import p506z0.C7003v;
import p506z0.K0;
import p506z0.M;
import p506z0.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p308oi.a<Unit>, Unit> f11924a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11926c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1443o3 f11931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f11932i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Object> f11925b = new AtomicReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f11927d = new N(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f11928e = new s(this, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B0.c<a> f11929f = new B0.c<>(0, new a[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f11930g = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f11933j = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p308oi.l<Object, Unit> f11934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f11935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public G<Object> f11936c;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f11943j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f11944k;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11937d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final K<Object, Object> f11938e = W.b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K<Object, G<Object>> f11939f = new K<>((Object) null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final L<Object> f11940g = new L<>((Object) null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final B0.c<p506z0.N<?>> f11941h = new B0.c<>(0, new p506z0.N[16]);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C0110a f11942i = new C0110a();
        public final K<Object, Object> l = W.b();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final HashMap<p506z0.N<?>, Object> f11945m = new HashMap<>();

        /* JADX INFO: renamed from: M0.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0110a implements O {
            public C0110a() {
            }

            @Override // p506z0.O
            public final void a() {
                a.this.f11944k--;
            }

            @Override // p506z0.O
            public final void start() {
                a.this.f11944k++;
            }
        }

        public a(p308oi.l<Object, Unit> lVar) {
            this.f11934a = lVar;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17561. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        public final boolean a(java.util.Set<? extends java.lang.Object> r46) {
            /*
                Method dump skipped, instruction units count: 1756
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: M0.t.a.a(java.util.Set):boolean");
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
        public final void b(Object obj, int i10, Object obj2, G<Object> g10) {
            int i11;
            if (this.f11944k > 0) {
                return;
            }
            int iE = g10.e(obj);
            if (iE < 0) {
                iE = ~iE;
                i11 = -1;
            } else {
                i11 = g10.f3522c[iE];
            }
            g10.f3521b[iE] = obj;
            g10.f3522c[iE] = i10;
            if ((obj instanceof p506z0.N) && i11 != i10) {
                M.a aVarT = ((p506z0.N) obj).t();
                this.f11945m.put(obj, aVarT.f85903f);
                G g11 = aVarT.f85902e;
                K<Object, Object> k10 = this.l;
                B0.f.c(k10, obj);
                Object[] objArr = g11.f3521b;
                long[] jArr = g11.f3520a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j10 = jArr[i12];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                        } else {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j10 & 255) < 128) {
                                    w wVar = (w) objArr[(i12 << 3) + i14];
                                    if (wVar instanceof x) {
                                        ((x) wVar).j(2);
                                    }
                                    B0.f.a(k10, wVar, obj);
                                }
                                j10 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            } else if (i12 != length) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                    }
                }
            }
            if (i11 == -1) {
                if (obj instanceof x) {
                    ((x) obj).j(2);
                }
                B0.f.a(this.f11938e, obj, obj2);
            }
        }

        public final void c(Object obj, Object obj2) {
            K<Object, Object> k10 = this.f11938e;
            B0.f.b(k10, obj2, obj);
            if (!(obj2 instanceof p506z0.N) || k10.b(obj2)) {
                return;
            }
            B0.f.c(this.l, obj2);
            this.f11945m.remove(obj2);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        public final void d(s0 s0Var) {
            long[] jArr;
            long[] jArr2;
            long j10;
            char c10;
            long j11;
            int i10;
            K<Object, G<Object>> k10 = this.f11939f;
            long[] jArr3 = k10.f3547a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j12 = jArr3[i11];
                char c11 = 7;
                long j13 = -9187201950435737472L;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j12 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            c10 = c11;
                            Object obj = k10.f3548b[i15];
                            j11 = j13;
                            G g10 = (G) k10.f3549c[i15];
                            Boolean bool = (Boolean) s0Var.invoke(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = g10.f3521b;
                                int[] iArr = g10.f3522c;
                                long[] jArr4 = g10.f3520a;
                                int i16 = i12;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                    int i17 = 0;
                                    while (true) {
                                        long j14 = jArr4[i17];
                                        long[] jArr5 = jArr4;
                                        if ((((~j14) << c10) & j14 & j11) != j11) {
                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                            for (int i19 = 0; i19 < i18; i19++) {
                                                if ((j14 & 255) < 128) {
                                                    int i20 = (i17 << 3) + i19;
                                                    Object obj2 = objArr[i20];
                                                    int i21 = iArr[i20];
                                                    c(obj, obj2);
                                                }
                                                j14 >>= i16;
                                            }
                                            if (i18 != i16) {
                                                break;
                                            }
                                            if (i17 != length2) {
                                                break;
                                            }
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        } else if (i17 != length2) {
                                            break;
                                            break;
                                        } else {
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                }
                            } else {
                                jArr2 = jArr3;
                                j10 = j12;
                            }
                            if (bool.booleanValue()) {
                                k10.l(i15);
                            }
                            i10 = 8;
                        } else {
                            jArr2 = jArr3;
                            j10 = j12;
                            c10 = c11;
                            j11 = j13;
                            i10 = i12;
                        }
                        i14++;
                        i12 = i10;
                        j12 = j10 >> i10;
                        c11 = c10;
                        j13 = j11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i13 != i12) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i11 == length) {
                    return;
                }
                i11++;
                jArr3 = jArr;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(p308oi.l<? super p308oi.a<Unit>, Unit> lVar) {
        this.f11924a = lVar;
    }

    public final void a() {
        synchronized (this.f11930g) {
            try {
                B0.c<a> cVar = this.f11929f;
                a[] aVarArr = cVar.f755a;
                int i10 = cVar.f757c;
                for (int i11 = 0; i11 < i10; i11++) {
                    a aVar = aVarArr[i11];
                    aVar.f11938e.g();
                    aVar.f11939f.g();
                    aVar.l.g();
                    aVar.f11945m.clear();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        boolean z10;
        Set<? extends Object> set;
        synchronized (this.f11930g) {
            z10 = this.f11926c;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            AtomicReference<Object> atomicReference = this.f11925b;
            Object obj = atomicReference.get();
            Set<? extends Object> set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C7003v.b("Unexpected notification");
                        throw new p020ai.h();
                    }
                    List list = (List) obj;
                    Set<? extends Object> set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set = set3;
                }
                while (true) {
                    if (atomicReference.compareAndSet(obj, objSubList)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z11;
            }
            synchronized (this.f11930g) {
                try {
                    B0.c<a> cVar = this.f11929f;
                    a[] aVarArr = cVar.f755a;
                    int i10 = cVar.f757c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        z11 = aVarArr[i11].a(set2) || z11;
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    public final <T> void c(T t9, p308oi.l<? super T, Unit> lVar, p308oi.a<Unit> aVar) {
        a aVar2;
        a aVar3;
        boolean z10;
        G<Object> g10;
        g a10;
        Object obj;
        Object obj2;
        long[] jArr;
        int i10;
        long[] jArr2;
        long j10;
        synchronized (this.f11930g) {
            B0.c<a> cVar = this.f11929f;
            a[] aVarArr = cVar.f755a;
            int i11 = cVar.f757c;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    aVar2 = null;
                    break;
                }
                aVar2 = aVarArr[i12];
                if (aVar2.f11934a == lVar) {
                    break;
                } else {
                    i12++;
                }
            }
            aVar3 = aVar2;
            z10 = true;
            if (aVar3 == null) {
                kotlin.jvm.internal.l.e(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                J.d(1, lVar);
                aVar3 = new a(lVar);
                cVar.e(aVar3);
            }
        }
        a aVar4 = this.f11932i;
        long j11 = this.f11933j;
        if (j11 != -1 && j11 != F2.a.e()) {
            StringBuilder sbG = C1151a.g(j11, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbG.append(F2.a.e());
            sbG.append(", name=");
            sbG.append(Thread.currentThread().getName());
            sbG.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            K0.a(sbG.toString());
        }
        try {
            this.f11932i = aVar3;
            this.f11933j = F2.a.e();
            s sVar = this.f11928e;
            Object obj3 = aVar3.f11935b;
            G<Object> g11 = aVar3.f11936c;
            int i13 = aVar3.f11937d;
            aVar3.f11935b = t9;
            aVar3.f11936c = aVar3.f11939f.d(t9);
            if (aVar3.f11937d == -1) {
                aVar3.f11937d = Long.hashCode(n.j().g());
            }
            a.C0110a c0110a = aVar3.f11942i;
            B0.c cVarE = C4.f.e();
            try {
                cVarE.e(c0110a);
                if (sVar == null) {
                    aVar.invoke();
                    g10 = g11;
                } else {
                    g gVarA = n.f11907b.a();
                    if (gVarA instanceof A) {
                        g10 = g11;
                        if (((A) gVarA).f11856t == F2.a.e()) {
                            p308oi.l<Object, Unit> lVar2 = ((A) gVarA).f11854r;
                            p308oi.l<Object, Unit> lVar3 = ((A) gVarA).f11855s;
                            try {
                                ((A) gVarA).f11854r = n.k(sVar, lVar2, true);
                                ((A) gVarA).f11855s = lVar3;
                                aVar.invoke();
                                ((A) gVarA).f11854r = lVar2;
                                ((A) gVarA).f11855s = lVar3;
                            } catch (Throwable th2) {
                                ((A) gVarA).f11854r = lVar2;
                                ((A) gVarA).f11855s = lVar3;
                                throw th2;
                            }
                        }
                    } else {
                        g10 = g11;
                    }
                    if (gVarA == null || (gVarA instanceof C1640b)) {
                        a10 = new A(gVarA instanceof C1640b ? (C1640b) gVarA : null, sVar, null, true, false);
                    } else {
                        a10 = gVarA.u(sVar);
                    }
                    try {
                        g gVarJ = a10.j();
                        try {
                            aVar.invoke();
                            g.q(gVarJ);
                            a10.c();
                        } catch (Throwable th3) {
                            try {
                                g.q(gVarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    a10.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    cVarE.t(cVarE.f757c - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                cVarE.t(cVarE.f757c - 1);
                Object obj4 = aVar3.f11935b;
                kotlin.jvm.internal.l.d(obj4);
                int i14 = aVar3.f11937d;
                G<Object> g12 = aVar3.f11936c;
                if (g12 != null) {
                    long[] jArr3 = g12.f3520a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i15 = 0;
                        while (true) {
                            long j12 = jArr3[i15];
                            boolean z11 = z10;
                            obj2 = obj3;
                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i16 = 8 - ((~(i15 - length)) >>> 31);
                                int i17 = 0;
                                while (i17 < i16) {
                                    if ((j12 & 255) < 128) {
                                        i10 = i17;
                                        int i18 = (i15 << 3) + i10;
                                        jArr2 = jArr3;
                                        Object obj5 = g12.f3521b[i18];
                                        j10 = j12;
                                        boolean z12 = g12.f3522c[i18] != i14 ? z11 : false;
                                        if (z12) {
                                            aVar3.c(obj4, obj5);
                                        }
                                        if (z12) {
                                            g12.g(i18);
                                        }
                                    } else {
                                        i10 = i17;
                                        jArr2 = jArr3;
                                        j10 = j12;
                                    }
                                    j12 = j10 >> 8;
                                    i17 = i10 + 1;
                                    jArr3 = jArr2;
                                }
                                jArr = jArr3;
                                if (i16 != 8) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                            }
                            if (i15 == length) {
                                break;
                            }
                            i15++;
                            z10 = z11;
                            obj3 = obj2;
                            jArr3 = jArr;
                        }
                        obj = obj2;
                    } else {
                        obj = obj3;
                    }
                } else {
                    obj = obj3;
                }
                aVar3.f11935b = obj;
                aVar3.f11936c = g10;
                aVar3.f11937d = i13;
                this.f11932i = aVar4;
                this.f11933j = j11;
            } catch (Throwable th7) {
                th = th7;
                cVarE.t(cVarE.f757c - 1);
                throw th;
            }
        } catch (Throwable th8) {
            this.f11932i = aVar4;
            this.f11933j = j11;
            throw th8;
        }
    }

    public final void d() {
        N n10 = this.f11927d;
        n.e(n.f11906a);
        synchronized (n.f11908c) {
            n.f11913h = p042bi.v.v0(n10, (Collection) n.f11913h);
            Unit unit = Unit.f62964a;
        }
        this.f11931h = new C1443o3(n10, 1);
    }
}
