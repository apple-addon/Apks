package p371Re;

/* JADX INFO: renamed from: Re.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5358t1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5295i4 f18357a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5307k4 f18358b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC5218V0 f18359c;

    public RunnableC5358t1(BinderC5218V0 binderC5218V0, C5295i4 c5295i4, C5307k4 c5307k4) {
        this.f18357a = c5295i4;
        this.f18358b = c5307k4;
        this.f18359c = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC5218V0 binderC5218V0 = this.f18359c;
        binderC5218V0.f17883f.m7696i0();
        C5295i4 c5295i4 = this.f18357a;
        Object objM7736a = c5295i4.m7736a();
        C5307k4 c5307k4 = this.f18358b;
        if (objM7736a == null) {
            binderC5218V0.f17883f.m7710z(c5295i4.f18122b, c5307k4);
        } else {
            binderC5218V0.f17883f.m7707u(c5295i4, c5307k4);
        }
    }
}
