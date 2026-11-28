package p389Sb;

import androidx.lifecycle.C9167f0;
import kotlin.jvm.internal.AbstractC19983n;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6143t extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC18198i f20727a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6143t(ActivityC18198i activityC18198i) {
        super(0);
        this.f20727a = activityC18198i;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9167f0 invoke() {
        return this.f20727a.getViewModelStore();
    }
}
