package com.google.android.gms.cast.framework.media.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import p060ce.C3208h;
import p125fe.a;
import p125fe.b;
import p125fe.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CastSeekBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f52808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f52809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f52810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f52811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f52812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f52813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f52814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f52815h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f52816j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f52817k;

    public CastSeekBar(Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, int i10, int i11, int i12, int i13, int i14) {
        Paint paint = this.f52814g;
        paint.setColor(i14);
        float f10 = i12;
        float f11 = i11 / f10;
        float f12 = i10 / f10;
        float f13 = i13;
        float f14 = f11 * f13;
        float f15 = f12 * f13;
        float f16 = this.f52812e;
        canvas.drawRect(f15, -f16, f14, f16, paint);
    }

    public int getMaxProgress() {
        return this.f52808a.f58117a;
    }

    public int getProgress() {
        this.f52808a.getClass();
        return 0;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        CastSeekBar castSeekBar;
        Canvas canvas2;
        int i10;
        int i11;
        int iSave = canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int progress = getProgress();
        int iSave2 = canvas.save();
        canvas.translate(0.0f, measuredHeight / 2);
        b bVar = this.f52808a;
        bVar.getClass();
        int iMax = Math.max(0, 0);
        if (iMax > 0) {
            i10 = iMax;
            castSeekBar = this;
            canvas2 = canvas;
            castSeekBar.a(canvas2, 0, i10, bVar.f58117a, measuredWidth, this.f52816j);
        } else {
            castSeekBar = this;
            canvas2 = canvas;
            i10 = iMax;
        }
        if (progress > i10) {
            castSeekBar.a(canvas2, i10, progress, bVar.f58117a, measuredWidth, castSeekBar.f52815h);
            i11 = progress;
        } else {
            i11 = progress;
        }
        int i12 = bVar.f58117a;
        if (i12 > i11) {
            castSeekBar.a(canvas2, i11, i12, i12, measuredWidth, castSeekBar.f52816j);
        }
        CastSeekBar castSeekBar2 = castSeekBar;
        canvas2.restoreToCount(iSave2);
        ArrayList arrayList = castSeekBar2.f52809b;
        if (arrayList != null && !arrayList.isEmpty()) {
            Paint paint = castSeekBar2.f52814g;
            paint.setColor(castSeekBar2.f52817k);
            int measuredWidth2 = (castSeekBar2.getMeasuredWidth() - castSeekBar2.getPaddingLeft()) - castSeekBar2.getPaddingRight();
            int measuredHeight2 = (castSeekBar2.getMeasuredHeight() - castSeekBar2.getPaddingTop()) - castSeekBar2.getPaddingBottom();
            int iSave3 = canvas2.save();
            canvas2.translate(0.0f, measuredHeight2 / 2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((a) it.next()) != null) {
                    int iMin = Math.min(0, bVar.f58117a);
                    float f10 = measuredWidth2;
                    float f11 = bVar.f58117a;
                    float f12 = ((iMin + 1) * f10) / f11;
                    float f13 = (iMin * f10) / f11;
                    float f14 = f12 - f13;
                    float f15 = castSeekBar2.f52813f;
                    if (f14 < f15) {
                        f12 = f13 + f15;
                    }
                    if (f12 <= f10) {
                        f10 = f12;
                    }
                    if (f10 - f13 < f15) {
                        f13 = f10 - f15;
                    }
                    float f16 = castSeekBar2.f52812e;
                    Canvas canvas3 = canvas2;
                    canvas3.drawRect(f13, -f16, f10, f16, paint);
                    canvas2 = canvas3;
                }
            }
            canvas2.restoreToCount(iSave3);
        }
        castSeekBar2.isEnabled();
        canvas2.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final synchronized void onMeasure(int i10, int i11) {
        float paddingLeft = getPaddingLeft();
        setMeasuredDimension(View.resolveSizeAndState((int) (this.f52810c + paddingLeft + getPaddingRight()), i10, 0), View.resolveSizeAndState((int) (this.f52811d + getPaddingTop() + getPaddingBottom()), i11, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        this.f52808a.getClass();
        return false;
    }

    public CastSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CastSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f52809b = new ArrayList();
        setAccessibilityDelegate(new c(this));
        Paint paint = new Paint(1);
        this.f52814g = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f52810c = context.getResources().getDimension(R.dimen.cast_seek_bar_minimum_width);
        this.f52811d = context.getResources().getDimension(R.dimen.cast_seek_bar_minimum_height);
        this.f52812e = context.getResources().getDimension(R.dimen.cast_seek_bar_progress_height) / 2.0f;
        context.getResources().getDimension(R.dimen.cast_seek_bar_thumb_size);
        this.f52813f = context.getResources().getDimension(R.dimen.cast_seek_bar_ad_break_minimum_width);
        b bVar = new b();
        this.f52808a = bVar;
        bVar.f58117a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3208h.f37268a, R.attr.castExpandedControllerStyle, R.style.CastExpandedController);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(23, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f52815h = context.getResources().getColor(resourceId);
        context.getResources().getColor(resourceId2);
        this.f52816j = context.getResources().getColor(resourceId3);
        this.f52817k = context.getResources().getColor(resourceId4);
        typedArrayObtainStyledAttributes.recycle();
    }
}
