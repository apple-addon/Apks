package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.C9578v;
import androidx.work.impl.utils.C9579w;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p195J3.C2533x;
import p258M5.AbstractC3618F;
import p258M5.C3632k;
import p258M5.C3638q;
import p399T1.C6265c;
import p443V5.C7046c;
import p443V5.InterfaceC7045b;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: androidx.work.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9554c {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX INFO: renamed from: androidx.work.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26114a extends a {

            /* JADX INFO: renamed from: a */
            public final C9553b f34586a = C9553b.f34583b;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C26114a.class != obj.getClass()) {
                    return false;
                }
                return this.f34586a.equals(((C26114a) obj).f34586a);
            }

            public final int hashCode() {
                return this.f34586a.hashCode() + (C26114a.class.getName().hashCode() * 31);
            }

            public final String toString() {
                return "Failure {mOutputData=" + this.f34586a + '}';
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public final int hashCode() {
                return b.class.getName().hashCode();
            }

            public final String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            public final C9553b f34587a;

            public c() {
                this(C9553b.f34583b);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f34587a.equals(((c) obj).f34587a);
            }

            public final int hashCode() {
                return this.f34587a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            public final String toString() {
                return "Success {mOutputData=" + this.f34587a + '}';
            }

            public c(C9553b c9553b) {
                this.f34587a = c9553b;
            }
        }
    }

    public AbstractC9554c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$getForegroundInfoAsync$0(C6265c.a aVar) throws Exception {
        aVar.m8607c(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f34561f;
    }

    public InterfaceFutureC8297q<C3632k> getForegroundInfoAsync() {
        return C6265c.m8604a(new C2533x());
    }

    public final UUID getId() {
        return this.mWorkerParams.f34556a;
    }

    public final C9553b getInputData() {
        return this.mWorkerParams.f34557b;
    }

    public final Network getNetwork() {
        return this.mWorkerParams.f34559d.f34569c;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f34560e;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f34558c;
    }

    public InterfaceC7045b getTaskExecutor() {
        return this.mWorkerParams.f34563h;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.f34559d.f34567a;
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.f34559d.f34568b;
    }

    public AbstractC3618F getWorkerFactory() {
        return this.mWorkerParams.f34564i;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final InterfaceFutureC8297q<Void> setForegroundAsync(C3632k c3632k) {
        return this.mWorkerParams.f34566k.m13958a(getApplicationContext(), getId(), c3632k);
    }

    public InterfaceFutureC8297q<Void> setProgressAsync(C9553b c9553b) {
        C9579w c9579w = this.mWorkerParams.f34565j;
        getApplicationContext();
        UUID id2 = getId();
        C7046c c7046c = c9579w.f34657b;
        return C3638q.m5641a(c7046c.f23803a, "updateProgress", new C9578v(c9579w, id2, c9553b, 0));
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract InterfaceFutureC8297q<a> startWork();

    public final void stop(int i10) {
        if (this.mStopReason.compareAndSet(-256, i10)) {
            onStopped();
        }
    }

    public void onStopped() {
    }
}
