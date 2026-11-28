package p506z0;

/* JADX INFO: renamed from: z0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6959c<N> {
    default void a(java.lang.Object r1, p308oi.p r2) {
            r0 = this;
            java.lang.Object r0 = r0.b()
            r2.invoke(r0, r1)
            return
    }

    N b();

    void c(int r1, int r2, int r3);

    void d(int r1, int r2);

    void e(int r1, N r2);

    default void g() {
            r0 = this;
            return
    }

    void i(int r1, N r2);

    void j(N r1);

    default void k() {
            r1 = this;
            java.lang.Object r1 = r1.b()
            boolean r0 = r1 instanceof p506z0.InterfaceC6980j
            if (r0 == 0) goto Lb
            z0.j r1 = (p506z0.InterfaceC6980j) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L11
            r1.g()
        L11:
            return
    }

    void l();
}
