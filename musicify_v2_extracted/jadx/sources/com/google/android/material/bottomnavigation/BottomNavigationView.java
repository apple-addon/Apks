package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import p061cf.c;
import p330q.X;
import p365rf.A;
import p365rf.x;
import p424uf.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends j {

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface a extends j.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface b extends j.b {
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    @Override // p424uf.j
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i11) != 1073741824 && suggestedMinimumHeight > 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i11), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        p061cf.b bVar = (p061cf.b) getMenuView();
        if (bVar.f37286q0 != z10) {
            bVar.setItemHorizontalTranslationEnabled(z10);
            getPresenter().j(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(a aVar) {
        setOnItemReselectedListener(aVar);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(b bVar) {
        setOnItemSelectedListener(bVar);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        X xE = x.e(getContext(), attributeSet, We.a.f25037f, i10, R.style.Widget_Design_BottomNavigationView, new int[0]);
        TypedArray typedArray = xE.f68786b;
        setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        typedArray.getBoolean(1, true);
        xE.g();
        A.b(this, new c());
    }
}
