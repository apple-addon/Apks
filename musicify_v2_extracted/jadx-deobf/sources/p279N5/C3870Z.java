package p279N5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.C9558b;
import androidx.work.impl.utils.C9567k;
import androidx.work.impl.utils.C9568l;
import androidx.work.impl.utils.C9569m;
import androidx.work.impl.utils.ForceStopRunnable;
import com.apple.android.music.library3.C12947Q0;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3616D;
import p258M5.AbstractC3639r;
import p258M5.C3614B;
import p258M5.C3624c;
import p258M5.C3642u;
import p258M5.C3644w;
import p258M5.C3647z;
import p258M5.EnumC3630i;
import p258M5.EnumC3631j;
import p258M5.InterfaceC3643v;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p355Qj.C4826C;
import p355Qj.C4855b0;
import p383S5.C5749p;
import p424U5.C6657r;
import p436Uj.C6877d;
import p443V5.InterfaceC7045b;
import p892u5.C23421a;

/* JADX INFO: renamed from: N5.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3870Z extends AbstractC3616D {

    /* JADX INFO: renamed from: k */
    public static C3870Z f13170k;

    /* JADX INFO: renamed from: l */
    public static C3870Z f13171l;

    /* JADX INFO: renamed from: m */
    public static final Object f13172m;

    /* JADX INFO: renamed from: a */
    public final Context f13173a;

    /* JADX INFO: renamed from: b */
    public final C9552a f13174b;

    /* JADX INFO: renamed from: c */
    public final WorkDatabase f13175c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7045b f13176d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC3904r> f13177e;

    /* JADX INFO: renamed from: f */
    public final C3901p f13178f;

    /* JADX INFO: renamed from: g */
    public final C9567k f13179g;

    /* JADX INFO: renamed from: h */
    public boolean f13180h = false;

    /* JADX INFO: renamed from: i */
    public BroadcastReceiver.PendingResult f13181i;

    /* JADX INFO: renamed from: j */
    public final C5749p f13182j;

    static {
        AbstractC3639r.m5644b("WorkManagerImpl");
        f13170k = null;
        f13171l = null;
        f13172m = new Object();
    }

    public C3870Z(Context context, final C9552a c9552a, InterfaceC7045b interfaceC7045b, final WorkDatabase workDatabase, final List<InterfaceC3904r> list, C3901p c3901p, C5749p c5749p) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        int i10 = c9552a.f34577h;
        AbstractC3639r.a aVar = new AbstractC3639r.a();
        synchronized (AbstractC3639r.f12433a) {
            if (AbstractC3639r.f12434b == null) {
                AbstractC3639r.f12434b = aVar;
            }
        }
        this.f13173a = applicationContext;
        this.f13176d = interfaceC7045b;
        this.f13175c = workDatabase;
        this.f13178f = c3901p;
        this.f13182j = c5749p;
        this.f13174b = c9552a;
        this.f13177e = list;
        AbstractC4044C abstractC4044CMo9552a = interfaceC7045b.mo9552a();
        C19981l.m26524f(abstractC4044CMo9552a, "getTaskCoroutineDispatcher(...)");
        C6877d c6877dM6142a = C4054H.m6142a(abstractC4044CMo9552a);
        this.f13179g = new C9567k(workDatabase);
        final C9569m c9569mMo9553b = interfaceC7045b.mo9553b();
        int i11 = C3907u.f13285a;
        c3901p.m5975a(new InterfaceC3873b() { // from class: N5.s
            @Override // p279N5.InterfaceC3873b
            /* JADX INFO: renamed from: d */
            public final void mo5956d(final C6657r c6657r, boolean z10) {
                final WorkDatabase workDatabase2 = workDatabase;
                final List list2 = list;
                final C9552a c9552a2 = c9552a;
                ((C9569m) c9569mMo9553b).execute(new Runnable() { // from class: N5.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        List list3 = list2;
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC3904r) it.next()).mo5980a(c6657r.f22438a);
                        }
                        C3907u.m5984b(c9552a2, workDatabase2, list3);
                    }
                });
            }
        });
        interfaceC7045b.m9554c(new ForceStopRunnable(applicationContext, this));
        int i12 = C3846A.f13137b;
        if (C9568l.m13955a(applicationContext, c9552a)) {
            C12947Q0.m16664B(new C4855b0(C12947Q0.m16685o(C12947Q0.m16677g(new C4826C(workDatabase.mo13940g().mo8981r(), new C3911y(4, null)), -1)), new C3912z(applicationContext, null)), c6877dM6142a);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static C3870Z m5948e() {
        synchronized (f13172m) {
            try {
                C3870Z c3870z = f13170k;
                if (c3870z != null) {
                    return c3870z;
                }
                return f13171l;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static C3870Z m5949f(Context context) {
        C3870Z c3870zM5948e;
        synchronized (f13172m) {
            try {
                c3870zM5948e = m5948e();
                if (c3870zM5948e == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof C9552a.b)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    m5950g(applicationContext, ((C9552a.b) applicationContext).m13926a());
                    c3870zM5948e = m5949f(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3870zM5948e;
    }

    /* JADX INFO: renamed from: g */
    public static void m5950g(Context context, C9552a c9552a) {
        synchronized (f13172m) {
            try {
                C3870Z c3870z = f13170k;
                if (c3870z != null && f13171l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c3870z == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f13171l == null) {
                        f13171l = C3874b0.m5959d(applicationContext, c9552a);
                    }
                    f13170k = f13171l;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p258M5.AbstractC3616D
    /* JADX INFO: renamed from: b */
    public final InterfaceC3643v mo5629b(String str, EnumC3631j enumC3631j, List<C3642u> list) {
        return new C3848C(this, str, enumC3631j, list).m5943h1();
    }

    /* JADX INFO: renamed from: c */
    public final C3644w m5951c(String str) {
        C3624c c3624c = this.f13174b.f34582m;
        String strConcat = "CancelWorkByTag_".concat(str);
        C9569m c9569mMo9553b = this.f13176d.mo9553b();
        C19981l.m26524f(c9569mMo9553b, "getSerialTaskExecutor(...)");
        return C3647z.m5645a(c3624c, strConcat, c9569mMo9553b, new C9558b(this, 0, str));
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC3643v m5952d(String name, EnumC3630i enumC3630i, C3614B workRequest) {
        if (enumC3630i != EnumC3630i.UPDATE) {
            return new C3848C(this, name, enumC3630i == EnumC3630i.KEEP ? EnumC3631j.KEEP : EnumC3631j.REPLACE, Collections.singletonList(workRequest)).m5943h1();
        }
        C19981l.m26525g(name, "name");
        C19981l.m26525g(workRequest, "workRequest");
        C3624c c3624c = this.f13174b.f34582m;
        String strConcat = "enqueueUniquePeriodic_".concat(name);
        C9569m c9569mMo9553b = this.f13176d.mo9553b();
        C19981l.m26524f(c9569mMo9553b, "getSerialTaskExecutor(...)");
        return C3647z.m5645a(c3624c, strConcat, c9569mMo9553b, new C3880e0(this, name, workRequest, 0));
    }

    /* JADX INFO: renamed from: h */
    public final void m5953h() {
        synchronized (f13172m) {
            try {
                this.f13180h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f13181i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f13181i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5954i() {
        C3624c c3624c = this.f13174b.f34582m;
        C3869Y c3869y = new C3869Y(this, 0);
        C19981l.m26525g(c3624c, "<this>");
        boolean zIsEnabled = Trace.isEnabled();
        if (zIsEnabled) {
            try {
                C23421a.m29714b("ReschedulingWork");
            } finally {
                if (zIsEnabled) {
                    Trace.endSection();
                }
            }
        }
        c3869y.invoke();
    }
}
