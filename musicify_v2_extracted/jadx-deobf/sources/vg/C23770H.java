package vg;

import android.util.Log;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: vg.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23770H extends AbstractRunnableC23785d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExecutorService f79529a;

    public C23770H(ExecutorService executorService) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f79529a = executorService;
    }

    @Override // vg.AbstractRunnableC23785d
    /* JADX INFO: renamed from: a */
    public final void mo30128a() {
        ExecutorService executorService = this.f79529a;
        try {
            Log.isLoggable("FirebaseCrashlytics", 3);
            executorService.shutdown();
            if (executorService.awaitTermination(2L, TimeUnit.SECONDS)) {
                return;
            }
            Log.isLoggable("FirebaseCrashlytics", 3);
            executorService.shutdownNow();
        } catch (InterruptedException unused) {
            Locale locale = Locale.US;
            Log.isLoggable("FirebaseCrashlytics", 3);
            executorService.shutdownNow();
        }
    }
}
