package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageHeaderActionButton extends AbstractC3407a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f40611y = 0;
    public View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TintableImageView f40612x;

    public PageHeaderActionButton(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void c() {
        if (this.l == null) {
            this.l = findViewById(R.id.headers_multistate_pink_button);
        }
        if (this.f40612x == null) {
            this.f40612x = (TintableImageView) findViewById(R.id.state_download);
        }
        View view = this.l;
        if (view != null) {
            view.setBackground(getContext().getResources().getDrawable(R.drawable.rounded_corners_textview_disabled));
        }
        TintableImageView tintableImageView = this.f40612x;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.system_light_gray_2));
        }
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void d() {
        if (this.f40724a.isDownloaded() || !this.f40724a.isInLibrary()) {
            return;
        }
        this.f40724a.setDownloading(true);
        this.f40724a.setLoading(false);
        setState(2);
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void e() {
        if (this.l == null) {
            this.l = findViewById(R.id.headers_multistate_pink_button);
        }
        if (this.f40612x == null) {
            this.f40612x = (TintableImageView) findViewById(R.id.state_download);
        }
        View view = this.l;
        if (view != null) {
            view.setBackground(getContext().getResources().getDrawable(R.drawable.rounded_corners_textview));
        }
        TintableImageView tintableImageView = this.f40612x;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary));
        }
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public int getBindingLayoutId() {
        return R.layout.view_page_header_action_button;
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public void setDownloading(boolean z10) {
        if (this.f40724a.isInLibrary()) {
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
