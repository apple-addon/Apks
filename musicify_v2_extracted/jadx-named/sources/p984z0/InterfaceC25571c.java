package p984z0;

import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC25571c<N> {
    /* JADX INFO: renamed from: a */
    default void mo31759a(Object obj, InterfaceC21237p interfaceC21237p) {
        interfaceC21237p.invoke(mo28048b(), obj);
    }

    /* JADX INFO: renamed from: b */
    N mo28048b();

    /* JADX INFO: renamed from: c */
    void mo10096c(int i10, int i11, int i12);

    /* JADX INFO: renamed from: d */
    void mo10097d(int i10, int i11);

    /* JADX INFO: renamed from: e */
    void mo10098e(int i10, N n10);

    /* JADX INFO: renamed from: i */
    void mo10099i(int i10, N n10);

    /* JADX INFO: renamed from: j */
    void mo28049j(N n10);

    /* JADX INFO: renamed from: k */
    default void mo27648k() {
        N nMo28048b = mo28048b();
        InterfaceC25592j interfaceC25592j = nMo28048b instanceof InterfaceC25592j ? (InterfaceC25592j) nMo28048b : null;
        if (interfaceC25592j != null) {
            interfaceC25592j.mo7159g();
        }
    }

    /* JADX INFO: renamed from: l */
    void mo28050l();

    /* JADX INFO: renamed from: g */
    default void mo27647g() {
    }
}
