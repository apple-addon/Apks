package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import cf.C10335b;
import cf.C10336c;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import p472We.C7477a;
import p821q.C21695X;
import p855rf.C22957A;
import p855rf.C22984x;
import p900uf.AbstractC23524j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends AbstractC23524j {

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface InterfaceC17554a extends AbstractC23524j.a {
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface InterfaceC17555b extends AbstractC23524j.b {
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    @Override // p900uf.AbstractC23524j
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i11) != 1073741824 && suggestedMinimumHeight > 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i11), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        C10335b c10335b = (C10335b) getMenuView();
        if (c10335b.f37868q0 != z10) {
            c10335b.setItemHorizontalTranslationEnabled(z10);
            getPresenter().mo11214j(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(InterfaceC17554a interfaceC17554a) {
        setOnItemReselectedListener(interfaceC17554a);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(InterfaceC17555b interfaceC17555b) {
        setOnItemSelectedListener(interfaceC17555b);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21695X c21695xM29319e = C22984x.m29319e(getContext(), attributeSet, C7477a.f25372f, i10, R.style.Widget_Design_BottomNavigationView, new int[0]);
        TypedArray typedArray = c21695xM29319e.f70481b;
        setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        typedArray.getBoolean(1, true);
        c21695xM29319e.m28385g();
        C22957A.m29276b(this, new C10336c());
    }
}
