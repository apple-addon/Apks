package Re;

import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f17235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D2 f17236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D2 f17237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F2 f17239e;

    public E2(F2 f10, Bundle bundle, D2 d10, D2 d11, long j10) {
        this.f17235a = bundle;
        this.f17236b = d10;
        this.f17237c = d11;
        this.f17238d = j10;
        this.f17239e = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.f17235a;
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        F2 f10 = this.f17239e;
        f10.q(this.f17236b, this.f17237c, this.f17238d, true, f10.e().u("screen_view", bundle, null, false));
    }
}
