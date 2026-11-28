package androidx.work;

import J3.C1366x;
import M5.F;
import M5.k;
import Zf.q;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.v;
import androidx.work.impl.utils.w;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0408a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.b f34065a = androidx.work.b.f34062b;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0408a.class != obj.getClass()) {
                    return false;
                }
                return this.f34065a.equals(((C0408a) obj).f34065a);
            }

            public final int hashCode() {
                return this.f34065a.hashCode() + (C0408a.class.getName().hashCode() * 31);
            }

            public final String toString() {
                return "Failure {mOutputData=" + this.f34065a + '}';
            }
        }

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

        /* JADX INFO: renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0409c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.b f34066a;

            public C0409c() {
                this(androidx.work.b.f34062b);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0409c.class != obj.getClass()) {
                    return false;
                }
                return this.f34066a.equals(((C0409c) obj).f34066a);
            }

            public final int hashCode() {
                return this.f34066a.hashCode() + (C0409c.class.getName().hashCode() * 31);
            }

            public final String toString() {
                return "Success {mOutputData=" + this.f34066a + '}';
            }

            public C0409c(androidx.work.b bVar) {
                this.f34066a = bVar;
            }
        }
    }

    public c(Context context, WorkerParameters workerParameters) {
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
    public static /* synthetic */ Object lambda$getForegroundInfoAsync$0(T1.c.a aVar) throws Exception {
        aVar.c(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f34041f;
    }

    public q<k> getForegroundInfoAsync() {
        return T1.c.a(new C1366x());
    }

    public final UUID getId() {
        return this.mWorkerParams.f34036a;
    }

    public final b getInputData() {
        return this.mWorkerParams.f34037b;
    }

    public final Network getNetwork() {
        return this.mWorkerParams.f34039d.f34049c;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f34040e;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f34038c;
    }

    public V5.b getTaskExecutor() {
        return this.mWorkerParams.f34043h;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.f34039d.f34047a;
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.f34039d.f34048b;
    }

    public F getWorkerFactory() {
        return this.mWorkerParams.f34044i;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final q<Void> setForegroundAsync(k kVar) {
        return this.mWorkerParams.f34046k.a(getApplicationContext(), getId(), kVar);
    }

    public q<Void> setProgressAsync(b bVar) {
        w wVar = this.mWorkerParams.f34045j;
        getApplicationContext();
        UUID id2 = getId();
        V5.c cVar = wVar.f34136b;
        return M5.q.a(cVar.f23499a, "updateProgress", new v(wVar, id2, bVar, 0));
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract q<a> startWork();

    public final void stop(int i10) {
        if (this.mStopReason.compareAndSet(-256, i10)) {
            onStopped();
        }
    }

    public void onStopped() {
    }
}
