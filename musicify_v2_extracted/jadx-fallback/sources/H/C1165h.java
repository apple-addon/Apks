package H;

/* JADX INFO: renamed from: H.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1165h implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q f5800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.r f5802c;

    public C1165h(M0.q r1, java.lang.Object r2, H.r r3) {
            r0 = this;
            r0.<init>()
            r0.f5800a = r1
            r0.f5801b = r2
            r0.f5802c = r3
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r2 = this;
            M0.q r0 = r2.f5800a
            java.lang.Object r1 = r2.f5801b
            r0.remove(r1)
            H.r r2 = r2.f5802c
            F.K<S, z0.D1<O1.l>> r2 = r2.f5858e
            r2.k(r1)
            return
    }
}
