package p089e;

import H.C1162f0;
import Y0.b;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1162f0 f57059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f57060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f57061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f57062d;

    public z(C1162f0 c1162f0, b bVar, u uVar, v vVar) {
        this.f57059a = c1162f0;
        this.f57060b = bVar;
        this.f57061c = uVar;
        this.f57062d = vVar;
    }

    public final void onBackCancelled() {
        this.f57062d.invoke();
    }

    public final void onBackInvoked() {
        this.f57061c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        this.f57060b.invoke(new C4946b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        this.f57059a.invoke(new C4946b(backEvent));
    }
}
