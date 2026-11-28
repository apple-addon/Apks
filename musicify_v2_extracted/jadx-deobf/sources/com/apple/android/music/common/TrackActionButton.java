package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.BaseContentItem;
import p881t8.C23304e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TrackActionButton extends AbstractC11598a {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f41893x = 0;

    /* JADX INFO: renamed from: l */
    public TintableImageView f41894l;

    public TrackActionButton(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: i */
    public static String m15877i(float f10, Context context) {
        return f10 == -1.0f ? context.getString(R.string.starting_download) : context.getString(R.string.percentage_downloaded, Integer.valueOf((int) (f10 * 100.0f)));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m15878j(BaseContentItem baseContentItem, boolean z10, boolean z11, float f10) {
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

    /* JADX INFO: renamed from: k */
    public static boolean m15879k(BaseContentItem baseContentItem, boolean z10, boolean z11, float f10) {
        if (C12357a.m16317m() || baseContentItem == null || z10 || z11 || f10 > 0.0f || baseContentItem.isLoading() || baseContentItem.isDownloaded()) {
            return false;
        }
        if (baseContentItem.getProgress() > 0.0f || !baseContentItem.isDownloading()) {
            return C23304e.m29607a().m29608b(Long.toString(baseContentItem.getPersistentId()));
        }
        return true;
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    /* JADX INFO: renamed from: c */
    public final void mo15835c() {
        if (this.f41894l == null) {
            this.f41894l = (TintableImageView) findViewById(R.id.action_button);
        }
        TintableImageView tintableImageView = this.f41894l;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary_disabled_track));
            this.f41894l.setEnabled(false);
        }
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    /* JADX INFO: renamed from: e */
    public final void mo15837e() {
        if (this.f41894l == null) {
            this.f41894l = (TintableImageView) findViewById(R.id.action_button);
        }
        TintableImageView tintableImageView = this.f41894l;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary));
            this.f41894l.setEnabled(true);
        }
    }

    @Override // com.apple.android.music.common.AbstractC11598a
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
