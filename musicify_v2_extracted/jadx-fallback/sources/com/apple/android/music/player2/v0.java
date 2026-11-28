package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 implements p308oi.r<H.InterfaceC1175m, java.lang.Boolean, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f47477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47478b;

    public v0(long r1, com.apple.android.music.player2.FullScreenVideoViewModel r3) {
            r0 = this;
            r0.<init>()
            r0.f47477a = r1
            r0.f47478b = r3
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(H.InterfaceC1175m r10, java.lang.Boolean r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r9 = this;
            H.m r10 = (H.InterfaceC1175m) r10
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r6 = r12
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r13 = (java.lang.Number) r13
            r13.intValue()
            java.lang.String r12 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r10, r12)
            if (r11 == 0) goto L44
            r10 = -586393834(0xffffffffdd0c5716, float:-6.32036E17)
            r6.P(r10)
            float r10 = com.apple.android.music.player2.H.f47262a
            float r0 = com.apple.android.music.player2.C3998o.f47443a
            r4 = 0
            r7 = 58
            r1 = 0
            long r2 = r9.f47477a
            com.apple.android.music.player2.H$a r2 = com.apple.android.music.player2.H.a(r0, r1, r2, r4, r6, r7)
            r9 = 2132017755(0x7f14025b, float:1.9673797E38)
            java.lang.String r5 = O1.q.s(r6, r9)
            r7 = 48
            r8 = 25
            r0 = 0
            r1 = 2131232345(0x7f080659, float:1.8080797E38)
            r3 = 0
            r4 = 0
            com.apple.android.music.player2.G.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r6.J()
            goto L73
        L44:
            r10 = -585964577(0xffffffffdd12e3df, float:-6.615343E17)
            r6.P(r10)
            com.apple.android.music.player2.FullScreenVideoViewModel r10 = r9.f47478b
            int r10 = r10.getVolumeVectorResId()
            float r11 = com.apple.android.music.player2.H.f47262a
            float r0 = com.apple.android.music.player2.C3998o.f47444b
            r4 = 0
            r7 = 58
            r1 = 0
            long r2 = r9.f47477a
            com.apple.android.music.player2.H$a r2 = com.apple.android.music.player2.H.a(r0, r1, r2, r4, r6, r7)
            r9 = 2132017759(0x7f14025f, float:1.9673805E38)
            java.lang.String r5 = O1.q.s(r6, r9)
            r7 = 0
            r8 = 25
            r0 = 0
            r3 = 0
            r4 = 0
            r1 = r10
            com.apple.android.music.player2.G.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r6.J()
        L73:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
