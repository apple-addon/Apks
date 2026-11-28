package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/lifecycle/Transformations$switchMap$2", "Landroidx/lifecycle/K;", "value", "", "onChanged", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/H;", "liveData", "Landroidx/lifecycle/H;", "getLiveData", "()Landroidx/lifecycle/H;", "setLiveData", "(Landroidx/lifecycle/H;)V", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Transformations$switchMap$2 implements K {
    final /* synthetic */ MediatorLiveData $result;
    final /* synthetic */ p389t.a $switchMapFunction;
    private H liveData;

    public Transformations$switchMap$2(p389t.a aVar, MediatorLiveData mediatorLiveData) {
        this.$switchMapFunction = aVar;
        this.$result = mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$0(MediatorLiveData mediatorLiveData, Object obj) {
        mediatorLiveData.setValue(obj);
        return Unit.f62964a;
    }

    public final H getLiveData() {
        return this.liveData;
    }

    @Override // androidx.lifecycle.K
    public void onChanged(Object value) {
        H h3 = (H) this.$switchMapFunction.apply(value);
        H h10 = this.liveData;
        if (h10 == h3) {
            return;
        }
        if (h10 != null) {
            this.$result.removeSource(h10);
        }
        this.liveData = h3;
        if (h3 != null) {
            MediatorLiveData mediatorLiveData = this.$result;
            mediatorLiveData.addSource(h3, new Transformations$sam$androidx_lifecycle_Observer$0(new Z.k(mediatorLiveData, 1)));
        }
    }

    public final void setLiveData(H h3) {
        this.liveData = h3;
    }
}
