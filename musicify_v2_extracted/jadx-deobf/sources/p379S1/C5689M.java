package p379S1;

import kotlin.jvm.internal.AbstractC19983n;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: S1.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5689M extends AbstractC19983n implements InterfaceC21222a<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19270a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5689M(C5688L c5688l) {
        super(0);
        this.f19270a = c5688l;
    }

    @Override // p803oi.InterfaceC21222a
    public final Boolean invoke() {
        C5688L c5688l = this.f19270a;
        InterfaceC20458A parentLayoutCoordinates = c5688l.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.mo26998b()) {
            parentLayoutCoordinates = null;
        }
        return Boolean.valueOf((parentLayoutCoordinates == null || c5688l.m32312getPopupContentSizebOM6tXw() == null) ? false : true);
    }
}
