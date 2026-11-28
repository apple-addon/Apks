package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Paint;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.common.views.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3547j0 extends p250m.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.Cap f42602m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint.Join f42603n;

    public C3547j0(Context context) {
        super(context);
        this.f42602m = this.f64607a.getStrokeCap();
        this.f42603n = this.f64607a.getStrokeJoin();
        float dimension = context.getResources().getDimension(R.dimen.drawer_navigation_menu_bar_length);
        if (this.f64609c != dimension) {
            this.f64609c = dimension;
            invalidateSelf();
        }
    }

    @Override // p250m.b
    public final void setProgress(float f10) {
        Paint paint = this.f64607a;
        if (f10 == 0.0f) {
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        } else {
            paint.setStrokeCap(this.f42602m);
            paint.setStrokeJoin(this.f42603n);
        }
        super.setProgress(f10);
    }
}
