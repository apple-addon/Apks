package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class LiveDataUtils$1 implements androidx.lifecycle.K<java.lang.Object> {
    java.lang.Object mCurrentOutput;
    final /* synthetic */ java.lang.Object val$lock;
    final /* synthetic */ p389t.a val$mappingMethod;
    final /* synthetic */ androidx.lifecycle.MediatorLiveData val$outputLiveData;
    final /* synthetic */ V5.b val$workTaskExecutor;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f34088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.LiveDataUtils$1 f34089b;

        public a(androidx.work.impl.utils.LiveDataUtils$1 r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.f34089b = r1
                r0.f34088a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                androidx.work.impl.utils.LiveDataUtils$1 r0 = r4.f34089b
                java.lang.Object r0 = r0.val$lock
                monitor-enter(r0)
                androidx.work.impl.utils.LiveDataUtils$1 r1 = r4.f34089b     // Catch: java.lang.Throwable -> L1f
                t.a r1 = r1.val$mappingMethod     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r2 = r4.f34088a     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r1 = r1.apply(r2)     // Catch: java.lang.Throwable -> L1f
                androidx.work.impl.utils.LiveDataUtils$1 r2 = r4.f34089b     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r3 = r2.mCurrentOutput     // Catch: java.lang.Throwable -> L1f
                if (r3 != 0) goto L21
                if (r1 == 0) goto L21
                r2.mCurrentOutput = r1     // Catch: java.lang.Throwable -> L1f
                androidx.lifecycle.MediatorLiveData r4 = r2.val$outputLiveData     // Catch: java.lang.Throwable -> L1f
                r4.postValue(r1)     // Catch: java.lang.Throwable -> L1f
                goto L32
            L1f:
                r4 = move-exception
                goto L34
            L21:
                if (r3 == 0) goto L32
                boolean r2 = r3.equals(r1)     // Catch: java.lang.Throwable -> L1f
                if (r2 != 0) goto L32
                androidx.work.impl.utils.LiveDataUtils$1 r4 = r4.f34089b     // Catch: java.lang.Throwable -> L1f
                r4.mCurrentOutput = r1     // Catch: java.lang.Throwable -> L1f
                androidx.lifecycle.MediatorLiveData r4 = r4.val$outputLiveData     // Catch: java.lang.Throwable -> L1f
                r4.postValue(r1)     // Catch: java.lang.Throwable -> L1f
            L32:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
                return
            L34:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
                throw r4
        }
    }

    public LiveDataUtils$1(V5.b r1, java.lang.Object r2, p389t.a r3, androidx.lifecycle.MediatorLiveData r4) {
            r0 = this;
            r0.val$workTaskExecutor = r1
            r0.val$lock = r2
            r0.val$mappingMethod = r3
            r0.val$outputLiveData = r4
            r0.<init>()
            r1 = 0
            r0.mCurrentOutput = r1
            return
    }

    @Override // androidx.lifecycle.K
    public void onChanged(java.lang.Object r3) {
            r2 = this;
            V5.b r0 = r2.val$workTaskExecutor
            androidx.work.impl.utils.LiveDataUtils$1$a r1 = new androidx.work.impl.utils.LiveDataUtils$1$a
            r1.<init>(r2, r3)
            r0.c(r1)
            return
    }
}
