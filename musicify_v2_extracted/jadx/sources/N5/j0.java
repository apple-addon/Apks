package N5;

import M5.C1647g;
import Nj.C1699g;
import Nj.C1725t0;
import Nj.C1727u0;
import Nj.InterfaceC1721r0;
import U5.InterfaceC2428b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Trace;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U5.z f13051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WorkerParameters.a f13054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V5.c f13055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.a f13056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4.f f13057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T5.a f13058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WorkDatabase f13059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U5.A f13060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC2428b f13061k;
    public final ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1725t0 f13062m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.work.a f13063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V5.c f13064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T5.a f13065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final WorkDatabase f13066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final U5.z f13067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f13068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Context f13069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public WorkerParameters.a f13070h;

        @SuppressLint({"LambdaLast"})
        public a(Context context, androidx.work.a configuration, V5.c cVar, T5.a foregroundProcessor, WorkDatabase workDatabase, U5.z zVar, ArrayList arrayList) {
            kotlin.jvm.internal.l.g(context, "context");
            kotlin.jvm.internal.l.g(configuration, "configuration");
            kotlin.jvm.internal.l.g(foregroundProcessor, "foregroundProcessor");
            this.f13063a = configuration;
            this.f13064b = cVar;
            this.f13065c = foregroundProcessor;
            this.f13066d = workDatabase;
            this.f13067e = zVar;
            this.f13068f = arrayList;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
            this.f13069g = applicationContext;
            this.f13070h = new WorkerParameters.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.c.a f13071a;

            public a() {
                this(0);
            }

            public a(int i10) {
                this.f13071a = new androidx.work.c.a.C0408a();
            }
        }

        /* JADX INFO: renamed from: N5.j0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0126b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.c.a f13072a;

            public C0126b(androidx.work.c.a aVar) {
                this.f13072a = aVar;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f13073a;

            public c() {
                this((Object) null);
            }

            public c(int i10) {
                this.f13073a = i10;
            }

            public /* synthetic */ c(Object obj) {
                this(-256);
            }
        }
    }

    public j0(a aVar) {
        U5.z zVar = aVar.f13067e;
        this.f13051a = zVar;
        this.f13052b = aVar.f13069g;
        this.f13053c = zVar.f22169a;
        this.f13054d = aVar.f13070h;
        this.f13055e = aVar.f13064b;
        androidx.work.a aVar2 = aVar.f13063a;
        this.f13056f = aVar2;
        this.f13057g = aVar2.f34053d;
        this.f13058h = aVar.f13065c;
        WorkDatabase workDatabase = aVar.f13066d;
        this.f13059i = workDatabase;
        this.f13060j = workDatabase.g();
        this.f13061k = workDatabase.b();
        ArrayList arrayList = aVar.f13068f;
        this.l = arrayList;
        p042bi.v.j0(arrayList, ",", null, null, null, 62);
        this.f13062m = C1727u0.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object a(final j0 j0Var, p150gi.c cVar) {
        m0 m0Var;
        M5.l lVar;
        androidx.work.b bVarA;
        if (cVar instanceof m0) {
            m0Var = (m0) cVar;
            int i10 = m0Var.f13087c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                m0Var.f13087c = i10 - Integer.MIN_VALUE;
            } else {
                m0Var = new m0(j0Var, cVar);
            }
        } else {
            m0Var = new m0(j0Var, cVar);
        }
        Object objF = m0Var.f13085a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = m0Var.f13087c;
        androidx.work.a aVar2 = j0Var.f13056f;
        try {
            if (i11 == 0) {
                p020ai.r.b(objF);
                aVar2.f34061m.getClass();
                boolean zIsEnabled = Trace.isEnabled();
                U5.z zVar = j0Var.f13051a;
                String str = zVar.f22190x;
                if (zIsEnabled && str != null) {
                    int iHashCode = zVar.hashCode();
                    aVar2.f34061m.getClass();
                    p415u5.a.a(iHashCode, str);
                }
                Callable callable = new Callable() { // from class: N5.g0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        j0 j0Var2 = this.f13041a;
                        U5.z zVar2 = j0Var2.f13051a;
                        M5.C.b bVar = zVar2.f22170b;
                        M5.C.b bVar2 = M5.C.b.ENQUEUED;
                        if (bVar != bVar2) {
                            int i12 = p0.f13110a;
                            M5.r.a().getClass();
                            return Boolean.TRUE;
                        }
                        if (zVar2.c() || (zVar2.f22170b == bVar2 && zVar2.f22179k > 0)) {
                            j0Var2.f13057g.getClass();
                            if (System.currentTimeMillis() < zVar2.a()) {
                                M5.r rVarA = M5.r.a();
                                int i13 = p0.f13110a;
                                rVarA.getClass();
                                return Boolean.TRUE;
                            }
                        }
                        return Boolean.FALSE;
                    }
                };
                WorkDatabase workDatabase = j0Var.f13059i;
                Object obj = null;
                if (((Boolean) workDatabase.runInTransaction(callable)).booleanValue()) {
                    return new b.c(obj);
                }
                boolean zC = zVar.c();
                String str2 = j0Var.f13053c;
                if (zC) {
                    bVarA = zVar.f22173e;
                } else {
                    aVar2.f34055f.getClass();
                    String className = zVar.f22172d;
                    kotlin.jvm.internal.l.g(className, "className");
                    int i12 = M5.m.f12271a;
                    try {
                        Object objNewInstance = Class.forName(className).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        kotlin.jvm.internal.l.e(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                        lVar = (M5.l) objNewInstance;
                    } catch (Exception unused) {
                        M5.r.a().getClass();
                        lVar = null;
                    }
                    if (lVar == null) {
                        int i13 = p0.f13110a;
                        M5.r.a().getClass();
                        return new b.a(0);
                    }
                    bVarA = lVar.a(p042bi.v.u0(j0Var.f13060j.l(str2), Bd.c.l(zVar.f22173e)));
                }
                UUID uuidFromString = UUID.fromString(str2);
                ArrayList arrayList = j0Var.l;
                V5.c cVar2 = j0Var.f13055e;
                androidx.work.impl.utils.w wVar = new androidx.work.impl.utils.w(workDatabase, cVar2);
                androidx.work.impl.utils.u uVar = new androidx.work.impl.utils.u(workDatabase, j0Var.f13058h, cVar2);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.f34036a = uuidFromString;
                workerParameters.f34037b = bVarA;
                workerParameters.f34038c = new HashSet(arrayList);
                workerParameters.f34039d = j0Var.f13054d;
                workerParameters.f34040e = zVar.f22179k;
                workerParameters.f34041f = aVar2.f34050a;
                workerParameters.f34042g = aVar2.f34051b;
                workerParameters.f34043h = cVar2;
                C1647g c1647g = aVar2.f34054e;
                workerParameters.f34044i = c1647g;
                workerParameters.f34045j = wVar;
                workerParameters.f34046k = uVar;
                try {
                    androidx.work.c cVarB = c1647g.b(j0Var.f13052b, zVar.f22171c, workerParameters);
                    cVarB.setUsed();
                    ei.e.a aVar3 = m0Var.getContext().get(InterfaceC1721r0.a.f13653a);
                    kotlin.jvm.internal.l.d(aVar3);
                    InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) aVar3;
                    interfaceC1721r0.G(new h0(cVarB, zIsEnabled, str, j0Var));
                    Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: N5.i0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            boolean z10;
                            j0 j0Var2 = this.f13049a;
                            U5.A a10 = j0Var2.f13060j;
                            String str3 = j0Var2.f13053c;
                            if (a10.h(str3) == M5.C.b.ENQUEUED) {
                                a10.o(M5.C.b.RUNNING, str3);
                                a10.A(str3);
                                a10.setStopReason(str3, -256);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return Boolean.valueOf(z10);
                        }
                    });
                    kotlin.jvm.internal.l.f(objRunInTransaction, "runInTransaction(...)");
                    if (!((Boolean) objRunInTransaction).booleanValue()) {
                        return new b.c((Object) null);
                    }
                    Object obj2 = null;
                    if (interfaceC1721r0.e0()) {
                        return new b.c(obj2);
                    }
                    V5.c.a aVar4 = cVar2.f23502d;
                    kotlin.jvm.internal.l.f(aVar4, "getMainThreadExecutor(...)");
                    Nj.C cD = Ei.N.d(aVar4);
                    n0 n0Var = new n0(j0Var, cVarB, uVar, null);
                    m0Var.f13087c = 1;
                    objF = C1699g.f(cD, n0Var, m0Var);
                    if (objF == aVar) {
                        return aVar;
                    }
                } catch (Throwable unused2) {
                    int i14 = p0.f13110a;
                    M5.r.a().getClass();
                    return new b.a(0);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objF);
            }
            androidx.work.c.a aVar5 = (androidx.work.c.a) objF;
            kotlin.jvm.internal.l.d(aVar5);
            return new b.C0126b(aVar5);
        } catch (CancellationException e10) {
            int i15 = p0.f13110a;
            M5.r.a().getClass();
            throw e10;
        } catch (Throwable unused3) {
            int i16 = p0.f13110a;
            M5.r.a().getClass();
            aVar2.getClass();
            return new b.a(0);
        }
    }

    public final void b(int i10) {
        M5.C.b bVar = M5.C.b.ENQUEUED;
        U5.A a10 = this.f13060j;
        String str = this.f13053c;
        a10.o(bVar, str);
        this.f13057g.getClass();
        a10.t(System.currentTimeMillis(), str);
        a10.e(this.f13051a.f22189v, str);
        a10.c(-1L, str);
        a10.setStopReason(str, i10);
    }

    public final void c() {
        this.f13057g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        U5.A a10 = this.f13060j;
        String str = this.f13053c;
        a10.t(jCurrentTimeMillis, str);
        a10.o(M5.C.b.ENQUEUED, str);
        a10.z(str);
        a10.e(this.f13051a.f22189v, str);
        a10.b(str);
        a10.c(-1L, str);
    }

    public final void d(androidx.work.c.a result) {
        kotlin.jvm.internal.l.g(result, "result");
        String str = this.f13053c;
        ArrayList arrayListV = p042bi.o.v(str);
        while (true) {
            boolean zIsEmpty = arrayListV.isEmpty();
            U5.A a10 = this.f13060j;
            if (zIsEmpty) {
                androidx.work.b bVar = ((androidx.work.c.a.C0408a) result).f34065a;
                kotlin.jvm.internal.l.f(bVar, "getOutputData(...)");
                a10.e(this.f13051a.f22189v, str);
                a10.u(str, bVar);
                return;
            }
            String str2 = (String) p042bi.s.M(arrayListV);
            if (a10.h(str2) != M5.C.b.CANCELLED) {
                a10.o(M5.C.b.FAILED, str2);
            }
            arrayListV.addAll(this.f13061k.a(str2));
        }
    }
}
