package p225Kc;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.C16269e;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import com.bumptech.glide.load.data.InterfaceC16286e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p183Ic.EnumC2358c;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2367l;
import p195J3.C2491c;
import p369Rc.C5099n;
import p622ed.C18269b;
import p622ed.C18275h;
import p642fd.AbstractC18458d;
import p642fd.C18455a;

/* JADX INFO: renamed from: Kc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3269j<R> implements InterfaceC3267h.a, Runnable, Comparable<RunnableC3269j<?>>, C18455a.d {

    /* JADX INFO: renamed from: H */
    public AbstractC3271l f10923H;

    /* JADX INFO: renamed from: L */
    public C2364i f10924L;

    /* JADX INFO: renamed from: M */
    public C3273n f10925M;

    /* JADX INFO: renamed from: Q */
    public int f10926Q;

    /* JADX INFO: renamed from: T */
    public f f10927T;

    /* JADX INFO: renamed from: U */
    public e f10928U;

    /* JADX INFO: renamed from: V */
    public boolean f10929V;

    /* JADX INFO: renamed from: W */
    public Object f10930W;

    /* JADX INFO: renamed from: X */
    public Thread f10931X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC2361f f10932Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC2361f f10933Z;

    /* JADX INFO: renamed from: a0 */
    public Object f10935a0;

    /* JADX INFO: renamed from: b0 */
    public EnumC2356a f10937b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC16285d<?> f10939c0;

    /* JADX INFO: renamed from: d */
    public final C3272m.c f10940d;

    /* JADX INFO: renamed from: d0 */
    public volatile InterfaceC3267h f10941d0;

    /* JADX INFO: renamed from: e */
    public final C18455a.c f10942e;

    /* JADX INFO: renamed from: e0 */
    public volatile boolean f10943e0;

    /* JADX INFO: renamed from: f0 */
    public volatile boolean f10945f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f10947g0;

    /* JADX INFO: renamed from: h */
    public C16269e f10948h;

    /* JADX INFO: renamed from: j */
    public InterfaceC2361f f10949j;

    /* JADX INFO: renamed from: k */
    public EnumC16271g f10950k;

    /* JADX INFO: renamed from: l */
    public C3274o f10951l;

    /* JADX INFO: renamed from: x */
    public int f10952x;

    /* JADX INFO: renamed from: y */
    public int f10953y;

    /* JADX INFO: renamed from: a */
    public final C3268i<R> f10934a = new C3268i<>();

    /* JADX INFO: renamed from: b */
    public final ArrayList f10936b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final AbstractC18458d.a f10938c = new AbstractC18458d.a();

    /* JADX INFO: renamed from: f */
    public final c<?> f10944f = new c<>();

    /* JADX INFO: renamed from: g */
    public final d f10946g = new d();

    /* JADX INFO: renamed from: Kc.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10954a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10955b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f10956c;

        static {
            int[] iArr = new int[EnumC2358c.values().length];
            f10956c = iArr;
            try {
                iArr[EnumC2358c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10956c[EnumC2358c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f.values().length];
            f10955b = iArr2;
            try {
                iArr2[f.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10955b[f.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10955b[f.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10955b[f.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10955b[f.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[e.values().length];
            f10954a = iArr3;
            try {
                iArr3[e.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10954a[e.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10954a[e.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: Kc.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b<Z> {

        /* JADX INFO: renamed from: a */
        public final EnumC2356a f10957a;

        public b(EnumC2356a enumC2356a) {
            this.f10957a = enumC2356a;
        }
    }

    /* JADX INFO: renamed from: Kc.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<Z> {

        /* JADX INFO: renamed from: a */
        public InterfaceC2361f f10959a;

        /* JADX INFO: renamed from: b */
        public InterfaceC2367l<Z> f10960b;

        /* JADX INFO: renamed from: c */
        public C3280u<Z> f10961c;
    }

    /* JADX INFO: renamed from: Kc.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f10962a;

        /* JADX INFO: renamed from: b */
        public boolean f10963b;

        /* JADX INFO: renamed from: c */
        public boolean f10964c;

        /* JADX INFO: renamed from: a */
        public final boolean m5139a() {
            return (this.f10964c || this.f10963b) && this.f10962a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Kc.j$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ e[] $VALUES;
        public static final e DECODE_DATA;
        public static final e INITIALIZE;
        public static final e SWITCH_TO_SOURCE_SERVICE;

        static {
            e eVar = new e("INITIALIZE", 0);
            INITIALIZE = eVar;
            e eVar2 = new e("SWITCH_TO_SOURCE_SERVICE", 1);
            SWITCH_TO_SOURCE_SERVICE = eVar2;
            e eVar3 = new e("DECODE_DATA", 2);
            DECODE_DATA = eVar3;
            $VALUES = new e[]{eVar, eVar2, eVar3};
        }

        public e() {
            throw null;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Kc.j$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
        private static final /* synthetic */ f[] $VALUES;
        public static final f DATA_CACHE;
        public static final f ENCODE;
        public static final f FINISHED;
        public static final f INITIALIZE;
        public static final f RESOURCE_CACHE;
        public static final f SOURCE;

        static {
            f fVar = new f("INITIALIZE", 0);
            INITIALIZE = fVar;
            f fVar2 = new f("RESOURCE_CACHE", 1);
            RESOURCE_CACHE = fVar2;
            f fVar3 = new f("DATA_CACHE", 2);
            DATA_CACHE = fVar3;
            f fVar4 = new f("SOURCE", 3);
            SOURCE = fVar4;
            f fVar5 = new f("ENCODE", 4);
            ENCODE = fVar5;
            f fVar6 = new f("FINISHED", 5);
            FINISHED = fVar6;
            $VALUES = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6};
        }

        public f() {
            throw null;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    public RunnableC3269j(C3272m.c cVar, C18455a.c cVar2) {
        this.f10940d = cVar;
        this.f10942e = cVar2;
    }

    @Override // p225Kc.InterfaceC3267h.a
    /* JADX INFO: renamed from: a */
    public final void mo5114a(InterfaceC2361f interfaceC2361f, Object obj, InterfaceC16285d<?> interfaceC16285d, EnumC2356a enumC2356a, InterfaceC2361f interfaceC2361f2) {
        this.f10932Y = interfaceC2361f;
        this.f10935a0 = obj;
        this.f10939c0 = interfaceC16285d;
        this.f10937b0 = enumC2356a;
        this.f10933Z = interfaceC2361f2;
        this.f10947g0 = interfaceC2361f != this.f10934a.m5122a().get(0);
        if (Thread.currentThread() != this.f10931X) {
            m5135u(e.DECODE_DATA);
        } else {
            m5130p();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(RunnableC3269j<?> runnableC3269j) {
        RunnableC3269j<?> runnableC3269j2 = runnableC3269j;
        int iOrdinal = this.f10950k.ordinal() - runnableC3269j2.f10950k.ordinal();
        return iOrdinal == 0 ? this.f10926Q - runnableC3269j2.f10926Q : iOrdinal;
    }

    @Override // p642fd.C18455a.d
    /* JADX INFO: renamed from: e */
    public final AbstractC18458d.a mo5127e() {
        return this.f10938c;
    }

    @Override // p225Kc.InterfaceC3267h.a
    /* JADX INFO: renamed from: g */
    public final void mo5117g(InterfaceC2361f interfaceC2361f, Exception exc, InterfaceC16285d<?> interfaceC16285d, EnumC2356a enumC2356a) {
        interfaceC16285d.mo3228b();
        C3276q c3276q = new C3276q("Fetching data failed", Collections.singletonList(exc));
        Class<?> clsMo3227a = interfaceC16285d.mo3227a();
        c3276q.f11047b = interfaceC2361f;
        c3276q.f11048c = enumC2356a;
        c3276q.f11049d = clsMo3227a;
        this.f10936b.add(c3276q);
        if (Thread.currentThread() != this.f10931X) {
            m5135u(e.SWITCH_TO_SOURCE_SERVICE);
        } else {
            m5136v();
        }
    }

    /* JADX INFO: renamed from: n */
    public final <Data> InterfaceC3281v<R> m5128n(InterfaceC16285d<?> interfaceC16285d, Data data, EnumC2356a enumC2356a) throws C3276q {
        if (data == null) {
            interfaceC16285d.mo3228b();
            return null;
        }
        try {
            int i10 = C18275h.f58749a;
            SystemClock.elapsedRealtimeNanos();
            InterfaceC3281v<R> interfaceC3281vM5129o = m5129o(data, enumC2356a);
            if (Log.isLoggable("DecodeJob", 2)) {
                interfaceC3281vM5129o.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.f10951l);
                Thread.currentThread().getName();
            }
            return interfaceC3281vM5129o;
        } finally {
            interfaceC16285d.mo3228b();
        }
    }

    /* JADX INFO: renamed from: o */
    public final <Data> InterfaceC3281v<R> m5129o(Data data, EnumC2356a enumC2356a) throws C3276q {
        Class<?> cls = data.getClass();
        C3268i<R> c3268i = this.f10934a;
        C3279t<Data, ?, R> c3279tM5124c = c3268i.m5124c(cls);
        C2364i c2364i = this.f10924L;
        boolean z10 = enumC2356a == EnumC2356a.RESOURCE_DISK_CACHE || c3268i.f10922r;
        C2363h<Boolean> c2363h = C5099n.f17346i;
        Boolean bool = (Boolean) c2364i.m3733c(c2363h);
        if (bool == null || (bool.booleanValue() && !z10)) {
            c2364i = new C2364i();
            C18269b c18269b = this.f10924L.f7674b;
            C18269b c18269b2 = c2364i.f7674b;
            c18269b2.mo2096i(c18269b);
            c18269b2.put(c2363h, Boolean.valueOf(z10));
        }
        C2364i c2364i2 = c2364i;
        InterfaceC16286e interfaceC16286eM20103g = this.f10948h.m20096a().m20103g(data);
        try {
            return c3279tM5124c.m5170a(this.f10952x, this.f10953y, c2364i2, new b(enumC2356a), interfaceC16286eM20103g);
        } finally {
            interfaceC16286eM20103g.mo8459b();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5130p() {
        C3280u c3280uM5128n;
        boolean zM5139a;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.f10935a0 + ", cache key: " + this.f10932Y + ", fetcher: " + this.f10939c0;
            int i10 = C18275h.f58749a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.f10951l);
            if (str != null) {
                ", ".concat(str);
            }
            Thread.currentThread().getName();
        }
        C3280u c3280u = null;
        try {
            c3280uM5128n = m5128n(this.f10939c0, this.f10935a0, this.f10937b0);
        } catch (C3276q e10) {
            InterfaceC2361f interfaceC2361f = this.f10933Z;
            EnumC2356a enumC2356a = this.f10937b0;
            e10.f11047b = interfaceC2361f;
            e10.f11048c = enumC2356a;
            e10.f11049d = null;
            this.f10936b.add(e10);
            c3280uM5128n = null;
        }
        if (c3280uM5128n == null) {
            m5136v();
            return;
        }
        EnumC2356a enumC2356a2 = this.f10937b0;
        boolean z10 = this.f10947g0;
        if (c3280uM5128n instanceof InterfaceC3277r) {
            ((InterfaceC3277r) c3280uM5128n).mo5169a();
        }
        if (this.f10944f.f10961c != null) {
            c3280u = (C3280u) C3280u.f11058e.m24594a();
            c3280u.f11062d = false;
            c3280u.f11061c = true;
            c3280u.f11060b = c3280uM5128n;
            c3280uM5128n = c3280u;
        }
        m5138x();
        C3273n c3273n = this.f10925M;
        synchronized (c3273n) {
            c3273n.f11000L = c3280uM5128n;
            c3273n.f11001M = enumC2356a2;
            c3273n.f11008Y = z10;
        }
        synchronized (c3273n) {
            try {
                c3273n.f11010b.m24596a();
                if (c3273n.f11007X) {
                    c3273n.f11000L.mo5162b();
                    c3273n.m5159g();
                } else {
                    if (c3273n.f11009a.f11028a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (c3273n.f11002Q) {
                        throw new IllegalStateException("Already have resource");
                    }
                    C3273n.c cVar = c3273n.f11013e;
                    InterfaceC3281v<?> interfaceC3281v = c3273n.f11000L;
                    boolean z11 = c3273n.f11020x;
                    C3274o c3274o = c3273n.f11019l;
                    C3272m c3272m = c3273n.f11011c;
                    cVar.getClass();
                    c3273n.f11005V = new C3275p<>(interfaceC3281v, z11, true, c3274o, c3272m);
                    c3273n.f11002Q = true;
                    C3273n.e eVar = c3273n.f11009a;
                    eVar.getClass();
                    ArrayList<C3273n.d> arrayList = new ArrayList(eVar.f11028a);
                    c3273n.m5157d(arrayList.size() + 1);
                    c3273n.f11014f.m5149c(c3273n, c3273n.f11019l, c3273n.f11005V);
                    for (C3273n.d dVar : arrayList) {
                        dVar.f11027b.execute(new C3273n.b(dVar.f11026a));
                    }
                    c3273n.m5156c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f10927T = f.ENCODE;
        try {
            c<?> cVar2 = this.f10944f;
            if (cVar2.f10961c != null) {
                C3272m.c cVar3 = this.f10940d;
                C2364i c2364i = this.f10924L;
                cVar2.getClass();
                try {
                    cVar3.m5153a().mo5718c(cVar2.f10959a, new C3266g(cVar2.f10960b, cVar2.f10961c, c2364i));
                    cVar2.f10961c.m5171a();
                } catch (Throwable th3) {
                    cVar2.f10961c.m5171a();
                    throw th3;
                }
            }
            if (c3280u != null) {
                c3280u.m5171a();
            }
            d dVar2 = this.f10946g;
            synchronized (dVar2) {
                dVar2.f10963b = true;
                zM5139a = dVar2.m5139a();
            }
            if (zM5139a) {
                m5134t();
            }
        } catch (Throwable th4) {
            if (c3280u == null) {
                throw th4;
            }
            c3280u.m5171a();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC3267h m5131q() {
        int i10 = a.f10955b[this.f10927T.ordinal()];
        C3268i<R> c3268i = this.f10934a;
        if (i10 == 1) {
            return new C3282w(c3268i, this);
        }
        if (i10 == 2) {
            return new C3264e(c3268i.m5122a(), c3268i, this);
        }
        if (i10 == 3) {
            return new C3259A(c3268i, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f10927T);
    }

    /* JADX INFO: renamed from: r */
    public final f m5132r(f fVar) {
        int i10 = a.f10955b[fVar.ordinal()];
        if (i10 == 1) {
            return this.f10923H.mo5142a() ? f.DATA_CACHE : m5132r(f.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f10929V ? f.FINISHED : f.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return f.FINISHED;
        }
        if (i10 == 5) {
            return this.f10923H.mo5143b() ? f.RESOURCE_CACHE : m5132r(f.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + fVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC16285d<?> interfaceC16285d = this.f10939c0;
        try {
            try {
                try {
                    if (this.f10945f0) {
                        m5133s();
                        if (interfaceC16285d != null) {
                            interfaceC16285d.mo3228b();
                            return;
                        }
                        return;
                    }
                    m5137w();
                    if (interfaceC16285d != null) {
                        interfaceC16285d.mo3228b();
                    }
                } catch (C3263d e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Objects.toString(this.f10927T);
                }
                if (this.f10927T != f.ENCODE) {
                    this.f10936b.add(th2);
                    m5133s();
                }
                if (!this.f10945f0) {
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (interfaceC16285d != null) {
                interfaceC16285d.mo3228b();
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m5133s() {
        boolean zM5139a;
        m5138x();
        C3276q c3276q = new C3276q("Failed to load resource", new ArrayList(this.f10936b));
        C3273n c3273n = this.f10925M;
        synchronized (c3273n) {
            c3273n.f11003T = c3276q;
        }
        synchronized (c3273n) {
            try {
                c3273n.f11010b.m24596a();
                if (c3273n.f11007X) {
                    c3273n.m5159g();
                } else {
                    if (c3273n.f11009a.f11028a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (c3273n.f11004U) {
                        throw new IllegalStateException("Already failed once");
                    }
                    c3273n.f11004U = true;
                    C3274o c3274o = c3273n.f11019l;
                    C3273n.e eVar = c3273n.f11009a;
                    eVar.getClass();
                    ArrayList<C3273n.d> arrayList = new ArrayList(eVar.f11028a);
                    c3273n.m5157d(arrayList.size() + 1);
                    c3273n.f11014f.m5149c(c3273n, c3274o, null);
                    for (C3273n.d dVar : arrayList) {
                        dVar.f11027b.execute(new C3273n.a(dVar.f11026a));
                    }
                    c3273n.m5156c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        d dVar2 = this.f10946g;
        synchronized (dVar2) {
            dVar2.f10964c = true;
            zM5139a = dVar2.m5139a();
        }
        if (zM5139a) {
            m5134t();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5134t() {
        d dVar = this.f10946g;
        synchronized (dVar) {
            dVar.f10963b = false;
            dVar.f10962a = false;
            dVar.f10964c = false;
        }
        c<?> cVar = this.f10944f;
        cVar.f10959a = null;
        cVar.f10960b = null;
        cVar.f10961c = null;
        C3268i<R> c3268i = this.f10934a;
        c3268i.f10907c = null;
        c3268i.f10908d = null;
        c3268i.f10918n = null;
        c3268i.f10911g = null;
        c3268i.f10915k = null;
        c3268i.f10913i = null;
        c3268i.f10919o = null;
        c3268i.f10914j = null;
        c3268i.f10920p = null;
        c3268i.f10905a.clear();
        c3268i.f10916l = false;
        c3268i.f10906b.clear();
        c3268i.f10917m = false;
        this.f10943e0 = false;
        this.f10948h = null;
        this.f10949j = null;
        this.f10924L = null;
        this.f10950k = null;
        this.f10951l = null;
        this.f10925M = null;
        this.f10927T = null;
        this.f10941d0 = null;
        this.f10931X = null;
        this.f10932Y = null;
        this.f10935a0 = null;
        this.f10937b0 = null;
        this.f10939c0 = null;
        this.f10945f0 = false;
        this.f10930W = null;
        this.f10936b.clear();
        this.f10942e.m24595b(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m5135u(e eVar) {
        this.f10928U = eVar;
        C3273n c3273n = this.f10925M;
        (c3273n.f11021y ? c3273n.f11017j : c3273n.f11016h).execute(this);
    }

    /* JADX INFO: renamed from: v */
    public final void m5136v() {
        this.f10931X = Thread.currentThread();
        int i10 = C18275h.f58749a;
        SystemClock.elapsedRealtimeNanos();
        boolean zMo5115b = false;
        while (!this.f10945f0 && this.f10941d0 != null && !(zMo5115b = this.f10941d0.mo5115b())) {
            this.f10927T = m5132r(this.f10927T);
            this.f10941d0 = m5131q();
            if (this.f10927T == f.SOURCE) {
                m5135u(e.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f10927T == f.FINISHED || this.f10945f0) && !zMo5115b) {
            m5133s();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m5137w() {
        int i10 = a.f10954a[this.f10928U.ordinal()];
        if (i10 == 1) {
            this.f10927T = m5132r(f.INITIALIZE);
            this.f10941d0 = m5131q();
            m5136v();
        } else if (i10 == 2) {
            m5136v();
        } else if (i10 == 3) {
            m5130p();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f10928U);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m5138x() {
        this.f10938c.m24596a();
        if (this.f10943e0) {
            throw new IllegalStateException("Already notified", this.f10936b.isEmpty() ? null : (Throwable) C2491c.m3973b(1, this.f10936b));
        }
        this.f10943e0 = true;
    }
}
