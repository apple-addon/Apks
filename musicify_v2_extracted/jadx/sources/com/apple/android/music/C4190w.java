package com.apple.android.music;

import Ba.C0964g;
import C3.C0984b;
import android.app.Activity;
import com.apple.android.music.common.activity.TopNavigationActivity;

/* JADX INFO: renamed from: com.apple.android.music.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4190w extends AbstractC3841o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppleMusicApplication f51554a;

    public C4190w(AppleMusicApplication appleMusicApplication) {
        this.f51554a = appleMusicApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.l.g(activity, "activity");
        if (activity instanceof TopNavigationActivity) {
            AppleMusicApplication appleMusicApplication = this.f51554a;
            appleMusicApplication.unregisterActivityLifecycleCallbacks(this);
            if (appleMusicApplication.f37878M) {
                return;
            }
            appleMusicApplication.f37878M = true;
            try {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                Kf.i iVar = new Kf.i(new Kf.p(AppleMusicApplication.a.a()));
                Ve.F fA = iVar.a(new Kf.q(activity));
                fA.d(new I3.B(appleMusicApplication));
                fA.f(new A6.c(new C0964g(appleMusicApplication, 2, iVar)));
            } catch (Exception unused) {
                C0984b.j(appleMusicApplication, new C4084u(0));
            }
        }
    }
}
