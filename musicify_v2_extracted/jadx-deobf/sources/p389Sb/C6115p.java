package p389Sb;

import androidx.lifecycle.C9165e0;
import kotlin.jvm.internal.AbstractC19983n;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6115p extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC18198i f20630a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6115p(ActivityC18198i activityC18198i) {
        super(0);
        this.f20630a = activityC18198i;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        return this.f20630a.getDefaultViewModelProviderFactory();
    }
}
