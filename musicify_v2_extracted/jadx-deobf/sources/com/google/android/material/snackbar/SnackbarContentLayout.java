package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p491Xe.C7829b;
import p943x2.C24861E;
import p943x2.C24873Q;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public TextView f56540a;

    /* JADX INFO: renamed from: b */
    public Button f56541b;

    /* JADX INFO: renamed from: c */
    public final TimeInterpolator f56542c;

    /* JADX INFO: renamed from: d */
    public int f56543d;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22496a(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f56540a.getPaddingTop() == i11 && this.f56540a.getPaddingBottom() == i12) {
            return z10;
        }
        TextView textView = this.f56540a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i11, textView.getPaddingEnd(), i12);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i11, textView.getPaddingRight(), i12);
        return true;
    }

    public Button getActionView() {
        return this.f56541b;
    }

    public TextView getMessageView() {
        return this.f56540a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f56540a = (TextView) findViewById(R.id.snackbar_text);
        this.f56541b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f56540a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f56543d <= 0 || this.f56541b.getMeasuredWidth() <= this.f56543d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m22496a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m22496a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f56543d = i10;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56542c = C23338k.m29647d(context, R.attr.motionEasingEmphasizedInterpolator, C7829b.f26709b);
    }
}
