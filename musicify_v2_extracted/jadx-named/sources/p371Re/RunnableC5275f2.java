package p371Re;

/* JADX INFO: renamed from: Re.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5275f2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f18059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18060b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18061c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f18062d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5155I1 f18063e;

    public RunnableC5275f2(C5155I1 c5155i1, String str, String str2, Object obj, long j10) {
        this.f18059a = str;
        this.f18060b = str2;
        this.f18061c = obj;
        this.f18062d = j10;
        this.f18063e = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f18061c;
        this.f18063e.m7471q(this.f18062d, obj, this.f18059a, this.f18060b);
    }
}
