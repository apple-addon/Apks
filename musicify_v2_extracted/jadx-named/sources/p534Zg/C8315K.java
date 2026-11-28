package p534Zg;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Zg.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8315K implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static final C8315K f28879a = new C8315K();

    /* JADX INFO: renamed from: b */
    public static boolean f28880b;

    /* JADX INFO: renamed from: c */
    public static C8310F f28881c;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C19981l.m26525g(activity, "activity");
        C8310F c8310f = f28881c;
        if (c8310f != null) {
            c8310f.m10861b(2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Unit unit;
        C19981l.m26525g(activity, "activity");
        C8310F c8310f = f28881c;
        if (c8310f != null) {
            c8310f.m10861b(1);
            unit = Unit.f64582a;
        } else {
            unit = null;
        }
        if (unit == null) {
            f28880b = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }
}
