package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3296k1 implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<java.lang.Boolean> f39209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39210c;

    public C3296k1(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, p506z0.D1 r3) {
            r0 = this;
            r0.<init>()
            r0.f39208a = r1
            r0.f39209b = r3
            r0.f39210c = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(H.U r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r10 = this;
            H.U r11 = (H.U) r11
            r7 = r12
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r13 = (java.lang.Number) r13
            r13.intValue()
            java.lang.String r12 = "$this$AnimatedVisibility"
            kotlin.jvm.internal.l.g(r11, r12)
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            z0.t0 r11 = r10.f39208a
            java.lang.Object r12 = r11.getValue()
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            r12 = -1713177753(0xffffffff99e2fb67, float:-2.3469393E-23)
            r7.P(r12)
            java.lang.Object r12 = r7.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r13) goto L31
            Sa.T r12 = new Sa.T
            r13 = 5
            r12.<init>(r13)
            r7.t(r12)
        L31:
            r2 = r12
            oi.l r2 = (p308oi.l) r2
            r7.J()
            com.apple.android.music.collection.mediaapi.fragment.j1 r12 = new com.apple.android.music.collection.mediaapi.fragment.j1
            z0.D1<java.lang.Boolean> r13 = r10.f39209b
            z0.t0 r10 = r10.f39210c
            r12.<init>(r10, r11, r13)
            r10 = -1364444612(0xffffffffaeac3a3c, float:-7.831999E-11)
            r11 = 1
            H0.h r6 = H0.i.c(r10, r11, r12, r7)
            r8 = 1573248(0x180180, float:2.20459E-39)
            r9 = 58
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            H.C1155c.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
