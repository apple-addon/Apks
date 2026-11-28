package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W1 extends Re.AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17664e;

    public W1(Re.I1 r1, Re.InterfaceC1997w1 r2) {
            r0 = this;
            r0.f17664e = r1
            r0.<init>(r2)
            return
    }

    @Override // Re.AbstractC1990v
    public final void c() {
            r2 = this;
            java.lang.Thread r0 = new java.lang.Thread
            Re.I1 r2 = r2.f17664e
            Re.I1 r2 = r2.h()
            Re.V1 r1 = new Re.V1
            r1.<init>()
            r1.f17657a = r2
            r0.<init>(r1)
            r0.start()
            return
    }
}
