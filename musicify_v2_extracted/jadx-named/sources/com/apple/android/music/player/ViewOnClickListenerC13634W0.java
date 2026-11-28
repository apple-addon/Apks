package com.apple.android.music.player;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.fragment.C13679K;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import java.util.HashMap;
import p195J3.C2446B;
import p282N8.C3930b;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;

/* JADX INFO: renamed from: com.apple.android.music.player.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13634W0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13632V0 f47557a;

    public ViewOnClickListenerC13634W0(C13632V0 c13632v0) {
        this.f47557a = c13632v0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C13632V0 c13632v0 = this.f47557a;
        c13632v0.mo17196w();
        if (c13632v0.f47521m == null) {
            int i10 = C13632V0.f47514D;
            return;
        }
        int iM13514c = ((C13632V0.j) view.getTag(R.id.lyrics_line_view_holder)).m13514c();
        if (iM13514c == -1) {
            int i11 = C13632V0.f47514D;
            return;
        }
        int iMo17164F = c13632v0.mo17164F(iM13514c, true);
        LyricsLine.LyricsLineNative lyricsLineNative = c13632v0.f47521m.m19235a(iMo17164F).get();
        C13679K c13679k = c13632v0.f47524p;
        if (c13679k != null) {
            c13679k.m17321a(iMo17164F);
        }
        int i12 = C13632V0.f47514D;
        lyricsLineNative.getBegin();
        long begin = lyricsLineNative.getBegin();
        C13655e1 c13655e1 = c13632v0.f47519k;
        c13655e1.m17306H0(begin, true);
        Object context = view.getContext();
        if (context instanceof InterfaceC3945q) {
            InterfaceC3945q interfaceC3945qMo15792Y0 = (InterfaceC3945q) context;
            if ((context instanceof TopNavigationActivity) && (interfaceC3945qMo15792Y0 = ((TopNavigationActivity) context).mo15792Y0()) == null) {
                interfaceC3945qMo15792Y0 = new C3930b();
            }
            C3933e c3933e = new C3933e("LyricsTimeSync", c13632v0.f47520l.get().getLanguage(), Boolean.FALSE, interfaceC3945qMo15792Y0);
            HashMap mapM3848b = C2446B.m3848b("kind", Relationship.SONG_RELATIONSHIP_KEY);
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.lyricLine;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SEEK;
            String string = Integer.toString(lyricsLineNative.getLineId());
            boolean z10 = c13655e1.f47672V.f47573Z;
            C13332c.m16936g(c3933e, clickTargetType, clickActionType, string, null, null, mapM3848b, null, EnumC13331b.ACTION_CONTEXT_BUTTON, C3933e.m6041a("NowPlaying", c3933e.f13427d));
        }
    }
}
