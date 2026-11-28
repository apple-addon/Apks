package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q2 extends Re.AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17567e;

    public Q2(Re.K2 r1, Re.R0 r2) {
            r0 = this;
            r0.f17567e = r1
            r0.<init>(r2)
            return
    }

    @Override // Re.AbstractC1990v
    public final void c() {
            r2 = this;
            Re.K2 r2 = r2.f17567e
            r2.g()
            boolean r0 = r2.w()
            if (r0 == 0) goto L19
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Inactivity, disconnecting from the service"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            r2.v()
        L19:
            return
    }
}
