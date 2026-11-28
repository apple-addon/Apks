package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC10945W1 implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
        view.getHeight();
        view.setTag(R.id.original_height, Integer.valueOf(view.getHeight()));
    }
}
