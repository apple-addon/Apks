package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TrackDownloadButton extends AbstractC11598a {
    public TrackDownloadButton(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    public int getBindingLayoutId() {
        return R.layout.view_item_download_progress;
    }

    public TrackDownloadButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TrackDownloadButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
