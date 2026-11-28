package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3323u implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39296b;

    public /* synthetic */ ViewOnClickListenerC3323u(Object obj, int i10) {
        this.f39295a = i10;
        this.f39296b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SongInfo.SongInfoNative songInfoNative;
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        switch (this.f39295a) {
            case 0:
                CollaboratorsEpoxyController.buildModels$lambda$10$lambda$9$lambda$8$lambda$7((CollaboratorsEpoxyController) this.f39296b, view);
                break;
            case 1:
                com.apple.android.music.player.A a10 = (com.apple.android.music.player.A) this.f39296b;
                a10.w();
                Object tag = view.getTag(R.id.lyrics_line_view_holder);
                kotlin.jvm.internal.l.e(tag, "null cannot be cast to non-null type com.apple.android.music.player.KaraokeLyricsAdapter.BindingViewHolder");
                com.apple.android.music.player.A.a aVar = (com.apple.android.music.player.A.a) tag;
                int iC = aVar.c();
                if (iC != -1) {
                    int iF = a10.F(iC, true);
                    com.apple.android.music.ttml.j jVar = a10.f45849p;
                    String language = null;
                    LyricsLine.LyricsLineNative lyricsLineNative = (jVar == null || (lyricsLinePtrA = jVar.a(iF)) == null) ? null : lyricsLinePtrA.get();
                    com.apple.android.music.player.fragment.K k10 = a10.f45857y;
                    if (k10 != null) {
                        k10.a(iF);
                    }
                    if (lyricsLineNative != null) {
                        a10.f45854u = Integer.valueOf(lyricsLineNative.getLineId());
                        LinkedHashSet linkedHashSet = a10.f45853t;
                        linkedHashSet.clear();
                        linkedHashSet.addAll(a10.f45851r);
                        lyricsLineNative.getBegin();
                        long begin = lyricsLineNative.getBegin();
                        com.apple.android.music.player.e1 e1Var = a10.l;
                        e1Var.H0(begin, true);
                        if (!com.apple.android.music.player.A.q0()) {
                            a10.u0(aVar, lyricsLineNative.getLineId());
                        }
                        Object context = view.getContext();
                        if (context instanceof N8.q) {
                            N8.q qVarY0 = (N8.q) context;
                            if ((context instanceof TopNavigationActivity) && (qVarY0 = ((TopNavigationActivity) context).Y0()) == null) {
                                qVarY0 = new N8.b();
                            }
                            SongInfo.SongInfoPtr songInfoPtr = a10.f45848o;
                            if (songInfoPtr != null && (songInfoNative = songInfoPtr.get()) != null) {
                                language = songInfoNative.getLanguage();
                            }
                            N8.e eVar = new N8.e("LyricsSyllable", language, Boolean.FALSE, qVarY0);
                            Map mapA = F9.d.a("kind", Relationship.SONG_RELATIONSHIP_KEY);
                            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.lyricLine;
                            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SEEK;
                            String strValueOf = String.valueOf(lyricsLineNative.getLineId());
                            boolean z10 = e1Var.f46401V.f46303Z;
                            com.apple.android.music.metrics.c.g(eVar, clickTargetType, clickActionType, strValueOf, null, null, mapA, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, N8.e.a("NowPlaying", eVar.f13258d));
                        }
                    }
                    break;
                }
                break;
            default:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) this.f39296b;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM != null) {
                    ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    manageSubscriptionsBaseVM.onCancelSubClicked(activityC2871tRequireActivity);
                }
                break;
        }
    }
}
