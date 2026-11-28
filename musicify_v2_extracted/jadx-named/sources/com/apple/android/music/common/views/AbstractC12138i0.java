package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.common.views.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12138i0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final int f43802a;

    /* JADX INFO: renamed from: b */
    public CircleView f43803b;

    /* JADX INFO: renamed from: c */
    public CircleProgressView f43804c;

    /* JADX INFO: renamed from: d */
    public ProgressBar f43805d;

    public AbstractC12138i0(Context context) {
        this(context, null, 0);
    }

    public int getLayoutResource() {
        return R.layout.view_progress_button;
    }

    public abstract int getPauseIconResource();

    public int getPressedColor() {
        return -16777216;
    }

    public abstract int getProgressIconResource();

    public int getTintColor() {
        return getResources().getColor(R.color.black_alpha_80);
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String string;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (this.f43804c.getVisibility() == 0) {
            int progress = (int) this.f43804c.getProgress();
            try {
                string = getResources().getString(R.string.play_button_progress, Integer.valueOf(progress * 100));
            } catch (Exception unused) {
                string = getResources().getString(R.string.ax_play_button_progress_false, Integer.valueOf(progress * 100));
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            accessibilityEvent.getText().add(string);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (i10 != 16 || (!isClickable() && !isLongClickable())) {
            return super.performAccessibilityAction(i10, bundle);
        }
        if (isFocusable() && !isFocused()) {
            requestFocus();
        }
        performClick();
        return true;
    }

    public void setProgress(float f10) {
        CircleProgressView circleProgressView = this.f43804c;
        if (circleProgressView != null) {
            if (f10 > 0.0f) {
                this.f43805d.setVisibility(8);
                this.f43804c.setProgress(f10);
            } else if (f10 == 0.0f) {
                circleProgressView.setProgress(0.0f);
            }
        }
    }

    public void setTint(int i10) {
        float[] fArr = {1.0f, 1.0f, 0.5f};
        Color.colorToHSV(i10, fArr);
        int iHSVToColor = Color.HSVToColor(fArr);
        CircleView circleView = this.f43803b;
        if (circleView != null) {
            circleView.setColor(iHSVToColor);
        }
    }

    public AbstractC12138i0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC12138i0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38776o, i10, 0);
        this.f43802a = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResource(), (ViewGroup) this, true);
        int i11 = this.f43802a;
        if (i11 != 0) {
            setPadding(i11, i11, i11, i11);
        }
        this.f43803b = (CircleView) findViewById(R.id.playbutton_circle);
        CircleProgressView circleProgressView = (CircleProgressView) findViewById(R.id.progress_circle);
        this.f43804c = circleProgressView;
        circleProgressView.setProgress(0.0f);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.buffering_loader);
        this.f43805d = progressBar;
        progressBar.getIndeterminateDrawable().setColorFilter(getContext().getResources().getColor(R.color.color_primary), PorterDuff.Mode.SRC_ATOP);
    }

    public void setPaused(boolean z10) {
    }
}
