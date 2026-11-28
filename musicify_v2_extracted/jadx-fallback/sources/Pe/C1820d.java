package Pe;

/* JADX INFO: renamed from: Pe.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1820d implements Ve.InterfaceC2599b, Ve.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f15408a;

    public C1820d(Ve.l r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f15408a = r1
            return
    }

    public /* synthetic */ C1820d(java.lang.Object r1) {
            r0 = this;
            r0.f15408a = r1
            r0.<init>()
            return
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r2) {
            r1 = this;
            boolean r0 = r2.o()
            java.lang.Object r1 = r1.f15408a
            Ve.l r1 = (Ve.l) r1
            if (r0 != 0) goto L1e
            java.lang.Exception r0 = r2.j()
            if (r0 == 0) goto L1a
            java.lang.Exception r2 = r2.j()
            if (r2 == 0) goto L1e
            r1.a(r2)
            goto L1e
        L1a:
            r2 = 0
            r1.d(r2)
        L1e:
            Ve.F r1 = r1.f24187a
            return r1
    }

    @Override // Ve.h
    public void onCanceled() {
            r0 = this;
            java.lang.Object r0 = r0.f15408a
            Ve.l r0 = (Ve.l) r0
            Ve.F r0 = r0.f24187a
            r0.u()
            return
    }
}
