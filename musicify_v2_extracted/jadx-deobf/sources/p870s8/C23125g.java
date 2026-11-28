package p870s8;

import android.os.SystemClock;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.exoplayer2.C16311C;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import p006A6.C0077c;
import p017Ah.C0135a;
import p052C8.C0569d;
import p096E8.C1034e;
import p1000zh.AbstractC25917c;
import p1000zh.EnumC25915a;
import p108F.C1199a;
import p133G3.C1491f;
import p188Ih.C2407e;
import p188Ih.C2409g;
import p188Ih.C2413k;
import p188Ih.C2415m;
import p188Ih.C2417o;
import p188Ih.C2422t;
import p195J3.C2537z;
import p196J4.C2626R2;
import p196J4.C2729k0;
import p311Oh.C4505b;
import p394Sh.AbstractC6205a;
import p394Sh.AbstractC6206b;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p603dc.C18088c;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p922w2.C24287b;
import p979yh.C25431a;

/* JADX INFO: renamed from: s8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23125g implements InterfaceC23124f {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f77203n = 0;

    /* JADX INFO: renamed from: a */
    public final C0569d f77204a;

    /* JADX INFO: renamed from: b */
    public final C2422t f77205b;

    /* JADX INFO: renamed from: c */
    public C2407e.b f77206c;

    /* JADX INFO: renamed from: d */
    public final C2422t f77207d;

    /* JADX INFO: renamed from: e */
    public C2407e.b f77208e;

    /* JADX INFO: renamed from: f */
    public final C2422t f77209f;

    /* JADX INFO: renamed from: g */
    public C0135a f77210g;

    /* JADX INFO: renamed from: h */
    public C1199a f77211h;

    /* JADX INFO: renamed from: i */
    public final C7846b f77212i;

    /* JADX INFO: renamed from: j */
    public C1199a f77213j;

    /* JADX INFO: renamed from: k */
    public EnumC23303d f77214k;

    /* JADX INFO: renamed from: l */
    public C1034e f77215l;

    /* JADX INFO: renamed from: m */
    public volatile int f77216m = 0;

    public C23125g() {
        C2626R2 c2626r2 = new C2626R2(this);
        C2537z c2537z = new C2537z(4);
        C1491f c1491f = new C1491f();
        C0569d c0569d = new C0569d();
        c0569d.f1922a = new HashMap<>();
        c0569d.f1923b = new HashMap<>();
        c0569d.f1924c = C16311C.TIME_UNSET;
        this.f77204a = c0569d;
        this.f77211h = new C1199a();
        this.f77213j = new C1199a();
        this.f77210g = new C0135a();
        this.f77212i = new C7846b();
        C0077c c0077c = new C0077c(this);
        EnumC25915a enumC25915a = EnumC25915a.BUFFER;
        this.f77205b = new C2422t(AbstractC25917c.m32264c(c0077c, enumC25915a).m32268e(C25431a.m31570a()).m32269f());
        this.f77207d = new C2422t(AbstractC25917c.m32264c(new C2729k0(this, 4), enumC25915a).m32268e(C25431a.m31570a()).m32269f());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C4505b c4505b = C7482a.f25398b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        this.f77209f = new C2422t(new C2409g(new C2415m(new C2415m(new C2417o(new C2413k(Math.max(0L, 1L), Math.max(0L, 1L), c4505b)).m32268e(C7482a.f25399c), c2626r2), c2537z), c1491f).m32268e(C25431a.m31570a()).m32269f());
    }

    @Override // p870s8.InterfaceC23124f
    /* JADX INFO: renamed from: a */
    public final void mo29412a() {
        if (this.f77206c.f7774b.mo318e()) {
            return;
        }
        EnumC23303d enumC23303d = EnumC23303d.SERVICE_CANCEL_ALL;
        this.f77214k = enumC23303d;
        this.f77206c.mo3796c(new C24287b(null, enumC23303d));
        C0569d c0569d = this.f77204a;
        synchronized (c0569d) {
            c0569d.f1922a.clear();
            c0569d.f1923b.clear();
            c0569d.f1924c = C16311C.TIME_UNSET;
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m29413b() {
        if (this.f77216m < 0) {
            C18088c.m24075b("Downloader Service Count is < 0 " + this.f77216m + " checking the queue if there are items left ");
            C1034e c1034e = this.f77215l;
            if (c1034e != null) {
                this.f77216m = c1034e.f3278f.m2683b().size();
                if (this.f77216m == 0) {
                    m29415d();
                }
            }
        }
        return this.f77216m;
    }

    /* JADX INFO: renamed from: c */
    public final void m29414c(C23301b c23301b) {
        if (this.f77206c.f7774b.mo318e()) {
            return;
        }
        m29417f(c23301b, EnumC23303d.CANCEL);
        this.f77213j.remove(c23301b.getId());
        C0569d c0569d = this.f77204a;
        c0569d.getClass();
        synchronized (c0569d) {
            c0569d.f1922a.remove(c23301b);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29415d() {
        if (this.f77206c.f7774b.mo318e()) {
            return;
        }
        EnumC23303d enumC23303d = EnumC23303d.SERVICE_COMPLETE_ALL;
        this.f77214k = enumC23303d;
        this.f77206c.mo3796c(new C24287b(null, enumC23303d));
        C0569d c0569d = this.f77204a;
        synchronized (c0569d) {
            c0569d.f1922a.clear();
            c0569d.f1923b.clear();
            c0569d.f1924c = C16311C.TIME_UNSET;
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29416e(C23301b c23301b, C23301b c23301b2) {
        if (!this.f77206c.f7774b.mo318e()) {
            m29417f(c23301b2, EnumC23303d.IDLE);
        }
        C0569d c0569d = this.f77204a;
        c0569d.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c0569d) {
            try {
                Long l = c0569d.f1923b.get(c23301b);
                if (l != null) {
                    long jLongValue = l.longValue();
                    C0569d.b bVar = new C0569d.b();
                    c0569d.f1922a.put(c23301b2, bVar);
                    bVar.f1929e = jLongValue;
                    bVar.f1930f = jElapsedRealtime;
                    bVar.f1925a = C0569d.c.USER_INITIATED;
                    if (c23301b.equals(c23301b2)) {
                        c0569d.f1923b.remove(c23301b);
                    }
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m29417f(C23301b c23301b, EnumC23303d enumC23303d) {
        this.f77206c.mo3796c(new C24287b(c23301b, enumC23303d));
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
    /* JADX INFO: renamed from: g */
    public final void m29418g(InterfaceC23302c interfaceC23302c) {
        if (this.f77211h.containsKey(interfaceC23302c)) {
            return;
        }
        C0135a c0135a = new C0135a();
        C2422t c2422t = this.f77205b;
        c cVar = new c(1);
        cVar.f77219c = interfaceC23302c;
        c2422t.mo32265a(cVar);
        c0135a.mo316c(cVar);
        C2422t c2422t2 = this.f77207d;
        a aVar = new a(1);
        aVar.f77217c = interfaceC23302c;
        c2422t2.mo32265a(aVar);
        c0135a.mo316c(aVar);
        C7846b c7846b = this.f77212i;
        d dVar = new d();
        dVar.f77220b = interfaceC23302c;
        c7846b.mo32274d(dVar);
        c0135a.mo316c(dVar);
        if (interfaceC23302c.shouldReceiveDownloadProgress()) {
            interfaceC23302c.getIdForDownloadProgress();
            C2422t c2422t3 = this.f77209f;
            b bVar = new b(1);
            bVar.f77218c = interfaceC23302c;
            c2422t3.mo32265a(bVar);
            c0135a.mo316c(bVar);
        }
        this.f77211h.put(interfaceC23302c, c0135a);
        this.f77210g.mo316c(c0135a);
    }

    /* JADX INFO: renamed from: h */
    public final void m29419h(int i10) {
        this.f77216m = i10;
        this.f77206c.mo3796c(new C24287b(null, EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE));
    }

    /* JADX INFO: renamed from: s8.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC6206b {

        /* JADX INFO: renamed from: c */
        public InterfaceC23302c f77217c;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(Object obj) {
            C24287b c24287b = (C24287b) obj;
            this.f77217c.onDownloadEventData((C23301b) c24287b.f82021a, c24287b.f82022b);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: s8.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC6206b {

        /* JADX INFO: renamed from: c */
        public InterfaceC23302c f77218c;

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(Object obj) {
            Float f10;
            Map map = (Map) obj;
            InterfaceC23302c interfaceC23302c = this.f77218c;
            String idForDownloadProgress = interfaceC23302c.getIdForDownloadProgress();
            if (!map.containsKey(idForDownloadProgress) || (f10 = (Float) map.get(idForDownloadProgress)) == null) {
                return;
            }
            Objects.toString(map.get(idForDownloadProgress));
            interfaceC23302c.onDownloadProgressChanged(f10.floatValue());
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: s8.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC6206b {

        /* JADX INFO: renamed from: c */
        public InterfaceC23302c f77219c;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(Object obj) {
            C24287b c24287b = (C24287b) obj;
            this.f77219c.onDownloadStateChanged((C23301b) c24287b.f82021a, (EnumC23303d) c24287b.f82022b);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: s8.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC6205a<C10530b<BaseContentItem>> {

        /* JADX INFO: renamed from: b */
        public InterfaceC23302c f77220b;

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object obj) {
            InterfaceC23302c interfaceC23302c = this.f77220b;
            interfaceC23302c.getClass();
            interfaceC23302c.onCollectionsDownloadedRefresh();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
        }
    }
}
