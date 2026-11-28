package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00068$X¤\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00068$X¤\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0014\u0010,\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0014\u0010.\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010'R\u0014\u00100\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u0010'¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/common/views/s0;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isPaused", "", "setPaused", "(Z)V", "", "progress", "setProgress", "(F)V", "tint", "setTint", "(I)V", "Lcom/apple/android/music/common/views/CircleProgressView;", "b", "Lcom/apple/android/music/common/views/CircleProgressView;", "getCircleProgress", "()Lcom/apple/android/music/common/views/CircleProgressView;", "setCircleProgress", "(Lcom/apple/android/music/common/views/CircleProgressView;)V", "circleProgress", "Landroid/widget/ProgressBar;", "c", "Landroid/widget/ProgressBar;", "getBufferingLoader", "()Landroid/widget/ProgressBar;", "setBufferingLoader", "(Landroid/widget/ProgressBar;)V", "bufferingLoader", "getProgressIconResource", "()I", "progressIconResource", "getPauseIconResource", "pauseIconResource", "getLayoutResource", "layoutResource", "getTintColor", "tintColor", "getPressedColor", "pressedColor", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC12158s0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final CircleView f43869a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CircleProgressView circleProgress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ProgressBar bufferingLoader;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC12158s0(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    public final ProgressBar getBufferingLoader() {
        return this.bufferingLoader;
    }

    public final CircleProgressView getCircleProgress() {
        return this.circleProgress;
    }

    public int getLayoutResource() {
        return R.layout.swiping_view_progress_button;
    }

    public abstract int getPauseIconResource();

    public int getPressedColor() {
        return -16777216;
    }

    public abstract int getProgressIconResource();

    public int getTintColor() {
        return getContext().getColor(R.color.black_alpha_80);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        C19981l.m26525g(event, "event");
        super.onInitializeAccessibilityEvent(event);
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent event) {
        String string;
        C19981l.m26525g(event, "event");
        super.onPopulateAccessibilityEvent(event);
        CircleProgressView circleProgressView = this.circleProgress;
        if (circleProgressView == null || circleProgressView.getVisibility() != 0) {
            return;
        }
        CircleProgressView circleProgressView2 = this.circleProgress;
        int progress = circleProgressView2 != null ? (int) circleProgressView2.getProgress() : 0;
        try {
            string = getResources().getString(R.string.play_button_progress, Integer.valueOf(progress * 100));
            C19981l.m26522d(string);
        } catch (Exception unused) {
            string = getResources().getString(R.string.ax_play_button_progress_false, Integer.valueOf(progress * 100));
            C19981l.m26522d(string);
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        event.getText().add(string);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (i10 != 16) {
            return super.performAccessibilityAction(i10, bundle);
        }
        if (!isClickable() && !isLongClickable()) {
            return super.performAccessibilityAction(i10, bundle);
        }
        if (isFocusable() && !isFocused()) {
            requestFocus();
        }
        performClick();
        return true;
    }

    public final void setBufferingLoader(ProgressBar progressBar) {
        this.bufferingLoader = progressBar;
    }

    public final void setCircleProgress(CircleProgressView circleProgressView) {
        this.circleProgress = circleProgressView;
    }

    public final void setProgress(float progress) {
        CircleProgressView circleProgressView = this.circleProgress;
        if (circleProgressView != null) {
            if (progress <= 0.0f) {
                if (progress == 0.0f) {
                    circleProgressView.setProgress(0.0f);
                    return;
                }
                return;
            }
            ProgressBar progressBar = this.bufferingLoader;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            CircleProgressView circleProgressView2 = this.circleProgress;
            if (circleProgressView2 != null) {
                circleProgressView2.setProgress(progress);
            }
        }
    }

    public final void setTint(int tint) {
        float[] fArr = {1.0f, 1.0f, 0.5f};
        Color.colorToHSV(tint, fArr);
        int iHSVToColor = Color.HSVToColor(fArr);
        CircleView circleView = this.f43869a;
        if (circleView != null) {
            circleView.setColor(iHSVToColor);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC12158s0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC12158s0(Context context, AttributeSet attributeSet, int i10) {
        Drawable indeterminateDrawable;
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38776o, i10, 0);
        C19981l.m26524f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResource(), (ViewGroup) this, true);
        if (dimension != 0) {
            setPadding(dimension, dimension, dimension, dimension);
        }
        View viewFindViewById = findViewById(R.id.playbutton_circle);
        C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CircleView");
        this.f43869a = (CircleView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.progress_circle);
        C19981l.m26523e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CircleProgressView");
        CircleProgressView circleProgressView = (CircleProgressView) viewFindViewById2;
        this.circleProgress = circleProgressView;
        circleProgressView.setProgress(0.0f);
        View viewFindViewById3 = findViewById(R.id.buffering_loader);
        C19981l.m26523e(viewFindViewById3, "null cannot be cast to non-null type android.widget.ProgressBar");
        this.bufferingLoader = (ProgressBar) viewFindViewById3;
        int color = getContext().getColor(R.color.color_primary);
        ProgressBar progressBar = this.bufferingLoader;
        if (progressBar == null || (indeterminateDrawable = progressBar.getIndeterminateDrawable()) == null) {
            return;
        }
        indeterminateDrawable.setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
    }

    public /* synthetic */ AbstractC12158s0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    private final void setPaused(boolean isPaused) {
    }
}
