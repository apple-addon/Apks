package com.apple.android.music;

import android.app.Activity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import kotlin.jvm.internal.C19981l;
import p006A6.C0077c;
import p032Ba.C0315g;
import p047C3.C0514b;
import p174I3.C2181B;
import p228Kf.C3303i;
import p228Kf.C3310p;
import p228Kf.C3311q;
import p452Ve.C7190F;

/* JADX INFO: renamed from: com.apple.android.music.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15622w extends AbstractC13437o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AppleMusicApplication f52940a;

    public C15622w(AppleMusicApplication appleMusicApplication) {
        this.f52940a = appleMusicApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C19981l.m26525g(activity, "activity");
        if (activity instanceof TopNavigationActivity) {
            AppleMusicApplication appleMusicApplication = this.f52940a;
            appleMusicApplication.unregisterActivityLifecycleCallbacks(this);
            if (appleMusicApplication.f38475M) {
                return;
            }
            appleMusicApplication.f38475M = true;
            try {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                C3303i c3303i = new C3303i(new C3310p(AppleMusicApplication.C10541a.m15193a()));
                C7190F c7190fMo5176a = c3303i.mo5176a(new C3311q(activity));
                c7190fMo5176a.mo9664d(new C2181B(appleMusicApplication));
                c7190fMo5176a.mo9666f(new C0077c(new C0315g(appleMusicApplication, 2, c3303i)));
            } catch (Exception unused) {
                C0514b.m951j(appleMusicApplication, new C15357u(0));
            }
        }
    }
}
