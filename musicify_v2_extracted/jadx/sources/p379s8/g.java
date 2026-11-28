package p379s8;

import F.C1093a;
import G3.f;
import Ih.e;
import Ih.k;
import Ih.m;
import Ih.o;
import Ih.t;
import J3.C1368z;
import J4.C1420k0;
import J4.R2;
import android.os.SystemClock;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.exoplayer2.C;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f75472n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C8.d f75473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f75474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e.b f75475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f75476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e.b f75477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f75478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ah.a f75479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1093a f75480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Xh.b f75481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1093a f75482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p398t8.d f75483k;
    public E8.e l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile int f75484m = 0;

    public g() {
        R2 r10 = new R2(this);
        C1368z c1368z = new C1368z(4);
        f fVar = new f();
        C8.d dVar = new C8.d();
        dVar.f1926a = new HashMap<>();
        dVar.f1927b = new HashMap<>();
        dVar.f1928c = C.TIME_UNSET;
        this.f75473a = dVar;
        this.f75480h = new C1093a();
        this.f75482j = new C1093a();
        this.f75479g = new Ah.a();
        this.f75481i = new Xh.b();
        A6.c cVar = new A6.c(this);
        p522zh.a aVar = p522zh.a.BUFFER;
        this.f75474b = new t(p522zh.c.c(cVar, aVar).e(p502yh.a.a()).f());
        this.f75476d = new t(p522zh.c.c(new C1420k0(this, 4), aVar).e(p502yh.a.a()).f());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Oh.b bVar = Wh.a.f25061b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        this.f75478f = new t(new Ih.g(new m(new m(new o(new k(Math.max(0L, 1L), Math.max(0L, 1L), bVar)).e(Wh.a.f25062c), r10), c1368z), fVar).e(p502yh.a.a()).f());
    }

    @Override // p379s8.f
    public final void a() {
        if (this.f75475c.f7689b.e()) {
            return;
        }
        p398t8.d dVar = p398t8.d.SERVICE_CANCEL_ALL;
        this.f75483k = dVar;
        this.f75475c.c(new p448w2.b(null, dVar));
        C8.d dVar2 = this.f75473a;
        synchronized (dVar2) {
            dVar2.f1926a.clear();
            dVar2.f1927b.clear();
            dVar2.f1928c = C.TIME_UNSET;
            Unit unit = Unit.f62964a;
        }
    }

    public final int b() {
        if (this.f75484m < 0) {
            p080dc.c.b("Downloader Service Count is < 0 " + this.f75484m + " checking the queue if there are items left ");
            E8.e eVar = this.l;
            if (eVar != null) {
                this.f75484m = eVar.f3273f.b().size();
                if (this.f75484m == 0) {
                    d();
                }
            }
        }
        return this.f75484m;
    }

    public final void c(p398t8.b bVar) {
        if (this.f75475c.f7689b.e()) {
            return;
        }
        f(bVar, p398t8.d.CANCEL);
        this.f75482j.remove(bVar.getId());
        C8.d dVar = this.f75473a;
        dVar.getClass();
        synchronized (dVar) {
            dVar.f1926a.remove(bVar);
        }
    }

    public final void d() {
        if (this.f75475c.f7689b.e()) {
            return;
        }
        p398t8.d dVar = p398t8.d.SERVICE_COMPLETE_ALL;
        this.f75483k = dVar;
        this.f75475c.c(new p448w2.b(null, dVar));
        C8.d dVar2 = this.f75473a;
        synchronized (dVar2) {
            dVar2.f1926a.clear();
            dVar2.f1927b.clear();
            dVar2.f1928c = C.TIME_UNSET;
            Unit unit = Unit.f62964a;
        }
    }

    public final void e(p398t8.b bVar, p398t8.b bVar2) {
        if (!this.f75475c.f7689b.e()) {
            f(bVar2, p398t8.d.IDLE);
        }
        C8.d dVar = this.f75473a;
        dVar.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (dVar) {
            try {
                Long l = dVar.f1927b.get(bVar);
                if (l != null) {
                    long jLongValue = l.longValue();
                    C8.d.b bVar3 = new C8.d.b();
                    dVar.f1926a.put(bVar2, bVar3);
                    bVar3.f1933e = jLongValue;
                    bVar3.f1934f = jElapsedRealtime;
                    bVar3.f1929a = C8.d.c.USER_INITIATED;
                    if (bVar.equals(bVar2)) {
                        dVar.f1927b.remove(bVar);
                    }
                    Unit unit = Unit.f62964a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(p398t8.b bVar, p398t8.d dVar) {
        this.f75475c.c(new p448w2.b(bVar, dVar));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(p398t8.c cVar) {
        if (this.f75480h.containsKey(cVar)) {
            return;
        }
        Ah.a aVar = new Ah.a();
        t tVar = this.f75474b;
        c cVar2 = new c(1);
        cVar2.f75487c = cVar;
        tVar.a(cVar2);
        aVar.c(cVar2);
        t tVar2 = this.f75476d;
        a aVar2 = new a(1);
        aVar2.f75485c = cVar;
        tVar2.a(aVar2);
        aVar.c(aVar2);
        Xh.b bVar = this.f75481i;
        d dVar = new d();
        dVar.f75488b = cVar;
        bVar.d(dVar);
        aVar.c(dVar);
        if (cVar.shouldReceiveDownloadProgress()) {
            cVar.getIdForDownloadProgress();
            t tVar3 = this.f75478f;
            b bVar2 = new b(1);
            bVar2.f75486c = cVar;
            tVar3.a(bVar2);
            aVar.c(bVar2);
        }
        this.f75480h.put(cVar, aVar);
        this.f75479g.c(aVar);
    }

    public final void h(int i10) {
        this.f75484m = i10;
        this.f75475c.c(new p448w2.b(null, p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p398t8.c f75485c;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zk.b
        public final void c(Object obj) {
            p448w2.b bVar = (p448w2.b) obj;
            this.f75485c.onDownloadEventData((p398t8.b) bVar.f80194a, bVar.f80195b);
        }

        @Override // zk.b
        public final void b() {
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p398t8.c f75486c;

        @Override // zk.b
        public final void c(Object obj) {
            Float f10;
            Map map = (Map) obj;
            p398t8.c cVar = this.f75486c;
            String idForDownloadProgress = cVar.getIdForDownloadProgress();
            if (!map.containsKey(idForDownloadProgress) || (f10 = (Float) map.get(idForDownloadProgress)) == null) {
                return;
            }
            Objects.toString(map.get(idForDownloadProgress));
            cVar.onDownloadProgressChanged(f10.floatValue());
        }

        @Override // zk.b
        public final void b() {
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p398t8.c f75487c;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zk.b
        public final void c(Object obj) {
            p448w2.b bVar = (p448w2.b) obj;
            this.f75487c.onDownloadStateChanged((p398t8.b) bVar.f80194a, (p398t8.d) bVar.f80195b);
        }

        @Override // zk.b
        public final void b() {
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Sh.a<com.apple.android.mediaservices.utils.b<BaseContentItem>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p398t8.c f75488b;

        @Override // p522zh.k
        public final void c(Object obj) {
            p398t8.c cVar = this.f75488b;
            cVar.getClass();
            cVar.onCollectionsDownloadedRefresh();
        }

        @Override // p522zh.k
        public final void b() {
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
        }
    }
}
