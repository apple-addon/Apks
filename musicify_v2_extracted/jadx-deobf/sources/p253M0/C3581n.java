package p253M0;

import bi.C10085x;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p022B0.C0214e;
import p035Bd.C0353b;
import p064Ck.C0661I;
import p064Ck.C0662J;
import p108F.C1185L;
import p151H0.C1845a;
import p151H0.C1860p;
import p151H0.C1864t;
import p170I.C2112g1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: M0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3581n {

    /* JADX INFO: renamed from: a */
    public static final C0662J f12046a = new C0662J(1);

    /* JADX INFO: renamed from: b */
    public static final C1860p<AbstractC3574g> f12047b = new C1860p<>();

    /* JADX INFO: renamed from: c */
    public static final Object f12048c = new Object();

    /* JADX INFO: renamed from: d */
    public static C3579l f12049d;

    /* JADX INFO: renamed from: e */
    public static long f12050e;

    /* JADX INFO: renamed from: f */
    public static final C3577j f12051f;

    /* JADX INFO: renamed from: g */
    public static final C0353b f12052g;

    /* JADX INFO: renamed from: h */
    public static Object f12053h;

    /* JADX INFO: renamed from: i */
    public static Object f12054i;

    /* JADX INFO: renamed from: j */
    public static final C3568a f12055j;

    /* JADX INFO: renamed from: k */
    public static final C1845a f12056k;

    /* JADX WARN: Type inference failed for: r5v3, types: [int[], java.io.Serializable] */
    static {
        C3579l c3579l = C3579l.f12032e;
        f12049d = c3579l;
        long j10 = 1;
        f12050e = j10 + j10;
        C3577j c3577j = new C3577j();
        c3577j.f12027b = new long[16];
        c3577j.f12028c = new int[16];
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        c3577j.f12029d = iArr;
        f12051f = c3577j;
        C0353b c0353b = new C0353b();
        c0353b.f1221c = new int[16];
        c0353b.f1222d = new C1864t[16];
        f12052g = c0353b;
        C10085x c10085x = C10085x.f36819a;
        f12053h = c10085x;
        f12054i = c10085x;
        long j11 = f12050e;
        f12050e = j10 + j11;
        C3568a c3568a = new C3568a(j11, c3579l, null, new C2112g1(1));
        f12049d = f12049d.m5527q(c3568a.f12021b);
        f12055j = c3568a;
        f12056k = new C1845a(0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m5528a() {
        m5532e(f12046a);
    }

    /* JADX INFO: renamed from: b */
    public static final HashMap m5529b(long j10, C3569b c3569b, C3579l c3579l) {
        long[] jArr;
        C3579l c3579l2;
        long[] jArr2;
        int i10;
        int i11;
        AbstractC3592y abstractC3592yM5546s;
        C1185L<InterfaceC3590w> c1185lMo5499x = c3569b.mo5499x();
        if (c1185lMo5499x != null) {
            long jMo5487g = c3569b.mo5487g();
            C3579l c3579lM5526g = c3569b.mo5484d().m5527q(jMo5487g).m5526g(c3569b.f12010j);
            Object[] objArr = c1185lMo5499x.f3565b;
            long[] jArr3 = c1185lMo5499x.f3564a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i12 = 0;
                HashMap map = null;
                while (true) {
                    long j11 = jArr3[i12];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j11 & 255) < 128) {
                                InterfaceC3590w interfaceC3590w = (InterfaceC3590w) objArr[(i12 << 3) + i15];
                                AbstractC3592y abstractC3592yMo5552L = interfaceC3590w.mo5552L();
                                jArr2 = jArr3;
                                i10 = i13;
                                i11 = i15;
                                AbstractC3592y abstractC3592yM5546s2 = m5546s(abstractC3592yMo5552L, j10, c3579l);
                                if (abstractC3592yM5546s2 != null && (abstractC3592yM5546s = m5546s(abstractC3592yMo5552L, jMo5487g, c3579lM5526g)) != null && !abstractC3592yM5546s2.equals(abstractC3592yM5546s)) {
                                    AbstractC3592y abstractC3592yM5546s3 = m5546s(abstractC3592yMo5552L, jMo5487g, c3569b.mo5484d());
                                    if (abstractC3592yM5546s3 == null) {
                                        m5545r();
                                        throw null;
                                    }
                                    AbstractC3592y abstractC3592yMo5574u = interfaceC3590w.mo5574u(abstractC3592yM5546s, abstractC3592yM5546s2, abstractC3592yM5546s3);
                                    if (abstractC3592yMo5574u == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(abstractC3592yM5546s2, abstractC3592yMo5574u);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i10 = i13;
                                i11 = i15;
                            }
                            j11 >>= i10;
                            i15 = i11 + 1;
                            i13 = i10;
                            jArr3 = jArr2;
                            c3579lM5526g = c3579lM5526g;
                        }
                        jArr = jArr3;
                        c3579l2 = c3579lM5526g;
                        if (i14 != i13) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        c3579l2 = c3579lM5526g;
                    }
                    if (i12 == length) {
                        return map;
                    }
                    i12++;
                    jArr3 = jArr;
                    c3579lM5526g = c3579l2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m5530c(AbstractC3574g abstractC3574g) {
        long j10;
        if (f12049d.m5525f(abstractC3574g.mo5487g())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: snapshotId=");
        sb2.append(abstractC3574g.mo5487g());
        sb2.append(", disposed=");
        sb2.append(abstractC3574g.f12022c);
        sb2.append(", applied=");
        C3569b c3569b = abstractC3574g instanceof C3569b ? (C3569b) abstractC3574g : null;
        sb2.append(c3569b != null ? Boolean.valueOf(c3569b.f12013m) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (f12048c) {
            C3577j c3577j = f12051f;
            j10 = c3577j.f12026a > 0 ? c3577j.f12027b[0] : -1L;
        }
        sb2.append(j10);
        throw new IllegalStateException(sb2.toString().toString());
    }

    /* JADX INFO: renamed from: d */
    public static final C3579l m5531d(C3579l c3579l, long j10, long j11) {
        while (C19981l.m26527i(j10, j11) < 0) {
            c3579l = c3579l.m5527q(j10);
            j10 += (long) 1;
        }
        return c3579l;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[Catch: all -> 0x008a, LOOP:1: B:31:0x005a->B:43:0x0093, LOOP_END, TryCatch #1 {all -> 0x008a, blocks: (B:26:0x004b, B:28:0x0050, B:31:0x005a, B:33:0x006a, B:35:0x0076, B:37:0x007f, B:40:0x008c, B:43:0x0093, B:44:0x0095), top: B:53:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0095 A[EDGE_INSN: B:59:0x0095->B:44:0x0095 BREAK  A[LOOP:1: B:31:0x005a->B:43:0x0093], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: e */
    public static final <T> T m5532e(InterfaceC21233l<? super C3579l, ? extends T> interfaceC21233l) {
        C1185L<InterfaceC3590w> c1185l;
        T t9;
        C3568a c3568a = f12055j;
        synchronized (f12048c) {
            try {
                c1185l = c3568a.f12008h;
                if (c1185l != null) {
                    f12056k.addAndGet(1);
                }
                t9 = (T) m5549v(c3568a, interfaceC21233l);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1185l != null) {
            try {
                ?? r10 = f12053h;
                int size = ((Collection) r10).size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((InterfaceC21237p) r10.get(i10)).invoke(new C0214e(c1185l), c3568a);
                }
                f12056k.addAndGet(-1);
            } catch (Throwable th3) {
                f12056k.addAndGet(-1);
                throw th3;
            }
        }
        synchronized (f12048c) {
            try {
                m5533f();
                if (c1185l != null) {
                    Object[] objArr = c1185l.f3565b;
                    long[] jArr = c1185l.f3564a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j10 = jArr[i11];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((255 & j10) < 128) {
                                        m5544q((InterfaceC3590w) objArr[(i11 << 3) + i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                }
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t9;
    }

    /* JADX INFO: renamed from: f */
    public static final void m5533f() {
        C0353b c0353b = f12052g;
        int i10 = c0353b.f1220b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            C1864t c1864t = ((C1864t[]) c0353b.f1222d)[i11];
            Object obj = c1864t != null ? c1864t.get() : null;
            if (obj != null && m5543p((InterfaceC3590w) obj)) {
                if (i12 != i11) {
                    ((C1864t[]) c0353b.f1222d)[i12] = c1864t;
                    int[] iArr = (int[]) c0353b.f1221c;
                    iArr[i12] = iArr[i11];
                }
                i12++;
            }
            i11++;
        }
        for (int i13 = i12; i13 < i10; i13++) {
            ((C1864t[]) c0353b.f1222d)[i13] = null;
            ((int[]) c0353b.f1221c)[i13] = 0;
        }
        if (i12 != i10) {
            c0353b.f1220b = i12;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC3574g m5534g(AbstractC3574g abstractC3574g, InterfaceC21233l<Object, Unit> interfaceC21233l, boolean z10) {
        boolean z11 = abstractC3574g instanceof C3569b;
        if (z11 || abstractC3574g == null) {
            return new C3566A(z11 ? (C3569b) abstractC3574g : null, interfaceC21233l, null, false, z10);
        }
        return new C3567B(abstractC3574g, interfaceC21233l, false, z10);
    }

    /* JADX INFO: renamed from: h */
    public static final <T extends AbstractC3592y> T m5535h(T t9) {
        T t10;
        AbstractC3574g abstractC3574gM5537j = m5537j();
        T t11 = (T) m5546s(t9, abstractC3574gM5537j.mo5487g(), abstractC3574gM5537j.mo5484d());
        if (t11 != null) {
            return t11;
        }
        synchronized (f12048c) {
            AbstractC3574g abstractC3574gM5537j2 = m5537j();
            t10 = (T) m5546s(t9, abstractC3574gM5537j2.mo5487g(), abstractC3574gM5537j2.mo5484d());
        }
        if (t10 != null) {
            return t10;
        }
        m5545r();
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public static final <T extends AbstractC3592y> T m5536i(T t9, AbstractC3574g abstractC3574g) {
        T t10;
        T t11 = (T) m5546s(t9, abstractC3574g.mo5487g(), abstractC3574g.mo5484d());
        if (t11 != null) {
            return t11;
        }
        synchronized (f12048c) {
            t10 = (T) m5546s(t9, abstractC3574g.mo5487g(), abstractC3574g.mo5484d());
        }
        if (t10 != null) {
            return t10;
        }
        m5545r();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC3574g m5537j() {
        AbstractC3574g abstractC3574gM3087a = f12047b.m3087a();
        return abstractC3574gM3087a == null ? f12055j : abstractC3574gM3087a;
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC21233l<Object, Unit> m5538k(InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2, boolean z10) {
        if (!z10) {
            interfaceC21233l2 = null;
        }
        if (interfaceC21233l == null || interfaceC21233l2 == null || interfaceC21233l == interfaceC21233l2) {
            return interfaceC21233l == null ? interfaceC21233l2 : interfaceC21233l;
        }
        return new C0661I(interfaceC21233l, 1, interfaceC21233l2);
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC21233l<Object, Unit> m5539l(InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2) {
        if (interfaceC21233l == null || interfaceC21233l2 == null || interfaceC21233l == interfaceC21233l2) {
            return interfaceC21233l == null ? interfaceC21233l2 : interfaceC21233l;
        }
        return new C3580m(interfaceC21233l, 0, interfaceC21233l2);
    }

    /* JADX INFO: renamed from: m */
    public static final <T extends AbstractC3592y> T m5540m(T t9, InterfaceC3590w interfaceC3590w) {
        long j10 = f12050e;
        C3577j c3577j = f12051f;
        if (c3577j.f12026a > 0) {
            j10 = c3577j.f12027b[0];
        }
        long j11 = j10 - ((long) 1);
        C3579l c3579l = C3579l.f12032e;
        T t10 = null;
        AbstractC3592y abstractC3592y = null;
        for (AbstractC3592y abstractC3592yMo5552L = interfaceC3590w.mo5552L(); abstractC3592yMo5552L != null; abstractC3592yMo5552L = abstractC3592yMo5552L.f12097b) {
            long j12 = abstractC3592yMo5552L.f12096a;
            if (j12 != 0) {
                if (j12 != 0 && C19981l.m26527i(j12, j11) <= 0 && !c3579l.m5525f(j12)) {
                    if (abstractC3592y != null) {
                        if (C19981l.m26527i(abstractC3592yMo5552L.f12096a, abstractC3592y.f12096a) >= 0) {
                            t10 = (T) abstractC3592y;
                            break;
                        }
                        break;
                    }
                    abstractC3592y = abstractC3592yMo5552L;
                }
            }
            t10 = (T) abstractC3592yMo5552L;
            break;
        }
        if (t10 != null) {
            t10.f12096a = Long.MAX_VALUE;
            return t10;
        }
        T t11 = (T) t9.mo5573c(Long.MAX_VALUE);
        t11.f12097b = interfaceC3590w.mo5552L();
        interfaceC3590w.mo5553d(t11);
        return t11;
    }

    /* JADX INFO: renamed from: n */
    public static final void m5541n(AbstractC3574g abstractC3574g, InterfaceC3590w interfaceC3590w) {
        abstractC3574g.mo5496t(abstractC3574g.mo5488h() + 1);
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5489i = abstractC3574g.mo5489i();
        if (interfaceC21233lMo5489i != null) {
            interfaceC21233lMo5489i.invoke(interfaceC3590w);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC3592y m5542o(AbstractC3592y abstractC3592y, AbstractC3591x abstractC3591x, AbstractC3574g abstractC3574g, AbstractC3592y abstractC3592y2) {
        AbstractC3592y abstractC3592yM5540m;
        if (abstractC3574g.mo5486f()) {
            abstractC3574g.mo5493n(abstractC3591x);
        }
        long jMo5487g = abstractC3574g.mo5487g();
        if (abstractC3592y2.f12096a == jMo5487g) {
            return abstractC3592y2;
        }
        synchronized (f12048c) {
            abstractC3592yM5540m = m5540m(abstractC3592y, abstractC3591x);
        }
        abstractC3592yM5540m.f12096a = jMo5487g;
        if (abstractC3592y2.f12096a != 1) {
            abstractC3574g.mo5493n(abstractC3591x);
        }
        return abstractC3592yM5540m;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m5543p(InterfaceC3590w interfaceC3590w) {
        AbstractC3592y abstractC3592y;
        long j10 = f12050e;
        C3577j c3577j = f12051f;
        if (c3577j.f12026a > 0) {
            j10 = c3577j.f12027b[0];
        }
        AbstractC3592y abstractC3592y2 = null;
        AbstractC3592y abstractC3592yMo5552L = null;
        int i10 = 0;
        for (AbstractC3592y abstractC3592yMo5552L2 = interfaceC3590w.mo5552L(); abstractC3592yMo5552L2 != null; abstractC3592yMo5552L2 = abstractC3592yMo5552L2.f12097b) {
            long j11 = abstractC3592yMo5552L2.f12096a;
            if (j11 != 0) {
                if (C19981l.m26527i(j11, j10) >= 0) {
                    i10++;
                } else if (abstractC3592y2 == null) {
                    i10++;
                    abstractC3592y2 = abstractC3592yMo5552L2;
                } else {
                    if (C19981l.m26527i(abstractC3592yMo5552L2.f12096a, abstractC3592y2.f12096a) < 0) {
                        abstractC3592y = abstractC3592y2;
                        abstractC3592y2 = abstractC3592yMo5552L2;
                    } else {
                        abstractC3592y = abstractC3592yMo5552L2;
                    }
                    if (abstractC3592yMo5552L == null) {
                        abstractC3592yMo5552L = interfaceC3590w.mo5552L();
                        AbstractC3592y abstractC3592y3 = abstractC3592yMo5552L;
                        while (true) {
                            if (abstractC3592yMo5552L == null) {
                                abstractC3592yMo5552L = abstractC3592y3;
                                break;
                            }
                            if (C19981l.m26527i(abstractC3592yMo5552L.f12096a, j10) >= 0) {
                                break;
                            }
                            if (C19981l.m26527i(abstractC3592y3.f12096a, abstractC3592yMo5552L.f12096a) < 0) {
                                abstractC3592y3 = abstractC3592yMo5552L;
                            }
                            abstractC3592yMo5552L = abstractC3592yMo5552L.f12097b;
                        }
                    }
                    abstractC3592y2.f12096a = 0L;
                    abstractC3592y2.mo5571a(abstractC3592yMo5552L);
                    abstractC3592y2 = abstractC3592y;
                }
            }
        }
        return i10 > 1;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [int[], java.io.Serializable] */
    /* JADX INFO: renamed from: q */
    public static final void m5544q(InterfaceC3590w interfaceC3590w) {
        if (m5543p(interfaceC3590w)) {
            C0353b c0353b = f12052g;
            int i10 = c0353b.f1220b;
            int iIdentityHashCode = System.identityHashCode(interfaceC3590w);
            int i11 = -1;
            if (i10 > 0) {
                int i12 = c0353b.f1220b - 1;
                int i13 = 0;
                while (true) {
                    if (i13 > i12) {
                        i11 = -(i13 + 1);
                        break;
                    }
                    int i14 = (i13 + i12) >>> 1;
                    int i15 = ((int[]) c0353b.f1221c)[i14];
                    if (i15 < iIdentityHashCode) {
                        i13 = i14 + 1;
                    } else if (i15 > iIdentityHashCode) {
                        i12 = i14 - 1;
                    } else {
                        C1864t c1864t = ((C1864t[]) c0353b.f1222d)[i14];
                        if (interfaceC3590w == (c1864t != null ? c1864t.get() : null)) {
                            i11 = i14;
                            break;
                        }
                        int i16 = i14 - 1;
                        while (true) {
                            if (-1 >= i16 || ((int[]) c0353b.f1221c)[i16] != iIdentityHashCode) {
                                i14++;
                                int i17 = c0353b.f1220b;
                                while (true) {
                                    if (i14 >= i17) {
                                        i11 = -(c0353b.f1220b + 1);
                                        break;
                                    }
                                    if (((int[]) c0353b.f1221c)[i14] != iIdentityHashCode) {
                                        i11 = -(i14 + 1);
                                        break;
                                    }
                                    C1864t c1864t2 = ((C1864t[]) c0353b.f1222d)[i14];
                                    if ((c1864t2 != null ? c1864t2.get() : null) == interfaceC3590w) {
                                        i11 = i14;
                                        break;
                                    }
                                    i14++;
                                }
                            } else {
                                C1864t c1864t3 = ((C1864t[]) c0353b.f1222d)[i16];
                                if ((c1864t3 != null ? c1864t3.get() : null) == interfaceC3590w) {
                                    i11 = i16;
                                    break;
                                }
                                i16--;
                            }
                        }
                    }
                }
                if (i11 >= 0) {
                    return;
                }
            }
            int i18 = -(i11 + 1);
            C1864t[] c1864tArr = (C1864t[]) c0353b.f1222d;
            int length = c1864tArr.length;
            if (i10 == length) {
                int i19 = length * 2;
                C1864t[] c1864tArr2 = new C1864t[i19];
                ?? r10 = new int[i19];
                int i20 = i18 + 1;
                System.arraycopy(c1864tArr, i18, c1864tArr2, i20, i10 - i18);
                System.arraycopy((C1864t[]) c0353b.f1222d, 0, c1864tArr2, 0, i18);
                C20236f0.m26724f(i20, i18, i10, (int[]) c0353b.f1221c, r10);
                C20236f0.m26729k(0, i18, 6, (int[]) c0353b.f1221c, r10);
                c0353b.f1222d = c1864tArr2;
                c0353b.f1221c = r10;
            } else {
                int i21 = i18 + 1;
                System.arraycopy(c1864tArr, i18, c1864tArr, i21, i10 - i18);
                int[] iArr = (int[]) c0353b.f1221c;
                C20236f0.m26724f(i21, i18, i10, iArr, iArr);
            }
            ((C1864t[]) c0353b.f1222d)[i18] = new C1864t(interfaceC3590w);
            ((int[]) c0353b.f1221c)[i18] = iIdentityHashCode;
            c0353b.f1220b++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m5545r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: renamed from: s */
    public static final <T extends AbstractC3592y> T m5546s(T t9, long j10, C3579l c3579l) {
        T t10 = null;
        while (t9 != null) {
            long j11 = t9.f12096a;
            if (j11 != 0 && C19981l.m26527i(j11, j10) <= 0 && !c3579l.m5525f(j11) && (t10 == null || C19981l.m26527i(t10.f12096a, t9.f12096a) < 0)) {
                t10 = t9;
            }
            t9 = (T) t9.f12097b;
        }
        if (t10 != null) {
            return t10;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static final <T extends AbstractC3592y> T m5547t(T t9, InterfaceC3590w interfaceC3590w) {
        T t10;
        AbstractC3574g abstractC3574gM5537j = m5537j();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5537j.mo5485e();
        if (interfaceC21233lMo5485e != null) {
            interfaceC21233lMo5485e.invoke(interfaceC3590w);
        }
        T t11 = (T) m5546s(t9, abstractC3574gM5537j.mo5487g(), abstractC3574gM5537j.mo5484d());
        if (t11 != null) {
            return t11;
        }
        synchronized (f12048c) {
            AbstractC3574g abstractC3574gM5537j2 = m5537j();
            AbstractC3592y abstractC3592yMo5552L = interfaceC3590w.mo5552L();
            C19981l.m26523e(abstractC3592yMo5552L, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t10 = (T) m5546s(abstractC3592yMo5552L, abstractC3574gM5537j2.mo5487g(), abstractC3574gM5537j2.mo5484d());
            if (t10 == null) {
                m5545r();
                throw null;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: u */
    public static final void m5548u(int i10) {
        C3577j c3577j = f12051f;
        int i11 = c3577j.f12029d[i10];
        c3577j.m5517b(i11, c3577j.f12026a - 1);
        c3577j.f12026a--;
        long[] jArr = c3577j.f12027b;
        long j10 = jArr[i11];
        int i12 = i11;
        while (i12 > 0) {
            int i13 = ((i12 + 1) >> 1) - 1;
            if (C19981l.m26527i(jArr[i13], j10) <= 0) {
                break;
            }
            c3577j.m5517b(i13, i12);
            i12 = i13;
        }
        long[] jArr2 = c3577j.f12027b;
        int i14 = c3577j.f12026a >> 1;
        while (i11 < i14) {
            int i15 = (i11 + 1) << 1;
            int i16 = i15 - 1;
            if (i15 < c3577j.f12026a && C19981l.m26527i(jArr2[i15], jArr2[i16]) < 0) {
                if (C19981l.m26527i(jArr2[i15], jArr2[i11]) >= 0) {
                    break;
                }
                c3577j.m5517b(i15, i11);
                i11 = i15;
            } else {
                if (C19981l.m26527i(jArr2[i16], jArr2[i11]) >= 0) {
                    break;
                }
                c3577j.m5517b(i16, i11);
                i11 = i16;
            }
        }
        c3577j.f12029d[i10] = c3577j.f12030e;
        c3577j.f12030e = i10;
    }

    /* JADX INFO: renamed from: v */
    public static final <T> T m5549v(C3568a c3568a, InterfaceC21233l<? super C3579l, ? extends T> interfaceC21233l) {
        long j10 = c3568a.f12021b;
        T tInvoke = interfaceC21233l.invoke(f12049d.m5524e(j10));
        long j11 = f12050e;
        f12050e = ((long) 1) + j11;
        C3579l c3579lM5524e = f12049d.m5524e(j10);
        f12049d = c3579lM5524e;
        c3568a.f12021b = j11;
        c3568a.f12020a = c3579lM5524e;
        c3568a.f12007g = 0;
        c3568a.f12008h = null;
        c3568a.m5510o();
        f12049d = f12049d.m5527q(j11);
        return tInvoke;
    }

    /* JADX INFO: renamed from: w */
    public static final <T extends AbstractC3592y> T m5550w(T t9, InterfaceC3590w interfaceC3590w, AbstractC3574g abstractC3574g) {
        T t10;
        if (abstractC3574g.mo5486f()) {
            abstractC3574g.mo5493n(interfaceC3590w);
        }
        long jMo5487g = abstractC3574g.mo5487g();
        T t11 = (T) m5546s(t9, jMo5487g, abstractC3574g.mo5484d());
        if (t11 == null) {
            m5545r();
            throw null;
        }
        if (t11.f12096a == abstractC3574g.mo5487g()) {
            return t11;
        }
        synchronized (f12048c) {
            t10 = (T) m5546s(interfaceC3590w.mo5552L(), jMo5487g, abstractC3574g.mo5484d());
            if (t10 == null) {
                m5545r();
                throw null;
            }
            if (t10.f12096a != jMo5487g) {
                AbstractC3592y abstractC3592yM5540m = m5540m(t10, interfaceC3590w);
                abstractC3592yM5540m.mo5571a(t10);
                abstractC3592yM5540m.f12096a = abstractC3574g.mo5487g();
                t10 = (T) abstractC3592yM5540m;
            }
        }
        if (t11.f12096a != 1) {
            abstractC3574g.mo5493n(interfaceC3590w);
        }
        return t10;
    }
}
