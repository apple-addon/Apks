package com.apple.android.music.player.fragment;

import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.AbstractC13826i1;
import com.apple.android.music.player.C13638Y0;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13675I implements RecyclerView.AbstractC9410k.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f47723a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Long f47724b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f47725c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ PlayerLyricsViewFragment.C13712f f47726d;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13675I c13675i = C13675I.this;
            PlayerLyricsViewFragment.this.f47841n0.mo17174P(c13675i.f47723a, c13675i.f47724b.intValue(), new Pair(AbstractC13826i1.a.PLAYBACK_POSITION, Long.valueOf(c13675i.f47725c.longValue() - ((long) PlayerLyricsViewFragment.this.f47825Z0.m19227a().getSuggestedLineOffset()))));
        }
    }

    public C13675I(PlayerLyricsViewFragment.C13712f c13712f, ArrayList arrayList, Long l, Long l10) {
        this.f47726d = c13712f;
        this.f47723a = arrayList;
        this.f47724b = l;
        this.f47725c = l10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
    /* JADX INFO: renamed from: a */
    public final void mo13557a() {
        PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
        C13638Y0 c13638y0 = playerLyricsViewFragment.f48089b;
        if (c13638y0 == null || c13638y0.f47577d != 1) {
            return;
        }
        playerLyricsViewFragment.f48085V.post(new a());
    }
}
