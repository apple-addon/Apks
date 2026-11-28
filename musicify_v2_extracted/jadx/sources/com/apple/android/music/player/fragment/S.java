package com.apple.android.music.player.fragment;

import android.util.Pair;
import java.util.Collections;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.l<Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46718a;

    public S(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46718a = playerLyricsViewFragment;
    }

    @Override // p308oi.l
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        if (num2 != null) {
            PlayerLyricsViewFragment playerLyricsViewFragment = this.f46718a;
            playerLyricsViewFragment.f46574q0.u1(num2.intValue(), playerLyricsViewFragment.f46533E0.f30587a.f46626a);
            playerLyricsViewFragment.f46570n0.P(Collections.singletonList(num2), -1, new Pair[0]);
        }
        return Unit.f62964a;
    }
}
