package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageHeaderActionButton extends AbstractC11598a {

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f41797y = 0;

    /* JADX INFO: renamed from: l */
    public View f41798l;

    /* JADX INFO: renamed from: x */
    public TintableImageView f41799x;

    public PageHeaderActionButton(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    /* JADX INFO: renamed from: c */
    public final void mo15835c() {
        if (this.f41798l == null) {
            this.f41798l = findViewById(R.id.headers_multistate_pink_button);
        }
        if (this.f41799x == null) {
            this.f41799x = (TintableImageView) findViewById(R.id.state_download);
        }
        View view = this.f41798l;
        if (view != null) {
            view.setBackground(getContext().getResources().getDrawable(R.drawable.rounded_corners_textview_disabled));
        }
        TintableImageView tintableImageView = this.f41799x;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.system_light_gray_2));
        }
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    /* JADX INFO: renamed from: d */
    public final void mo15836d() {
        if (this.f41913a.isDownloaded() || !this.f41913a.isInLibrary()) {
            return;
        }
        this.f41913a.setDownloading(true);
        this.f41913a.setLoading(false);
        setState(2);
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    /* JADX INFO: renamed from: e */
    public final void mo15837e() {
        if (this.f41798l == null) {
            this.f41798l = findViewById(R.id.headers_multistate_pink_button);
        }
        if (this.f41799x == null) {
            this.f41799x = (TintableImageView) findViewById(R.id.state_download);
        }
        View view = this.f41798l;
        if (view != null) {
            view.setBackground(getContext().getResources().getDrawable(R.drawable.rounded_corners_textview));
        }
        TintableImageView tintableImageView = this.f41799x;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary));
        }
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    public int getBindingLayoutId() {
        return R.layout.view_page_header_action_button;
    }

    @Override // com.apple.android.music.common.AbstractC11598a
    public void setDownloading(boolean z10) {
        if (this.f41913a.isInLibrary()) {
            super.setDownloading(z10);
        }
    }

    public PageHeaderActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PageHeaderActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
