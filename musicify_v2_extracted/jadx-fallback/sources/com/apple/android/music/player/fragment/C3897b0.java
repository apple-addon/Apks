package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3897b0 implements p308oi.l<android.view.View, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.widget.PopupWindow f46729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46730b;

    public C3897b0(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1, android.widget.PopupWindow r2) {
            r0 = this;
            r0.<init>()
            r0.f46730b = r1
            r0.f46729a = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(android.view.View r3) {
            r2 = this;
            android.view.View r3 = (android.view.View) r3
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r3 = r2.f46730b
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = r3.f46569m1
            androidx.lifecycle.H r0 = r0.getPronunciationSelectedLiveResult()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            r0 = r0 ^ 1
            p202ja.C5120i0.m(r0)
            android.widget.PopupWindow r2 = r2.f46729a
            r2.dismiss()
            boolean r2 = p202ja.C5120i0.f()
            if (r2 != 0) goto L29
            p202ja.C5120i0.l()
        L29:
            q8.X4 r2 = r3.f46566l0
            q8.T0 r2 = r2.f71514n0
            android.widget.ImageView r2 = r2.f71145Y
            r2.performClick()
            com.apple.android.music.player.i1 r2 = r3.f46570n0
            java.util.TreeSet r2 = r2.x()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L57
            com.apple.android.music.player.fragment.K r3 = r3.f46552X0
            java.lang.Object r0 = r2.first()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r2 = r2.last()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3.b(r0, r2)
        L57:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
