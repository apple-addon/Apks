package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f17056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f17058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f17059d;

    public v(p308oi.a r1, java.lang.String r2, p308oi.a r3, N8.d r4) {
            r0 = this;
            r0.<init>()
            r0.f17056a = r1
            r0.f17057b = r2
            r0.f17058c = r3
            r0.f17059d = r4
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r2 = this;
            java.lang.String r0 = r2.f17057b
            N8.d r1 = r2.f17059d
            oi.a r2 = r2.f17058c     // Catch: java.lang.Throwable -> Ld
            r2.invoke()     // Catch: java.lang.Throwable -> Ld
            r1.l(r0)
            return
        Ld:
            r2 = move-exception
            r1.l(r0)
            throw r2
    }
}
