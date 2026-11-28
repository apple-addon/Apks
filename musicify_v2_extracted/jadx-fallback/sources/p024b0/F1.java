package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F1 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f34235b;

    public F1(Q.k r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f34234a = r2
            r0.f34235b = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r3 = this;
            z0.t0 r0 = r3.f34234a
            java.lang.Object r1 = r0.getValue()
            Q.m$b r1 = (Q.m.b) r1
            if (r1 == 0) goto L1a
            Q.m$a r2 = new Q.m$a
            r2.<init>(r1)
            Q.k r3 = r3.f34235b
            if (r3 == 0) goto L16
            r3.a(r2)
        L16:
            r3 = 0
            r0.setValue(r3)
        L1a:
            return
    }
}
