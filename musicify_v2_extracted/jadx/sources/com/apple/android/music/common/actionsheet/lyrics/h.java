package com.apple.android.music.common.actionsheet.lyrics;

import android.view.View;
import android.view.Window;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.DialogC3430v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogC3430v f41080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShareLyricsActionSheetFragment f41081b;

    public h(DialogC3430v dialogC3430v, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
        this.f41080a = dialogC3430v;
        this.f41081b = shareLyricsActionSheetFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        DialogC3430v dialogC3430v = this.f41080a;
        Window window = dialogC3430v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(this.f41081b.requireContext().getColor(R.color.background_color_layer1));
        }
        dialogC3430v.f41127U.M(3);
    }
}
