package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NonScrollableListView extends ListView {

    /* JADX INFO: renamed from: a */
    public int f43610a;

    public NonScrollableListView(Context context) {
        super(context);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE);
        int i12 = this.f43610a;
        if (i12 != 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, iMakeMeasureSpec);
        getLayoutParams().height = getMeasuredHeight();
    }

    public void setListViewHeight(int i10) {
        this.f43610a = i10;
    }

    public NonScrollableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NonScrollableListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
