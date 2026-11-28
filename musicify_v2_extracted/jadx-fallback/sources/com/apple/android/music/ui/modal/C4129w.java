package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4129w implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f51041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f51042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51043d;

    public C4129w(boolean r1, p308oi.a r2, p308oi.a r3, android.content.Context r4) {
            r0 = this;
            r0.<init>()
            r0.f51040a = r1
            r0.f51041b = r2
            r0.f51042c = r3
            r0.f51043d = r4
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
            goto L63
        L19:
            boolean r11 = r10.f51040a
            if (r11 == 0) goto L63
            r11 = -1727986173(0xffffffff99010603, float:-6.670358E-24)
            r7.P(r11)
            oi.a<kotlin.Unit> r11 = r10.f51041b
            boolean r12 = r7.O(r11)
            oi.a<kotlin.Unit> r0 = r10.f51042c
            boolean r1 = r7.O(r0)
            r12 = r12 | r1
            java.lang.Object r1 = r7.A()
            if (r12 != 0) goto L3a
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r12) goto L42
        L3a:
            com.apple.android.music.ui.modal.u r1 = new com.apple.android.music.ui.modal.u
            r1.<init>(r11, r0)
            r7.t(r1)
        L42:
            r0 = r1
            oi.a r0 = (p308oi.a) r0
            r7.J()
            com.apple.android.music.ui.modal.v r11 = new com.apple.android.music.ui.modal.v
            android.content.Context r10 = r10.f51043d
            r11.<init>(r10)
            r10 = 1577908040(0x5e0cf748, float:2.5394167E18)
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
        L63:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
