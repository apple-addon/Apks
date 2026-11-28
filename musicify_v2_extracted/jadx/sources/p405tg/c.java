package p405tg;

import android.os.Bundle;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B5.c f76279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f76280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CountDownLatch f76281c;

    public c(B5.c cVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f76280b = new Object();
        this.f76279a = cVar;
    }

    @Override // p405tg.a
    public final void a(Bundle bundle) {
        synchronized (this.f76280b) {
            Objects.toString(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            this.f76281c = new CountDownLatch(1);
            this.f76279a.a(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                if (this.f76281c.await(500, TimeUnit.MILLISECONDS)) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                }
            } catch (InterruptedException unused) {
            }
            this.f76281c = null;
        }
    }

    @Override // p405tg.b
    public final void b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f76281c;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
