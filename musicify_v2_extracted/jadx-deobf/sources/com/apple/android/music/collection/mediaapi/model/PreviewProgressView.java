package com.apple.android.music.collection.mediaapi.model;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.views.AbstractC12138i0;
import com.apple.android.music.common.views.CircleView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.utils.C15493F;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;", "Lcom/apple/android/music/common/views/i0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getLayoutResource", "()I", "getProgressIconResource", "getPauseIconResource", "getTintColor", "getPressedColor", "visibility", "", "setVisibility", "(I)V", "", "progress", "setPreviewProgress", "(F)V", "Landroid/view/ViewGroup;", "e", "Landroid/view/ViewGroup;", "getRootView", "()Landroid/view/ViewGroup;", "setRootView", "(Landroid/view/ViewGroup;)V", "rootView", "Lcom/apple/android/music/common/views/TintableImageView;", "f", "Lcom/apple/android/music/common/views/TintableImageView;", "getCenterImage", "()Lcom/apple/android/music/common/views/TintableImageView;", "setCenterImage", "(Lcom/apple/android/music/common/views/TintableImageView;)V", "centerImage", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PreviewProgressView extends AbstractC12138i0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ViewGroup rootView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public TintableImageView centerImage;

    /* JADX INFO: renamed from: g */
    public final int f40522g;

    public PreviewProgressView(Context context) {
        super(context);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f40522g = AppleMusicApplication.C10541a.m15193a().getResources().getColor(R.color.black);
        this.rootView = (ViewGroup) findViewById(com.apple.android.music.R.id.root_view);
        this.centerImage = (TintableImageView) findViewById(com.apple.android.music.R.id.image_center);
        m15554a();
    }

    /* JADX INFO: renamed from: a */
    public final void m15554a() {
        Drawable drawable = getContext().getDrawable(com.apple.android.music.R.drawable.artwork_background_rectangle);
        if (drawable instanceof GradientDrawable) {
            Drawable drawableMutate = ((GradientDrawable) drawable).mutate();
            C19981l.m26523e(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) drawableMutate).setColor(C15493F.m19325e(0.32f, this.f40522g));
        }
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            viewGroup.setBackground(drawable);
        }
    }

    public final TintableImageView getCenterImage() {
        return this.centerImage;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getLayoutResource() {
        return com.apple.android.music.R.layout.artwork_view_preview_progress;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getPauseIconResource() {
        return com.apple.android.music.R.drawable.download_pause;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getPressedColor() {
        return getResources().getColor(com.apple.android.music.R.color.white_alpha_80);
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getProgressIconResource() {
        return com.apple.android.music.R.drawable.download_play;
    }

    @Override // android.view.View
    public final ViewGroup getRootView() {
        return this.rootView;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getTintColor() {
        return getResources().getColor(com.apple.android.music.R.color.white);
    }

    public final void setCenterImage(TintableImageView tintableImageView) {
        this.centerImage = tintableImageView;
    }

    public final void setPreviewProgress(float progress) {
        if (progress > 0.0f) {
            setProgress(progress);
        }
    }

    public final void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        CircleView circleView = this.f43803b;
        if (circleView != null) {
            circleView.setVisibility(visibility);
        }
    }

    public PreviewProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f40522g = AppleMusicApplication.C10541a.m15193a().getResources().getColor(R.color.black);
        this.rootView = (ViewGroup) findViewById(com.apple.android.music.R.id.root_view);
        this.centerImage = (TintableImageView) findViewById(com.apple.android.music.R.id.image_center);
        m15554a();
    }

    public PreviewProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f40522g = AppleMusicApplication.C10541a.m15193a().getResources().getColor(R.color.black);
        this.rootView = (ViewGroup) findViewById(com.apple.android.music.R.id.root_view);
        this.centerImage = (TintableImageView) findViewById(com.apple.android.music.R.id.image_center);
        m15554a();
    }
}
