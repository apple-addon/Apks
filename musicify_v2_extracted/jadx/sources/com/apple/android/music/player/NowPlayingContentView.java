package com.apple.android.music.player;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.apple.android.music.common.InterfaceC3450b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NowPlayingContentView extends FrameLayout implements InterfaceC3450b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f46083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f46084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PlayerTransitionImageView f46085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextureView f46086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f46087e;

    public NowPlayingContentView(Context context) {
        this(context, null, 0);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void e() {
        this.f46085c.e();
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void f(p015ad.h hVar, p199j7.a aVar, String str, String str2) {
        this.f46085c.f(hVar, aVar, str, str2);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void g(p015ad.h hVar, String... strArr) {
        this.f46085c.g(hVar, strArr);
    }

    public PlayerTransitionImageView getArtworkView() {
        return this.f46085c;
    }

    public float getCornerRadius() {
        return this.f46085c.getRadius();
    }

    public float getVideoAspectRatio() {
        return this.f46083a;
    }

    public TextureView getVideoDisplay() {
        return this.f46086d;
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void h(p015ad.h hVar, p199j7.a aVar, String str) {
        this.f46085c.h(hVar, aVar, str);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        TextureView textureView = this.f46086d;
        textureView.layout(0, 0, textureView.getMeasuredWidth(), textureView.getMeasuredHeight());
        if (this.f46087e) {
            return;
        }
        PlayerTransitionImageView playerTransitionImageView = this.f46085c;
        playerTransitionImageView.layout(0, 0, playerTransitionImageView.getMeasuredWidth(), playerTransitionImageView.getMeasuredHeight());
        if (playerTransitionImageView.getMeasuredWidth() > 0) {
            playerTransitionImageView.getMeasuredHeight();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        TextureView textureView;
        if (this.f46084b < 1.0f || getLayoutParams().width == -2) {
            measureChildWithMargins(this.f46085c, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i11) * this.f46084b), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), 0, i11, 0);
        } else {
            measureChildWithMargins(this.f46085c, i10, 0, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i10) / this.f46084b), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), 0);
        }
        int i12 = getLayoutParams().width;
        TextureView textureView2 = this.f46086d;
        if (i12 == -2) {
            textureView = textureView2;
            measureChildWithMargins(textureView, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i11) * this.f46083a), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), 0, i11, 0);
        } else {
            textureView = textureView2;
            measureChildWithMargins(textureView, i10, 0, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i10) / this.f46083a), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), 0);
        }
        if (this.f46087e) {
            setMeasuredDimension(textureView.getMeasuredWidth(), textureView.getMeasuredHeight());
        } else {
            PlayerTransitionImageView playerTransitionImageView = this.f46085c;
            setMeasuredDimension(playerTransitionImageView.getMeasuredWidth(), playerTransitionImageView.getMeasuredHeight());
        }
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setBackgroundColor(String str) {
        this.f46085c.setBackgroundColor(str);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setCircularImage(boolean z10) {
        this.f46085c.setCircularImage(z10);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setImageDrawable(Drawable drawable) {
        this.f46085c.setImageDrawable(drawable);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setPlaceholderId(int i10) {
        this.f46085c.setPlaceholderId(i10);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setScaleType(ImageView.ScaleType scaleType) {
        this.f46085c.setScaleType(scaleType);
    }

    public void setVideoAspectRatio(float f10) {
        if (this.f46083a != f10) {
            this.f46083a = f10;
            requestLayout();
        }
    }

    public void setVideoEnabled(boolean z10) {
        if (this.f46087e != z10) {
            PlayerTransitionImageView playerTransitionImageView = this.f46085c;
            if (z10) {
                removeView(playerTransitionImageView);
            } else {
                addView(playerTransitionImageView);
            }
            this.f46087e = z10;
        }
    }

    public void setVideoThumbnailAspectRatio(float f10) {
        this.f46084b = f10;
        PlayerTransitionImageView playerTransitionImageView = this.f46085c;
        playerTransitionImageView.setAspectRatio(f10);
        playerTransitionImageView.requestLayout();
    }

    public NowPlayingContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NowPlayingContentView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f46083a = 1.0f;
        this.f46084b = 1.0f;
        this.f46087e = false;
        PlayerTransitionImageView playerTransitionImageView = new PlayerTransitionImageView(context, attributeSet, i10);
        this.f46085c = playerTransitionImageView;
        TextureView textureView = new TextureView(context, attributeSet, i10);
        this.f46086d = textureView;
        addView(textureView);
        addView(playerTransitionImageView);
    }
}
