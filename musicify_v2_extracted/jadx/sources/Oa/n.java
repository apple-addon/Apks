package Oa;

import androidx.fragment.app.ActivityC2871t;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f14911a;

    public n(ActivityC2871t activityC2871t) {
        this.f14911a = activityC2871t;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        ActivityC2871t activityC2871t = this.f14911a;
        o.d(activityC2871t);
        o.a(activityC2871t);
        o.b(activityC2871t);
        new Thread(new j(activityC2871t, 0)).start();
    }
}
