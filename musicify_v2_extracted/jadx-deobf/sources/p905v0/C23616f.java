package p905v0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p335Q.InterfaceC4711m;
import p358R1.RunnableC4922a;
import p388Sa.C5815t;
import p419U0.C6546f;
import p438V0.C7017y;
import p837qi.C22829a;

/* JADX INFO: renamed from: v0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lv0/f;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "pressed", "", "setRippleState", "(Z)V", "material-ripple"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C23616f extends View {

    /* JADX INFO: renamed from: f */
    public static final int[] f78865f = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: g */
    public static final int[] f78866g = new int[0];

    /* JADX INFO: renamed from: a */
    public C23622l f78867a;

    /* JADX INFO: renamed from: b */
    public Boolean f78868b;

    /* JADX INFO: renamed from: c */
    public Long f78869c;

    /* JADX INFO: renamed from: d */
    public RunnableC4922a f78870d;

    /* JADX INFO: renamed from: e */
    public C5815t f78871e;

    public C23616f(Context context) {
        super(context);
    }

    private final void setRippleState(boolean pressed) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f78870d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.f78869c;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (pressed || jLongValue >= 5) {
            int[] iArr = pressed ? f78865f : f78866g;
            C23622l c23622l = this.f78867a;
            if (c23622l != null) {
                c23622l.setState(iArr);
            }
        } else {
            RunnableC4922a runnableC4922a = new RunnableC4922a(this, 6);
            this.f78870d = runnableC4922a;
            postDelayed(runnableC4922a, 50L);
        }
        this.f78869c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(C23616f c23616f) {
        C23622l c23622l = c23616f.f78867a;
        if (c23622l != null) {
            c23622l.setState(f78866g);
        }
        c23616f.f78870d = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m29967b(InterfaceC4711m.b bVar, boolean z10, long j10, int i10, long j11, float f10, C5815t c5815t) {
        if (this.f78867a == null || !Boolean.valueOf(z10).equals(this.f78868b)) {
            C23622l c23622l = new C23622l(z10);
            setBackground(c23622l);
            this.f78867a = c23622l;
            this.f78868b = Boolean.valueOf(z10);
        }
        C23622l c23622l2 = this.f78867a;
        C19981l.m26522d(c23622l2);
        this.f78871e = c5815t;
        m29970e(j10, i10, j11, f10);
        if (z10) {
            c23622l2.setHotspot(Float.intBitsToFloat((int) (bVar.f15771a >> 32)), Float.intBitsToFloat((int) (bVar.f15771a & 4294967295L)));
        } else {
            c23622l2.setHotspot(c23622l2.getBounds().centerX(), c23622l2.getBounds().centerY());
        }
        setRippleState(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m29968c() {
        this.f78871e = null;
        RunnableC4922a runnableC4922a = this.f78870d;
        if (runnableC4922a != null) {
            removeCallbacks(runnableC4922a);
            RunnableC4922a runnableC4922a2 = this.f78870d;
            C19981l.m26522d(runnableC4922a2);
            runnableC4922a2.run();
        } else {
            C23622l c23622l = this.f78867a;
            if (c23622l != null) {
                c23622l.setState(f78866g);
            }
        }
        C23622l c23622l2 = this.f78867a;
        if (c23622l2 == null) {
            return;
        }
        c23622l2.setVisible(false, false);
        unscheduleDrawable(c23622l2);
    }

    /* JADX INFO: renamed from: d */
    public final void m29969d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            m29968c();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29970e(long j10, int i10, long j11, float f10) {
        C23622l c23622l = this.f78867a;
        if (c23622l == null) {
            return;
        }
        Integer num = c23622l.f78902c;
        if (num == null || num.intValue() != i10) {
            c23622l.f78902c = Integer.valueOf(i10);
            c23622l.setRadius(i10);
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        long jM9469b = C7017y.m9469b(j11, f10);
        C7017y c7017y = c23622l.f78901b;
        if (!(c7017y == null ? false : C7017y.m9470c(c7017y.f23614a, jM9469b))) {
            c23622l.f78901b = new C7017y(jM9469b);
            c23622l.setColor(ColorStateList.valueOf(C1255m.m2187L(jM9469b)));
        }
        Rect rect = new Rect(0, 0, C22829a.m29134b(C6546f.m8835d(j10)), C22829a.m29134b(C6546f.m8833b(j10)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c23622l.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        C5815t c5815t = this.f78871e;
        if (c5815t != null) {
            c5815t.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
