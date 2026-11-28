package p279N5;

import ai.C8541r;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Trace;
import androidx.work.AbstractC9554c;
import androidx.work.C9552a;
import androidx.work.C9553b;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.C9577u;
import androidx.work.impl.utils.C9579w;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p048C4.C0558f;
import p106Ei.C1118N;
import p258M5.AbstractC3633l;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p258M5.C3628g;
import p258M5.C3634m;
import p292Nj.AbstractC4044C;
import p292Nj.C4101g;
import p292Nj.C4128t0;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4124r0;
import p403T5.InterfaceC6359a;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6641b;
import p443V5.C7046c;
import p625ei.InterfaceC18310e;
import p892u5.C23421a;

/* JADX INFO: renamed from: N5.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3890j0 {

    /* JADX INFO: renamed from: a */
    public final C6665z f13215a;

    /* JADX INFO: renamed from: b */
    public final Context f13216b;

    /* JADX INFO: renamed from: c */
    public final String f13217c;

    /* JADX INFO: renamed from: d */
    public final WorkerParameters.C9551a f13218d;

    /* JADX INFO: renamed from: e */
    public final C7046c f13219e;

    /* JADX INFO: renamed from: f */
    public final C9552a f13220f;

    /* JADX INFO: renamed from: g */
    public final C0558f f13221g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC6359a f13222h;

    /* JADX INFO: renamed from: i */
    public final WorkDatabase f13223i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC6617A f13224j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC6641b f13225k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f13226l;

    /* JADX INFO: renamed from: m */
    public final C4128t0 f13227m;

    /* JADX INFO: renamed from: N5.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C9552a f13228a;

        /* JADX INFO: renamed from: b */
        public final C7046c f13229b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC6359a f13230c;

        /* JADX INFO: renamed from: d */
        public final WorkDatabase f13231d;

        /* JADX INFO: renamed from: e */
        public final C6665z f13232e;

        /* JADX INFO: renamed from: f */
        public final ArrayList f13233f;

        /* JADX INFO: renamed from: g */
        public final Context f13234g;

        /* JADX INFO: renamed from: h */
        public WorkerParameters.C9551a f13235h;

        @SuppressLint({"LambdaLast"})
        public a(Context context, C9552a configuration, C7046c c7046c, InterfaceC6359a foregroundProcessor, WorkDatabase workDatabase, C6665z c6665z, ArrayList arrayList) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(configuration, "configuration");
            C19981l.m26525g(foregroundProcessor, "foregroundProcessor");
            this.f13228a = configuration;
            this.f13229b = c7046c;
            this.f13230c = foregroundProcessor;
            this.f13231d = workDatabase;
            this.f13232e = c6665z;
            this.f13233f = arrayList;
            Context applicationContext = context.getApplicationContext();
            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
            this.f13234g = applicationContext;
            this.f13235h = new WorkerParameters.C9551a();
        }
    }

    /* JADX INFO: renamed from: N5.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: N5.j0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final AbstractC9554c.a f13236a;

            public a() {
                this(0);
            }

            public a(int i10) {
                this.f13236a = new AbstractC9554c.a.C26114a();
            }
        }

        /* JADX INFO: renamed from: N5.j0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25988b extends b {

            /* JADX INFO: renamed from: a */
            public final AbstractC9554c.a f13237a;

            public C25988b(AbstractC9554c.a aVar) {
                this.f13237a = aVar;
            }
        }

        /* JADX INFO: renamed from: N5.j0$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public final int f13238a;

            public c() {
                this((Object) null);
            }

            public c(int i10) {
                this.f13238a = i10;
            }

            public /* synthetic */ c(Object obj) {
                this(-256);
            }
        }
    }

    public C3890j0(a aVar) {
        C6665z c6665z = aVar.f13232e;
        this.f13215a = c6665z;
        this.f13216b = aVar.f13234g;
        this.f13217c = c6665z.f22452a;
        this.f13218d = aVar.f13235h;
        this.f13219e = aVar.f13229b;
        C9552a c9552a = aVar.f13228a;
        this.f13220f = c9552a;
        this.f13221g = c9552a.f34573d;
        this.f13222h = aVar.f13230c;
        WorkDatabase workDatabase = aVar.f13231d;
        this.f13223i = workDatabase;
        this.f13224j = workDatabase.mo13940g();
        this.f13225k = workDatabase.mo13935b();
        ArrayList arrayList = aVar.f13233f;
        this.f13226l = arrayList;
        C10083v.m14454j0(arrayList, ",", null, null, null, 62);
        this.f13227m = C4130u0.m6259c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public static final Object m5970a(final C3890j0 c3890j0, AbstractC18775c abstractC18775c) {
        C3896m0 c3896m0;
        AbstractC3633l abstractC3633l;
        C9553b c9553bMo5640a;
        if (abstractC18775c instanceof C3896m0) {
            c3896m0 = (C3896m0) abstractC18775c;
            int i10 = c3896m0.f13252c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3896m0.f13252c = i10 - Integer.MIN_VALUE;
            } else {
                c3896m0 = new C3896m0(c3890j0, abstractC18775c);
            }
        } else {
            c3896m0 = new C3896m0(c3890j0, abstractC18775c);
        }
        Object objM6224f = c3896m0.f13250a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3896m0.f13252c;
        C9552a c9552a = c3890j0.f13220f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6224f);
                c9552a.f34582m.getClass();
                boolean zIsEnabled = Trace.isEnabled();
                C6665z c6665z = c3890j0.f13215a;
                String str = c6665z.f22475x;
                if (zIsEnabled && str != null) {
                    int iHashCode = c6665z.hashCode();
                    c9552a.f34582m.getClass();
                    C23421a.m29713a(iHashCode, str);
                }
                Callable callable = new Callable() { // from class: N5.g0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C3890j0 c3890j1 = this.f13205a;
                        C6665z c6665z2 = c3890j1.f13215a;
                        C3615C.b bVar = c6665z2.f22453b;
                        C3615C.b bVar2 = C3615C.b.ENQUEUED;
                        if (bVar != bVar2) {
                            int i12 = C3902p0.f13275a;
                            AbstractC3639r.m5643a().getClass();
                            return Boolean.TRUE;
                        }
                        if (c6665z2.m9024c() || (c6665z2.f22453b == bVar2 && c6665z2.f22462k > 0)) {
                            c3890j1.f13221g.getClass();
                            if (System.currentTimeMillis() < c6665z2.m9023a()) {
                                AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                                int i13 = C3902p0.f13275a;
                                abstractC3639rM5643a.getClass();
                                return Boolean.TRUE;
                            }
                        }
                        return Boolean.FALSE;
                    }
                };
                WorkDatabase workDatabase = c3890j0.f13223i;
                Object obj = null;
                if (((Boolean) workDatabase.runInTransaction(callable)).booleanValue()) {
                    return new b.c(obj);
                }
                boolean zM9024c = c6665z.m9024c();
                String str2 = c3890j0.f13217c;
                if (zM9024c) {
                    c9553bMo5640a = c6665z.f22456e;
                } else {
                    c9552a.f34575f.getClass();
                    String className = c6665z.f22455d;
                    C19981l.m26525g(className, "className");
                    int i12 = C3634m.f12423a;
                    try {
                        Object objNewInstance = Class.forName(className).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                        abstractC3633l = (AbstractC3633l) objNewInstance;
                    } catch (Exception unused) {
                        AbstractC3639r.m5643a().getClass();
                        abstractC3633l = null;
                    }
                    if (abstractC3633l == null) {
                        int i13 = C3902p0.f13275a;
                        AbstractC3639r.m5643a().getClass();
                        return new b.a(0);
                    }
                    c9553bMo5640a = abstractC3633l.mo5640a(C10083v.m14465u0(c3890j0.f13224j.mo8975l(str2), C0354c.m568l(c6665z.f22456e)));
                }
                UUID uuidFromString = UUID.fromString(str2);
                ArrayList arrayList = c3890j0.f13226l;
                C7046c c7046c = c3890j0.f13219e;
                C9579w c9579w = new C9579w(workDatabase, c7046c);
                C9577u c9577u = new C9577u(workDatabase, c3890j0.f13222h, c7046c);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.f34556a = uuidFromString;
                workerParameters.f34557b = c9553bMo5640a;
                workerParameters.f34558c = new HashSet(arrayList);
                workerParameters.f34559d = c3890j0.f13218d;
                workerParameters.f34560e = c6665z.f22462k;
                workerParameters.f34561f = c9552a.f34570a;
                workerParameters.f34562g = c9552a.f34571b;
                workerParameters.f34563h = c7046c;
                C3628g c3628g = c9552a.f34574e;
                workerParameters.f34564i = c3628g;
                workerParameters.f34565j = c9579w;
                workerParameters.f34566k = c9577u;
                try {
                    AbstractC9554c abstractC9554cM5633b = c3628g.m5633b(c3890j0.f13216b, c6665z.f22454c, workerParameters);
                    abstractC9554cM5633b.setUsed();
                    InterfaceC18310e.a aVar = c3896m0.getContext().get(InterfaceC4124r0.a.f13827a);
                    C19981l.m26522d(aVar);
                    InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) aVar;
                    interfaceC4124r0.mo6129G(new C3886h0(abstractC9554cM5633b, zIsEnabled, str, c3890j0));
                    Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: N5.i0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            boolean z10;
                            C3890j0 c3890j1 = this.f13213a;
                            InterfaceC6617A interfaceC6617A = c3890j1.f13224j;
                            String str3 = c3890j1.f13217c;
                            if (interfaceC6617A.mo8971h(str3) == C3615C.b.ENQUEUED) {
                                interfaceC6617A.mo8978o(C3615C.b.RUNNING, str3);
                                interfaceC6617A.mo8962A(str3);
                                interfaceC6617A.setStopReason(str3, -256);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return Boolean.valueOf(z10);
                        }
                    });
                    C19981l.m26524f(objRunInTransaction, "runInTransaction(...)");
                    if (!((Boolean) objRunInTransaction).booleanValue()) {
                        return new b.c((Object) null);
                    }
                    Object obj2 = null;
                    if (interfaceC4124r0.mo6133e0()) {
                        return new b.c(obj2);
                    }
                    C7046c.a aVar2 = c7046c.f23806d;
                    C19981l.m26524f(aVar2, "getMainThreadExecutor(...)");
                    AbstractC4044C abstractC4044CM1831d = C1118N.m1831d(aVar2);
                    C3898n0 c3898n0 = new C3898n0(c3890j0, abstractC9554cM5633b, c9577u, null);
                    c3896m0.f13252c = 1;
                    objM6224f = C4101g.m6224f(abstractC4044CM1831d, c3898n0, c3896m0);
                    if (objM6224f == enumC18475a) {
                        return enumC18475a;
                    }
                } catch (Throwable unused2) {
                    int i14 = C3902p0.f13275a;
                    AbstractC3639r.m5643a().getClass();
                    return new b.a(0);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6224f);
            }
            AbstractC9554c.a aVar3 = (AbstractC9554c.a) objM6224f;
            C19981l.m26522d(aVar3);
            return new b.C25988b(aVar3);
        } catch (CancellationException e10) {
            int i15 = C3902p0.f13275a;
            AbstractC3639r.m5643a().getClass();
            throw e10;
        } catch (Throwable unused3) {
            int i16 = C3902p0.f13275a;
            AbstractC3639r.m5643a().getClass();
            c9552a.getClass();
            return new b.a(0);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5971b(int i10) {
        C3615C.b bVar = C3615C.b.ENQUEUED;
        InterfaceC6617A interfaceC6617A = this.f13224j;
        String str = this.f13217c;
        interfaceC6617A.mo8978o(bVar, str);
        this.f13221g.getClass();
        interfaceC6617A.mo8983t(System.currentTimeMillis(), str);
        interfaceC6617A.mo8968e(this.f13215a.f22473v, str);
        interfaceC6617A.mo8966c(-1L, str);
        interfaceC6617A.setStopReason(str, i10);
    }

    /* JADX INFO: renamed from: c */
    public final void m5972c() {
        this.f13221g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC6617A interfaceC6617A = this.f13224j;
        String str = this.f13217c;
        interfaceC6617A.mo8983t(jCurrentTimeMillis, str);
        interfaceC6617A.mo8978o(C3615C.b.ENQUEUED, str);
        interfaceC6617A.mo8989z(str);
        interfaceC6617A.mo8968e(this.f13215a.f22473v, str);
        interfaceC6617A.mo8965b(str);
        interfaceC6617A.mo8966c(-1L, str);
    }

    /* JADX INFO: renamed from: d */
    public final void m5973d(AbstractC9554c.a result) {
        C19981l.m26525g(result, "result");
        String str = this.f13217c;
        ArrayList arrayListM14392v = C10076o.m14392v(str);
        while (true) {
            boolean zIsEmpty = arrayListM14392v.isEmpty();
            InterfaceC6617A interfaceC6617A = this.f13224j;
            if (zIsEmpty) {
                C9553b c9553b = ((AbstractC9554c.a.C26114a) result).f34586a;
                C19981l.m26524f(c9553b, "getOutputData(...)");
                interfaceC6617A.mo8968e(this.f13215a.f22473v, str);
                interfaceC6617A.mo8984u(str, c9553b);
                return;
            }
            String str2 = (String) C10080s.m14409M(arrayListM14392v);
            if (interfaceC6617A.mo8971h(str2) != C3615C.b.CANCELLED) {
                interfaceC6617A.mo8978o(C3615C.b.FAILED, str2);
            }
            arrayListM14392v.addAll(this.f13225k.mo9006a(str2));
        }
    }
}
