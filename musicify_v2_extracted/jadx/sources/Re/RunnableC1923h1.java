package Re;

/* JADX INFO: renamed from: Re.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1923h1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1926i f17849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f17850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f17851c;

    public RunnableC1923h1(V0 v9, C1926i c1926i, k4 k4Var) {
        this.f17849a = c1926i;
        this.f17850b = k4Var;
        this.f17851c = v9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        V0 v9 = this.f17851c;
        v9.f17654f.i0();
        C1926i c1926i = this.f17849a;
        Object objA = c1926i.f17868c.a();
        k4 k4Var = this.f17850b;
        if (objA == null) {
            v9.f17654f.p(c1926i, k4Var);
        } else {
            v9.f17654f.N(c1926i, k4Var);
        }
    }
}
