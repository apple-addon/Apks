package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class WidthSquareView extends View {
    public WidthSquareView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int i12 = (int) (((double) size2) + 0.5d);
        if (size > i12) {
            size = i12;
        } else {
            size2 = (int) (((double) size) + 0.5d);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(size2, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED));
    }

    public WidthSquareView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WidthSquareView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
