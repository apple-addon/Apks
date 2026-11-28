package Kc;

import Ei.C;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.apple.android.music.library3.N0;
import com.apple.android.music.playback.BR;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f10849h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f10850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F2.a f10851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Mc.d f10852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f10853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f10854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f10855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Kc.c f10856g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f10857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.a.c f10858b = p124fd.a.a(BR.friendsSetting, new C0095a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10859c;

        /* JADX INFO: renamed from: Kc.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0095a implements fd.a.b<j<?>> {
            public C0095a() {
            }

            @Override // fd.a.b
            public final j<?> a() {
                a aVar = a.this;
                return new j<>(aVar.f10857a, aVar.f10858b);
            }
        }

        public a(c cVar) {
            this.f10857a = cVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nc.a f10861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nc.a f10862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Nc.a f10863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Nc.a f10864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final m f10865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final m f10866f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final fd.a.c f10867g = p124fd.a.a(BR.friendsSetting, new a());

        /* JADX INFO: compiled from: MusicApp */
        public class a implements fd.a.b<n<?>> {
            public a() {
            }

            @Override // fd.a.b
            public final n<?> a() {
                b bVar = b.this;
                return new n<>(bVar.f10861a, bVar.f10862b, bVar.f10863c, bVar.f10864d, bVar.f10865e, bVar.f10866f, bVar.f10867g);
            }
        }

        public b(Nc.a aVar, Nc.a aVar2, Nc.a aVar3, Nc.a aVar4, m mVar, m mVar2) {
            this.f10861a = aVar;
            this.f10862b = aVar2;
            this.f10863c = aVar3;
            this.f10864d = aVar4;
            this.f10865e = mVar;
            this.f10866f = mVar2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D5.j f10869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Mc.a f10870b;

        public c(D5.j jVar) {
            this.f10869a = jVar;
        }

        public final Mc.a a() {
            if (this.f10870b == null) {
                synchronized (this) {
                    try {
                        if (this.f10870b == null) {
                            File cacheDir = ((Context) ((C) this.f10869a.f2670a).f3398b).getCacheDir();
                            Mc.c cVar = null;
                            File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                            if (file != null && (file.isDirectory() || file.mkdirs())) {
                                cVar = new Mc.c(file);
                            }
                            this.f10870b = cVar;
                        }
                        if (this.f10870b == null) {
                            this.f10870b = new N0();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f10870b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n<?> f10871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p015ad.i f10872b;

        public d(p015ad.i iVar, n nVar) {
            this.f10872b = iVar;
            this.f10871a = nVar;
        }
    }

    public m(Mc.d dVar, D5.j jVar, Nc.a aVar, Nc.a aVar2, Nc.a aVar3, Nc.a aVar4) throws Throwable {
        this.f10852c = dVar;
        c cVar = new c(jVar);
        Kc.c cVar2 = new Kc.c();
        this.f10856g = cVar2;
        synchronized (this) {
            try {
                synchronized (cVar2) {
                    try {
                        try {
                            cVar2.f10765d = this;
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
                this.f10851b = new F2.a(2);
                this.f10850a = new s();
                this.f10853d = new b(aVar, aVar2, aVar3, aVar4, this, this);
                this.f10855f = new a(cVar);
                this.f10854e = new y();
                dVar.f12425d = this;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public static void e(v vVar) {
        if (!(vVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) vVar).d();
    }

    public final d a(com.bumptech.glide.e eVar, Object obj, Ic.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.g gVar, l lVar, p103ed.b bVar, boolean z10, boolean z11, Ic.i iVar, boolean z12, boolean z13, boolean z14, p015ad.i iVar2, Executor executor) {
        long jElapsedRealtimeNanos;
        if (f10849h) {
            int i12 = p103ed.h.f57232a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.f10851b.getClass();
        o oVar = new o(obj, fVar, i10, i11, bVar, cls, cls2, iVar);
        synchronized (this) {
            try {
                p<?> pVarB = b(oVar, z12, jElapsedRealtimeNanos);
                if (pVarB == null) {
                    return f(eVar, obj, fVar, i10, i11, cls, cls2, gVar, lVar, bVar, z10, z11, iVar, z12, z13, z14, iVar2, executor, oVar, jElapsedRealtimeNanos);
                }
                iVar2.i(pVarB, Ic.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final p<?> b(o oVar, boolean z10, long j10) {
        p<?> pVar;
        Object obj;
        m mVar;
        o oVar2;
        p<?> pVar2;
        if (z10) {
            Kc.c cVar = this.f10856g;
            synchronized (cVar) {
                Kc.c.a aVar = (Kc.c.a) cVar.f10763b.get(oVar);
                if (aVar == null) {
                    pVar = null;
                } else {
                    pVar = aVar.get();
                    if (pVar == null) {
                        cVar.b(aVar);
                    }
                }
            }
            if (pVar != null) {
                pVar.a();
            }
            if (pVar != null) {
                if (f10849h) {
                    int i10 = p103ed.h.f57232a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(oVar);
                }
                return pVar;
            }
            Mc.d dVar = this.f10852c;
            synchronized (dVar) {
                ed.i.a aVar2 = (ed.i.a) dVar.f57233a.remove(oVar);
                if (aVar2 == null) {
                    obj = null;
                } else {
                    dVar.f57235c -= (long) aVar2.f57237b;
                    obj = aVar2.f57236a;
                }
            }
            v vVar = (v) obj;
            if (vVar == null) {
                mVar = this;
                oVar2 = oVar;
                pVar2 = null;
            } else if (vVar instanceof p) {
                pVar2 = (p) vVar;
                mVar = this;
                oVar2 = oVar;
            } else {
                mVar = this;
                oVar2 = oVar;
                pVar2 = new p<>(vVar, true, true, oVar2, mVar);
            }
            if (pVar2 != null) {
                pVar2.a();
                mVar.f10856g.a(oVar2, pVar2);
            }
            if (pVar2 != null) {
                if (f10849h) {
                    int i11 = p103ed.h.f57232a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(oVar2);
                }
                return pVar2;
            }
        }
        return null;
    }

    public final synchronized void c(n nVar, o oVar, p pVar) {
        if (pVar != null) {
            try {
                if (pVar.f10913a) {
                    this.f10856g.a(oVar, pVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        s sVar = this.f10850a;
        sVar.getClass();
        HashMap map = (HashMap) (nVar.f10875H ? sVar.f10929b : sVar.f10928a);
        if (nVar.equals(map.get(oVar))) {
            map.remove(oVar);
        }
    }

    public final void d(o oVar, p pVar) {
        Kc.c cVar = this.f10856g;
        synchronized (cVar) {
            Kc.c.a aVar = (Kc.c.a) cVar.f10763b.remove(oVar);
            if (aVar != null) {
                aVar.f10768c = null;
                aVar.clear();
            }
        }
        if (pVar.f10913a) {
            this.f10852c.d(oVar, pVar);
        } else {
            this.f10854e.a(pVar, false);
        }
    }

    public final d f(com.bumptech.glide.e eVar, Object obj, Ic.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.g gVar, l lVar, p103ed.b bVar, boolean z10, boolean z11, Ic.i iVar, boolean z12, boolean z13, boolean z14, p015ad.i iVar2, Executor executor, o oVar, long j10) {
        Executor executor2;
        s sVar = this.f10850a;
        n nVar = (n) ((HashMap) (z14 ? sVar.f10929b : sVar.f10928a)).get(oVar);
        if (nVar != null) {
            nVar.a(iVar2, executor);
            if (f10849h) {
                int i12 = p103ed.h.f57232a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(oVar);
            }
            return new d(iVar2, nVar);
        }
        n nVar2 = (n) this.f10853d.f10867g.a();
        synchronized (nVar2) {
            nVar2.l = oVar;
            nVar2.f10895x = z12;
            nVar2.f10896y = z13;
            nVar2.f10875H = z14;
        }
        a aVar = this.f10855f;
        j<R> jVar = (j) aVar.f10858b.a();
        int i13 = aVar.f10859c;
        aVar.f10859c = i13 + 1;
        i<R> iVar3 = jVar.f10811a;
        iVar3.f10785c = eVar;
        iVar3.f10786d = obj;
        iVar3.f10795n = fVar;
        iVar3.f10787e = i10;
        iVar3.f10788f = i11;
        iVar3.f10797p = lVar;
        iVar3.f10789g = cls;
        iVar3.f10790h = jVar.f10817d;
        iVar3.f10793k = cls2;
        iVar3.f10796o = gVar;
        iVar3.f10791i = iVar;
        iVar3.f10792j = bVar;
        iVar3.f10798q = z10;
        iVar3.f10799r = z11;
        jVar.f10825h = eVar;
        jVar.f10826j = fVar;
        jVar.f10827k = gVar;
        jVar.l = oVar;
        jVar.f10828x = i10;
        jVar.f10829y = i11;
        jVar.f10800H = lVar;
        jVar.f10806V = z14;
        jVar.f10801L = iVar;
        jVar.f10802M = nVar2;
        jVar.f10803Q = i13;
        jVar.f10805U = j.e.INITIALIZE;
        jVar.f10807W = obj;
        s sVar2 = this.f10850a;
        sVar2.getClass();
        ((HashMap) (nVar2.f10875H ? sVar2.f10929b : sVar2.f10928a)).put(oVar, nVar2);
        nVar2.a(iVar2, executor);
        synchronized (nVar2) {
            nVar2.f10882W = jVar;
            j.f fVarR = jVar.r(j.f.INITIALIZE);
            if (fVarR == j.f.RESOURCE_CACHE || fVarR == j.f.DATA_CACHE) {
                executor2 = nVar2.f10891g;
            } else {
                executor2 = nVar2.f10896y ? nVar2.f10893j : nVar2.f10892h;
            }
            executor2.execute(jVar);
        }
        if (f10849h) {
            int i14 = p103ed.h.f57232a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(oVar);
        }
        return new d(iVar2, nVar2);
    }
}
