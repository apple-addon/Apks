package com.apple.android.music.common.views;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.apple.android.music.R;
import java.util.Random;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DancingProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f42256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a[] f42260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Random f42263h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42264j;

    public DancingProgressBar(Context context) {
        this(context, null, 0);
    }

    public final void a() {
        for (a aVar : this.f42260e) {
            aVar.f42267c = false;
            aVar.f42266b = false;
            aVar.f42265a = 0;
            ValueAnimator valueAnimator = aVar.f42268d;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
        }
    }

    public final void b() {
        this.f42264j = true;
        for (a aVar : this.f42260e) {
            aVar.f42267c = true;
            aVar.f42266b = false;
            DancingProgressBar dancingProgressBar = DancingProgressBar.this;
            float fNextFloat = dancingProgressBar.f42263h.nextFloat();
            int i10 = dancingProgressBar.f42258c;
            aVar.f42268d.setIntValues(i10, (int) ((dancingProgressBar.f42259d * fNextFloat) + i10));
            ValueAnimator valueAnimator = aVar.f42268d;
            if (!valueAnimator.isRunning()) {
                valueAnimator.start();
            }
        }
    }

    public final void c() {
        this.f42262g = getContext().getResources().getDimensionPixelSize(R.dimen.dancing_progress_bar_space_width);
        this.f42261f = getContext().getResources().getDimensionPixelSize(R.dimen.dancing_progress_single_bar_width);
        this.f42258c = (int) (getHeight() * 0.1f);
        this.f42259d = getHeight() - this.f42258c;
        for (a aVar : this.f42260e) {
            if (!aVar.f42267c) {
                aVar.f42267c = false;
                DancingProgressBar dancingProgressBar = DancingProgressBar.this;
                aVar.f42265a = dancingProgressBar.f42258c;
                dancingProgressBar.postInvalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f42264j) {
            c();
            b();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        clearAnimation();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a[] aVarArr = this.f42260e;
        int length = aVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Canvas canvas2 = canvas;
            canvas2.drawRect(i11, getHeight() - aVarArr[i10].f42265a, this.f42261f + i11, getHeight(), this.f42257b);
            i11 += this.f42261f + this.f42262g;
            i10++;
            canvas = canvas2;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            c();
        }
    }

    public void setBarColor(int i10) {
        Paint paint = this.f42257b;
        paint.setColor(i10);
        paint.setStyle(Paint.Style.FILL);
    }

    public DancingProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DancingProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42256a = new Handler(Looper.getMainLooper());
        this.f42263h = new Random();
        Paint paint = new Paint();
        this.f42257b = paint;
        paint.setColor(context.getColor(R.color.color_primary));
        paint.setStyle(Paint.Style.FILL);
        this.f42260e = new a[4];
        int i11 = 0;
        while (true) {
            a[] aVarArr = this.f42260e;
            if (i11 >= aVarArr.length) {
                return;
            }
            aVarArr[i11] = new a();
            this.f42260e[i11].getClass();
            i11++;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f42266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f42267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ValueAnimator f42268d;

        public a() {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f42268d = valueAnimator;
            valueAnimator.setDuration(270L);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.setRepeatMode(2);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.addListener(new C0509a());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.common.views.O
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    DancingProgressBar.a aVar = this.f42411a;
                    aVar.getClass();
                    aVar.f42265a = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    DancingProgressBar.this.postInvalidate();
                }
            });
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.views.DancingProgressBar$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0509a implements Animator.AnimatorListener {
            public C0509a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                a aVar = a.this;
                if (aVar.f42266b) {
                    boolean z10 = aVar.f42267c;
                    DancingProgressBar dancingProgressBar = DancingProgressBar.this;
                    if (z10) {
                        float fNextFloat = dancingProgressBar.f42263h.nextFloat();
                        int i10 = dancingProgressBar.f42258c;
                        aVar.f42268d.setIntValues(i10, (int) ((dancingProgressBar.f42259d * fNextFloat) + i10));
                    } else {
                        dancingProgressBar.f42256a.post(new P(this, 0));
                    }
                }
                aVar.f42266b = !aVar.f42266b;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }
    }
}
