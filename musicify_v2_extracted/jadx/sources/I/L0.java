package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f6627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0 f6628b;

    public L0(C0 c10, C0 c11) {
        this.f6627a = c10;
        this.f6628b = c11;
    }

    @Override // p506z0.Q
    public final void dispose() {
        this.f6627a.f6567j.remove(this.f6628b);
    }
}
