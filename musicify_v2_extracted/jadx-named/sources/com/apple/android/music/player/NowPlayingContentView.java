package com.apple.android.music.player;

import ad.C8488h;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.apple.android.music.common.InterfaceC11819b;
import com.google.android.exoplayer2.C16311C;
import p709j7.EnumC19326a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NowPlayingContentView extends FrameLayout implements InterfaceC11819b {

    /* JADX INFO: renamed from: a */
    public float f47351a;

    /* JADX INFO: renamed from: b */
    public float f47352b;

    /* JADX INFO: renamed from: c */
    public final PlayerTransitionImageView f47353c;

    /* JADX INFO: renamed from: d */
    public final TextureView f47354d;

    /* JADX INFO: renamed from: e */
    public boolean f47355e;

    public NowPlayingContentView(Context context) {
        this(context, null, 0);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: e */
    public final void mo15757e() {
        this.f47353c.mo15757e();
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: f */
    public final void mo15758f(C8488h c8488h, EnumC19326a enumC19326a, String str, String str2) {
        this.f47353c.mo15758f(c8488h, enumC19326a, str, str2);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: g */
    public final void mo15759g(C8488h c8488h, String... strArr) {
        this.f47353c.mo15759g(c8488h, strArr);
    }

    public PlayerTransitionImageView getArtworkView() {
        return this.f47353c;
    }

    public float getCornerRadius() {
        return this.f47353c.getRadius();
    }

    public float getVideoAspectRatio() {
        return this.f47351a;
    }

    public TextureView getVideoDisplay() {
        return this.f47354d;
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: h */
    public final void mo15760h(C8488h c8488h, EnumC19326a enumC19326a, String str) {
        this.f47353c.mo15760h(c8488h, enumC19326a, str);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        TextureView textureView = this.f47354d;
        textureView.layout(0, 0, textureView.getMeasuredWidth(), textureView.getMeasuredHeight());
        if (this.f47355e) {
            return;
        }
        PlayerTransitionImageView playerTransitionImageView = this.f47353c;
        playerTransitionImageView.layout(0, 0, playerTransitionImageView.getMeasuredWidth(), playerTransitionImageView.getMeasuredHeight());
        if (playerTransitionImageView.getMeasuredWidth() > 0) {
            playerTransitionImageView.getMeasuredHeight();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        TextureView textureView;
        if (this.f47352b < 1.0f || getLayoutParams().width == -2) {
            measureChildWithMargins(this.f47353c, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i11) * this.f47352b), C16311C.BUFFER_FLAG_ENCRYPTED), 0, i11, 0);
        } else {
            measureChildWithMargins(this.f47353c, i10, 0, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i10) / this.f47352b), C16311C.BUFFER_FLAG_ENCRYPTED), 0);
        }
        int i12 = getLayoutParams().width;
        TextureView textureView2 = this.f47354d;
        if (i12 == -2) {
            textureView = textureView2;
            measureChildWithMargins(textureView, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i11) * this.f47351a), C16311C.BUFFER_FLAG_ENCRYPTED), 0, i11, 0);
        } else {
            textureView = textureView2;
            measureChildWithMargins(textureView, i10, 0, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i10) / this.f47351a), C16311C.BUFFER_FLAG_ENCRYPTED), 0);
        }
        if (this.f47355e) {
            setMeasuredDimension(textureView.getMeasuredWidth(), textureView.getMeasuredHeight());
        } else {
            PlayerTransitionImageView playerTransitionImageView = this.f47353c;
            setMeasuredDimension(playerTransitionImageView.getMeasuredWidth(), playerTransitionImageView.getMeasuredHeight());
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setBackgroundColor(String str) {
        this.f47353c.setBackgroundColor(str);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setCircularImage(boolean z10) {
        this.f47353c.setCircularImage(z10);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setImageDrawable(Drawable drawable) {
        this.f47353c.setImageDrawable(drawable);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setPlaceholderId(int i10) {
        this.f47353c.setPlaceholderId(i10);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setScaleType(ImageView.ScaleType scaleType) {
        this.f47353c.setScaleType(scaleType);
    }

    public void setVideoAspectRatio(float f10) {
        if (this.f47351a != f10) {
            this.f47351a = f10;
            requestLayout();
        }
    }

    public void setVideoEnabled(boolean z10) {
        if (this.f47355e != z10) {
            PlayerTransitionImageView playerTransitionImageView = this.f47353c;
            if (z10) {
                removeView(playerTransitionImageView);
            } else {
                addView(playerTransitionImageView);
            }
            this.f47355e = z10;
        }
    }

    public void setVideoThumbnailAspectRatio(float f10) {
        this.f47352b = f10;
        PlayerTransitionImageView playerTransitionImageView = this.f47353c;
        playerTransitionImageView.setAspectRatio(f10);
        playerTransitionImageView.requestLayout();
    }

    public NowPlayingContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NowPlayingContentView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f47351a = 1.0f;
        this.f47352b = 1.0f;
        this.f47355e = false;
        PlayerTransitionImageView playerTransitionImageView = new PlayerTransitionImageView(context, attributeSet, i10);
        this.f47353c = playerTransitionImageView;
        TextureView textureView = new TextureView(context, attributeSet, i10);
        this.f47354d = textureView;
        addView(textureView);
        addView(playerTransitionImageView);
    }
}
