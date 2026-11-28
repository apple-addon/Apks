package p225Kc;

import ad.C8489i;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.apple.android.music.library3.C12941N0;
import com.apple.android.music.playback.C13449BR;
import com.bumptech.glide.C16269e;
import com.bumptech.glide.EnumC16271g;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import p071D5.C0793j;
import p106Ei.C1107C;
import p111F2.C1236a;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p183Ic.InterfaceC2361f;
import p265Mc.C3696c;
import p265Mc.C3697d;
import p265Mc.InterfaceC3694a;
import p285Nc.ExecutorServiceC3970a;
import p622ed.C18269b;
import p622ed.C18275h;
import p622ed.C18276i;
import p642fd.C18455a;

/* JADX INFO: renamed from: Kc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3272m {

    /* JADX INFO: renamed from: h */
    public static final boolean f10973h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a */
    public final C3278s f10974a;

    /* JADX INFO: renamed from: b */
    public final C1236a f10975b;

    /* JADX INFO: renamed from: c */
    public final C3697d f10976c;

    /* JADX INFO: renamed from: d */
    public final b f10977d;

    /* JADX INFO: renamed from: e */
    public final C3284y f10978e;

    /* JADX INFO: renamed from: f */
    public final a f10979f;

    /* JADX INFO: renamed from: g */
    public final C3262c f10980g;

    /* JADX INFO: renamed from: Kc.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final c f10981a;

        /* JADX INFO: renamed from: b */
        public final C18455a.c f10982b = C18455a.m24592a(C13449BR.friendsSetting, new C25979a());

        /* JADX INFO: renamed from: c */
        public int f10983c;

        /* JADX INFO: renamed from: Kc.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C25979a implements C18455a.b<RunnableC3269j<?>> {
            public C25979a() {
            }

            @Override // p642fd.C18455a.b
            /* JADX INFO: renamed from: a */
            public final RunnableC3269j<?> mo5152a() {
                a aVar = a.this;
                return new RunnableC3269j<>(aVar.f10981a, aVar.f10982b);
            }
        }

        public a(c cVar) {
            this.f10981a = cVar;
        }
    }

    /* JADX INFO: renamed from: Kc.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ExecutorServiceC3970a f10985a;

        /* JADX INFO: renamed from: b */
        public final ExecutorServiceC3970a f10986b;

        /* JADX INFO: renamed from: c */
        public final ExecutorServiceC3970a f10987c;

        /* JADX INFO: renamed from: d */
        public final ExecutorServiceC3970a f10988d;

        /* JADX INFO: renamed from: e */
        public final C3272m f10989e;

        /* JADX INFO: renamed from: f */
        public final C3272m f10990f;

        /* JADX INFO: renamed from: g */
        public final C18455a.c f10991g = C18455a.m24592a(C13449BR.friendsSetting, new a());

        /* JADX INFO: renamed from: Kc.m$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements C18455a.b<C3273n<?>> {
            public a() {
            }

            @Override // p642fd.C18455a.b
            /* JADX INFO: renamed from: a */
            public final C3273n<?> mo5152a() {
                b bVar = b.this;
                return new C3273n<>(bVar.f10985a, bVar.f10986b, bVar.f10987c, bVar.f10988d, bVar.f10989e, bVar.f10990f, bVar.f10991g);
            }
        }

        public b(ExecutorServiceC3970a executorServiceC3970a, ExecutorServiceC3970a executorServiceC3970a2, ExecutorServiceC3970a executorServiceC3970a3, ExecutorServiceC3970a executorServiceC3970a4, C3272m c3272m, C3272m c3272m2) {
            this.f10985a = executorServiceC3970a;
            this.f10986b = executorServiceC3970a2;
            this.f10987c = executorServiceC3970a3;
            this.f10988d = executorServiceC3970a4;
            this.f10989e = c3272m;
            this.f10990f = c3272m2;
        }
    }

    /* JADX INFO: renamed from: Kc.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final C0793j f10993a;

        /* JADX INFO: renamed from: b */
        public volatile InterfaceC3694a f10994b;

        public c(C0793j c0793j) {
            this.f10993a = c0793j;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC3694a m5153a() {
            if (this.f10994b == null) {
                synchronized (this) {
                    try {
                        if (this.f10994b == null) {
                            File cacheDir = ((Context) ((C1107C) this.f10993a.f2672a).f3406b).getCacheDir();
                            C3696c c3696c = null;
                            File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                            if (file != null && (file.isDirectory() || file.mkdirs())) {
                                c3696c = new C3696c(file);
                            }
                            this.f10994b = c3696c;
                        }
                        if (this.f10994b == null) {
                            this.f10994b = new C12941N0();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f10994b;
        }
    }

    /* JADX INFO: renamed from: Kc.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a */
        public final C3273n<?> f10995a;

        /* JADX INFO: renamed from: b */
        public final C8489i f10996b;

        public d(C8489i c8489i, C3273n c3273n) {
            this.f10996b = c8489i;
            this.f10995a = c3273n;
        }
    }

    public C3272m(C3697d c3697d, C0793j c0793j, ExecutorServiceC3970a executorServiceC3970a, ExecutorServiceC3970a executorServiceC3970a2, ExecutorServiceC3970a executorServiceC3970a3, ExecutorServiceC3970a executorServiceC3970a4) throws Throwable {
        this.f10976c = c3697d;
        c cVar = new c(c0793j);
        C3262c c3262c = new C3262c();
        this.f10980g = c3262c;
        synchronized (this) {
            try {
                synchronized (c3262c) {
                    try {
                        try {
                            c3262c.f10887d = this;
                        } catch (Throwable th2) {
                            th = th2;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                this.f10975b = new C1236a(2);
                this.f10974a = new C3278s();
                this.f10977d = new b(executorServiceC3970a, executorServiceC3970a2, executorServiceC3970a3, executorServiceC3970a4, this, this);
                this.f10979f = new a(cVar);
                this.f10978e = new C3284y();
                c3697d.f12577d = this;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5146e(InterfaceC3281v interfaceC3281v) {
        if (!(interfaceC3281v instanceof C3275p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C3275p) interfaceC3281v).m5164d();
    }

    /* JADX INFO: renamed from: a */
    public final d m5147a(C16269e c16269e, Object obj, InterfaceC2361f interfaceC2361f, int i10, int i11, Class cls, Class cls2, EnumC16271g enumC16271g, AbstractC3271l abstractC3271l, C18269b c18269b, boolean z10, boolean z11, C2364i c2364i, boolean z12, boolean z13, boolean z14, C8489i c8489i, Executor executor) {
        long jElapsedRealtimeNanos;
        if (f10973h) {
            int i12 = C18275h.f58749a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.f10975b.getClass();
        C3274o c3274o = new C3274o(obj, interfaceC2361f, i10, i11, c18269b, cls, cls2, c2364i);
        synchronized (this) {
            try {
                C3275p<?> c3275pM5148b = m5148b(c3274o, z12, jElapsedRealtimeNanos);
                if (c3275pM5148b == null) {
                    return m5151f(c16269e, obj, interfaceC2361f, i10, i11, cls, cls2, enumC16271g, abstractC3271l, c18269b, z10, z11, c2364i, z12, z13, z14, c8489i, executor, c3274o, jElapsedRealtimeNanos);
                }
                c8489i.m11008i(c3275pM5148b, EnumC2356a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C3275p<?> m5148b(C3274o c3274o, boolean z10, long j10) {
        C3275p<?> c3275p;
        Object obj;
        C3272m c3272m;
        C3274o c3274o2;
        C3275p<?> c3275p2;
        if (z10) {
            C3262c c3262c = this.f10980g;
            synchronized (c3262c) {
                C3262c.a aVar = (C3262c.a) c3262c.f10885b.get(c3274o);
                if (aVar == null) {
                    c3275p = null;
                } else {
                    c3275p = aVar.get();
                    if (c3275p == null) {
                        c3262c.m5119b(aVar);
                    }
                }
            }
            if (c3275p != null) {
                c3275p.m5161a();
            }
            if (c3275p != null) {
                if (f10973h) {
                    int i10 = C18275h.f58749a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(c3274o);
                }
                return c3275p;
            }
            C3697d c3697d = this.f10976c;
            synchronized (c3697d) {
                C18276i.a aVar2 = (C18276i.a) c3697d.f58750a.remove(c3274o);
                if (aVar2 == null) {
                    obj = null;
                } else {
                    c3697d.f58752c -= (long) aVar2.f58754b;
                    obj = aVar2.f58753a;
                }
            }
            InterfaceC3281v interfaceC3281v = (InterfaceC3281v) obj;
            if (interfaceC3281v == null) {
                c3272m = this;
                c3274o2 = c3274o;
                c3275p2 = null;
            } else if (interfaceC3281v instanceof C3275p) {
                c3275p2 = (C3275p) interfaceC3281v;
                c3272m = this;
                c3274o2 = c3274o;
            } else {
                c3272m = this;
                c3274o2 = c3274o;
                c3275p2 = new C3275p<>(interfaceC3281v, true, true, c3274o2, c3272m);
            }
            if (c3275p2 != null) {
                c3275p2.m5161a();
                c3272m.f10980g.m5118a(c3274o2, c3275p2);
            }
            if (c3275p2 != null) {
                if (f10973h) {
                    int i11 = C18275h.f58749a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(c3274o2);
                }
                return c3275p2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m5149c(C3273n c3273n, C3274o c3274o, C3275p c3275p) {
        if (c3275p != null) {
            try {
                if (c3275p.f11038a) {
                    this.f10980g.m5118a(c3274o, c3275p);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3278s c3278s = this.f10974a;
        c3278s.getClass();
        HashMap map = (HashMap) (c3273n.f10999H ? c3278s.f11054b : c3278s.f11053a);
        if (c3273n.equals(map.get(c3274o))) {
            map.remove(c3274o);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5150d(C3274o c3274o, C3275p c3275p) {
        C3262c c3262c = this.f10980g;
        synchronized (c3262c) {
            C3262c.a aVar = (C3262c.a) c3262c.f10885b.remove(c3274o);
            if (aVar != null) {
                aVar.f10890c = null;
                aVar.clear();
            }
        }
        if (c3275p.f11038a) {
            this.f10976c.m24284d(c3274o, c3275p);
        } else {
            this.f10978e.m5172a(c3275p, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final d m5151f(C16269e c16269e, Object obj, InterfaceC2361f interfaceC2361f, int i10, int i11, Class cls, Class cls2, EnumC16271g enumC16271g, AbstractC3271l abstractC3271l, C18269b c18269b, boolean z10, boolean z11, C2364i c2364i, boolean z12, boolean z13, boolean z14, C8489i c8489i, Executor executor, C3274o c3274o, long j10) {
        Executor executor2;
        C3278s c3278s = this.f10974a;
        C3273n c3273n = (C3273n) ((HashMap) (z14 ? c3278s.f11054b : c3278s.f11053a)).get(c3274o);
        if (c3273n != null) {
            c3273n.m5154a(c8489i, executor);
            if (f10973h) {
                int i12 = C18275h.f58749a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(c3274o);
            }
            return new d(c8489i, c3273n);
        }
        C3273n c3273n2 = (C3273n) this.f10977d.f10991g.m24594a();
        synchronized (c3273n2) {
            c3273n2.f11019l = c3274o;
            c3273n2.f11020x = z12;
            c3273n2.f11021y = z13;
            c3273n2.f10999H = z14;
        }
        a aVar = this.f10979f;
        RunnableC3269j<R> runnableC3269j = (RunnableC3269j) aVar.f10982b.m24594a();
        int i13 = aVar.f10983c;
        aVar.f10983c = i13 + 1;
        C3268i<R> c3268i = runnableC3269j.f10934a;
        c3268i.f10907c = c16269e;
        c3268i.f10908d = obj;
        c3268i.f10918n = interfaceC2361f;
        c3268i.f10909e = i10;
        c3268i.f10910f = i11;
        c3268i.f10920p = abstractC3271l;
        c3268i.f10911g = cls;
        c3268i.f10912h = runnableC3269j.f10940d;
        c3268i.f10915k = cls2;
        c3268i.f10919o = enumC16271g;
        c3268i.f10913i = c2364i;
        c3268i.f10914j = c18269b;
        c3268i.f10921q = z10;
        c3268i.f10922r = z11;
        runnableC3269j.f10948h = c16269e;
        runnableC3269j.f10949j = interfaceC2361f;
        runnableC3269j.f10950k = enumC16271g;
        runnableC3269j.f10951l = c3274o;
        runnableC3269j.f10952x = i10;
        runnableC3269j.f10953y = i11;
        runnableC3269j.f10923H = abstractC3271l;
        runnableC3269j.f10929V = z14;
        runnableC3269j.f10924L = c2364i;
        runnableC3269j.f10925M = c3273n2;
        runnableC3269j.f10926Q = i13;
        runnableC3269j.f10928U = RunnableC3269j.e.INITIALIZE;
        runnableC3269j.f10930W = obj;
        C3278s c3278s2 = this.f10974a;
        c3278s2.getClass();
        ((HashMap) (c3273n2.f10999H ? c3278s2.f11054b : c3278s2.f11053a)).put(c3274o, c3273n2);
        c3273n2.m5154a(c8489i, executor);
        synchronized (c3273n2) {
            c3273n2.f11006W = runnableC3269j;
            RunnableC3269j.f fVarM5132r = runnableC3269j.m5132r(RunnableC3269j.f.INITIALIZE);
            if (fVarM5132r == RunnableC3269j.f.RESOURCE_CACHE || fVarM5132r == RunnableC3269j.f.DATA_CACHE) {
                executor2 = c3273n2.f11015g;
            } else {
                executor2 = c3273n2.f11021y ? c3273n2.f11017j : c3273n2.f11016h;
            }
            executor2.execute(runnableC3269j);
        }
        if (f10973h) {
            int i14 = C18275h.f58749a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(c3274o);
        }
        return new d(c8489i, c3273n2);
    }
}
