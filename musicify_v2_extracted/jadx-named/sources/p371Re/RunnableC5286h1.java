package p371Re;

/* JADX INFO: renamed from: Re.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5286h1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5290i f18080a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5307k4 f18081b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC5218V0 f18082c;

    public RunnableC5286h1(BinderC5218V0 binderC5218V0, C5290i c5290i, C5307k4 c5307k4) {
        this.f18080a = c5290i;
        this.f18081b = c5307k4;
        this.f18082c = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC5218V0 binderC5218V0 = this.f18082c;
        binderC5218V0.f17883f.m7696i0();
        C5290i c5290i = this.f18080a;
        Object objM7736a = c5290i.f18099c.m7736a();
        C5307k4 c5307k4 = this.f18081b;
        if (objM7736a == null) {
            binderC5218V0.f17883f.m7703p(c5290i, c5307k4);
        } else {
            binderC5218V0.f17883f.m7672N(c5290i, c5307k4);
        }
    }
}
