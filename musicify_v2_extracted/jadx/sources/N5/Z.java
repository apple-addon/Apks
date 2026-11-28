package N5;

import M5.C1643c;
import M5.EnumC1649i;
import Qj.C1824b0;
import Uj.C2505d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import com.apple.android.music.library3.Q0;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends M5.D {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Z f13007k;
    public static Z l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f13008m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.work.a f13010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkDatabase f13011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V5.b f13012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<r> f13013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1665p f13014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.impl.utils.k f13015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13016h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f13017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final S5.p f13018j;

    static {
        M5.r.b("WorkManagerImpl");
        f13007k = null;
        l = null;
        f13008m = new Object();
    }

    public Z(Context context, final androidx.work.a aVar, V5.b bVar, final WorkDatabase workDatabase, final List<r> list, C1665p c1665p, S5.p pVar) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        int i10 = aVar.f34057h;
        M5.r.a aVar2 = new M5.r.a();
        synchronized (M5.r.f12281a) {
            if (M5.r.f12282b == null) {
                M5.r.f12282b = aVar2;
            }
        }
        this.f13009a = applicationContext;
        this.f13012d = bVar;
        this.f13011c = workDatabase;
        this.f13014f = c1665p;
        this.f13018j = pVar;
        this.f13010b = aVar;
        this.f13013e = list;
        Nj.C cA = bVar.a();
        kotlin.jvm.internal.l.f(cA, "getTaskCoroutineDispatcher(...)");
        C2505d c2505dA = Nj.H.a(cA);
        this.f13015g = new androidx.work.impl.utils.k(workDatabase);
        final androidx.work.impl.utils.m mVarB = bVar.b();
        int i11 = C1669u.f13120a;
        c1665p.a(new InterfaceC1651b() { // from class: N5.s
            @Override // N5.InterfaceC1651b
            public final void d(final U5.r rVar, boolean z10) {
                final WorkDatabase workDatabase2 = workDatabase;
                final List list2 = list;
                final androidx.work.a aVar3 = aVar;
                ((androidx.work.impl.utils.m) mVarB).execute(new Runnable() { // from class: N5.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        List list3 = list2;
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            ((r) it.next()).a(rVar.f22155a);
                        }
                        C1669u.b(aVar3, workDatabase2, list3);
                    }
                });
            }
        });
        bVar.c(new ForceStopRunnable(applicationContext, this));
        int i12 = A.f12974b;
        if (androidx.work.impl.utils.l.a(applicationContext, aVar)) {
            Q0.B(new C1824b0(Q0.o(Q0.g(new Qj.C(workDatabase.g().r(), new C1673y(4, null)), -1)), new C1674z(applicationContext, null)), c2505dA);
        }
    }

    @Deprecated
    public static Z e() {
        synchronized (f13008m) {
            try {
                Z z10 = f13007k;
                if (z10 != null) {
                    return z10;
                }
                return l;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Z f(Context context) {
        Z zE;
        synchronized (f13008m) {
            try {
                zE = e();
                if (zE == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof androidx.work.a.b)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    g(applicationContext, ((androidx.work.a.b) applicationContext).a());
                    zE = f(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zE;
    }

    public static void g(Context context, androidx.work.a aVar) {
        synchronized (f13008m) {
            try {
                Z z10 = f13007k;
                if (z10 != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (z10 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (l == null) {
                        l = b0.d(applicationContext, aVar);
                    }
                    f13007k = l;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // M5.D
    public final M5.v b(String str, M5.j jVar, List<M5.u> list) {
        return new C(this, str, jVar, list).h1();
    }

    public final M5.w c(String str) {
        C1643c c1643c = this.f13010b.f34061m;
        String strConcat = "CancelWorkByTag_".concat(str);
        androidx.work.impl.utils.m mVarB = this.f13012d.b();
        kotlin.jvm.internal.l.f(mVarB, "getSerialTaskExecutor(...)");
        return M5.z.a(c1643c, strConcat, mVarB, new androidx.work.impl.utils.b(this, 0, str));
    }

    public final M5.v d(String name, EnumC1649i enumC1649i, M5.B workRequest) {
        if (enumC1649i != EnumC1649i.UPDATE) {
            return new C(this, name, enumC1649i == EnumC1649i.KEEP ? M5.j.KEEP : M5.j.REPLACE, Collections.singletonList(workRequest)).h1();
        }
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(workRequest, "workRequest");
        C1643c c1643c = this.f13010b.f34061m;
        String strConcat = "enqueueUniquePeriodic_".concat(name);
        androidx.work.impl.utils.m mVarB = this.f13012d.b();
        kotlin.jvm.internal.l.f(mVarB, "getSerialTaskExecutor(...)");
        return M5.z.a(c1643c, strConcat, mVarB, new e0(this, name, workRequest, 0));
    }

    public final void h() {
        synchronized (f13008m) {
            try {
                this.f13016h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f13017i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f13017i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i() {
        C1643c c1643c = this.f13010b.f34061m;
        Y y10 = new Y(this, 0);
        kotlin.jvm.internal.l.g(c1643c, "<this>");
        boolean zIsEnabled = Trace.isEnabled();
        if (zIsEnabled) {
            try {
                p415u5.a.b("ReschedulingWork");
            } finally {
                if (zIsEnabled) {
                    Trace.endSection();
                }
            }
        }
        y10.invoke();
    }
}
