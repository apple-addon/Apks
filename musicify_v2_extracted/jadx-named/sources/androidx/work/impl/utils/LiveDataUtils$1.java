package androidx.work.impl.utils;

import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MediatorLiveData;
import p443V5.InterfaceC7045b;
import p872t.InterfaceC23243a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class LiveDataUtils$1 implements InterfaceC9141K<Object> {
    Object mCurrentOutput = null;
    final /* synthetic */ Object val$lock;
    final /* synthetic */ InterfaceC23243a val$mappingMethod;
    final /* synthetic */ MediatorLiveData val$outputLiveData;
    final /* synthetic */ InterfaceC7045b val$workTaskExecutor;

    /* JADX INFO: renamed from: androidx.work.impl.utils.LiveDataUtils$1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC9556a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f34609a;

        public RunnableC9556a(Object obj) {
            this.f34609a = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (LiveDataUtils$1.this.val$lock) {
                try {
                    Object objApply = LiveDataUtils$1.this.val$mappingMethod.apply(this.f34609a);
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

    public LiveDataUtils$1(InterfaceC7045b interfaceC7045b, Object obj, InterfaceC23243a interfaceC23243a, MediatorLiveData mediatorLiveData) {
        this.val$workTaskExecutor = interfaceC7045b;
        this.val$lock = obj;
        this.val$mappingMethod = interfaceC23243a;
        this.val$outputLiveData = mediatorLiveData;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public void onChanged(Object obj) {
        this.val$workTaskExecutor.m9554c(new RunnableC9556a(obj));
    }
}
