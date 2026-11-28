package com.apple.android.music.common.actionsheet.lyrics;

import android.view.View;
import android.view.Window;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.DialogC11724v;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC11707h implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC11724v f42272a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShareLyricsActionSheetFragment f42273b;

    public ViewOnLayoutChangeListenerC11707h(DialogC11724v dialogC11724v, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
        this.f42272a = dialogC11724v;
        this.f42273b = shareLyricsActionSheetFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        DialogC11724v dialogC11724v = this.f42272a;
        Window window = dialogC11724v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(this.f42273b.requireContext().getColor(R.color.background_color_layer1));
        }
        dialogC11724v.f42319U.m22239M(3);
    }
}
