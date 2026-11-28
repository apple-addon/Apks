package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends Pe.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p245le.C5403h f15420b;

    public h(Pe.C1817a r1, p245le.C5403h r2) {
            r0 = this;
            r0.<init>()
            r0.f15420b = r2
            r1 = 1
            r0.f15424a = r1
            return
    }

    @Override // p245le.InterfaceC5409n
    public final void accept(Le.o r2, Ve.l<java.lang.Boolean> r3) throws android.os.RemoteException {
            r1 = this;
            Le.o r2 = (Le.o) r2
            Ve.l r3 = (Ve.l) r3
            boolean r0 = r1.f15424a
            if (r0 == 0) goto L1b
            Pe.i r0 = new Pe.i
            r0.<init>(r3)
            le.h r1 = r1.f15420b     // Catch: java.lang.RuntimeException -> L17
            le.h$a r1 = r1.f64425c     // Catch: java.lang.RuntimeException -> L17
            if (r1 == 0) goto L1b
            r2.I(r1, r0)     // Catch: java.lang.RuntimeException -> L17
            return
        L17:
            r1 = move-exception
            r3.c(r1)
        L1b:
            return
    }
}
