package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements android.window.OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.C1162f0 f57059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y0.b f57060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p089e.u f57061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p089e.v f57062d;

    public z(H.C1162f0 r1, Y0.b r2, p089e.u r3, p089e.v r4) {
            r0 = this;
            r0.<init>()
            r0.f57059a = r1
            r0.f57060b = r2
            r0.f57061c = r3
            r0.f57062d = r4
            return
    }

    public final void onBackCancelled() {
            r0 = this;
            e.v r0 = r0.f57062d
            r0.invoke()
            return
    }

    public final void onBackInvoked() {
            r0 = this;
            e.u r0 = r0.f57061c
            r0.invoke()
            return
    }

    public final void onBackProgressed(android.window.BackEvent r2) {
            r1 = this;
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            Y0.b r1 = r1.f57060b
            e.b r0 = new e.b
            r0.<init>(r2)
            r1.invoke(r0)
            return
    }

    public final void onBackStarted(android.window.BackEvent r2) {
            r1 = this;
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            H.f0 r1 = r1.f57059a
            e.b r0 = new e.b
            r0.<init>(r2)
            r1.invoke(r0)
            return
    }
}
