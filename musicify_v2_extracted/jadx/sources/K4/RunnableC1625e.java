package K4;

import J4.C1493z;
import android.os.Bundle;

/* JADX INFO: renamed from: K4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1625e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1493z f10561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f10562b;

    public RunnableC1625e(C1493z c1493z, String str, Bundle bundle) {
        this.f10561a = c1493z;
        this.f10562b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10561a.a(this.f10562b, null);
    }
}
