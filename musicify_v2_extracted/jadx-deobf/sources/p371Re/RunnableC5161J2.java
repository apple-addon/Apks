package p371Re;

/* JADX INFO: renamed from: Re.J2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5161J2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f17665a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5141F2 f17666b;

    public RunnableC5161J2(C5141F2 c5141f2, long j10) {
        this.f17665a = j10;
        this.f17666b = c5141f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5141F2 c5141f2 = this.f17666b;
        C5374w c5374w = c5141f2.f18376a.f17803Q;
        C5198R0.m7581d(c5374w);
        c5374w.m7972m(this.f17665a);
        c5141f2.f17468e = null;
    }
}
