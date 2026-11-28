package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4123t implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f51019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f51022d;

    public C4123t(p308oi.a<kotlin.Unit> r1, java.lang.String r2, android.content.Context r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f51019a = r1
            r0.f51020b = r2
            r0.f51021c = r3
            r0.f51022d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r10 = this;
            r7 = r11
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r11 = r11 & 3
            r12 = 2
            if (r11 != r12) goto L19
            boolean r11 = r7.j()
            if (r11 != 0) goto L15
            goto L19
        L15:
            r7.I()
            goto L5c
        L19:
            r11 = -1728005896(0xffffffff9900b8f8, float:-6.654799E-24)
            r7.P(r11)
            oi.a<kotlin.Unit> r11 = r10.f51019a
            boolean r12 = r7.O(r11)
            java.lang.Object r0 = r7.A()
            if (r12 != 0) goto L2f
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r12) goto L38
        L2f:
            com.apple.android.music.ui.modal.r r0 = new com.apple.android.music.ui.modal.r
            r12 = 0
            r0.<init>(r12, r11)
            r7.t(r0)
        L38:
            oi.a r0 = (p308oi.a) r0
            r7.J()
            com.apple.android.music.ui.modal.s r11 = new com.apple.android.music.ui.modal.s
            java.lang.String r12 = r10.f51020b
            android.content.Context r1 = r10.f51021c
            boolean r10 = r10.f51022d
            r11.<init>(r1, r12, r10)
            r10 = 1287104133(0x4cb7a685, float:9.6285736E7)
            r12 = 1
            H0.h r6 = H0.i.c(r10, r12, r11, r7)
            r8 = 805306368(0x30000000, float:4.656613E-10)
            r9 = 510(0x1fe, float:7.15E-43)
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            p446w0.L.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L5c:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
