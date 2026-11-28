package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TrackActionButton extends AbstractC3407a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f40705x = 0;
    public TintableImageView l;

    public TrackActionButton(Context context) {
        super(context);
    }

    public static String i(float f10, Context context) {
        return f10 == -1.0f ? context.getString(R.string.starting_download) : context.getString(R.string.percentage_downloaded, Integer.valueOf((int) (f10 * 100.0f)));
    }

    public static boolean j(BaseContentItem baseContentItem, boolean z10, boolean z11, float f10) {
        if (baseContentItem != null && !z10 && !z11) {
            if (baseContentItem.isLoading()) {
                return true;
            }
            if (!baseContentItem.isDownloaded() && f10 > 0.0f) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(BaseContentItem baseContentItem, boolean z10, boolean z11, float f10) {
        if (com.apple.android.music.download.controller.a.m() || baseContentItem == null || z10 || z11 || f10 > 0.0f || baseContentItem.isLoading() || baseContentItem.isDownloaded()) {
            return false;
        }
        if (baseContentItem.getProgress() > 0.0f || !baseContentItem.isDownloading()) {
            return p398t8.e.a().b(Long.toString(baseContentItem.getPersistentId()));
        }
        return true;
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void c() {
        if (this.l == null) {
            this.l = (TintableImageView) findViewById(R.id.action_button);
        }
        TintableImageView tintableImageView = this.l;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary_disabled_track));
            this.l.setEnabled(false);
        }
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void e() {
        if (this.l == null) {
            this.l = (TintableImageView) findViewById(R.id.action_button);
        }
        TintableImageView tintableImageView = this.l;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary));
            this.l.setEnabled(true);
        }
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public int getBindingLayoutId() {
        return R.layout.view_track_action_button;
    }

    public TrackActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TrackActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
