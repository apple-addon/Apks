package p443vg;

import F9.f;
import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: vg.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC6364t implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f77835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f77836b;

    public CallableC6364t(u uVar, long j10) {
        this.f77836b = uVar;
        this.f77835a = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        Bundle bundleB = f.b(1, "fatal");
        bundleB.putLong("timestamp", this.f77835a);
        this.f77836b.f77848k.a(bundleB);
        return null;
    }
}
