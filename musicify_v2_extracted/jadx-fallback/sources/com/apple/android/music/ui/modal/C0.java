package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f50661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50663d;

    public /* synthetic */ C0(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f50660a = r2
            r0.f50662c = r3
            r0.f50663d = r4
            r0.f50661b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f50660a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            switch(r0) {
                case 0: goto L22;
                default: goto L9;
            }
        L9:
            r3.getClass()
            int r3 = r1.f50661b
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f50663d
            O0.i r0 = (O0.i) r0
            java.lang.Object r1 = r1.f50662c
            q0.E0 r1 = (p331q0.E0) r1
            p331q0.K0.a(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L22:
            r3.intValue()
            int r3 = r1.f50661b
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f50662c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.f50663d
            oi.a r1 = (p308oi.a) r1
            com.apple.android.music.ui.modal.D0.a(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
