package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50266b;

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f50265a = r2
            r0.f50266b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r2 = this;
            java.lang.Object r0 = r2.f50266b
            int r2 = r2.f50265a
            switch(r2) {
                case 0: goto L20;
                default: goto L7;
            }
        L7:
            java.lang.Long r3 = (java.lang.Long) r3
            r3.getClass()
            com.apple.android.music.ttml.javanative.model.LyricsWordVector r4 = (com.apple.android.music.ttml.javanative.model.LyricsWordVector) r4
            java.lang.Long r5 = (java.lang.Long) r5
            r5.getClass()
            java.lang.String r2 = "bgWords"
            kotlin.jvm.internal.l.g(r4, r2)
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$n r0 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment.n) r0
            r0.invoke(r3, r4, r5)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L20:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r5
            java.lang.String r3 = "entities"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "targetType"
            kotlin.jvm.internal.l.g(r5, r3)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r1 = "KEY_ITEM_TARGET_TYPE_ORDINAL"
            int r5 = r5.ordinal()
            r3.putInt(r1, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            int r5 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r0 = (com.apple.android.music.social.fragments.SocialProfileFragment) r0
            r0.onLockupClicked(r2, r4, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
