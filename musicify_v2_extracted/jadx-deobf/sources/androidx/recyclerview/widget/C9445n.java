package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9445n extends RecyclerView.AbstractC9412m implements RecyclerView.InterfaceC9417r {

    /* JADX INFO: renamed from: C */
    public static final int[] f33989C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D */
    public static final int[] f33990D = new int[0];

    /* JADX INFO: renamed from: A */
    public int f33991A;

    /* JADX INFO: renamed from: B */
    public final a f33992B;

    /* JADX INFO: renamed from: a */
    public final int f33993a;

    /* JADX INFO: renamed from: b */
    public final int f33994b;

    /* JADX INFO: renamed from: c */
    public final StateListDrawable f33995c;

    /* JADX INFO: renamed from: d */
    public final Drawable f33996d;

    /* JADX INFO: renamed from: e */
    public final int f33997e;

    /* JADX INFO: renamed from: f */
    public final int f33998f;

    /* JADX INFO: renamed from: g */
    public final StateListDrawable f33999g;

    /* JADX INFO: renamed from: h */
    public final Drawable f34000h;

    /* JADX INFO: renamed from: i */
    public final int f34001i;

    /* JADX INFO: renamed from: j */
    public final int f34002j;

    /* JADX INFO: renamed from: k */
    public int f34003k;

    /* JADX INFO: renamed from: l */
    public int f34004l;

    /* JADX INFO: renamed from: m */
    public float f34005m;

    /* JADX INFO: renamed from: n */
    public int f34006n;

    /* JADX INFO: renamed from: o */
    public int f34007o;

    /* JADX INFO: renamed from: p */
    public float f34008p;

    /* JADX INFO: renamed from: s */
    public final RecyclerView f34011s;

    /* JADX INFO: renamed from: z */
    public final ValueAnimator f34018z;

    /* JADX INFO: renamed from: q */
    public int f34009q = 0;

    /* JADX INFO: renamed from: r */
    public int f34010r = 0;

    /* JADX INFO: renamed from: t */
    public boolean f34012t = false;

    /* JADX INFO: renamed from: u */
    public boolean f34013u = false;

    /* JADX INFO: renamed from: v */
    public int f34014v = 0;

    /* JADX INFO: renamed from: w */
    public int f34015w = 0;

    /* JADX INFO: renamed from: x */
    public final int[] f34016x = new int[2];

    /* JADX INFO: renamed from: y */
    public final int[] f34017y = new int[2];

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C9445n c9445n = C9445n.this;
            int i10 = c9445n.f33991A;
            ValueAnimator valueAnimator = c9445n.f34018z;
            if (i10 == 1) {
                valueAnimator.cancel();
            } else if (i10 != 2) {
                return;
            }
            c9445n.f33991A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(500);
            valueAnimator.start();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends RecyclerView.AbstractC9418s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            C9445n c9445n = C9445n.this;
            int iComputeVerticalScrollRange = c9445n.f34011s.computeVerticalScrollRange();
            int i12 = c9445n.f34010r;
            int i13 = iComputeVerticalScrollRange - i12;
            int i14 = c9445n.f33993a;
            c9445n.f34012t = i13 > 0 && i12 >= i14;
            int iComputeHorizontalScrollRange = c9445n.f34011s.computeHorizontalScrollRange();
            int i15 = c9445n.f34009q;
            boolean z10 = iComputeHorizontalScrollRange - i15 > 0 && i15 >= i14;
            c9445n.f34013u = z10;
            boolean z11 = c9445n.f34012t;
            if (!z11 && !z10) {
                if (c9445n.f34014v != 0) {
                    c9445n.m13744l(0);
                    return;
                }
                return;
            }
            if (z11) {
                float f10 = i12;
                c9445n.f34004l = (int) ((((f10 / 2.0f) + iComputeVerticalScrollOffset) * f10) / iComputeVerticalScrollRange);
                c9445n.f34003k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
            }
            if (c9445n.f34013u) {
                float f11 = iComputeHorizontalScrollOffset;
                float f12 = i15;
                c9445n.f34007o = (int) ((((f12 / 2.0f) + f11) * f12) / iComputeHorizontalScrollRange);
                c9445n.f34006n = Math.min(i15, (i15 * i15) / iComputeHorizontalScrollRange);
            }
            int i16 = c9445n.f34014v;
            if (i16 == 0 || i16 == 1) {
                c9445n.m13744l(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f34021a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f34021a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f34021a) {
                this.f34021a = false;
                return;
            }
            C9445n c9445n = C9445n.this;
            if (((Float) c9445n.f34018z.getAnimatedValue()).floatValue() == 0.0f) {
                c9445n.f33991A = 0;
                c9445n.m13744l(0);
            } else {
                c9445n.f33991A = 2;
                c9445n.f34011s.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C9445n c9445n = C9445n.this;
            c9445n.f33995c.setAlpha(iFloatValue);
            c9445n.f33996d.setAlpha(iFloatValue);
            c9445n.f34011s.invalidate();
        }
    }

    public C9445n(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f34018z = valueAnimatorOfFloat;
        this.f33991A = 0;
        a aVar = new a();
        this.f33992B = aVar;
        b bVar = new b();
        this.f33995c = stateListDrawable;
        this.f33996d = drawable;
        this.f33999g = stateListDrawable2;
        this.f34000h = drawable2;
        this.f33997e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f33998f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f34001i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f34002j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f33993a = i11;
        this.f33994b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f34011s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.m13477i0(this);
            this.f34011s.m13481k0(this);
            this.f34011s.m13482l0(bVar);
            this.f34011s.removeCallbacks(aVar);
        }
        this.f34011s = recyclerView;
        recyclerView.m13472g(this);
        this.f34011s.m13476i(this);
        this.f34011s.m13478j(bVar);
    }

    /* JADX INFO: renamed from: k */
    public static int m13741k(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 != 0) {
            int i14 = i10 - i12;
            int i15 = (int) (((f11 - f10) / i13) * i14);
            int i16 = i11 + i15;
            if (i16 < i14 && i16 >= 0) {
                return i15;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: a */
    public final void mo13605a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f34014v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM13743j = m13743j(motionEvent.getX(), motionEvent.getY());
            boolean zM13742i = m13742i(motionEvent.getX(), motionEvent.getY());
            if (zM13743j || zM13742i) {
                if (zM13742i) {
                    this.f34015w = 1;
                    this.f34008p = (int) motionEvent.getX();
                } else if (zM13743j) {
                    this.f34015w = 2;
                    this.f34005m = (int) motionEvent.getY();
                }
                m13744l(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f34014v == 2) {
            this.f34005m = 0.0f;
            this.f34008p = 0.0f;
            m13744l(1);
            this.f34015w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f34014v == 2) {
            m13745m();
            int i10 = this.f34015w;
            int i11 = this.f33994b;
            if (i10 == 1) {
                float x10 = motionEvent.getX();
                int[] iArr = this.f34017y;
                iArr[0] = i11;
                int i12 = this.f34009q - i11;
                iArr[1] = i12;
                float fMax = Math.max(i11, Math.min(i12, x10));
                if (Math.abs(this.f34007o - fMax) >= 2.0f) {
                    int iM13741k = m13741k(this.f34008p, fMax, iArr, this.f34011s.computeHorizontalScrollRange(), this.f34011s.computeHorizontalScrollOffset(), this.f34009q);
                    if (iM13741k != 0) {
                        this.f34011s.scrollBy(iM13741k, 0);
                    }
                    this.f34008p = fMax;
                }
            }
            if (this.f34015w == 2) {
                float y10 = motionEvent.getY();
                int[] iArr2 = this.f34016x;
                iArr2[0] = i11;
                int i13 = this.f34010r - i11;
                iArr2[1] = i13;
                float fMax2 = Math.max(i11, Math.min(i13, y10));
                if (Math.abs(this.f34004l - fMax2) < 2.0f) {
                    return;
                }
                int iM13741k2 = m13741k(this.f34005m, fMax2, iArr2, this.f34011s.computeVerticalScrollRange(), this.f34011s.computeVerticalScrollOffset(), this.f34010r);
                if (iM13741k2 != 0) {
                    this.f34011s.scrollBy(0, iM13741k2);
                }
                this.f34005m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: c */
    public final boolean mo13606c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f34014v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zM13743j = m13743j(motionEvent.getX(), motionEvent.getY());
        boolean zM13742i = m13742i(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zM13743j && !zM13742i) {
            return false;
        }
        if (zM13742i) {
            this.f34015w = 1;
            this.f34008p = (int) motionEvent.getX();
        } else if (zM13743j) {
            this.f34015w = 2;
            this.f34005m = (int) motionEvent.getY();
        }
        m13744l(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: h */
    public final void mo13265h(Canvas canvas, RecyclerView recyclerView) {
        int i10 = this.f34009q;
        RecyclerView recyclerView2 = this.f34011s;
        if (i10 != recyclerView2.getWidth() || this.f34010r != recyclerView2.getHeight()) {
            this.f34009q = recyclerView2.getWidth();
            this.f34010r = recyclerView2.getHeight();
            m13744l(0);
            return;
        }
        if (this.f33991A != 0) {
            if (this.f34012t) {
                int i11 = this.f34009q;
                int i12 = this.f33997e;
                int i13 = i11 - i12;
                int i14 = this.f34004l;
                int i15 = this.f34003k;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable = this.f33995c;
                stateListDrawable.setBounds(0, 0, i12, i15);
                int i17 = this.f34010r;
                int i18 = this.f33998f;
                Drawable drawable = this.f33996d;
                drawable.setBounds(0, 0, i18, i17);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i12, i16);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i12, -i16);
                } else {
                    canvas.translate(i13, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i16);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i13, -i16);
                }
            }
            if (this.f34013u) {
                int i19 = this.f34010r;
                int i20 = this.f34001i;
                int i21 = i19 - i20;
                int i22 = this.f34007o;
                int i23 = this.f34006n;
                int i24 = i22 - (i23 / 2);
                StateListDrawable stateListDrawable2 = this.f33999g;
                stateListDrawable2.setBounds(0, 0, i23, i20);
                int i25 = this.f34009q;
                int i26 = this.f34002j;
                Drawable drawable2 = this.f34000h;
                drawable2.setBounds(0, 0, i25, i26);
                canvas.translate(0.0f, i21);
                drawable2.draw(canvas);
                canvas.translate(i24, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i24, -i21);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13742i(float f10, float f11) {
        if (f11 < this.f34010r - this.f34001i) {
            return false;
        }
        int i10 = this.f34007o;
        int i11 = this.f34006n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) ((i11 / 2) + i10));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13743j(float f10, float f11) {
        RecyclerView recyclerView = this.f34011s;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean z10 = recyclerView.getLayoutDirection() == 1;
        int i10 = this.f33997e;
        if (!z10 ? f10 >= this.f34009q - i10 : f10 <= i10) {
            int i11 = this.f34004l;
            int i12 = this.f34003k / 2;
            if (f11 >= i11 - i12 && f11 <= i12 + i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m13744l(int i10) {
        a aVar = this.f33992B;
        StateListDrawable stateListDrawable = this.f33995c;
        if (i10 == 2 && this.f34014v != 2) {
            stateListDrawable.setState(f33989C);
            this.f34011s.removeCallbacks(aVar);
        }
        if (i10 == 0) {
            this.f34011s.invalidate();
        } else {
            m13745m();
        }
        if (this.f34014v == 2 && i10 != 2) {
            stateListDrawable.setState(f33990D);
            this.f34011s.removeCallbacks(aVar);
            this.f34011s.postDelayed(aVar, 1200);
        } else if (i10 == 1) {
            this.f34011s.removeCallbacks(aVar);
            this.f34011s.postDelayed(aVar, 1500);
        }
        this.f34014v = i10;
    }

    /* JADX INFO: renamed from: m */
    public final void m13745m() {
        int i10 = this.f33991A;
        ValueAnimator valueAnimator = this.f34018z;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f33991A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: e */
    public final void mo13607e(boolean z10) {
    }
}
