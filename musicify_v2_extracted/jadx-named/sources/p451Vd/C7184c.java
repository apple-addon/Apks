package p451Vd;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Vd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class C7184c extends Thread {

    /* JADX INFO: renamed from: a */
    public final WeakReference<C7182a> f24487a;

    /* JADX INFO: renamed from: b */
    public final long f24488b;

    /* JADX INFO: renamed from: c */
    public final CountDownLatch f24489c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d */
    public boolean f24490d = false;

    public C7184c(C7182a c7182a, long j10) {
        this.f24487a = new WeakReference<>(c7182a);
        this.f24488b = j10;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        C7182a c7182a;
        WeakReference<C7182a> weakReference = this.f24487a;
        try {
            if (this.f24489c.await(this.f24488b, TimeUnit.MILLISECONDS) || (c7182a = weakReference.get()) == null) {
                return;
            }
            c7182a.m9655b();
            this.f24490d = true;
        } catch (InterruptedException unused) {
            C7182a c7182a2 = weakReference.get();
            if (c7182a2 != null) {
                c7182a2.m9655b();
                this.f24490d = true;
            }
        }
    }
}
