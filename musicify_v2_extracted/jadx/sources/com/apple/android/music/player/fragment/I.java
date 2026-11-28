package com.apple.android.music.player.fragment;

import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.i1;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I implements RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f46452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f46453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f46454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment.f f46455d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            I i10 = I.this;
            PlayerLyricsViewFragment.this.f46570n0.P(i10.f46452a, i10.f46453b.intValue(), new Pair(i1.a.PLAYBACK_POSITION, Long.valueOf(i10.f46454c.longValue() - ((long) PlayerLyricsViewFragment.this.f46554Z0.a().getSuggestedLineOffset()))));
        }
    }

    public I(PlayerLyricsViewFragment.f fVar, ArrayList arrayList, Long l, Long l10) {
        this.f46455d = fVar;
        this.f46452a = arrayList;
        this.f46453b = l;
        this.f46454c = l10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
        PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
        Y0 y10 = playerLyricsViewFragment.f46817b;
        if (y10 == null || y10.f46307d != 1) {
            return;
        }
        playerLyricsViewFragment.f46813V.post(new a());
    }
}
