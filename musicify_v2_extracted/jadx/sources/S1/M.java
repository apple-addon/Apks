package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends kotlin.jvm.internal.n implements p308oi.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19025a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(L l) {
        super(0);
        this.f19025a = l;
    }

    @Override // p308oi.a
    public final Boolean invoke() {
        L l = this.f19025a;
        p252m1.A parentLayoutCoordinates = l.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.b()) {
            parentLayoutCoordinates = null;
        }
        return Boolean.valueOf((parentLayoutCoordinates == null || l.m7getPopupContentSizebOM6tXw() == null) ? false : true);
    }
}
