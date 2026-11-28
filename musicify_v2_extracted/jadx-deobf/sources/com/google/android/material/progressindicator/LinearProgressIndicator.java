package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p916vf.AbstractC23747b;
import p916vf.AbstractC23754i;
import p916vf.C23749d;
import p916vf.C23755j;
import p916vf.C23756k;
import p916vf.C23758m;
import p916vf.C23761p;
import p916vf.C23762q;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class LinearProgressIndicator extends AbstractC23747b<C23762q> {
    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // p916vf.AbstractC23747b
    /* JADX INFO: renamed from: a */
    public final void mo22450a(int i10, boolean z10) {
        S s10 = this.f79424a;
        if (s10 != 0 && ((C23762q) s10).f79501h == 0 && isIndeterminate()) {
            return;
        }
        super.mo22450a(i10, z10);
    }

    public int getIndeterminateAnimationType() {
        return ((C23762q) this.f79424a).f79501h;
    }

    public int getIndicatorDirection() {
        return ((C23762q) this.f79424a).f79502i;
    }

    public int getTrackStopIndicatorSize() {
        return ((C23762q) this.f79424a).f79504k;
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        S s10 = this.f79424a;
        C23762q c23762q = (C23762q) s10;
        boolean z11 = true;
        if (((C23762q) s10).f79502i != 1) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if ((getLayoutDirection() != 1 || ((C23762q) s10).f79502i != 2) && (getLayoutDirection() != 0 || ((C23762q) s10).f79502i != 3)) {
                z11 = false;
            }
        }
        c23762q.f79503j = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        int paddingRight = i10 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i11 - (getPaddingBottom() + getPaddingTop());
        C23755j<C23762q> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        C23749d<C23762q> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i10) {
        S s10 = this.f79424a;
        if (((C23762q) s10).f79501h == i10) {
            return;
        }
        if (m30099b() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((C23762q) s10).f79501h = i10;
        ((C23762q) s10).mo30100a();
        if (i10 == 0) {
            C23755j<C23762q> indeterminateDrawable = getIndeterminateDrawable();
            C23758m c23758m = new C23758m((C23762q) s10);
            indeterminateDrawable.f79474y = c23758m;
            c23758m.f79471a = indeterminateDrawable;
        } else {
            C23755j<C23762q> indeterminateDrawable2 = getIndeterminateDrawable();
            C23761p c23761p = new C23761p(getContext(), (C23762q) s10);
            indeterminateDrawable2.f79474y = c23761p;
            c23761p.f79471a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // p916vf.AbstractC23747b
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((C23762q) this.f79424a).mo30100a();
    }

    public void setIndicatorDirection(int i10) {
        S s10 = this.f79424a;
        ((C23762q) s10).f79502i = i10;
        C23762q c23762q = (C23762q) s10;
        boolean z10 = true;
        if (i10 != 1) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if ((getLayoutDirection() != 1 || ((C23762q) s10).f79502i != 2) && (getLayoutDirection() != 0 || i10 != 3)) {
                z10 = false;
            }
        }
        c23762q.f79503j = z10;
        invalidate();
    }

    @Override // p916vf.AbstractC23747b
    public void setTrackCornerRadius(int i10) {
        super.setTrackCornerRadius(i10);
        ((C23762q) this.f79424a).mo30100a();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i10) {
        S s10 = this.f79424a;
        if (((C23762q) s10).f79504k != i10) {
            ((C23762q) s10).f79504k = Math.min(i10, ((C23762q) s10).f79440a);
            ((C23762q) s10).mo30100a();
            invalidate();
        }
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i10) {
        AbstractC23754i<ObjectAnimator> c23761p;
        super(context, attributeSet, i10);
        C23762q c23762q = (C23762q) this.f79424a;
        C23756k c23756k = new C23756k();
        c23756k.f79466a = c23762q;
        c23756k.f79475b = 300.0f;
        Context context2 = getContext();
        if (c23762q.f79501h == 0) {
            c23761p = new C23758m(c23762q);
        } else {
            c23761p = new C23761p(context2, c23762q);
        }
        C23755j c23755j = new C23755j(context2, c23762q);
        c23755j.f79473x = c23756k;
        c23755j.f79474y = c23761p;
        c23761p.f79471a = c23755j;
        setIndeterminateDrawable(c23755j);
        setProgressDrawable(new C23749d(getContext(), c23762q, c23756k));
    }
}
