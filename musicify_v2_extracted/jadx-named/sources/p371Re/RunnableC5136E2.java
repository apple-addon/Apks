package p371Re;

import android.os.Bundle;

/* JADX INFO: renamed from: Re.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5136E2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f17454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5131D2 f17455b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5131D2 f17456c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f17457d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5141F2 f17458e;

    public RunnableC5136E2(C5141F2 c5141f2, Bundle bundle, C5131D2 c5131d2, C5131D2 c5131d3, long j10) {
        this.f17454a = bundle;
        this.f17455b = c5131d2;
        this.f17456c = c5131d3;
        this.f17457d = j10;
        this.f17458e = c5141f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.f17454a;
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        C5141F2 c5141f2 = this.f17458e;
        c5141f2.m7429q(this.f17455b, this.f17456c, this.f17457d, true, c5141f2.m7965e().m7929u("screen_view", bundle, null, false));
    }
}
