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

    /* JADX INFO: renamed from: a */
    public final Handler f43454a;

    /* JADX INFO: renamed from: b */
    public final Paint f43455b;

    /* JADX INFO: renamed from: c */
    public int f43456c;

    /* JADX INFO: renamed from: d */
    public int f43457d;

    /* JADX INFO: renamed from: e */
    public final C12057a[] f43458e;

    /* JADX INFO: renamed from: f */
    public int f43459f;

    /* JADX INFO: renamed from: g */
    public int f43460g;

    /* JADX INFO: renamed from: h */
    public final Random f43461h;

    /* JADX INFO: renamed from: j */
    public boolean f43462j;

    public DancingProgressBar(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m16120a() {
        for (C12057a c12057a : this.f43458e) {
            c12057a.f43465c = false;
            c12057a.f43464b = false;
            c12057a.f43463a = 0;
            ValueAnimator valueAnimator = c12057a.f43466d;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16121b() {
        this.f43462j = true;
        for (C12057a c12057a : this.f43458e) {
            c12057a.f43465c = true;
            c12057a.f43464b = false;
            DancingProgressBar dancingProgressBar = DancingProgressBar.this;
            float fNextFloat = dancingProgressBar.f43461h.nextFloat();
            int i10 = dancingProgressBar.f43456c;
            c12057a.f43466d.setIntValues(i10, (int) ((dancingProgressBar.f43457d * fNextFloat) + i10));
            ValueAnimator valueAnimator = c12057a.f43466d;
            if (!valueAnimator.isRunning()) {
                valueAnimator.start();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m16122c() {
        this.f43460g = getContext().getResources().getDimensionPixelSize(R.dimen.dancing_progress_bar_space_width);
        this.f43459f = getContext().getResources().getDimensionPixelSize(R.dimen.dancing_progress_single_bar_width);
        this.f43456c = (int) (getHeight() * 0.1f);
        this.f43457d = getHeight() - this.f43456c;
        for (C12057a c12057a : this.f43458e) {
            if (!c12057a.f43465c) {
                c12057a.f43465c = false;
                DancingProgressBar dancingProgressBar = DancingProgressBar.this;
                c12057a.f43463a = dancingProgressBar.f43456c;
                dancingProgressBar.postInvalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f43462j) {
            m16122c();
            m16121b();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m16120a();
        clearAnimation();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C12057a[] c12057aArr = this.f43458e;
        int length = c12057aArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Canvas canvas2 = canvas;
            canvas2.drawRect(i11, getHeight() - c12057aArr[i10].f43463a, this.f43459f + i11, getHeight(), this.f43455b);
            i11 += this.f43459f + this.f43460g;
            i10++;
            canvas = canvas2;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m16122c();
        }
    }

    public void setBarColor(int i10) {
        Paint paint = this.f43455b;
        paint.setColor(i10);
        paint.setStyle(Paint.Style.FILL);
    }

    public DancingProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DancingProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43454a = new Handler(Looper.getMainLooper());
        this.f43461h = new Random();
        Paint paint = new Paint();
        this.f43455b = paint;
        paint.setColor(context.getColor(R.color.color_primary));
        paint.setStyle(Paint.Style.FILL);
        this.f43458e = new C12057a[4];
        int i11 = 0;
        while (true) {
            C12057a[] c12057aArr = this.f43458e;
            if (i11 >= c12057aArr.length) {
                return;
            }
            c12057aArr[i11] = new C12057a();
            this.f43458e[i11].getClass();
            i11++;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.DancingProgressBar$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12057a {

        /* JADX INFO: renamed from: a */
        public int f43463a;

        /* JADX INFO: renamed from: b */
        public boolean f43464b;

        /* JADX INFO: renamed from: c */
        public boolean f43465c;

        /* JADX INFO: renamed from: d */
        public final ValueAnimator f43466d;

        public C12057a() {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f43466d = valueAnimator;
            valueAnimator.setDuration(270L);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.setRepeatMode(2);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.addListener(new a());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.common.views.O
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    DancingProgressBar.C12057a c12057a = this.f43611a;
                    c12057a.getClass();
                    c12057a.f43463a = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    DancingProgressBar.this.postInvalidate();
                }
            });
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.views.DancingProgressBar$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Animator.AnimatorListener {
            public a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                C12057a c12057a = C12057a.this;
                if (c12057a.f43464b) {
                    boolean z10 = c12057a.f43465c;
                    DancingProgressBar dancingProgressBar = DancingProgressBar.this;
                    if (z10) {
                        float fNextFloat = dancingProgressBar.f43461h.nextFloat();
                        int i10 = dancingProgressBar.f43456c;
                        c12057a.f43466d.setIntValues(i10, (int) ((dancingProgressBar.f43457d * fNextFloat) + i10));
                    } else {
                        dancingProgressBar.f43454a.post(new RunnableC12099P(this, 0));
                    }
                }
                c12057a.f43464b = !c12057a.f43464b;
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
