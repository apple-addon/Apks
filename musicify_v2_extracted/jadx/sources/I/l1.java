package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements InterfaceC1264t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6796a;

    public l1(p233l0.C0 c10) {
        this.f6796a = c10;
    }

    @Override // I.InterfaceC1264t
    public F get(int i10) {
        return (I) this.f6796a;
    }

    public l1(float f10, float f11) {
        this.f6796a = new I(f10, f11, 0.01f);
    }
}
