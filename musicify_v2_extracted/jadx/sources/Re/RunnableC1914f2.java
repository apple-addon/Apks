package Re;

/* JADX INFO: renamed from: Re.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1914f2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I1 f17832e;

    public RunnableC1914f2(I1 i10, String str, String str2, Object obj, long j10) {
        this.f17828a = str;
        this.f17829b = str2;
        this.f17830c = obj;
        this.f17831d = j10;
        this.f17832e = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f17830c;
        this.f17832e.q(this.f17831d, obj, this.f17828a, this.f17829b);
    }
}
