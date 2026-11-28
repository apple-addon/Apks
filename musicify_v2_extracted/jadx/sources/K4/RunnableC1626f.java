package K4;

import J4.C1493z;
import android.os.Bundle;

/* JADX INFO: renamed from: K4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1626f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1493z f10563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f10564b;

    public RunnableC1626f(C1493z c1493z, String str, Bundle bundle) {
        this.f10563a = c1493z;
        this.f10564b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10563a.a(this.f10564b, null);
    }
}
