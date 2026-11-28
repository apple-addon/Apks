package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3976y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f47164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47165c;

    public /* synthetic */ C3976y(int r1, java.lang.Object r2, boolean r3) {
            r0 = this;
            r0.f47163a = r1
            r0.f47164b = r3
            r0.f47165c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f47163a
            switch(r0) {
                case 0: goto L40;
                default: goto L5;
            }
        L5:
            w1.L r4 = (p447w1.L) r4
            boolean r0 = r3.f47164b
            if (r0 != 0) goto Le
            p447w1.H.a(r4)
        Le:
            java.lang.Object r3 = r3.f47165c
            w0.M4 r3 = (p446w0.M4) r3
            z0.z0 r0 = r3.f78387d
            float r0 = r0.a()
            r1 = 100
            float r1 = (float) r1
            float r0 = r0 * r1
            int r0 = p347qi.a.b(r0)
            float r0 = (float) r0
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 / r1
            java.lang.String r0 = java.lang.String.valueOf(r0)
            p447w1.H.p(r0, r4)
            Sa.L r0 = new Sa.L
            r1 = 9
            r0.<init>(r3, r1)
            w1.K<w1.a<oi.l<java.lang.Float, java.lang.Boolean>>> r3 = p447w1.C6561p.f80161i
            w1.a r1 = new w1.a
            r2 = 0
            r1.<init>(r2, r0)
            r4.d(r3, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L40:
            Ud.c r4 = (Ud.c) r4
            java.lang.String r0 = "flexLine"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3.f47164b
            if (r0 == 0) goto L63
            java.lang.Object r3 = r3.f47165c
            q8.o9 r3 = (p338q8.AbstractC6045o9) r3
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r3 = r3.f73129Y
            int r4 = r4.f22640o
            android.view.View r3 = r3.getChildAt(r4)
            r4 = 2131363651(0x7f0a0743, float:1.8347117E38)
            android.view.View r3 = r3.findViewById(r4)
            if (r3 != 0) goto L61
            goto L63
        L61:
            r3 = 0
            goto L64
        L63:
            r3 = 1
        L64:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
