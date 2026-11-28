package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ne.C20856m;
import p350Qe.C4788a;
import p371Re.C5174M0;
import se.C23187a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16945C0 {

    /* JADX INFO: renamed from: i */
    public static volatile C16945C0 f54836i;

    /* JADX INFO: renamed from: a */
    public final String f54837a = "FA";

    /* JADX INFO: renamed from: b */
    public final C23187a f54838b = C23187a.f77409a;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f54839c;

    /* JADX INFO: renamed from: d */
    public final C4788a f54840d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f54841e;

    /* JADX INFO: renamed from: f */
    public int f54842f;

    /* JADX INFO: renamed from: g */
    public boolean f54843g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC17188k0 f54844h;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractBinderC17251t0 {

        /* JADX INFO: renamed from: f */
        public final C4788a.a f54849f;

        public b(C4788a.a aVar) {
            super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
            this.f54849f = aVar;
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC17258u0
        /* JADX INFO: renamed from: a */
        public final int mo20751a() {
            return System.identityHashCode(this.f54849f);
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC17258u0
        /* JADX INFO: renamed from: m1 */
        public final void mo20752m1(long j10, Bundle bundle, String str, String str2) {
            this.f54849f.mo7455a(j10, bundle, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C0$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Application.ActivityLifecycleCallbacks {
        public c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C16945C0.this.m20747b(new C17113a1(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C16945C0.this.m20747b(new C17153f1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C16945C0.this.m20747b(new C17145e1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C16945C0.this.m20747b(new C17121b1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            BinderC17195l0 binderC17195l0 = new BinderC17195l0();
            C16945C0.this.m20747b(new C17161g1(this, activity, binderC17195l0));
            Bundle bundleM21571A = binderC17195l0.m21571A(50L);
            if (bundleM21571A != null) {
                bundle.putAll(bundleM21571A);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C16945C0.this.m20747b(new C17129c1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C16945C0.this.m20747b(new C17137d1(this, activity));
        }
    }

    public C16945C0(Context context, Bundle bundle) {
        ThreadFactoryC17001K0 threadFactoryC17001K0 = new ThreadFactoryC17001K0();
        threadFactoryC17001K0.f54909a = Executors.defaultThreadFactory();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC17001K0);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f54839c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f54840d = new C4788a(this);
        this.f54841e = new ArrayList();
        try {
            String strM7516a = C5174M0.m7516a(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strM7516a)) {
                strM7516a = C5174M0.m7516a(context);
            }
            int identifier = resources.getIdentifier("google_app_id", "string", strM7516a);
            String string = null;
            if (identifier != 0) {
                try {
                    string = resources.getString(identifier);
                } catch (Resources.NotFoundException unused) {
                }
            }
            if (string != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C16945C0.class.getClassLoader());
                } catch (ClassNotFoundException unused2) {
                    this.f54843g = true;
                    return;
                }
            }
        } catch (IllegalStateException unused3) {
        }
        m20747b(new C16966F0(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new c());
    }

    /* JADX INFO: renamed from: a */
    public static C16945C0 m20746a(Context context, Bundle bundle) {
        C20856m.m27427h(context);
        if (f54836i == null) {
            synchronized (C16945C0.class) {
                try {
                    if (f54836i == null) {
                        f54836i = new C16945C0(context, bundle);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f54836i;
    }

    /* JADX INFO: renamed from: b */
    public final void m20747b(a aVar) {
        this.f54839c.execute(aVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m20748c(Exception exc, boolean z10, boolean z11) {
        this.f54843g |= z10;
        if (!z10 && z11) {
            m20747b(new C17084W0(this, exc));
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C0$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final long f54845a;

        /* JADX INFO: renamed from: b */
        public final long f54846b;

        /* JADX INFO: renamed from: c */
        public final boolean f54847c;

        public a(boolean z10) {
            C16945C0.this.f54838b.getClass();
            this.f54845a = System.currentTimeMillis();
            C16945C0.this.f54838b.getClass();
            this.f54846b = SystemClock.elapsedRealtime();
            this.f54847c = z10;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo20749a() throws RemoteException;

        @Override // java.lang.Runnable
        public final void run() {
            C16945C0 c16945c0 = C16945C0.this;
            if (c16945c0.f54843g) {
                mo20750b();
                return;
            }
            try {
                mo20749a();
            } catch (Exception e10) {
                c16945c0.m20748c(e10, false, this.f54847c);
                mo20750b();
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo20750b() {
        }
    }
}
