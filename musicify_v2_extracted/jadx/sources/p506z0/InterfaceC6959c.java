package p506z0;

import p308oi.p;

/* JADX INFO: renamed from: z0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6959c<N> {
    default void a(Object obj, p pVar) {
        pVar.invoke(b(), obj);
    }

    N b();

    void c(int i10, int i11, int i12);

    void d(int i10, int i11);

    void e(int i10, N n10);

    void i(int i10, N n10);

    void j(N n10);

    default void k() {
        N nB = b();
        InterfaceC6980j interfaceC6980j = nB instanceof InterfaceC6980j ? (InterfaceC6980j) nB : null;
        if (interfaceC6980j != null) {
            interfaceC6980j.g();
        }
    }

    void l();

    default void g() {
    }
}
