package Re;

/* JADX INFO: renamed from: Re.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1914f2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17832e;

    public RunnableC1914f2(Re.I1 r1, java.lang.String r2, java.lang.String r3, java.lang.Object r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f17828a = r2
            r0.f17829b = r3
            r0.f17830c = r4
            r0.f17831d = r5
            r0.f17832e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            java.lang.Object r3 = r6.f17830c
            long r1 = r6.f17831d
            Re.I1 r0 = r6.f17832e
            java.lang.String r4 = r6.f17828a
            java.lang.String r5 = r6.f17829b
            r0.q(r1, r3, r4, r5)
            return
    }
}
