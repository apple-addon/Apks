package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f6632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0.a f6633b;

    public M0(C0 c10, C0.a aVar) {
        this.f6632a = c10;
        this.f6633b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.Q
    public final void dispose() {
        C0 c10 = this.f6632a;
        c10.getClass();
        C0.a.C0066a c0066a = (C0.a.C0066a) this.f6633b.f6570b.getValue();
        if (c0066a != null) {
            c10.f6566i.remove(c0066a.f6572a);
        }
    }
}
