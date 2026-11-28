package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Paint;
import com.apple.android.music.R;
import p755m.C20419b;

/* JADX INFO: renamed from: com.apple.android.music.common.views.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12140j0 extends C20419b {

    /* JADX INFO: renamed from: m */
    public final Paint.Cap f43808m;

    /* JADX INFO: renamed from: n */
    public final Paint.Join f43809n;

    public C12140j0(Context context) {
        super(context);
        this.f43808m = this.f66255a.getStrokeCap();
        this.f43809n = this.f66255a.getStrokeJoin();
        float dimension = context.getResources().getDimension(R.dimen.drawer_navigation_menu_bar_length);
        if (this.f66257c != dimension) {
            this.f66257c = dimension;
            invalidateSelf();
        }
    }

    @Override // p755m.C20419b
    public final void setProgress(float f10) {
        Paint paint = this.f66255a;
        if (f10 == 0.0f) {
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        } else {
            paint.setStrokeCap(this.f43808m);
            paint.setStrokeJoin(this.f43809n);
        }
        super.setProgress(f10);
    }
}
