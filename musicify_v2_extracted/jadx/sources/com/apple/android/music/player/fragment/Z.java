package com.apple.android.music.player.fragment;

import Ba.C0980x;
import J4.RunnableC1379c;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.ArrayList;
import java.util.Iterator;
import p202ja.C5120i0;
import p338q8.AbstractC6199xb;
import p338q8.T9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46724a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            Z z10 = Z.this;
            z10.f46724a.O1();
            z10.f46724a.a2();
            z10.f46724a.f46567l1 = null;
        }
    }

    public Z(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46724a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        int i11;
        LinearLayout linearLayout;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46724a;
        playerLyricsViewFragment.O1();
        Context context = view.getContext();
        AbstractC6199xb abstractC6199xb = (AbstractC6199xb) androidx.databinding.g.d(LayoutInflater.from(context), R.layout.popup_menu_lyrics_translations, null, false, androidx.databinding.g.f30585b);
        PopupWindow popupWindow = new PopupWindow((View) abstractC6199xb.f73855X, -2, -2, true);
        playerLyricsViewFragment.f46567l1 = popupWindow;
        ArrayList arrayList = new ArrayList();
        SongInfo.SongInfoPtr songInfoPtr = playerLyricsViewFragment.f46560f1;
        boolean z10 = (songInfoPtr == null || songInfoPtr.get() == null || LocaleUtil.matchToSystemLyricsScript(playerLyricsViewFragment.f46560f1.get().getPronunciationLanguages()) == null) ? false : true;
        boolean zBooleanValue = playerLyricsViewFragment.f46569m1.getPronunciationSelectedLiveResult().getValue().booleanValue();
        T9 t9 = (T9) androidx.databinding.g.d(LayoutInflater.from(context), R.layout.menu_item_lyrics_translations, null, false, androidx.databinding.g.f30585b);
        if (C5120i0.c() == com.apple.android.music.player.O.LYRICS) {
            i10 = R.string.lyrics_show_pronunciation;
            i11 = R.string.lyrics_hide_pronunciation;
        } else {
            i10 = R.string.lyrics_show_original;
            i11 = R.string.lyrics_hide_original;
        }
        t9.setTitle((z10 && zBooleanValue) ? context.getString(i11) : context.getString(i10));
        t9.o0((z10 && zBooleanValue) ? context.getDrawable(R.drawable.ic_hide_pronunciation) : context.getDrawable(R.drawable.ic_pronunciation));
        t9.p0(true);
        t9.q0(z10);
        t9.r0(new C3897b0(playerLyricsViewFragment, popupWindow));
        arrayList.add(t9.f30564d);
        SongInfo.SongInfoPtr songInfoPtr2 = playerLyricsViewFragment.f46560f1;
        boolean z11 = (songInfoPtr2 == null || songInfoPtr2.get() == null || !playerLyricsViewFragment.f46560f1.get().hasTranslation(playerLyricsViewFragment.f46569m1.getCurrentSystemLyricsLanguage())) ? false : true;
        boolean zBooleanValue2 = playerLyricsViewFragment.f46569m1.getTranslationSelectedLiveResult().getValue().booleanValue();
        T9 t10 = (T9) androidx.databinding.g.d(LayoutInflater.from(context), R.layout.menu_item_lyrics_translations, null, false, androidx.databinding.g.f30585b);
        t10.setTitle((z11 && zBooleanValue2) ? context.getString(R.string.lyrics_hide_translation) : context.getString(R.string.lyrics_show_translation));
        t10.o0((z11 && zBooleanValue2) ? context.getDrawable(R.drawable.ic_hide_translation) : context.getDrawable(R.drawable.ic_translation));
        t10.q0(z11);
        t10.r0(new com.apple.android.music.navigation.deeplink.F(playerLyricsViewFragment, popupWindow));
        arrayList.add(t10.f30564d);
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linearLayout = abstractC6199xb.f73855X;
            if (!zHasNext) {
                break;
            } else {
                linearLayout.addView((View) it.next());
            }
        }
        RunnableC1379c runnableC1379c = new RunnableC1379c(this, 3);
        playerLyricsViewFragment.f46567l1.setElevation(context.getResources().getDimension(R.dimen.lyrics_translations_popup_menu_elevation));
        boolean z12 = context.getResources().getBoolean(R.bool.isrtl);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.player_seekbar_padding_horizontal);
        if (z12) {
            p468x2.N.a(linearLayout, new C0980x(this, runnableC1379c, abstractC6199xb, dimensionPixelSize));
        } else {
            runnableC1379c.run();
            linearLayout.setVisibility(0);
        }
        playerLyricsViewFragment.f46567l1.showAsDropDown(playerLyricsViewFragment.f46566l0.f71515o0, dimensionPixelSize, 0);
        SongInfo.SongInfoPtr songInfoPtr3 = playerLyricsViewFragment.f46560f1;
        if (songInfoPtr3 != null) {
            com.apple.android.music.metrics.c.g(playerLyricsViewFragment.r2(songInfoPtr3.get()), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ACTION_SHEET, "LyricsControls", null, null, null, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null);
        }
    }
}
