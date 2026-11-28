package p371Re;

/* JADX INFO: renamed from: Re.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5346r1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5143G f18320a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18321b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC5218V0 f18322c;

    public RunnableC5346r1(BinderC5218V0 binderC5218V0, C5143G c5143g, String str) {
        this.f18320a = c5143g;
        this.f18321b = str;
        this.f18322c = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BinderC5218V0 binderC5218V0 = this.f18322c;
        binderC5218V0.f17883f.m7696i0();
        binderC5218V0.f17883f.m7705r(this.f18320a, this.f18321b);
    }
}
