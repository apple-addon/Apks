package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41555c;

    public /* synthetic */ h(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f41553a = r2
            r0.f41554b = r1
            r0.f41555c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f41555c
            java.lang.Object r1 = r8.f41554b
            int r8 = r8.f41553a
            switch(r8) {
                case 0: goto L37;
                case 1: goto L1c;
                default: goto L9;
            }
        L9:
            o5.a r9 = (p295o5.a) r9
            java.lang.String r8 = "_connection"
            kotlin.jvm.internal.l.g(r9, r8)
            p9.h r1 = (p319p9.h) r1
            p9.h$a r8 = r1.f68190b
            p9.a r0 = (p319p9.a) r0
            r8.insert(r9, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1c:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r9 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e) r9
            java.lang.String r8 = "highlightProps"
            kotlin.jvm.internal.l.g(r9, r8)
            int r4 = r9.f47123a
            int r5 = r9.f47124b
            r2 = r1
            com.apple.android.music.player.A r2 = (com.apple.android.music.player.A) r2
            r3 = r0
            com.apple.android.music.player.A$a r3 = (com.apple.android.music.player.A.a) r3
            int r6 = r9.f47127e
            boolean r7 = r9.f47130h
            r2.W(r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L37:
            eightbitlab.com.blurview.BlurView r9 = (eightbitlab.com.blurview.BlurView) r9
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r9, r8)
            q8.Q4 r1 = (p338q8.Q4) r1
            eightbitlab.com.blurview.BlurTarget r8 = r1.f70865X
            nh.a r8 = r9.b(r8)
            nh.a r8 = r8.c()
            android.view.View r0 = (android.view.View) r0
            android.graphics.drawable.Drawable r9 = r0.getBackground()
            r8.d(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
