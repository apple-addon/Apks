package tg;

import android.os.Bundle;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p027B5.C0242c;

/* JADX INFO: renamed from: tg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23341c implements InterfaceC23340b, InterfaceC23339a {

    /* JADX INFO: renamed from: a */
    public final C0242c f78025a;

    /* JADX INFO: renamed from: b */
    public final Object f78026b;

    /* JADX INFO: renamed from: c */
    public CountDownLatch f78027c;

    public C23341c(C0242c c0242c) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f78026b = new Object();
        this.f78025a = c0242c;
    }

    @Override // tg.InterfaceC23339a
    /* JADX INFO: renamed from: a */
    public final void mo505a(Bundle bundle) {
        synchronized (this.f78026b) {
            Objects.toString(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            this.f78027c = new CountDownLatch(1);
            this.f78025a.mo505a(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                if (this.f78027c.await(500, TimeUnit.MILLISECONDS)) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                }
            } catch (InterruptedException unused) {
            }
            this.f78027c = null;
        }
    }

    @Override // tg.InterfaceC23340b
    /* JADX INFO: renamed from: b */
    public final void mo29648b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f78027c;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
