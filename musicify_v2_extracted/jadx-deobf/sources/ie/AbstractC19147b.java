package ie;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p884te.ThreadFactoryC23327b;

/* JADX INFO: renamed from: ie.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19147b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static SoftReference f61356a;

    /* JADX INFO: renamed from: b */
    public static SoftReference f61357b;

    /* JADX INFO: renamed from: a */
    public abstract int mo23029a(Context context, C19146a c19146a);

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        ExecutorService executorService;
        if (intent == null) {
            return;
        }
        final boolean zIsOrderedBroadcast = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        synchronized (AbstractC19147b.class) {
            try {
                SoftReference softReference = f61356a;
                ExecutorService executorServiceUnconfigurableExecutorService = softReference != null ? (ExecutorService) softReference.get() : null;
                if (executorServiceUnconfigurableExecutorService == null) {
                    executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new ThreadFactoryC23327b("firebase-iid-executor")));
                    f61356a = new SoftReference(executorServiceUnconfigurableExecutorService);
                }
                executorService = executorServiceUnconfigurableExecutorService;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executorService.execute(new Runnable() { // from class: ie.o
            @Override // java.lang.Runnable
            public final void run() {
                Executor executorUnconfigurableExecutorService;
                AbstractC19147b abstractC19147b = this.f61381a;
                Intent intent2 = intent;
                Context context2 = context;
                boolean z10 = zIsOrderedBroadcast;
                BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                try {
                    Parcelable parcelableExtra = intent2.getParcelableExtra("wrapped_intent");
                    Intent intent3 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    int iMo23029a = 500;
                    if (intent3 != null) {
                        PendingIntent pendingIntent = (PendingIntent) intent3.getParcelableExtra("pending_intent");
                        if (pendingIntent != null) {
                            try {
                                pendingIntent.send();
                            } catch (PendingIntent.CanceledException unused) {
                            }
                        }
                        Bundle extras = intent3.getExtras();
                        if (extras != null) {
                            extras.remove("pending_intent");
                        } else {
                            extras = new Bundle();
                        }
                        if (Objects.equals(intent3.getAction(), "com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
                            abstractC19147b.mo23030b(extras);
                            iMo23029a = -1;
                        }
                    } else if (intent2.getExtras() != null) {
                        C19146a c19146a = new C19146a(intent2);
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        synchronized (AbstractC19147b.class) {
                            try {
                                SoftReference softReference2 = AbstractC19147b.f61357b;
                                executorUnconfigurableExecutorService = softReference2 != null ? (Executor) softReference2.get() : null;
                                if (executorUnconfigurableExecutorService == null) {
                                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC23327b("pscm-ack-executor"));
                                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                                    executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                    AbstractC19147b.f61357b = new SoftReference(executorUnconfigurableExecutorService);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        executorUnconfigurableExecutorService.execute(new RunnableC19159n(context2, c19146a, countDownLatch, 0));
                        iMo23029a = abstractC19147b.mo23029a(context2, c19146a);
                        try {
                            countDownLatch.await(TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e10) {
                            "Message ack failed: ".concat(e10.toString());
                        }
                    }
                    if (z10 && pendingResult != null) {
                        pendingResult.setResultCode(iMo23029a);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                } catch (Throwable th4) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th4;
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void mo23030b(Bundle bundle) {
    }
}
