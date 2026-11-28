package Re;

/* JADX INFO: renamed from: Re.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1982t1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f18122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f18123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f18124c;

    public RunnableC1982t1(V0 v9, i4 i4Var, k4 k4Var) {
        this.f18122a = i4Var;
        this.f18123b = k4Var;
        this.f18124c = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f18124c;
        v9.f17654f.i0();
        i4 i4Var = this.f18122a;
        Object objA = i4Var.a();
        k4 k4Var = this.f18123b;
        if (objA == null) {
            v9.f17654f.z(i4Var.f17890b, k4Var);
        } else {
            v9.f17654f.u(i4Var, k4Var);
        }
    }
}
