package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import p517Z.C8037k;
import p872t.InterfaceC23243a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"androidx/lifecycle/Transformations$switchMap$2", "Landroidx/lifecycle/K;", "value", "", "onChanged", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/H;", "liveData", "Landroidx/lifecycle/H;", "getLiveData", "()Landroidx/lifecycle/H;", "setLiveData", "(Landroidx/lifecycle/H;)V", "lifecycle-livedata"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class Transformations$switchMap$2 implements InterfaceC9141K {
    final /* synthetic */ MediatorLiveData $result;
    final /* synthetic */ InterfaceC23243a $switchMapFunction;
    private AbstractC9138H liveData;

    public Transformations$switchMap$2(InterfaceC23243a interfaceC23243a, MediatorLiveData mediatorLiveData) {
        this.$switchMapFunction = interfaceC23243a;
        this.$result = mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$0(MediatorLiveData mediatorLiveData, Object obj) {
        mediatorLiveData.setValue(obj);
        return Unit.f64582a;
    }

    public final AbstractC9138H getLiveData() {
        return this.liveData;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public void onChanged(Object value) {
        AbstractC9138H abstractC9138H = (AbstractC9138H) this.$switchMapFunction.apply(value);
        AbstractC9138H abstractC9138H2 = this.liveData;
        if (abstractC9138H2 == abstractC9138H) {
            return;
        }
        if (abstractC9138H2 != null) {
            this.$result.removeSource(abstractC9138H2);
        }
        this.liveData = abstractC9138H;
        if (abstractC9138H != null) {
            MediatorLiveData mediatorLiveData = this.$result;
            mediatorLiveData.addSource(abstractC9138H, new Transformations$sam$androidx_lifecycle_Observer$0(new C8037k(mediatorLiveData, 1)));
        }
    }

    public final void setLiveData(AbstractC9138H abstractC9138H) {
        this.liveData = abstractC9138H;
    }
}
