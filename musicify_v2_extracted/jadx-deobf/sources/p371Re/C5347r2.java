package p371Re;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C16931A0;
import java.util.Objects;

/* JADX INFO: renamed from: Re.r2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5347r2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5155I1 f18323a;

    public C5347r2(C5155I1 c5155i1) {
        this.f18323a = c5155i1;
    }

    /* JADX INFO: renamed from: a */
    public final void m7938a(C16931A0 c16931a0) {
        C5141F2 c5141f2M7519i = this.f18323a.m7519i();
        synchronized (c5141f2M7519i.f17475x) {
            try {
                if (Objects.equals(c5141f2M7519i.f17470g, c16931a0)) {
                    c5141f2M7519i.f17470g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c5141f2M7519i.f18376a.f17823g.m7747t()) {
            c5141f2M7519i.f17469f.remove(Integer.valueOf(c16931a0.f54824a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX INFO: renamed from: b */
    public final void m7939b(C16931A0 c16931a0, Bundle bundle) {
        C5155I1 c5155i1 = this.f18323a;
        try {
            try {
                c5155i1.mo7589j().f18220H.m7868b("onActivityCreated");
                Intent intent = c16931a0.f54826c;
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
                    c5155i1.m7965e();
                    c5155i1.mo7590k().m7526r(new RunnableC5359t2(this, bundle == null, uri, C5331o4.m7874S(intent) ? "gs" : "auto", uri.getQueryParameter("referrer")));
                }
            } catch (RuntimeException e10) {
                c5155i1.mo7589j().f18224f.m7867a(e10, "Throwable caught in onActivityCreated");
            }
        } finally {
            c5155i1.m7519i().m7431s(c16931a0, bundle);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7940c(C16931A0 c16931a0) {
        C5141F2 c5141f2M7519i = this.f18323a.m7519i();
        synchronized (c5141f2M7519i.f17475x) {
            c5141f2M7519i.f17474l = false;
            c5141f2M7519i.f17471h = true;
        }
        c5141f2M7519i.f18376a.f17800H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c5141f2M7519i.f18376a.f17823g.m7747t()) {
            C5131D2 c5131d2M7434v = c5141f2M7519i.m7434v(c16931a0);
            c5141f2M7519i.f17467d = c5141f2M7519i.f17466c;
            c5141f2M7519i.f17466c = null;
            c5141f2M7519i.mo7590k().m7526r(new RunnableC5156I2(c5141f2M7519i, c5131d2M7434v, jElapsedRealtime));
        } else {
            c5141f2M7519i.f17466c = null;
            c5141f2M7519i.mo7590k().m7526r(new RunnableC5161J2(c5141f2M7519i, jElapsedRealtime));
        }
        C5122B3 c5122b3M7520l = this.f18323a.m7520l();
        c5122b3M7520l.f18376a.f17800H.getClass();
        c5122b3M7520l.mo7590k().m7526r(new RunnableC5132D3(c5122b3M7520l, SystemClock.elapsedRealtime()));
    }

    /* JADX INFO: renamed from: d */
    public final void m7941d(C16931A0 c16931a0, Bundle bundle) {
        C5131D2 c5131d2;
        C5141F2 c5141f2M7519i = this.f18323a.m7519i();
        if (!c5141f2M7519i.f18376a.f17823g.m7747t() || bundle == null || (c5131d2 = (C5131D2) c5141f2M7519i.f17469f.get(Integer.valueOf(c16931a0.f54824a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", c5131d2.f17446c);
        bundle2.putString("name", c5131d2.f17444a);
        bundle2.putString("referrer_name", c5131d2.f17445b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX INFO: renamed from: e */
    public final void m7942e(C16931A0 c16931a0) {
        C5122B3 c5122b3M7520l = this.f18323a.m7520l();
        c5122b3M7520l.f18376a.f17800H.getClass();
        c5122b3M7520l.mo7590k().m7526r(new RunnableC5117A3(c5122b3M7520l, SystemClock.elapsedRealtime()));
        C5141F2 c5141f2M7519i = this.f18323a.m7519i();
        synchronized (c5141f2M7519i.f17475x) {
            c5141f2M7519i.f17474l = true;
            if (!Objects.equals(c16931a0, c5141f2M7519i.f17470g)) {
                synchronized (c5141f2M7519i.f17475x) {
                    c5141f2M7519i.f17470g = c16931a0;
                    c5141f2M7519i.f17471h = false;
                }
                if (c5141f2M7519i.f18376a.f17823g.m7747t()) {
                    c5141f2M7519i.f17472j = null;
                    c5141f2M7519i.mo7590k().m7526r(new RunnableC5171L2(c5141f2M7519i));
                }
            }
        }
        if (!c5141f2M7519i.f18376a.f17823g.m7747t()) {
            c5141f2M7519i.f17466c = c5141f2M7519i.f17472j;
            c5141f2M7519i.mo7590k().m7526r(new RunnableC5146G2(c5141f2M7519i, 0));
            return;
        }
        c5141f2M7519i.m7432t(c16931a0.f54825b, c5141f2M7519i.m7434v(c16931a0), false);
        C5374w c5374w = c5141f2M7519i.f18376a.f17803Q;
        C5198R0.m7581d(c5374w);
        c5374w.f18376a.f17800H.getClass();
        c5374w.mo7590k().m7526r(new RunnableC5168L(c5374w, SystemClock.elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m7939b(C16931A0.m20731a0(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m7938a(C16931A0.m20731a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m7940c(C16931A0.m20731a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m7942e(C16931A0.m20731a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m7941d(C16931A0.m20731a0(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
