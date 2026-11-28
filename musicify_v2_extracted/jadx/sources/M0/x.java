package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.a f11954a = new H0.a(0);

    public final boolean h(int i10) {
        return (this.f11954a.get() & i10) != 0;
    }

    public final void j(int i10) {
        H0.a aVar;
        int i11;
        do {
            aVar = this.f11954a;
            i11 = aVar.get();
            if ((i11 & i10) != 0) {
                return;
            }
        } while (!aVar.compareAndSet(i11, i11 | i10));
    }
}
