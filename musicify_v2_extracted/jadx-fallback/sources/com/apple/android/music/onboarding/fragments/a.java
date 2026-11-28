package com.apple.android.music.onboarding.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f45690a;

    public a(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f45690a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r7 = r7 & 3
            r8 = 2
            if (r7 != r8) goto L19
            boolean r7 = r4.j()
            if (r7 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L6e
        L19:
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r6 = r6.f45690a
            android.os.Bundle r7 = r6.getArguments()
            r8 = 0
            if (r7 == 0) goto L2a
            java.lang.String r0 = "needs_privacy_acceptance"
            boolean r7 = r7.getBoolean(r0, r8)
            r1 = r7
            goto L2b
        L2a:
            r1 = r8
        L2b:
            android.os.Bundle r7 = r6.getArguments()
            if (r7 == 0) goto L39
            java.lang.String r0 = "show_whats_new"
            boolean r7 = r7.getBoolean(r0, r8)
            r0 = r7
            goto L3a
        L39:
            r0 = r8
        L3a:
            android.os.Bundle r7 = r6.getArguments()
            if (r7 == 0) goto L46
            java.lang.String r2 = "debug_ui_mode"
            boolean r8 = r7.getBoolean(r2, r8)
        L46:
            r2 = r8
            r7 = 1816944130(0x6c4c5e02, float:9.882592E26)
            r4.P(r7)
            boolean r7 = r4.C(r6)
            java.lang.Object r8 = r4.A()
            if (r7 != 0) goto L5b
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r7) goto L64
        L5b:
            Ck.d0 r8 = new Ck.d0
            r7 = 2
            r8.<init>(r6, r7)
            r4.t(r8)
        L64:
            r3 = r8
            oi.a r3 = (p308oi.a) r3
            r4.J()
            r5 = 0
            Q9.m.b(r0, r1, r2, r3, r4, r5)
        L6e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
