package p253M0;

import ai.C8531h;
import bi.C10083v;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p022B0.C0215f;
import p048C4.C0558f;
import p108F.C1180G;
import p108F.C1184K;
import p108F.C1185L;
import p108F.C1195W;
import p111F2.C1236a;
import p150H.C1787a;
import p170I.C2067N;
import p196J4.C2756o3;
import p786o1.C21025s0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25535K0;
import p984z0.C25538M;
import p984z0.C25628v;
import p984z0.InterfaceC25540N;
import p984z0.InterfaceC25542O;

/* JADX INFO: renamed from: M0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3587t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC21222a<Unit>, Unit> f12064a;

    /* JADX INFO: renamed from: c */
    public boolean f12066c;

    /* JADX INFO: renamed from: h */
    public C2756o3 f12071h;

    /* JADX INFO: renamed from: i */
    public a f12072i;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<Object> f12065b = new AtomicReference<>(null);

    /* JADX INFO: renamed from: d */
    public final C2067N f12067d = new C2067N(this, 1);

    /* JADX INFO: renamed from: e */
    public final C3586s f12068e = new C3586s(this, 0);

    /* JADX INFO: renamed from: f */
    public final C0212c<a> f12069f = new C0212c<>(0, new a[16]);

    /* JADX INFO: renamed from: g */
    public final Object f12070g = new Object();

    /* JADX INFO: renamed from: j */
    public long f12073j = -1;

    /* JADX INFO: renamed from: M0.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21233l<Object, Unit> f12074a;

        /* JADX INFO: renamed from: b */
        public Object f12075b;

        /* JADX INFO: renamed from: c */
        public C1180G<Object> f12076c;

        /* JADX INFO: renamed from: j */
        public boolean f12083j;

        /* JADX INFO: renamed from: k */
        public int f12084k;

        /* JADX INFO: renamed from: d */
        public int f12077d = -1;

        /* JADX INFO: renamed from: e */
        public final C1184K<Object, Object> f12078e = C1195W.m2076b();

        /* JADX INFO: renamed from: f */
        public final C1184K<Object, C1180G<Object>> f12079f = new C1184K<>((Object) null);

        /* JADX INFO: renamed from: g */
        public final C1185L<Object> f12080g = new C1185L<>((Object) null);

        /* JADX INFO: renamed from: h */
        public final C0212c<InterfaceC25540N<?>> f12081h = new C0212c<>(0, new InterfaceC25540N[16]);

        /* JADX INFO: renamed from: i */
        public final C25983a f12082i = new C25983a();

        /* JADX INFO: renamed from: l */
        public final C1184K<Object, Object> f12085l = C1195W.m2076b();

        /* JADX INFO: renamed from: m */
        public final HashMap<InterfaceC25540N<?>, Object> f12086m = new HashMap<>();

        /* JADX INFO: renamed from: M0.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25983a implements InterfaceC25542O {
            public C25983a() {
            }

            @Override // p984z0.InterfaceC25542O
            /* JADX INFO: renamed from: a */
            public final void mo5569a() {
                a.this.f12084k--;
            }

            @Override // p984z0.InterfaceC25542O
            public final void start() {
                a.this.f12084k++;
            }
        }

        public a(InterfaceC21233l<Object, Unit> interfaceC21233l) {
            this.f12074a = interfaceC21233l;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17561. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        /* JADX INFO: renamed from: a */
        public final boolean m5565a(java.util.Set<? extends java.lang.Object> r46) {
            /*
                Method dump skipped, instruction units count: 1756
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p253M0.C3587t.a.m5565a(java.util.Set):boolean");
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
        /* JADX INFO: renamed from: b */
        public final void m5566b(Object obj, int i10, Object obj2, C1180G<Object> c1180g) {
            int i11;
            if (this.f12084k > 0) {
                return;
            }
            int iM2020e = c1180g.m2020e(obj);
            if (iM2020e < 0) {
                iM2020e = ~iM2020e;
                i11 = -1;
            } else {
                i11 = c1180g.f3532c[iM2020e];
            }
            c1180g.f3531b[iM2020e] = obj;
            c1180g.f3532c[iM2020e] = i10;
            if ((obj instanceof InterfaceC25540N) && i11 != i10) {
                C25538M.a aVarMo31700t = ((InterfaceC25540N) obj).mo31700t();
                this.f12086m.put(obj, aVarMo31700t.f87809f);
                C1180G c1180g2 = aVarMo31700t.f87808e;
                C1184K<Object, Object> c1184k = this.f12085l;
                C0215f.m423c(c1184k, obj);
                Object[] objArr = c1180g2.f3531b;
                long[] jArr = c1180g2.f3530a;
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
                                    InterfaceC3590w interfaceC3590w = (InterfaceC3590w) objArr[(i12 << 3) + i14];
                                    if (interfaceC3590w instanceof AbstractC3591x) {
                                        ((AbstractC3591x) interfaceC3590w).m5576j(2);
                                    }
                                    C0215f.m421a(c1184k, interfaceC3590w, obj);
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
                if (obj instanceof AbstractC3591x) {
                    ((AbstractC3591x) obj).m5576j(2);
                }
                C0215f.m421a(this.f12078e, obj, obj2);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m5567c(Object obj, Object obj2) {
            C1184K<Object, Object> c1184k = this.f12078e;
            C0215f.m422b(c1184k, obj2, obj);
            if (!(obj2 instanceof InterfaceC25540N) || c1184k.m2070b(obj2)) {
                return;
            }
            C0215f.m423c(this.f12085l, obj2);
            this.f12086m.remove(obj2);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        /* JADX INFO: renamed from: d */
        public final void m5568d(C21025s0 c21025s0) {
            long[] jArr;
            long[] jArr2;
            long j10;
            char c10;
            long j11;
            int i10;
            C1184K<Object, C1180G<Object>> c1184k = this.f12079f;
            long[] jArr3 = c1184k.f3557a;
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
                            Object obj = c1184k.f3558b[i15];
                            j11 = j13;
                            C1180G c1180g = (C1180G) c1184k.f3559c[i15];
                            Boolean bool = (Boolean) c21025s0.invoke(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = c1180g.f3531b;
                                int[] iArr = c1180g.f3532c;
                                long[] jArr4 = c1180g.f3530a;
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
                                                    m5567c(obj, obj2);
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
                                c1184k.m2045l(i15);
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
    public C3587t(InterfaceC21233l<? super InterfaceC21222a<Unit>, Unit> interfaceC21233l) {
        this.f12064a = interfaceC21233l;
    }

    /* JADX INFO: renamed from: a */
    public final void m5561a() {
        synchronized (this.f12070g) {
            try {
                C0212c<a> c0212c = this.f12069f;
                a[] aVarArr = c0212c.f732a;
                int i10 = c0212c.f734c;
                for (int i11 = 0; i11 < i10; i11++) {
                    a aVar = aVarArr[i11];
                    aVar.f12078e.m2040g();
                    aVar.f12079f.m2040g();
                    aVar.f12085l.m2040g();
                    aVar.f12086m.clear();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5562b() {
        boolean z10;
        Set<? extends Object> set;
        synchronized (this.f12070g) {
            z10 = this.f12066c;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            AtomicReference<Object> atomicReference = this.f12065b;
            Object obj = atomicReference.get();
            Set<? extends Object> set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C25628v.m31961b("Unexpected notification");
                        throw new C8531h();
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
            synchronized (this.f12070g) {
                try {
                    C0212c<a> c0212c = this.f12069f;
                    a[] aVarArr = c0212c.f732a;
                    int i10 = c0212c.f734c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        z11 = aVarArr[i11].m5565a(set2) || z11;
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    /* JADX INFO: renamed from: c */
    public final <T> void m5563c(T t9, InterfaceC21233l<? super T, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a) {
        a aVar;
        a aVar2;
        boolean z10;
        C1180G<Object> c1180g;
        AbstractC3574g c3566a;
        Object obj;
        Object obj2;
        long[] jArr;
        int i10;
        long[] jArr2;
        long j10;
        synchronized (this.f12070g) {
            C0212c<a> c0212c = this.f12069f;
            a[] aVarArr = c0212c.f732a;
            int i11 = c0212c.f734c;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    aVar = null;
                    break;
                }
                aVar = aVarArr[i12];
                if (aVar.f12074a == interfaceC21233l) {
                    break;
                } else {
                    i12++;
                }
            }
            aVar2 = aVar;
            z10 = true;
            if (aVar2 == null) {
                C19981l.m26523e(interfaceC21233l, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                C19968J.m26506d(1, interfaceC21233l);
                aVar2 = new a(interfaceC21233l);
                c0212c.m403e(aVar2);
            }
        }
        a aVar3 = this.f12072i;
        long j11 = this.f12073j;
        if (j11 != -1 && j11 != C1236a.m2153e()) {
            StringBuilder sbM3021g = C1787a.m3021g(j11, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbM3021g.append(C1236a.m2153e());
            sbM3021g.append(", name=");
            sbM3021g.append(Thread.currentThread().getName());
            sbM3021g.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            C25535K0.m31694a(sbM3021g.toString());
        }
        try {
            this.f12072i = aVar2;
            this.f12073j = C1236a.m2153e();
            C3586s c3586s = this.f12068e;
            Object obj3 = aVar2.f12075b;
            C1180G<Object> c1180g2 = aVar2.f12076c;
            int i13 = aVar2.f12077d;
            aVar2.f12075b = t9;
            aVar2.f12076c = aVar2.f12079f.m2072d(t9);
            if (aVar2.f12077d == -1) {
                aVar2.f12077d = Long.hashCode(C3581n.m5537j().mo5487g());
            }
            a.C25983a c25983a = aVar2.f12082i;
            C0212c c0212cM1090e = C0558f.m1090e();
            try {
                c0212cM1090e.m403e(c25983a);
                if (c3586s == null) {
                    interfaceC21222a.invoke();
                    c1180g = c1180g2;
                } else {
                    AbstractC3574g abstractC3574gM3087a = C3581n.f12047b.m3087a();
                    if (abstractC3574gM3087a instanceof C3566A) {
                        c1180g = c1180g2;
                        if (((C3566A) abstractC3574gM3087a).f11995t == C1236a.m2153e()) {
                            InterfaceC21233l<Object, Unit> interfaceC21233l2 = ((C3566A) abstractC3574gM3087a).f11993r;
                            InterfaceC21233l<Object, Unit> interfaceC21233l3 = ((C3566A) abstractC3574gM3087a).f11994s;
                            try {
                                ((C3566A) abstractC3574gM3087a).f11993r = C3581n.m5538k(c3586s, interfaceC21233l2, true);
                                ((C3566A) abstractC3574gM3087a).f11994s = interfaceC21233l3;
                                interfaceC21222a.invoke();
                                ((C3566A) abstractC3574gM3087a).f11993r = interfaceC21233l2;
                                ((C3566A) abstractC3574gM3087a).f11994s = interfaceC21233l3;
                            } catch (Throwable th2) {
                                ((C3566A) abstractC3574gM3087a).f11993r = interfaceC21233l2;
                                ((C3566A) abstractC3574gM3087a).f11994s = interfaceC21233l3;
                                throw th2;
                            }
                        }
                    } else {
                        c1180g = c1180g2;
                    }
                    if (abstractC3574gM3087a == null || (abstractC3574gM3087a instanceof C3569b)) {
                        c3566a = new C3566A(abstractC3574gM3087a instanceof C3569b ? (C3569b) abstractC3574gM3087a : null, c3586s, null, true, false);
                    } else {
                        c3566a = abstractC3574gM3087a.mo5497u(c3586s);
                    }
                    try {
                        AbstractC3574g abstractC3574gM5509j = c3566a.m5509j();
                        try {
                            interfaceC21222a.invoke();
                            AbstractC3574g.m5507q(abstractC3574gM5509j);
                            c3566a.mo5483c();
                        } catch (Throwable th3) {
                            try {
                                AbstractC3574g.m5507q(abstractC3574gM5509j);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    c3566a.mo5483c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    c0212cM1090e.m412t(c0212cM1090e.f734c - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                c0212cM1090e.m412t(c0212cM1090e.f734c - 1);
                Object obj4 = aVar2.f12075b;
                C19981l.m26522d(obj4);
                int i14 = aVar2.f12077d;
                C1180G<Object> c1180g3 = aVar2.f12076c;
                if (c1180g3 != null) {
                    long[] jArr3 = c1180g3.f3530a;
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
                                        Object obj5 = c1180g3.f3531b[i18];
                                        j10 = j12;
                                        boolean z12 = c1180g3.f3532c[i18] != i14 ? z11 : false;
                                        if (z12) {
                                            aVar2.m5567c(obj4, obj5);
                                        }
                                        if (z12) {
                                            c1180g3.m2022g(i18);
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
                aVar2.f12075b = obj;
                aVar2.f12076c = c1180g;
                aVar2.f12077d = i13;
                this.f12072i = aVar3;
                this.f12073j = j11;
            } catch (Throwable th7) {
                th = th7;
                c0212cM1090e.m412t(c0212cM1090e.f734c - 1);
                throw th;
            }
        } catch (Throwable th8) {
            this.f12072i = aVar3;
            this.f12073j = j11;
            throw th8;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5564d() {
        C2067N c2067n = this.f12067d;
        C3581n.m5532e(C3581n.f12046a);
        synchronized (C3581n.f12048c) {
            C3581n.f12053h = C10083v.m14466v0(c2067n, (Collection) C3581n.f12053h);
            Unit unit = Unit.f64582a;
        }
        this.f12071h = new C2756o3(c2067n, 1);
    }
}
