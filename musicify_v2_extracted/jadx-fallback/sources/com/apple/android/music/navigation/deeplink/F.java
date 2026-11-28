package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45579c;

    public F(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r2, android.widget.PopupWindow r3) {
            r1 = this;
            r0 = 1
            r1.f45577a = r0
            r1.<init>()
            r1.f45579c = r2
            r1.f45578b = r3
            return
    }

    public /* synthetic */ F(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f45577a = r2
            r0.f45578b = r1
            r0.f45579c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f45579c
            java.lang.Object r1 = r2.f45578b
            int r2 = r2.f45577a
            switch(r2) {
                case 0: goto L74;
                case 1: goto L1a;
                default: goto L9;
            }
        L9:
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            de.f r1 = (p082de.AbstractC4927f) r1
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            java.lang.String r2 = "second"
            kotlin.jvm.internal.l.g(r3, r2)
            r1.G0(r0, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1a:
            android.view.View r3 = (android.view.View) r3
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r0
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r2 = r0.f46569m1
            androidx.lifecycle.H r2 = r2.getTranslationSelectedLiveResult()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            r2 = r2 ^ 1
            p202ja.C5120i0.n(r2)
            android.widget.PopupWindow r1 = (android.widget.PopupWindow) r1
            r1.dismiss()
            boolean r2 = p202ja.C5120i0.f()
            if (r2 != 0) goto L43
            p202ja.C5120i0.l()
        L43:
            q8.X4 r2 = r0.f46566l0
            q8.T0 r2 = r2.f71514n0
            android.widget.ImageView r2 = r2.f71145Y
            r2.performClick()
            com.apple.android.music.player.i1 r2 = r0.f46570n0
            java.util.TreeSet r2 = r2.x()
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L71
            com.apple.android.music.player.fragment.K r3 = r0.f46552X0
            java.lang.Object r0 = r2.first()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r2 = r2.last()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3.b(r0, r2)
        L71:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L74:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
            com.apple.android.music.navigation.deeplink.SongAlbumResolver$queryParentAlbum$2$observer$1 r0 = (com.apple.android.music.navigation.deeplink.SongAlbumResolver$queryParentAlbum$2$observer$1) r0
            r1.removeObserver(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
