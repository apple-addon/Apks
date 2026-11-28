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
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile C0 f53395i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53396a = "FA";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p384se.a f53397b = p384se.a.f75675a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f53398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qe.a f53399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f53400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f53402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile InterfaceC4630k0 f53403h;

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractBinderC4692t0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Qe.a.InterfaceC0171a f53408f;

        public b(Qe.a.InterfaceC0171a interfaceC0171a) {
            super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
            this.f53408f = interfaceC0171a;
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
        public final int a() {
            return System.identityHashCode(this.f53408f);
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
        public final void m1(long j10, Bundle bundle, String str, String str2) {
            this.f53408f.a(j10, bundle, str, str2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Application.ActivityLifecycleCallbacks {
        public c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C0.this.b(new C4561a1(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C0.this.b(new C4596f1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C0.this.b(new C4589e1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C0.this.b(new C4568b1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            BinderC4637l0 binderC4637l0 = new BinderC4637l0();
            C0.this.b(new C4603g1(this, activity, binderC4637l0));
            Bundle bundleA = binderC4637l0.A(50L);
            if (bundleA != null) {
                bundle.putAll(bundleA);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C0.this.b(new C4575c1(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C0.this.b(new C4582d1(this, activity));
        }
    }

    public C0(Context context, Bundle bundle) {
        K0 k10 = new K0();
        k10.f53468a = Executors.defaultThreadFactory();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), k10);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f53398c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f53399d = new Qe.a(this);
        this.f53400e = new ArrayList();
        try {
            String strA = Re.M0.a(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strA)) {
                strA = Re.M0.a(context);
            }
            int identifier = resources.getIdentifier("google_app_id", "string", strA);
            String string = null;
            if (identifier != 0) {
                try {
                    string = resources.getString(identifier);
                } catch (Resources.NotFoundException unused) {
                }
            }
            if (string != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C0.class.getClassLoader());
                } catch (ClassNotFoundException unused2) {
                    this.f53402g = true;
                    return;
                }
            }
        } catch (IllegalStateException unused3) {
        }
        b(new F0(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new c());
    }

    public static C0 a(Context context, Bundle bundle) {
        C5538m.h(context);
        if (f53395i == null) {
            synchronized (C0.class) {
                try {
                    if (f53395i == null) {
                        f53395i = new C0(context, bundle);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f53395i;
    }

    public final void b(a aVar) {
        this.f53398c.execute(aVar);
    }

    public final void c(Exception exc, boolean z10, boolean z11) {
        this.f53402g |= z10;
        if (!z10 && z11) {
            b(new W0(this, exc));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f53404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f53405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f53406c;

        public a(boolean z10) {
            C0.this.f53397b.getClass();
            this.f53404a = System.currentTimeMillis();
            C0.this.f53397b.getClass();
            this.f53405b = SystemClock.elapsedRealtime();
            this.f53406c = z10;
        }

        public abstract void a() throws RemoteException;

        @Override // java.lang.Runnable
        public final void run() {
            C0 c10 = C0.this;
            if (c10.f53402g) {
                b();
                return;
            }
            try {
                a();
            } catch (Exception e10) {
                c10.c(e10, false, this.f53406c);
                b();
            }
        }

        public void b() {
        }
    }
}
