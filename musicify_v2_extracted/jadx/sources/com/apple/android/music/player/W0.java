package com.apple.android.music.player;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0 f46287a;

    public W0(V0 v9) {
        this.f46287a = v9;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        V0 v9 = this.f46287a;
        v9.w();
        if (v9.f46252m == null) {
            int i10 = V0.f46246D;
            return;
        }
        int iC = ((V0.j) view.getTag(R.id.lyrics_line_view_holder)).c();
        if (iC == -1) {
            int i11 = V0.f46246D;
            return;
        }
        int iF = v9.F(iC, true);
        LyricsLine.LyricsLineNative lyricsLineNative = v9.f46252m.a(iF).get();
        com.apple.android.music.player.fragment.K k10 = v9.f46255p;
        if (k10 != null) {
            k10.a(iF);
        }
        int i12 = V0.f46246D;
        lyricsLineNative.getBegin();
        long begin = lyricsLineNative.getBegin();
        e1 e1Var = v9.f46251k;
        e1Var.H0(begin, true);
        Object context = view.getContext();
        if (context instanceof N8.q) {
            N8.q qVarY0 = (N8.q) context;
            if ((context instanceof TopNavigationActivity) && (qVarY0 = ((TopNavigationActivity) context).Y0()) == null) {
                qVarY0 = new N8.b();
            }
            N8.e eVar = new N8.e("LyricsTimeSync", v9.l.get().getLanguage(), Boolean.FALSE, qVarY0);
            HashMap mapB = J3.B.b("kind", Relationship.SONG_RELATIONSHIP_KEY);
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.lyricLine;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SEEK;
            String string = Integer.toString(lyricsLineNative.getLineId());
            boolean z10 = e1Var.f46401V.f46303Z;
            com.apple.android.music.metrics.c.g(eVar, clickTargetType, clickActionType, string, null, null, mapB, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, N8.e.a("NowPlaying", eVar.f13258d));
        }
    }
}
