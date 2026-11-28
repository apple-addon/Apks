package com.apple.android.music.player.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.databinding.C8878g;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.navigation.deeplink.C13388F;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.EnumC13614O;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.ArrayList;
import java.util.Iterator;
import p032Ba.C0338x;
import p196J4.RunnableC2680c;
import p712ja.C19441i0;
import p829q8.AbstractC22201T9;
import p829q8.AbstractC22724xb;
import p943x2.C24870N;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13765Z implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47996a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            ViewOnClickListenerC13765Z viewOnClickListenerC13765Z = ViewOnClickListenerC13765Z.this;
            viewOnClickListenerC13765Z.f47996a.m17433O1();
            viewOnClickListenerC13765Z.f47996a.mo17336a2();
            viewOnClickListenerC13765Z.f47996a.f47838l1 = null;
        }
    }

    public ViewOnClickListenerC13765Z(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47996a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        int i11;
        LinearLayout linearLayout;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47996a;
        playerLyricsViewFragment.m17433O1();
        Context context = view.getContext();
        AbstractC22724xb abstractC22724xb = (AbstractC22724xb) C8878g.m11715d(LayoutInflater.from(context), R.layout.popup_menu_lyrics_translations, null, false, C8878g.f31039b);
        PopupWindow popupWindow = new PopupWindow((View) abstractC22724xb.f75563X, -2, -2, true);
        playerLyricsViewFragment.f47838l1 = popupWindow;
        ArrayList arrayList = new ArrayList();
        SongInfo.SongInfoPtr songInfoPtr = playerLyricsViewFragment.f47831f1;
        boolean z10 = (songInfoPtr == null || songInfoPtr.get() == null || LocaleUtil.matchToSystemLyricsScript(playerLyricsViewFragment.f47831f1.get().getPronunciationLanguages()) == null) ? false : true;
        boolean zBooleanValue = playerLyricsViewFragment.f47840m1.getPronunciationSelectedLiveResult().getValue().booleanValue();
        AbstractC22201T9 abstractC22201T9 = (AbstractC22201T9) C8878g.m11715d(LayoutInflater.from(context), R.layout.menu_item_lyrics_translations, null, false, C8878g.f31039b);
        if (C19441i0.m25791c() == EnumC13614O.LYRICS) {
            i10 = R.string.lyrics_show_pronunciation;
            i11 = R.string.lyrics_hide_pronunciation;
        } else {
            i10 = R.string.lyrics_show_original;
            i11 = R.string.lyrics_hide_original;
        }
        abstractC22201T9.setTitle((z10 && zBooleanValue) ? context.getString(i11) : context.getString(i10));
        abstractC22201T9.mo28782o0((z10 && zBooleanValue) ? context.getDrawable(R.drawable.ic_hide_pronunciation) : context.getDrawable(R.drawable.ic_pronunciation));
        abstractC22201T9.mo28783p0(true);
        abstractC22201T9.mo28784q0(z10);
        abstractC22201T9.mo28785r0(new C13769b0(playerLyricsViewFragment, popupWindow));
        arrayList.add(abstractC22201T9.f31017d);
        SongInfo.SongInfoPtr songInfoPtr2 = playerLyricsViewFragment.f47831f1;
        boolean z11 = (songInfoPtr2 == null || songInfoPtr2.get() == null || !playerLyricsViewFragment.f47831f1.get().hasTranslation(playerLyricsViewFragment.f47840m1.getCurrentSystemLyricsLanguage())) ? false : true;
        boolean zBooleanValue2 = playerLyricsViewFragment.f47840m1.getTranslationSelectedLiveResult().getValue().booleanValue();
        AbstractC22201T9 abstractC22201T10 = (AbstractC22201T9) C8878g.m11715d(LayoutInflater.from(context), R.layout.menu_item_lyrics_translations, null, false, C8878g.f31039b);
        abstractC22201T10.setTitle((z11 && zBooleanValue2) ? context.getString(R.string.lyrics_hide_translation) : context.getString(R.string.lyrics_show_translation));
        abstractC22201T10.mo28782o0((z11 && zBooleanValue2) ? context.getDrawable(R.drawable.ic_hide_translation) : context.getDrawable(R.drawable.ic_translation));
        abstractC22201T10.mo28784q0(z11);
        abstractC22201T10.mo28785r0(new C13388F(playerLyricsViewFragment, popupWindow));
        arrayList.add(abstractC22201T10.f31017d);
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linearLayout = abstractC22724xb.f75563X;
            if (!zHasNext) {
                break;
            } else {
                linearLayout.addView((View) it.next());
            }
        }
        RunnableC2680c runnableC2680c = new RunnableC2680c(this, 3);
        playerLyricsViewFragment.f47838l1.setElevation(context.getResources().getDimension(R.dimen.lyrics_translations_popup_menu_elevation));
        boolean z12 = context.getResources().getBoolean(R.bool.isrtl);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.player_seekbar_padding_horizontal);
        if (z12) {
            C24870N.m30969a(linearLayout, new C0338x(this, runnableC2680c, abstractC22724xb, dimensionPixelSize));
        } else {
            runnableC2680c.run();
            linearLayout.setVisibility(0);
        }
        playerLyricsViewFragment.f47838l1.showAsDropDown(playerLyricsViewFragment.f47837l0.f73223o0, dimensionPixelSize, 0);
        SongInfo.SongInfoPtr songInfoPtr3 = playerLyricsViewFragment.f47831f1;
        if (songInfoPtr3 != null) {
            C13332c.m16936g(playerLyricsViewFragment.m17380r2(songInfoPtr3.get()), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ACTION_SHEET, "LyricsControls", null, null, null, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null);
        }
    }
}
