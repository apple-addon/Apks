package p064Ck;

import ai.C8537n;
import ai.C8541r;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2137p;
import p234L0.C3408a;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p295O1.C4296j;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p355Qj.C4877m0;
import p419U0.C6543c;
import p419U0.C6544d;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p984z0.C25512C0;
import p984z0.C25538M;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0663K<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0704n<T> f2216a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4052G f2217b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC25623t0 f2218c;

    /* JADX INFO: renamed from: d */
    public final float f2219d;

    /* JADX INFO: renamed from: e */
    public final C0678a f2220e;

    /* JADX INFO: renamed from: f */
    public final C0719u0 f2221f;

    /* JADX INFO: renamed from: g */
    public final EnumC0717t0 f2222g;

    /* JADX INFO: renamed from: h */
    public final EnumC4300n f2223h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC21237p<C6544d, C6544d, Boolean> f2224i;

    /* JADX INFO: renamed from: j */
    public final C8348c f2225j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f2226k;

    /* JADX INFO: renamed from: l */
    public final C25538M f2227l;

    /* JADX INFO: renamed from: m */
    public final C25512C0 f2228m;

    /* JADX INFO: renamed from: n */
    public final C25512C0 f2229n;

    /* JADX INFO: renamed from: o */
    public final C25512C0 f2230o;

    /* JADX INFO: renamed from: p */
    public final C25512C0 f2231p;

    /* JADX INFO: renamed from: q */
    public long f2232q;

    /* JADX INFO: renamed from: r */
    public final HashSet<Object> f2233r;

    /* JADX INFO: renamed from: s */
    public final C25512C0 f2234s;

    /* JADX INFO: renamed from: t */
    public final C2098c<C6543c, C2137p> f2235t;

    /* JADX INFO: renamed from: u */
    public final C4877m0 f2236u;

    /* JADX INFO: renamed from: Ck.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2237a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f2238b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f2239c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f2240d;

        static {
            int[] iArr = new int[EnumC4150D0.values().length];
            try {
                iArr[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2237a = iArr;
            int[] iArr2 = new int[EnumC4300n.values().length];
            try {
                iArr2[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f2238b = iArr2;
            int[] iArr3 = new int[C0719u0.a.values().length];
            try {
                iArr3[C0719u0.a.FORWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[C0719u0.a.BACKWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f2239c = iArr3;
            int[] iArr4 = new int[EnumC0717t0.values().length];
            try {
                iArr4[EnumC0717t0.SWAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[EnumC0717t0.INSERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f2240d = iArr4;
        }
    }

    public C0663K(InterfaceC0704n interfaceC0704n, InterfaceC4052G interfaceC4052G, InterfaceC25623t0 interfaceC25623t0, float f10, C0678a c0678a, C0719u0 c0719u0, EnumC0717t0 scrollMoveMode, EnumC4300n enumC4300n, InterfaceC21237p interfaceC21237p, int i10) {
        scrollMoveMode = (i10 & 64) != 0 ? EnumC0717t0.SWAP : scrollMoveMode;
        interfaceC21237p = (i10 & 512) != 0 ? new C0654B(0) : interfaceC21237p;
        C19981l.m26525g(scrollMoveMode, "scrollMoveMode");
        this.f2216a = interfaceC0704n;
        this.f2217b = interfaceC4052G;
        this.f2218c = interfaceC25623t0;
        this.f2219d = f10;
        this.f2220e = c0678a;
        this.f2221f = c0719u0;
        this.f2222g = scrollMoveMode;
        this.f2223h = enumC4300n;
        this.f2224i = interfaceC21237p;
        this.f2225j = C8349d.m10877a();
        this.f2226k = C0558f.m1093h(null);
        this.f2227l = C0558f.m1091f(new C0655C(this, 0));
        this.f2228m = C0558f.m1093h(new C6543c(0L));
        this.f2229n = C0558f.m1093h(new C4296j(0L));
        this.f2230o = C0558f.m1093h(null);
        this.f2231p = C0558f.m1093h(null);
        this.f2232q = 0L;
        this.f2233r = new HashSet<>();
        this.f2234s = C0558f.m1093h(null);
        this.f2235t = new C2098c<>(new C6543c(0L), C2118i1.f6838f, null, 12);
        this.f2236u = C0558f.m1097l(new C0656D(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ff, code lost:
    
        if (r4.getIndex() < r1.getIndex()) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0212, code lost:
    
        if (r4.getIndex() > r1.getIndex()) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0214, code lost:
    
        r0 = p292Nj.C4101g.m6221c(r7.f2217b, null, null, new p064Ck.C0665M(r7, r1, r4, null), 3);
        r13.mo10874b(null);
        r2.f2241a = null;
        r2.f2242b = null;
        r2.f2245e = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x022f, code lost:
    
        if (r0.mo6130L(r2) != r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0235, code lost:
    
        r13.mo10874b(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x023a, code lost:
    
        return kotlin.Unit.f64582a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r1.getIndex() == r9.mo1282u()) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (r1.getIndex() == r8.getIndex()) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
    
        r13.mo10874b(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
    
        return kotlin.Unit.f64582a;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1253a(C0663K c0663k, C0719u0.a aVar, AbstractC18775c abstractC18775c) {
        C0664L c0664l;
        C0663K c0663k2;
        C0719u0.a aVar2;
        C0719u0.a aVar3;
        Object objPrevious;
        InterfaceC0700l interfaceC0700l;
        T next;
        EnumC4150D0 enumC4150D0;
        c0663k.getClass();
        if (abstractC18775c instanceof C0664L) {
            c0664l = (C0664L) abstractC18775c;
            int i10 = c0664l.f2245e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0664l.f2245e = i10 - Integer.MIN_VALUE;
            } else {
                c0664l = new C0664L(c0663k, abstractC18775c);
            }
        } else {
            c0664l = new C0664L(c0663k, abstractC18775c);
        }
        Object obj = c0664l.f2243c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0664l.f2245e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c0664l.f2241a = c0663k;
            c0664l.f2242b = aVar;
            c0664l.f2245e = 1;
            if (c0663k.f2225j.mo10873a(c0664l) != enumC18475a) {
                c0663k2 = c0663k;
                aVar2 = aVar;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            aVar2 = c0664l.f2242b;
            C0663K c0663k3 = c0664l.f2241a;
            C8541r.m11034b(obj);
            c0663k2 = c0663k3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        InterfaceC0700l<T> interfaceC0700lM1256d = c0663k2.m1256d();
        C8348c c8348c = c0663k2.f2225j;
        if (interfaceC0700lM1256d == null) {
            c8348c.mo10874b(null);
            return Unit.f64582a;
        }
        int[] iArr = a.f2239c;
        int i12 = iArr[aVar2.ordinal()];
        InterfaceC0704n<T> interfaceC0704n = c0663k2.f2216a;
        if (i12 == 1) {
            InterfaceC0700l interfaceC0700l2 = (InterfaceC0700l) C10083v.m14457m0(interfaceC0704n.mo1279n0().mo1270h());
            if (interfaceC0700l2 != null) {
            }
            long jM1260h = c0663k2.m1260h(c0663k2.m1257e());
            c0663k2.m1261i(jM1260h);
            long jMo1265d = interfaceC0700lM1256d.mo1265d();
            long jM8816f = C6543c.m8816f((((long) Float.floatToRawIntBits((int) (jMo1265d & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jMo1265d >> 32)) << 32), jM1260h);
            C6544d c6544dM5299d = C3408a.m5299d(jM8816f, C0653A0.m1251c(jM8816f, C4299m.m6495c(interfaceC0700lM1256d.mo1264a())));
            int i13 = a.f2240d[c0663k2.f2222g.ordinal()];
            if (i13 != 1) {
                if (i13 != 2) {
                    throw new C8537n();
                }
                EnumC4150D0 enumC4150D0M1258f = c0663k2.m1258f();
                C19981l.m26525g(enumC4150D0M1258f, "<this>");
                int i14 = C0653A0.a.f2197a[enumC4150D0M1258f.ordinal()];
                if (i14 == 1) {
                    enumC4150D0 = EnumC4150D0.Horizontal;
                } else {
                    if (i14 != 2) {
                        throw new C8537n();
                    }
                    enumC4150D0 = EnumC4150D0.Vertical;
                }
                int i15 = a.f2237a[enumC4150D0.ordinal()];
                if (i15 == 1) {
                    c6544dM5299d = C6544d.m8819b(c6544dM5299d, 0.0f, 0.0f, 5);
                } else {
                    if (i15 != 2) {
                        throw new C8537n();
                    }
                    c6544dM5299d = C6544d.m8819b(c6544dM5299d, Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY, 10);
                }
            }
            C6544d c6544d = c6544dM5299d;
            List<InterfaceC0700l<T>> listMo1271i = interfaceC0704n.mo1279n0().mo1271i(c0663k2.f2220e);
            if (listMo1271i.isEmpty()) {
                listMo1271i = interfaceC0704n.mo1279n0().mo1270h();
            }
            List list = listMo1271i;
            int i16 = C0719u0.a.C25956a.f2416a[aVar2.ordinal()];
            if (i16 == 1) {
                aVar3 = C0719u0.a.FORWARD;
            } else {
                if (i16 != 2) {
                    throw new C8537n();
                }
                aVar3 = C0719u0.a.BACKWARD;
            }
            InterfaceC0700l interfaceC0700lM1255c = m1255c(c0663k2, c6544d, list, aVar3, null, 8);
            if (interfaceC0700lM1255c == null) {
                C0661I c0661i = new C0661I(c0663k2, 0, interfaceC0700lM1256d);
                int i17 = iArr[aVar2.ordinal()];
                if (i17 == 1) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!((Boolean) c0661i.invoke(objPrevious)).booleanValue());
                    interfaceC0700l = (InterfaceC0700l) objPrevious;
                } else {
                    if (i17 != 2) {
                        throw new C8537n();
                    }
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((Boolean) c0661i.invoke(next)).booleanValue());
                    interfaceC0700l = (InterfaceC0700l) next;
                }
                interfaceC0700lM1255c = interfaceC0700l;
            }
            if (interfaceC0700lM1255c == null) {
                c8348c.mo10874b(null);
                return Unit.f64582a;
            }
            int i18 = a.f2239c[aVar2.ordinal()];
            if (i18 != 1) {
                if (i18 != 2) {
                    throw new C8537n();
                }
            }
        } else if (i12 != 2) {
            throw new C8537n();
        }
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
    /* JADX INFO: renamed from: b */
    public static final Object m1254b(C0663K c0663k, InterfaceC0700l interfaceC0700l, InterfaceC0700l interfaceC0700l2, AbstractC18775c abstractC18775c) throws Throwable {
        C0666N c0666n;
        InterfaceC8346a interfaceC8346a;
        InterfaceC0700l interfaceC0700l3;
        InterfaceC0700l interfaceC0700l4;
        C0663K c0663k2;
        C0663K c0663k3;
        InterfaceC0700l interfaceC0700l5;
        InterfaceC8346a interfaceC8346a2;
        InterfaceC0700l interfaceC0700l6;
        ?? r10;
        Throwable th2;
        InterfaceC0700l interfaceC0700l7;
        C4296j c4296j;
        C0667O c0667o;
        InterfaceC21239r interfaceC21239r;
        InterfaceC4052G interfaceC4052G;
        Object data;
        Object data2;
        c0663k.getClass();
        if (abstractC18775c instanceof C0666N) {
            c0666n = (C0666N) abstractC18775c;
            int i10 = c0666n.f2256g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0666n.f2256g = i10 - Integer.MIN_VALUE;
            } else {
                c0666n = new C0666N(c0663k, abstractC18775c);
            }
        } else {
            c0666n = new C0666N(c0663k, abstractC18775c);
        }
        Object obj = c0666n.f2254e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c0666n.f2256g;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    if (interfaceC0700l.getIndex() == interfaceC0700l2.getIndex()) {
                        return Unit.f64582a;
                    }
                    interfaceC8346a = c0663k.f2225j;
                    c0666n.f2250a = c0663k;
                    interfaceC0700l3 = interfaceC0700l;
                    c0666n.f2251b = interfaceC0700l3;
                    interfaceC0700l4 = interfaceC0700l2;
                    c0666n.f2252c = interfaceC0700l4;
                    c0666n.f2253d = interfaceC8346a;
                    c0666n.f2256g = 1;
                    if (interfaceC8346a.mo10873a(c0666n) != enumC18475a) {
                        c0663k2 = c0663k;
                    }
                    return enumC18475a;
                }
                if (r11 != 1) {
                    try {
                        if (r11 == 2) {
                            interfaceC8346a2 = c0666n.f2253d;
                            interfaceC0700l6 = c0666n.f2252c;
                            interfaceC0700l5 = (InterfaceC0700l) c0666n.f2251b;
                            c0663k3 = c0666n.f2250a;
                            C8541r.m11034b(obj);
                            interfaceC0700l4 = interfaceC0700l6;
                            interfaceC8346a = interfaceC8346a2;
                            interfaceC0700l3 = interfaceC0700l5;
                            c0663k2 = c0663k3;
                            c0663k2.f2230o.setValue(new Integer(interfaceC0700l3.getIndex()));
                            interfaceC21239r = (InterfaceC21239r) c0663k2.f2218c.getValue();
                            interfaceC4052G = c0663k2.f2217b;
                            data = interfaceC0700l3.getData();
                            data2 = interfaceC0700l4.getData();
                            c0666n.f2250a = c0663k2;
                            c0666n.f2251b = interfaceC0700l3;
                            c0666n.f2252c = interfaceC0700l4;
                            c0666n.f2253d = interfaceC8346a;
                            c0666n.f2256g = 3;
                            if (interfaceC21239r.invoke(interfaceC4052G, data, data2, c0666n) != enumC18475a) {
                                interfaceC0700l7 = interfaceC0700l3;
                                if (interfaceC0700l4.getIndex() > interfaceC0700l7.getIndex()) {
                                    long jMo1265d = interfaceC0700l4.mo1265d();
                                    long jMo1264a = interfaceC0700l4.mo1264a();
                                    int i11 = ((int) (jMo1265d >> 32)) + ((int) (jMo1264a >> 32));
                                    long j10 = (((long) (((int) (jMo1265d & 4294967295L)) + ((int) (jMo1264a & 4294967295L)))) & 4294967295L) | (((long) i11) << 32);
                                    long jMo1264a2 = interfaceC0700l7.mo1264a();
                                    int i12 = ((int) (j10 >> 32)) - ((int) (jMo1264a2 >> 32));
                                    int i13 = ((int) (j10 & 4294967295L)) - ((int) (jMo1264a2 & 4294967295L));
                                    c4296j = new C4296j((((long) i13) & 4294967295L) | (((long) i12) << 32));
                                } else {
                                    c4296j = new C4296j(interfaceC0700l4.mo1265d());
                                }
                                c0663k2.f2231p.setValue(c4296j);
                                c0667o = new C0667O(c0663k2, null);
                                c0666n.f2250a = c0663k2;
                                c0666n.f2251b = interfaceC8346a;
                                c0666n.f2252c = null;
                                c0666n.f2253d = null;
                                c0666n.f2256g = 4;
                                if (C4076S0.m6183b(1000L, c0667o, c0666n) != enumC18475a) {
                                    r10 = interfaceC8346a;
                                    c0663k2.f2230o.setValue(null);
                                    c0663k2.f2231p.setValue(null);
                                    Unit unit = Unit.f64582a;
                                    r10.mo10874b(null);
                                    return Unit.f64582a;
                                }
                            }
                            return enumC18475a;
                        }
                        if (r11 != 3) {
                            if (r11 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r10 = (InterfaceC8346a) c0666n.f2251b;
                            c0663k2 = c0666n.f2250a;
                            try {
                                C8541r.m11034b(obj);
                                r10 = r10;
                                c0663k2.f2230o.setValue(null);
                                c0663k2.f2231p.setValue(null);
                                Unit unit2 = Unit.f64582a;
                                r10.mo10874b(null);
                                return Unit.f64582a;
                            } catch (Throwable th3) {
                                th2 = th3;
                                r10.mo10874b(null);
                                throw th2;
                            }
                        }
                        InterfaceC8346a interfaceC8346a3 = c0666n.f2253d;
                        InterfaceC0700l interfaceC0700l8 = c0666n.f2252c;
                        interfaceC0700l7 = (InterfaceC0700l) c0666n.f2251b;
                        C0663K c0663k4 = c0666n.f2250a;
                        C8541r.m11034b(obj);
                        interfaceC0700l4 = interfaceC0700l8;
                        interfaceC8346a = interfaceC8346a3;
                        c0663k2 = c0663k4;
                        if (interfaceC0700l4.getIndex() > interfaceC0700l7.getIndex()) {
                            long jMo1265d2 = interfaceC0700l4.mo1265d();
                            long jMo1264a3 = interfaceC0700l4.mo1264a();
                            int i14 = ((int) (jMo1265d2 >> 32)) + ((int) (jMo1264a3 >> 32));
                            long j11 = (((long) (((int) (jMo1265d2 & 4294967295L)) + ((int) (jMo1264a3 & 4294967295L)))) & 4294967295L) | (((long) i14) << 32);
                            long jMo1264a4 = interfaceC0700l7.mo1264a();
                            int i15 = ((int) (j11 >> 32)) - ((int) (jMo1264a4 >> 32));
                            int i16 = ((int) (j11 & 4294967295L)) - ((int) (jMo1264a4 & 4294967295L));
                            c4296j = new C4296j((((long) i16) & 4294967295L) | (((long) i15) << 32));
                        } else {
                            c4296j = new C4296j(interfaceC0700l4.mo1265d());
                        }
                        c0663k2.f2231p.setValue(c4296j);
                        c0667o = new C0667O(c0663k2, null);
                        c0666n.f2250a = c0663k2;
                        c0666n.f2251b = interfaceC8346a;
                        c0666n.f2252c = null;
                        c0666n.f2253d = null;
                        c0666n.f2256g = 4;
                        if (C4076S0.m6183b(1000L, c0667o, c0666n) != enumC18475a) {
                            r10 = interfaceC8346a;
                            c0663k2.f2230o.setValue(null);
                            c0663k2.f2231p.setValue(null);
                            Unit unit3 = Unit.f64582a;
                            r10.mo10874b(null);
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    } catch (Throwable th4) {
                        th2 = th4;
                        r10 = r11;
                        r10.mo10874b(null);
                        throw th2;
                    }
                }
                InterfaceC8346a interfaceC8346a4 = c0666n.f2253d;
                InterfaceC0700l interfaceC0700l9 = c0666n.f2252c;
                InterfaceC0700l interfaceC0700l10 = (InterfaceC0700l) c0666n.f2251b;
                C0663K c0663k5 = c0666n.f2250a;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a4;
                c0663k2 = c0663k5;
                interfaceC0700l4 = interfaceC0700l9;
                interfaceC0700l3 = interfaceC0700l10;
                boolean zBooleanValue = ((Boolean) c0663k2.f2227l.getValue()).booleanValue();
                InterfaceC0704n<T> interfaceC0704n = c0663k2.f2216a;
                if (!zBooleanValue) {
                    Unit unit4 = Unit.f64582a;
                    interfaceC8346a.mo10874b(null);
                    return unit4;
                }
                if (interfaceC0700l3.getIndex() == interfaceC0704n.mo1282u() || interfaceC0700l4.getIndex() == interfaceC0704n.mo1282u()) {
                    int iMo1282u = interfaceC0704n.mo1282u();
                    int iMo1281t = interfaceC0704n.mo1281t();
                    c0666n.f2250a = c0663k2;
                    c0666n.f2251b = interfaceC0700l3;
                    c0666n.f2252c = interfaceC0700l4;
                    c0666n.f2253d = interfaceC8346a;
                    c0666n.f2256g = 2;
                    if (interfaceC0704n.mo1283y(iMo1282u, iMo1281t) != enumC18475a) {
                        c0663k3 = c0663k2;
                        interfaceC0700l5 = interfaceC0700l3;
                        interfaceC0700l6 = interfaceC0700l4;
                        interfaceC8346a2 = interfaceC8346a;
                        interfaceC0700l4 = interfaceC0700l6;
                        interfaceC8346a = interfaceC8346a2;
                        interfaceC0700l3 = interfaceC0700l5;
                        c0663k2 = c0663k3;
                        c0663k2.f2230o.setValue(new Integer(interfaceC0700l3.getIndex()));
                        interfaceC21239r = (InterfaceC21239r) c0663k2.f2218c.getValue();
                        interfaceC4052G = c0663k2.f2217b;
                        data = interfaceC0700l3.getData();
                        data2 = interfaceC0700l4.getData();
                        c0666n.f2250a = c0663k2;
                        c0666n.f2251b = interfaceC0700l3;
                        c0666n.f2252c = interfaceC0700l4;
                        c0666n.f2253d = interfaceC8346a;
                        c0666n.f2256g = 3;
                        if (interfaceC21239r.invoke(interfaceC4052G, data, data2, c0666n) != enumC18475a) {
                            interfaceC0700l7 = interfaceC0700l3;
                            if (interfaceC0700l4.getIndex() > interfaceC0700l7.getIndex()) {
                                long jMo1265d3 = interfaceC0700l4.mo1265d();
                                long jMo1264a5 = interfaceC0700l4.mo1264a();
                                int i17 = ((int) (jMo1265d3 >> 32)) + ((int) (jMo1264a5 >> 32));
                                long j12 = (((long) (((int) (jMo1265d3 & 4294967295L)) + ((int) (jMo1264a5 & 4294967295L)))) & 4294967295L) | (((long) i17) << 32);
                                long jMo1264a6 = interfaceC0700l7.mo1264a();
                                int i18 = ((int) (j12 >> 32)) - ((int) (jMo1264a6 >> 32));
                                int i19 = ((int) (j12 & 4294967295L)) - ((int) (jMo1264a6 & 4294967295L));
                                c4296j = new C4296j((((long) i19) & 4294967295L) | (((long) i18) << 32));
                            } else {
                                c4296j = new C4296j(interfaceC0700l4.mo1265d());
                            }
                            c0663k2.f2231p.setValue(c4296j);
                            c0667o = new C0667O(c0663k2, null);
                            c0666n.f2250a = c0663k2;
                            c0666n.f2251b = interfaceC8346a;
                            c0666n.f2252c = null;
                            c0666n.f2253d = null;
                            c0666n.f2256g = 4;
                            if (C4076S0.m6183b(1000L, c0667o, c0666n) != enumC18475a) {
                                r10 = interfaceC8346a;
                                c0663k2.f2230o.setValue(null);
                                c0663k2.f2231p.setValue(null);
                                Unit unit5 = Unit.f64582a;
                                r10.mo10874b(null);
                                return Unit.f64582a;
                            }
                        }
                    }
                } else {
                    c0663k2.f2230o.setValue(new Integer(interfaceC0700l3.getIndex()));
                    interfaceC21239r = (InterfaceC21239r) c0663k2.f2218c.getValue();
                    interfaceC4052G = c0663k2.f2217b;
                    data = interfaceC0700l3.getData();
                    data2 = interfaceC0700l4.getData();
                    c0666n.f2250a = c0663k2;
                    c0666n.f2251b = interfaceC0700l3;
                    c0666n.f2252c = interfaceC0700l4;
                    c0666n.f2253d = interfaceC8346a;
                    c0666n.f2256g = 3;
                    if (interfaceC21239r.invoke(interfaceC4052G, data, data2, c0666n) != enumC18475a) {
                        interfaceC0700l7 = interfaceC0700l3;
                        if (interfaceC0700l4.getIndex() > interfaceC0700l7.getIndex()) {
                            long jMo1265d4 = interfaceC0700l4.mo1265d();
                            long jMo1264a7 = interfaceC0700l4.mo1264a();
                            int i110 = ((int) (jMo1265d4 >> 32)) + ((int) (jMo1264a7 >> 32));
                            long j13 = (((long) (((int) (jMo1265d4 & 4294967295L)) + ((int) (jMo1264a7 & 4294967295L)))) & 4294967295L) | (((long) i110) << 32);
                            long jMo1264a8 = interfaceC0700l7.mo1264a();
                            int i111 = ((int) (j13 >> 32)) - ((int) (jMo1264a8 >> 32));
                            int i112 = ((int) (j13 & 4294967295L)) - ((int) (jMo1264a8 & 4294967295L));
                            c4296j = new C4296j((((long) i112) & 4294967295L) | (((long) i111) << 32));
                        } else {
                            c4296j = new C4296j(interfaceC0700l4.mo1265d());
                        }
                        c0663k2.f2231p.setValue(c4296j);
                        c0667o = new C0667O(c0663k2, null);
                        c0666n.f2250a = c0663k2;
                        c0666n.f2251b = interfaceC8346a;
                        c0666n.f2252c = null;
                        c0666n.f2253d = null;
                        c0666n.f2256g = 4;
                        if (C4076S0.m6183b(1000L, c0667o, c0666n) != enumC18475a) {
                            r10 = interfaceC8346a;
                            c0663k2.f2230o.setValue(null);
                            c0663k2.f2231p.setValue(null);
                            Unit unit6 = Unit.f64582a;
                            r10.mo10874b(null);
                            return Unit.f64582a;
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable th5) {
                th2 = th5;
                r10 = interfaceC8346a;
                r10.mo10874b(null);
                throw th2;
            }
        } catch (CancellationException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0700l m1255c(C0663K c0663k, C6544d c6544d, List list, C0719u0.a aVar, C0660H c0660h, int i10) {
        if ((i10 & 4) != 0) {
            aVar = C0719u0.a.FORWARD;
        }
        Object c0662j = c0660h;
        if ((i10 & 8) != 0) {
            c0662j = new C0662J(0);
        }
        c0663k.getClass();
        C0652A c0652a = new C0652A(c0663k, c6544d, c0662j, 0);
        int i11 = a.f2239c[aVar.ordinal()];
        Object obj = null;
        if (i11 == 1) {
            for (T t9 : list) {
                if (((Boolean) c0652a.invoke(t9)).booleanValue()) {
                    obj = t9;
                    break;
                }
            }
            return (InterfaceC0700l) obj;
        }
        if (i11 != 2) {
            throw new C8537n();
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (((Boolean) c0652a.invoke(objPrevious)).booleanValue()) {
                obj = objPrevious;
                break;
            }
        }
        return (InterfaceC0700l) obj;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC0700l<T> m1256d() {
        T value = this.f2226k.getValue();
        T t9 = null;
        if (value == null) {
            return null;
        }
        for (T t10 : this.f2216a.mo1279n0().mo1270h()) {
            if (C19981l.m26521c(((InterfaceC0700l) t10).getKey(), value)) {
                t9 = t10;
                break;
            }
        }
        return (InterfaceC0700l) t9;
    }

    /* JADX INFO: renamed from: e */
    public final long m1257e() {
        long jMo1265d;
        InterfaceC0700l<T> interfaceC0700lM1256d = m1256d();
        if (interfaceC0700lM1256d == null) {
            return 0L;
        }
        int index = interfaceC0700lM1256d.getIndex();
        C25512C0 c25512c0 = this.f2230o;
        Integer num = (Integer) c25512c0.getValue();
        C25512C0 c25512c1 = this.f2231p;
        if (num == null || index != num.intValue() || ((Integer) c25512c0.getValue()) == null) {
            c25512c0.setValue(null);
            c25512c1.setValue(null);
            jMo1265d = interfaceC0700lM1256d.mo1265d();
        } else {
            C4296j c4296j = (C4296j) c25512c1.getValue();
            jMo1265d = c4296j != null ? c4296j.f14583a : interfaceC0700lM1256d.mo1265d();
        }
        long j10 = ((C6543c) this.f2228m.getValue()).f22019a;
        long j11 = ((C4296j) this.f2229n.getValue()).f14583a;
        long jM1260h = m1260h(C6543c.m8815e((((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j11 >> 32))) << 32), (((long) Float.floatToRawIntBits((int) (jMo1265d & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jMo1265d >> 32))) << 32)));
        m1261i(jM1260h);
        return C6543c.m8816f(j10, jM1260h);
    }

    /* JADX INFO: renamed from: f */
    public final EnumC4150D0 m1258f() {
        return this.f2216a.mo1279n0().mo1266a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final Object m1259g(Object obj, long j10, AbstractC18775c abstractC18775c) {
        C0671T c0671t;
        T next;
        InterfaceC0700l interfaceC0700l;
        long j11;
        if (abstractC18775c instanceof C0671T) {
            c0671t = (C0671T) abstractC18775c;
            int i10 = c0671t.f2274h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0671t.f2274h = i10 - Integer.MIN_VALUE;
            } else {
                c0671t = new C0671T(this, abstractC18775c);
            }
        } else {
            c0671t = new C0671T(this, abstractC18775c);
        }
        Object obj2 = c0671t.f2272f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0671t.f2274h;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            InterfaceC0704n<T> interfaceC0704n = this.f2216a;
            Iterator<T> it = interfaceC0704n.mo1279n0().mo1270h().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C19981l.m26521c(((InterfaceC0700l) next).getKey(), obj));
            interfaceC0700l = (InterfaceC0700l) next;
            if (interfaceC0700l != null) {
                long jMo1265d = interfaceC0700l.mo1265d();
                EnumC4150D0 orientation = m1258f();
                C19981l.m26525g(orientation, "orientation");
                int i12 = C0653A0.a.f2197a[orientation.ordinal()];
                if (i12 == 1) {
                    j11 = jMo1265d & 4294967295L;
                } else {
                    if (i12 != 2) {
                        throw new C8537n();
                    }
                    j11 = jMo1265d >> 32;
                }
                int i13 = (int) j11;
                if (i13 < 0) {
                    C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 0.0f, null, 7);
                    c0671t.f2267a = this;
                    c0671t.f2268b = obj;
                    c0671t.f2269c = interfaceC0700l;
                    c0671t.f2270d = interfaceC0700l;
                    c0671t.f2271e = j10;
                    c0671t.f2274h = 1;
                    if (interfaceC0704n.mo1278U(i13, c2126l0M3508e, c0671t) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j10 = c0671t.f2271e;
        InterfaceC0700l interfaceC0700l2 = c0671t.f2270d;
        obj = c0671t.f2268b;
        C0663K<T> c0663k = c0671t.f2267a;
        C8541r.m11034b(obj2);
        interfaceC0700l = interfaceC0700l2;
        this = c0663k;
        this.f2226k.setValue(obj);
        this.f2229n.setValue(new C4296j(interfaceC0700l.mo1265d()));
        this.f2232q = j10;
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: h */
    public final long m1260h(long j10) {
        boolean zMo1267b = this.f2216a.mo1279n0().mo1267b();
        if (zMo1267b) {
            j10 = C0653A0.m1252d(j10, m1258f());
        } else if (zMo1267b) {
            throw new C8537n();
        }
        int i10 = a.f2237a[m1258f().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new C8537n();
            }
            int i11 = a.f2238b[this.f2223h.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return C0653A0.m1252d(j10, EnumC4150D0.Horizontal);
                }
                throw new C8537n();
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: i */
    public final long m1261i(long j10) {
        int i10 = a.f2238b[this.f2223h.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return j10;
        }
        throw new C8537n();
    }
}
