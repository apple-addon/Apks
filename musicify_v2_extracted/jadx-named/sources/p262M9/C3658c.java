package p262M9;

import kotlin.jvm.internal.AbstractC19983n;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: M9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3658c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC18198i f12476a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3658c(ActivityC18198i activityC18198i) {
        super(0);
        this.f12476a = activityC18198i;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC23015a invoke() {
        return this.f12476a.getDefaultViewModelCreationExtras();
    }
}
