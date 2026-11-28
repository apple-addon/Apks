package Kc;

import J3.C1330c;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<R> implements h.a, Runnable, Comparable<j<?>>, fd.a.d {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public l f10800H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Ic.i f10801L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public n f10802M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f10803Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public f f10804T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public e f10805U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f10806V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Object f10807W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Thread f10808X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Ic.f f10809Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Ic.f f10810Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Object f10812a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Ic.a f10814b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.bumptech.glide.load.data.d<?> f10816c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.c f10817d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public volatile h f10818d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final fd.a.c f10819e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public volatile boolean f10820e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public volatile boolean f10822f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f10824g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.e f10825h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ic.f f10826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.bumptech.glide.g f10827k;
    public o l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10828x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10829y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<R> f10811a = new i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10813b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.d.a f10815c = new fd.d.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c<?> f10821f = new c<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f10823g = new d();

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f10832c;

        static {
            int[] iArr = new int[Ic.c.values().length];
            f10832c = iArr;
            try {
                iArr[Ic.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10832c[Ic.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f.values().length];
            f10831b = iArr2;
            try {
                iArr2[f.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10831b[f.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10831b[f.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10831b[f.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10831b[f.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[e.values().length];
            f10830a = iArr3;
            try {
                iArr3[e.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10830a[e.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10830a[e.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.a f10833a;

        public b(Ic.a aVar) {
            this.f10833a = aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ic.f f10835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ic.l<Z> f10836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public u<Z> f10837c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10840c;

        public final boolean a() {
            return (this.f10840c || this.f10839b) && this.f10838a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public j(m.c cVar, fd.a.c cVar2) {
        this.f10817d = cVar;
        this.f10819e = cVar2;
    }

    @Override // Kc.h.a
    public final void a(Ic.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, Ic.a aVar, Ic.f fVar2) {
        this.f10809Y = fVar;
        this.f10812a0 = obj;
        this.f10816c0 = dVar;
        this.f10814b0 = aVar;
        this.f10810Z = fVar2;
        this.f10824g0 = fVar != this.f10811a.a().get(0);
        if (Thread.currentThread() != this.f10808X) {
            u(e.DECODE_DATA);
        } else {
            p();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(j<?> jVar) {
        j<?> jVar2 = jVar;
        int iOrdinal = this.f10827k.ordinal() - jVar2.f10827k.ordinal();
        return iOrdinal == 0 ? this.f10803Q - jVar2.f10803Q : iOrdinal;
    }

    @Override // fd.a.d
    public final fd.d.a e() {
        return this.f10815c;
    }

    @Override // Kc.h.a
    public final void g(Ic.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, Ic.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", Collections.singletonList(exc));
        Class<?> clsA = dVar.a();
        qVar.f10922b = fVar;
        qVar.f10923c = aVar;
        qVar.f10924d = clsA;
        this.f10813b.add(qVar);
        if (Thread.currentThread() != this.f10808X) {
            u(e.SWITCH_TO_SOURCE_SERVICE);
        } else {
            v();
        }
    }

    public final <Data> v<R> n(com.bumptech.glide.load.data.d<?> dVar, Data data, Ic.a aVar) throws q {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            int i10 = p103ed.h.f57232a;
            SystemClock.elapsedRealtimeNanos();
            v<R> vVarO = o(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                vVarO.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.l);
                Thread.currentThread().getName();
            }
            return vVarO;
        } finally {
            dVar.b();
        }
    }

    public final <Data> v<R> o(Data data, Ic.a aVar) throws q {
        Class<?> cls = data.getClass();
        i<R> iVar = this.f10811a;
        t<Data, ?, R> tVarC = iVar.c(cls);
        Ic.i iVar2 = this.f10801L;
        boolean z10 = aVar == Ic.a.RESOURCE_DISK_CACHE || iVar.f10799r;
        Ic.h<Boolean> hVar = Rc.n.f17128i;
        Boolean bool = (Boolean) iVar2.c(hVar);
        if (bool == null || (bool.booleanValue() && !z10)) {
            iVar2 = new Ic.i();
            p103ed.b bVar = this.f10801L.f7594b;
            p103ed.b bVar2 = iVar2.f7594b;
            bVar2.i(bVar);
            bVar2.put(hVar, Boolean.valueOf(z10));
        }
        Ic.i iVar3 = iVar2;
        com.bumptech.glide.load.data.e eVarG = this.f10825h.a().g(data);
        try {
            return tVarC.a(this.f10828x, this.f10829y, iVar3, new b(aVar), eVarG);
        } finally {
            eVarG.b();
        }
    }

    public final void p() {
        u uVarN;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.f10812a0 + ", cache key: " + this.f10809Y + ", fetcher: " + this.f10816c0;
            int i10 = p103ed.h.f57232a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.l);
            if (str != null) {
                ", ".concat(str);
            }
            Thread.currentThread().getName();
        }
        u uVar = null;
        try {
            uVarN = n(this.f10816c0, this.f10812a0, this.f10814b0);
        } catch (q e10) {
            Ic.f fVar = this.f10810Z;
            Ic.a aVar = this.f10814b0;
            e10.f10922b = fVar;
            e10.f10923c = aVar;
            e10.f10924d = null;
            this.f10813b.add(e10);
            uVarN = null;
        }
        if (uVarN == null) {
            v();
            return;
        }
        Ic.a aVar2 = this.f10814b0;
        boolean z10 = this.f10824g0;
        if (uVarN instanceof r) {
            ((r) uVarN).a();
        }
        if (this.f10821f.f10837c != null) {
            uVar = (u) u.f10933e.a();
            uVar.f10937d = false;
            uVar.f10936c = true;
            uVar.f10935b = uVarN;
            uVarN = uVar;
        }
        x();
        n nVar = this.f10802M;
        synchronized (nVar) {
            nVar.f10876L = uVarN;
            nVar.f10877M = aVar2;
            nVar.f10884Y = z10;
        }
        synchronized (nVar) {
            try {
                nVar.f10886b.a();
                if (nVar.f10883X) {
                    nVar.f10876L.b();
                    nVar.g();
                } else {
                    if (nVar.f10885a.f10903a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (nVar.f10878Q) {
                        throw new IllegalStateException("Already have resource");
                    }
                    n.c cVar = nVar.f10889e;
                    v<?> vVar = nVar.f10876L;
                    boolean z11 = nVar.f10895x;
                    o oVar = nVar.l;
                    m mVar = nVar.f10887c;
                    cVar.getClass();
                    nVar.f10881V = new p<>(vVar, z11, true, oVar, mVar);
                    nVar.f10878Q = true;
                    n.e eVar = nVar.f10885a;
                    eVar.getClass();
                    ArrayList<n.d> arrayList = new ArrayList(eVar.f10903a);
                    nVar.d(arrayList.size() + 1);
                    nVar.f10890f.c(nVar, nVar.l, nVar.f10881V);
                    for (n.d dVar : arrayList) {
                        dVar.f10902b.execute(new n.b(dVar.f10901a));
                    }
                    nVar.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f10804T = f.ENCODE;
        try {
            c<?> cVar2 = this.f10821f;
            if (cVar2.f10837c != null) {
                m.c cVar3 = this.f10817d;
                Ic.i iVar = this.f10801L;
                cVar2.getClass();
                try {
                    cVar3.a().c(cVar2.f10835a, new g(cVar2.f10836b, cVar2.f10837c, iVar));
                    cVar2.f10837c.a();
                } catch (Throwable th3) {
                    cVar2.f10837c.a();
                    throw th3;
                }
            }
            if (uVar != null) {
                uVar.a();
            }
            d dVar2 = this.f10823g;
            synchronized (dVar2) {
                dVar2.f10839b = true;
                zA = dVar2.a();
            }
            if (zA) {
                t();
            }
        } catch (Throwable th4) {
            if (uVar == null) {
                throw th4;
            }
            uVar.a();
            throw th4;
        }
    }

    public final h q() {
        int i10 = a.f10831b[this.f10804T.ordinal()];
        i<R> iVar = this.f10811a;
        if (i10 == 1) {
            return new w(iVar, this);
        }
        if (i10 == 2) {
            return new Kc.e(iVar.a(), iVar, this);
        }
        if (i10 == 3) {
            return new A(iVar, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f10804T);
    }

    public final f r(f fVar) {
        int i10 = a.f10831b[fVar.ordinal()];
        if (i10 == 1) {
            return this.f10800H.a() ? f.DATA_CACHE : r(f.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f10806V ? f.FINISHED : f.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return f.FINISHED;
        }
        if (i10 == 5) {
            return this.f10800H.b() ? f.RESOURCE_CACHE : r(f.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + fVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.d<?> dVar = this.f10816c0;
        try {
            try {
                try {
                    if (this.f10822f0) {
                        s();
                        if (dVar != null) {
                            dVar.b();
                            return;
                        }
                        return;
                    }
                    w();
                    if (dVar != null) {
                        dVar.b();
                    }
                } catch (Kc.d e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Objects.toString(this.f10804T);
                }
                if (this.f10804T != f.ENCODE) {
                    this.f10813b.add(th2);
                    s();
                }
                if (!this.f10822f0) {
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (dVar != null) {
                dVar.b();
            }
            throw th3;
        }
    }

    public final void s() {
        boolean zA;
        x();
        q qVar = new q("Failed to load resource", new ArrayList(this.f10813b));
        n nVar = this.f10802M;
        synchronized (nVar) {
            nVar.f10879T = qVar;
        }
        synchronized (nVar) {
            try {
                nVar.f10886b.a();
                if (nVar.f10883X) {
                    nVar.g();
                } else {
                    if (nVar.f10885a.f10903a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (nVar.f10880U) {
                        throw new IllegalStateException("Already failed once");
                    }
                    nVar.f10880U = true;
                    o oVar = nVar.l;
                    n.e eVar = nVar.f10885a;
                    eVar.getClass();
                    ArrayList<n.d> arrayList = new ArrayList(eVar.f10903a);
                    nVar.d(arrayList.size() + 1);
                    nVar.f10890f.c(nVar, oVar, null);
                    for (n.d dVar : arrayList) {
                        dVar.f10902b.execute(new n.a(dVar.f10901a));
                    }
                    nVar.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        d dVar2 = this.f10823g;
        synchronized (dVar2) {
            dVar2.f10840c = true;
            zA = dVar2.a();
        }
        if (zA) {
            t();
        }
    }

    public final void t() {
        d dVar = this.f10823g;
        synchronized (dVar) {
            dVar.f10839b = false;
            dVar.f10838a = false;
            dVar.f10840c = false;
        }
        c<?> cVar = this.f10821f;
        cVar.f10835a = null;
        cVar.f10836b = null;
        cVar.f10837c = null;
        i<R> iVar = this.f10811a;
        iVar.f10785c = null;
        iVar.f10786d = null;
        iVar.f10795n = null;
        iVar.f10789g = null;
        iVar.f10793k = null;
        iVar.f10791i = null;
        iVar.f10796o = null;
        iVar.f10792j = null;
        iVar.f10797p = null;
        iVar.f10783a.clear();
        iVar.l = false;
        iVar.f10784b.clear();
        iVar.f10794m = false;
        this.f10820e0 = false;
        this.f10825h = null;
        this.f10826j = null;
        this.f10801L = null;
        this.f10827k = null;
        this.l = null;
        this.f10802M = null;
        this.f10804T = null;
        this.f10818d0 = null;
        this.f10808X = null;
        this.f10809Y = null;
        this.f10812a0 = null;
        this.f10814b0 = null;
        this.f10816c0 = null;
        this.f10822f0 = false;
        this.f10807W = null;
        this.f10813b.clear();
        this.f10819e.b(this);
    }

    public final void u(e eVar) {
        this.f10805U = eVar;
        n nVar = this.f10802M;
        (nVar.f10896y ? nVar.f10893j : nVar.f10892h).execute(this);
    }

    public final void v() {
        this.f10808X = Thread.currentThread();
        int i10 = p103ed.h.f57232a;
        SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.f10822f0 && this.f10818d0 != null && !(zB = this.f10818d0.b())) {
            this.f10804T = r(this.f10804T);
            this.f10818d0 = q();
            if (this.f10804T == f.SOURCE) {
                u(e.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f10804T == f.FINISHED || this.f10822f0) && !zB) {
            s();
        }
    }

    public final void w() {
        int i10 = a.f10830a[this.f10805U.ordinal()];
        if (i10 == 1) {
            this.f10804T = r(f.INITIALIZE);
            this.f10818d0 = q();
            v();
        } else if (i10 == 2) {
            v();
        } else if (i10 == 3) {
            p();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f10805U);
        }
    }

    public final void x() {
        this.f10815c.a();
        if (this.f10820e0) {
            throw new IllegalStateException("Already notified", this.f10813b.isEmpty() ? null : (Throwable) C1330c.b(1, this.f10813b));
        }
        this.f10820e0 = true;
    }
}
