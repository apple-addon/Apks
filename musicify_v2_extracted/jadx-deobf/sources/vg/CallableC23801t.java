package vg;

import android.os.Bundle;
import java.util.concurrent.Callable;
import p118F9.C1360f;

/* JADX INFO: renamed from: vg.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC23801t implements Callable<Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f79597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23802u f79598b;

    public CallableC23801t(C23802u c23802u, long j10) {
        this.f79598b = c23802u;
        this.f79597a = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        Bundle bundleM2287b = C1360f.m2287b(1, "fatal");
        bundleM2287b.putLong("timestamp", this.f79597a);
        this.f79598b.f79610k.mo505a(bundleM2287b);
        return null;
    }
}
