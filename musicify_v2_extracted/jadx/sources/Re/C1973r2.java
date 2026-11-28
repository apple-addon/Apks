package Re;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: Re.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1973r2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I1 f18088a;

    public C1973r2(I1 i10) {
        this.f18088a = i10;
    }

    public final void a(com.google.android.gms.internal.measurement.A0 a10) {
        F2 f2I = this.f18088a.i();
        synchronized (f2I.f17255x) {
            try {
                if (Objects.equals(f2I.f17251g, a10)) {
                    f2I.f17251g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (f2I.f18141a.f17595g.t()) {
            f2I.f17250f.remove(Integer.valueOf(a10.f53383a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    public final void b(com.google.android.gms.internal.measurement.A0 a10, Bundle bundle) {
        I1 i10 = this.f18088a;
        try {
            try {
                i10.j().f17987H.b("onActivityCreated");
                Intent intent = a10.f53385c;
                if (intent == null) {
                    return;
                }
                Uri data = intent.getData();
                if (data == null || !data.isHierarchical()) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        String string = extras.getString("com.android.vending.referral_url");
                        if (TextUtils.isEmpty(string)) {
                            data = null;
                        } else {
                            data = Uri.parse(string);
                        }
                    } else {
                        data = null;
                    }
                }
                Uri uri = data;
                if (uri != null && uri.isHierarchical()) {
                    i10.e();
                    i10.k().r(new RunnableC1983t2(this, bundle == null, uri, o4.S(intent) ? "gs" : "auto", uri.getQueryParameter("referrer")));
                }
            } catch (RuntimeException e10) {
                i10.j().f17991f.a(e10, "Throwable caught in onActivityCreated");
            }
        } finally {
            i10.i().s(a10, bundle);
        }
    }

    public final void c(com.google.android.gms.internal.measurement.A0 a10) {
        F2 f2I = this.f18088a.i();
        synchronized (f2I.f17255x) {
            f2I.l = false;
            f2I.f17252h = true;
        }
        f2I.f18141a.f17572H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (f2I.f18141a.f17595g.t()) {
            D2 d2V = f2I.v(a10);
            f2I.f17248d = f2I.f17247c;
            f2I.f17247c = null;
            f2I.k().r(new I2(f2I, d2V, jElapsedRealtime));
        } else {
            f2I.f17247c = null;
            f2I.k().r(new J2(f2I, jElapsedRealtime));
        }
        B3 b3L = this.f18088a.l();
        b3L.f18141a.f17572H.getClass();
        b3L.k().r(new D3(b3L, SystemClock.elapsedRealtime()));
    }

    public final void d(com.google.android.gms.internal.measurement.A0 a10, Bundle bundle) {
        D2 d10;
        F2 f2I = this.f18088a.i();
        if (!f2I.f18141a.f17595g.t() || bundle == null || (d10 = (D2) f2I.f17250f.get(Integer.valueOf(a10.f53383a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", d10.f17227c);
        bundle2.putString("name", d10.f17225a);
        bundle2.putString("referrer_name", d10.f17226b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void e(com.google.android.gms.internal.measurement.A0 a10) {
        B3 b3L = this.f18088a.l();
        b3L.f18141a.f17572H.getClass();
        b3L.k().r(new A3(b3L, SystemClock.elapsedRealtime()));
        F2 f2I = this.f18088a.i();
        synchronized (f2I.f17255x) {
            f2I.l = true;
            if (!Objects.equals(a10, f2I.f17251g)) {
                synchronized (f2I.f17255x) {
                    f2I.f17251g = a10;
                    f2I.f17252h = false;
                }
                if (f2I.f18141a.f17595g.t()) {
                    f2I.f17253j = null;
                    f2I.k().r(new L2(f2I));
                }
            }
        }
        if (!f2I.f18141a.f17595g.t()) {
            f2I.f17247c = f2I.f17253j;
            f2I.k().r(new G2(f2I, 0));
            return;
        }
        f2I.t(a10.f53384b, f2I.v(a10), false);
        C1995w c1995w = f2I.f18141a.f17575Q;
        R0.d(c1995w);
        c1995w.f18141a.f17572H.getClass();
        c1995w.k().r(new L(c1995w, SystemClock.elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(com.google.android.gms.internal.measurement.A0.a0(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        a(com.google.android.gms.internal.measurement.A0.a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(com.google.android.gms.internal.measurement.A0.a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        e(com.google.android.gms.internal.measurement.A0.a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        d(com.google.android.gms.internal.measurement.A0.a0(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
