package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p442vf.b;
import p442vf.d;
import p442vf.i;
import p442vf.j;
import p442vf.k;
import p442vf.m;
import p442vf.p;
import p442vf.q;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class LinearProgressIndicator extends b<q> {
    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // p442vf.b
    public final void a(int i10, boolean z10) {
        S s10 = this.f77665a;
        if (s10 != 0 && ((q) s10).f77739h == 0 && isIndeterminate()) {
            return;
        }
        super.a(i10, z10);
    }

    public int getIndeterminateAnimationType() {
        return ((q) this.f77665a).f77739h;
    }

    public int getIndicatorDirection() {
        return ((q) this.f77665a).f77740i;
    }

    public int getTrackStopIndicatorSize() {
        return ((q) this.f77665a).f77742k;
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        S s10 = this.f77665a;
        q qVar = (q) s10;
        boolean z11 = true;
        if (((q) s10).f77740i != 1) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if ((getLayoutDirection() != 1 || ((q) s10).f77740i != 2) && (getLayoutDirection() != 0 || ((q) s10).f77740i != 3)) {
                z11 = false;
            }
        }
        qVar.f77741j = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        int paddingRight = i10 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i11 - (getPaddingBottom() + getPaddingTop());
        j<q> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        d<q> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i10) {
        S s10 = this.f77665a;
        if (((q) s10).f77739h == i10) {
            return;
        }
        if (b() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((q) s10).f77739h = i10;
        ((q) s10).a();
        if (i10 == 0) {
            j<q> indeterminateDrawable = getIndeterminateDrawable();
            m mVar = new m((q) s10);
            indeterminateDrawable.f77713y = mVar;
            mVar.f77710a = indeterminateDrawable;
        } else {
            j<q> indeterminateDrawable2 = getIndeterminateDrawable();
            p pVar = new p(getContext(), (q) s10);
            indeterminateDrawable2.f77713y = pVar;
            pVar.f77710a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // p442vf.b
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((q) this.f77665a).a();
    }

    public void setIndicatorDirection(int i10) {
        S s10 = this.f77665a;
        ((q) s10).f77740i = i10;
        q qVar = (q) s10;
        boolean z10 = true;
        if (i10 != 1) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if ((getLayoutDirection() != 1 || ((q) s10).f77740i != 2) && (getLayoutDirection() != 0 || i10 != 3)) {
                z10 = false;
            }
        }
        qVar.f77741j = z10;
        invalidate();
    }

    @Override // p442vf.b
    public void setTrackCornerRadius(int i10) {
        super.setTrackCornerRadius(i10);
        ((q) this.f77665a).a();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i10) {
        S s10 = this.f77665a;
        if (((q) s10).f77742k != i10) {
            ((q) s10).f77742k = Math.min(i10, ((q) s10).f77680a);
            ((q) s10).a();
            invalidate();
        }
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i10) {
        i<ObjectAnimator> pVar;
        super(context, attributeSet, i10);
        q qVar = (q) this.f77665a;
        k kVar = new k();
        kVar.f77705a = qVar;
        kVar.f77714b = 300.0f;
        Context context2 = getContext();
        if (qVar.f77739h == 0) {
            pVar = new m(qVar);
        } else {
            pVar = new p(context2, qVar);
        }
        j jVar = new j(context2, qVar);
        jVar.f77712x = kVar;
        jVar.f77713y = pVar;
        pVar.f77710a = jVar;
        setIndeterminateDrawable(jVar);
        setProgressDrawable(new d(getContext(), qVar, kVar));
    }
}
