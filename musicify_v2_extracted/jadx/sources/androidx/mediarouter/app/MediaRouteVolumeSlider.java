package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import com.apple.android.music.R;
import p330q.C5741u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaRouteVolumeSlider extends C5741u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f32139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32141f;

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        this.f32137b = s.c(context);
    }

    public final void a(int i10, int i11) {
        if (this.f32140e != i10) {
            if (Color.alpha(i10) != 255) {
                Integer.toHexString(i10);
            }
            this.f32140e = i10;
        }
        if (this.f32141f != i11) {
            if (Color.alpha(i11) != 255) {
                Integer.toHexString(i11);
            }
            this.f32141f = i11;
        }
    }

    public final void b(boolean z10) {
        if (this.f32138c == z10) {
            return;
        }
        this.f32138c = z10;
        super.setThumb(z10 ? null : this.f32139d);
    }

    @Override // p330q.C5741u, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int i10 = isEnabled() ? 255 : (int) (this.f32137b * 255.0f);
        Drawable drawable = this.f32139d;
        int i11 = this.f32140e;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(i11, mode);
        this.f32139d.setAlpha(i10);
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) getProgressDrawable();
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
            layerDrawable.findDrawableByLayerId(android.R.id.background).setColorFilter(this.f32141f, mode);
            progressDrawable = drawableFindDrawableByLayerId;
        }
        progressDrawable.setColorFilter(this.f32140e, mode);
        progressDrawable.setAlpha(i10);
    }

    @Override // android.widget.AbsSeekBar
    public final void setThumb(Drawable drawable) {
        this.f32139d = drawable;
        if (this.f32138c) {
            drawable = null;
        }
        super.setThumb(drawable);
    }
}
