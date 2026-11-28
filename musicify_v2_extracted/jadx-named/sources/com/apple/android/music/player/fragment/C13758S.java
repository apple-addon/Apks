package com.apple.android.music.player.fragment;

import android.util.Pair;
import java.util.Collections;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13758S implements InterfaceC21233l<Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47990a;

    public C13758S(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47990a = playerLyricsViewFragment;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        if (num2 != null) {
            PlayerLyricsViewFragment playerLyricsViewFragment = this.f47990a;
            playerLyricsViewFragment.f47845q0.mo13417u1(num2.intValue(), playerLyricsViewFragment.f47804E0.f31041a.f47897a);
            playerLyricsViewFragment.f47841n0.mo17174P(Collections.singletonList(num2), -1, new Pair[0]);
        }
        return Unit.f64582a;
    }
}
