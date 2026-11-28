package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import com.apple.android.music.R;
import p821q.C21723u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaRouteVolumeSlider extends C21723u {

    /* JADX INFO: renamed from: b */
    public final float f32621b;

    /* JADX INFO: renamed from: c */
    public boolean f32622c;

    /* JADX INFO: renamed from: d */
    public Drawable f32623d;

    /* JADX INFO: renamed from: e */
    public int f32624e;

    /* JADX INFO: renamed from: f */
    public int f32625f;

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        this.f32621b = C9264s.m13097c(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m13049a(int i10, int i11) {
        if (this.f32624e != i10) {
            if (Color.alpha(i10) != 255) {
                Integer.toHexString(i10);
            }
            this.f32624e = i10;
        }
        if (this.f32625f != i11) {
            if (Color.alpha(i11) != 255) {
                Integer.toHexString(i11);
            }
            this.f32625f = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13050b(boolean z10) {
        if (this.f32622c == z10) {
            return;
        }
        this.f32622c = z10;
        super.setThumb(z10 ? null : this.f32623d);
    }

    @Override // p821q.C21723u, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int i10 = isEnabled() ? 255 : (int) (this.f32621b * 255.0f);
        Drawable drawable = this.f32623d;
        int i11 = this.f32624e;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(i11, mode);
        this.f32623d.setAlpha(i10);
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) getProgressDrawable();
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
            layerDrawable.findDrawableByLayerId(android.R.id.background).setColorFilter(this.f32625f, mode);
            progressDrawable = drawableFindDrawableByLayerId;
        }
        progressDrawable.setColorFilter(this.f32624e, mode);
        progressDrawable.setAlpha(i10);
    }

    @Override // android.widget.AbsSeekBar
    public final void setThumb(Drawable drawable) {
        this.f32623d = drawable;
        if (this.f32622c) {
            drawable = null;
        }
        super.setThumb(drawable);
    }
}
