package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0 f6636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f6637b;

    public N0(I.C0 r1, I.C0.d r2) {
            r0 = this;
            r0.<init>()
            r0.f6636a = r1
            r0.f6637b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            I.C0 r0 = r1.f6636a
            M0.q<I.C0<S>$d<?, ?>> r0 = r0.f6566i
            I.C0$d r1 = r1.f6637b
            r0.remove(r1)
            return
    }
}
