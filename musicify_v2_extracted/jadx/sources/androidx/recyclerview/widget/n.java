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
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends RecyclerView.m implements RecyclerView.r {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f33482C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f33483D = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f33484A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a f33485B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f33488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f33489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f33492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f33493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f33494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33496k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f33500p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f33503s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f33509z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33501q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f33502r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f33504t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f33505u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f33506v = 0;
    public int w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f33507x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f33508y = new int[2];

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = n.this;
            int i10 = nVar.f33484A;
            ValueAnimator valueAnimator = nVar.f33509z;
            if (i10 == 1) {
                valueAnimator.cancel();
            } else if (i10 != 2) {
                return;
            }
            nVar.f33484A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(500);
            valueAnimator.start();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends RecyclerView.s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            n nVar = n.this;
            int iComputeVerticalScrollRange = nVar.f33503s.computeVerticalScrollRange();
            int i12 = nVar.f33502r;
            int i13 = iComputeVerticalScrollRange - i12;
            int i14 = nVar.f33486a;
            nVar.f33504t = i13 > 0 && i12 >= i14;
            int iComputeHorizontalScrollRange = nVar.f33503s.computeHorizontalScrollRange();
            int i15 = nVar.f33501q;
            boolean z10 = iComputeHorizontalScrollRange - i15 > 0 && i15 >= i14;
            nVar.f33505u = z10;
            boolean z11 = nVar.f33504t;
            if (!z11 && !z10) {
                if (nVar.f33506v != 0) {
                    nVar.l(0);
                    return;
                }
                return;
            }
            if (z11) {
                float f10 = i12;
                nVar.l = (int) ((((f10 / 2.0f) + iComputeVerticalScrollOffset) * f10) / iComputeVerticalScrollRange);
                nVar.f33496k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
            }
            if (nVar.f33505u) {
                float f11 = iComputeHorizontalScrollOffset;
                float f12 = i15;
                nVar.f33499o = (int) ((((f12 / 2.0f) + f11) * f12) / iComputeHorizontalScrollRange);
                nVar.f33498n = Math.min(i15, (i15 * i15) / iComputeHorizontalScrollRange);
            }
            int i16 = nVar.f33506v;
            if (i16 == 0 || i16 == 1) {
                nVar.l(1);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33512a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f33512a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f33512a) {
                this.f33512a = false;
                return;
            }
            n nVar = n.this;
            if (((Float) nVar.f33509z.getAnimatedValue()).floatValue() == 0.0f) {
                nVar.f33484A = 0;
                nVar.l(0);
            } else {
                nVar.f33484A = 2;
                nVar.f33503s.invalidate();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            n nVar = n.this;
            nVar.f33488c.setAlpha(iFloatValue);
            nVar.f33489d.setAlpha(iFloatValue);
            nVar.f33503s.invalidate();
        }
    }

    public n(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f33509z = valueAnimatorOfFloat;
        this.f33484A = 0;
        a aVar = new a();
        this.f33485B = aVar;
        b bVar = new b();
        this.f33488c = stateListDrawable;
        this.f33489d = drawable;
        this.f33492g = stateListDrawable2;
        this.f33493h = drawable2;
        this.f33490e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f33491f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f33494i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f33495j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f33486a = i11;
        this.f33487b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f33503s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.i0(this);
            this.f33503s.k0(this);
            this.f33503s.l0(bVar);
            this.f33503s.removeCallbacks(aVar);
        }
        this.f33503s = recyclerView;
        recyclerView.g(this);
        this.f33503s.i(this);
        this.f33503s.j(bVar);
    }

    public static int k(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f33506v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zJ = j(motionEvent.getX(), motionEvent.getY());
            boolean zI = i(motionEvent.getX(), motionEvent.getY());
            if (zJ || zI) {
                if (zI) {
                    this.w = 1;
                    this.f33500p = (int) motionEvent.getX();
                } else if (zJ) {
                    this.w = 2;
                    this.f33497m = (int) motionEvent.getY();
                }
                l(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f33506v == 2) {
            this.f33497m = 0.0f;
            this.f33500p = 0.0f;
            l(1);
            this.w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f33506v == 2) {
            m();
            int i10 = this.w;
            int i11 = this.f33487b;
            if (i10 == 1) {
                float x10 = motionEvent.getX();
                int[] iArr = this.f33508y;
                iArr[0] = i11;
                int i12 = this.f33501q - i11;
                iArr[1] = i12;
                float fMax = Math.max(i11, Math.min(i12, x10));
                if (Math.abs(this.f33499o - fMax) >= 2.0f) {
                    int iK = k(this.f33500p, fMax, iArr, this.f33503s.computeHorizontalScrollRange(), this.f33503s.computeHorizontalScrollOffset(), this.f33501q);
                    if (iK != 0) {
                        this.f33503s.scrollBy(iK, 0);
                    }
                    this.f33500p = fMax;
                }
            }
            if (this.w == 2) {
                float y10 = motionEvent.getY();
                int[] iArr2 = this.f33507x;
                iArr2[0] = i11;
                int i13 = this.f33502r - i11;
                iArr2[1] = i13;
                float fMax2 = Math.max(i11, Math.min(i13, y10));
                if (Math.abs(this.l - fMax2) < 2.0f) {
                    return;
                }
                int iK2 = k(this.f33497m, fMax2, iArr2, this.f33503s.computeVerticalScrollRange(), this.f33503s.computeVerticalScrollOffset(), this.f33502r);
                if (iK2 != 0) {
                    this.f33503s.scrollBy(0, iK2);
                }
                this.f33497m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f33506v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zJ = j(motionEvent.getX(), motionEvent.getY());
        boolean zI = i(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zJ && !zI) {
            return false;
        }
        if (zI) {
            this.w = 1;
            this.f33500p = (int) motionEvent.getX();
        } else if (zJ) {
            this.w = 2;
            this.f33497m = (int) motionEvent.getY();
        }
        l(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        int i10 = this.f33501q;
        RecyclerView recyclerView2 = this.f33503s;
        if (i10 != recyclerView2.getWidth() || this.f33502r != recyclerView2.getHeight()) {
            this.f33501q = recyclerView2.getWidth();
            this.f33502r = recyclerView2.getHeight();
            l(0);
            return;
        }
        if (this.f33484A != 0) {
            if (this.f33504t) {
                int i11 = this.f33501q;
                int i12 = this.f33490e;
                int i13 = i11 - i12;
                int i14 = this.l;
                int i15 = this.f33496k;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable = this.f33488c;
                stateListDrawable.setBounds(0, 0, i12, i15);
                int i17 = this.f33502r;
                int i18 = this.f33491f;
                Drawable drawable = this.f33489d;
                drawable.setBounds(0, 0, i18, i17);
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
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
            if (this.f33505u) {
                int i19 = this.f33502r;
                int i20 = this.f33494i;
                int i21 = i19 - i20;
                int i22 = this.f33499o;
                int i23 = this.f33498n;
                int i24 = i22 - (i23 / 2);
                StateListDrawable stateListDrawable2 = this.f33492g;
                stateListDrawable2.setBounds(0, 0, i23, i20);
                int i25 = this.f33501q;
                int i26 = this.f33495j;
                Drawable drawable2 = this.f33493h;
                drawable2.setBounds(0, 0, i25, i26);
                canvas.translate(0.0f, i21);
                drawable2.draw(canvas);
                canvas.translate(i24, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i24, -i21);
            }
        }
    }

    public final boolean i(float f10, float f11) {
        if (f11 < this.f33502r - this.f33494i) {
            return false;
        }
        int i10 = this.f33499o;
        int i11 = this.f33498n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) ((i11 / 2) + i10));
    }

    public final boolean j(float f10, float f11) {
        RecyclerView recyclerView = this.f33503s;
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        boolean z10 = recyclerView.getLayoutDirection() == 1;
        int i10 = this.f33490e;
        if (!z10 ? f10 >= this.f33501q - i10 : f10 <= i10) {
            int i11 = this.l;
            int i12 = this.f33496k / 2;
            if (f11 >= i11 - i12 && f11 <= i12 + i11) {
                return true;
            }
        }
        return false;
    }

    public final void l(int i10) {
        a aVar = this.f33485B;
        StateListDrawable stateListDrawable = this.f33488c;
        if (i10 == 2 && this.f33506v != 2) {
            stateListDrawable.setState(f33482C);
            this.f33503s.removeCallbacks(aVar);
        }
        if (i10 == 0) {
            this.f33503s.invalidate();
        } else {
            m();
        }
        if (this.f33506v == 2 && i10 != 2) {
            stateListDrawable.setState(f33483D);
            this.f33503s.removeCallbacks(aVar);
            this.f33503s.postDelayed(aVar, 1200);
        } else if (i10 == 1) {
            this.f33503s.removeCallbacks(aVar);
            this.f33503s.postDelayed(aVar, 1500);
        }
        this.f33506v = i10;
    }

    public final void m() {
        int i10 = this.f33484A;
        ValueAnimator valueAnimator = this.f33509z;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f33484A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean z10) {
    }
}
