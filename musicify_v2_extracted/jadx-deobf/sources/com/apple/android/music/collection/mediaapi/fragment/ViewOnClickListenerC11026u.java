package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.fragment.C13679K;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1358d;
import p282N8.C3930b;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11026u implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40473a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40474b;

    public /* synthetic */ ViewOnClickListenerC11026u(Object obj, int i10) {
        this.f40473a = i10;
        this.f40474b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SongInfo.SongInfoNative songInfoNative;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        switch (this.f40473a) {
            case 0:
                CollaboratorsEpoxyController.buildModels$lambda$10$lambda$9$lambda$8$lambda$7((CollaboratorsEpoxyController) this.f40474b, view);
                break;
            case 1:
                C13583A c13583a = (C13583A) this.f40474b;
                c13583a.mo17196w();
                Object tag = view.getTag(R.id.lyrics_line_view_holder);
                C19981l.m26523e(tag, "null cannot be cast to non-null type com.apple.android.music.player.KaraokeLyricsAdapter.BindingViewHolder");
                C13583A.a aVar = (C13583A.a) tag;
                int iM13514c = aVar.m13514c();
                if (iM13514c != -1) {
                    int iMo17164F = c13583a.mo17164F(iM13514c, true);
                    C15353j c15353j = c13583a.f47111p;
                    String language = null;
                    LyricsLine.LyricsLineNative lyricsLineNative = (c15353j == null || (lyricsLinePtrM19235a = c15353j.m19235a(iMo17164F)) == null) ? null : lyricsLinePtrM19235a.get();
                    C13679K c13679k = c13583a.f47120y;
                    if (c13679k != null) {
                        c13679k.m17321a(iMo17164F);
                    }
                    if (lyricsLineNative != null) {
                        c13583a.f47116u = Integer.valueOf(lyricsLineNative.getLineId());
                        LinkedHashSet linkedHashSet = c13583a.f47115t;
                        linkedHashSet.clear();
                        linkedHashSet.addAll(c13583a.f47113r);
                        lyricsLineNative.getBegin();
                        long begin = lyricsLineNative.getBegin();
                        C13655e1 c13655e1 = c13583a.f47107l;
                        c13655e1.m17306H0(begin, true);
                        if (!C13583A.m17159q0()) {
                            c13583a.m17194u0(aVar, lyricsLineNative.getLineId());
                        }
                        Object context = view.getContext();
                        if (context instanceof InterfaceC3945q) {
                            InterfaceC3945q interfaceC3945qMo15792Y0 = (InterfaceC3945q) context;
                            if ((context instanceof TopNavigationActivity) && (interfaceC3945qMo15792Y0 = ((TopNavigationActivity) context).mo15792Y0()) == null) {
                                interfaceC3945qMo15792Y0 = new C3930b();
                            }
                            SongInfo.SongInfoPtr songInfoPtr = c13583a.f47110o;
                            if (songInfoPtr != null && (songInfoNative = songInfoPtr.get()) != null) {
                                language = songInfoNative.getLanguage();
                            }
                            C3933e c3933e = new C3933e("LyricsSyllable", language, Boolean.FALSE, interfaceC3945qMo15792Y0);
                            Map mapM2285a = C1358d.m2285a("kind", Relationship.SONG_RELATIONSHIP_KEY);
                            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.lyricLine;
                            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SEEK;
                            String strValueOf = String.valueOf(lyricsLineNative.getLineId());
                            boolean z10 = c13655e1.f47672V.f47573Z;
                            C13332c.m16936g(c3933e, clickTargetType, clickActionType, strValueOf, null, null, mapM2285a, null, EnumC13331b.ACTION_CONTEXT_BUTTON, C3933e.m6041a("NowPlaying", c3933e.f13427d));
                        }
                    }
                    break;
                }
                break;
            default:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) this.f40474b;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM != null) {
                    ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    manageSubscriptionsBaseVM.onCancelSubClicked(activityC9033tRequireActivity);
                }
                break;
        }
    }
}
