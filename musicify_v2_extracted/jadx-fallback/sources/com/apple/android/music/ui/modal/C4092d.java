package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4092d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50875a;

    public /* synthetic */ C4092d(int r1) {
            r0 = this;
            r0.f50875a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C4092d(int r1, int r2) {
            r0 = this;
            r0.f50875a = r2
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r4 = r4.f50875a
            switch(r4) {
                case 0: goto L4d;
                case 1: goto L3b;
                case 2: goto L2a;
                default: goto L5;
            }
        L5:
            L0.w r5 = (L0.w) r5
            K1.m r6 = (K1.m) r6
            long r0 = r6.f9885a
            O1.p r4 = new O1.p
            r4.<init>(r0)
            z1.I r0 = p507z1.H.f86268x
            java.lang.Object r4 = p507z1.H.a(r4, r0, r5)
            O1.p r1 = new O1.p
            long r2 = r6.f9886b
            r1.<init>(r2)
            java.lang.Object r5 = p507z1.H.a(r1, r0, r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            java.util.ArrayList r4 = p042bi.o.p(r4)
            return r4
        L2a:
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r4 = r5.x(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L3b:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            p322pc.C5709m.a(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4d:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            com.apple.android.music.ui.modal.AnthemBottomSheetKt.b(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
