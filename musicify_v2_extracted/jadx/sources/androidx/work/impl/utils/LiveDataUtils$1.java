package androidx.work.impl.utils;

import androidx.lifecycle.K;
import androidx.lifecycle.MediatorLiveData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class LiveDataUtils$1 implements K<Object> {
    Object mCurrentOutput = null;
    final /* synthetic */ Object val$lock;
    final /* synthetic */ p389t.a val$mappingMethod;
    final /* synthetic */ MediatorLiveData val$outputLiveData;
    final /* synthetic */ V5.b val$workTaskExecutor;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f34088a;

        public a(Object obj) {
            this.f34088a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (LiveDataUtils$1.this.val$lock) {
                try {
                    Object objApply = LiveDataUtils$1.this.val$mappingMethod.apply(this.f34088a);
                    LiveDataUtils$1 liveDataUtils$1 = LiveDataUtils$1.this;
                    Object obj = liveDataUtils$1.mCurrentOutput;
                    if (obj == null && objApply != null) {
                        liveDataUtils$1.mCurrentOutput = objApply;
                        liveDataUtils$1.val$outputLiveData.postValue(objApply);
                    } else if (obj != null && !obj.equals(objApply)) {
                        LiveDataUtils$1 liveDataUtils$2 = LiveDataUtils$1.this;
                        liveDataUtils$2.mCurrentOutput = objApply;
                        liveDataUtils$2.val$outputLiveData.postValue(objApply);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public LiveDataUtils$1(V5.b bVar, Object obj, p389t.a aVar, MediatorLiveData mediatorLiveData) {
        this.val$workTaskExecutor = bVar;
        this.val$lock = obj;
        this.val$mappingMethod = aVar;
        this.val$outputLiveData = mediatorLiveData;
    }

    @Override // androidx.lifecycle.K
    public void onChanged(Object obj) {
        this.val$workTaskExecutor.c(new a(obj));
    }
}
