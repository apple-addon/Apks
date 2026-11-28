package p428v0;

import Q.m;
import R1.a;
import Sa.C2145t;
import V0.C2558y;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lv0/f;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "pressed", "", "setRippleState", "(Z)V", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f77109f = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f77110g = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f77111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f77112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f77113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f77114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2145t f77115e;

    public f(Context context) {
        super(context);
    }

    private final void setRippleState(boolean pressed) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f77114d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.f77113c;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (pressed || jLongValue >= 5) {
            int[] iArr = pressed ? f77109f : f77110g;
            l lVar = this.f77111a;
            if (lVar != null) {
                lVar.setState(iArr);
            }
        } else {
            a aVar = new a(this, 6);
            this.f77114d = aVar;
            postDelayed(aVar, 50L);
        }
        this.f77113c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(f fVar) {
        l lVar = fVar.f77111a;
        if (lVar != null) {
            lVar.setState(f77110g);
        }
        fVar.f77114d = null;
    }

    public final void b(m.b bVar, boolean z10, long j10, int i10, long j11, float f10, C2145t c2145t) {
        if (this.f77111a == null || !Boolean.valueOf(z10).equals(this.f77112b)) {
            l lVar = new l(z10);
            setBackground(lVar);
            this.f77111a = lVar;
            this.f77112b = Boolean.valueOf(z10);
        }
        l lVar2 = this.f77111a;
        l.d(lVar2);
        this.f77115e = c2145t;
        e(j10, i10, j11, f10);
        if (z10) {
            lVar2.setHotspot(Float.intBitsToFloat((int) (bVar.f15577a >> 32)), Float.intBitsToFloat((int) (bVar.f15577a & 4294967295L)));
        } else {
            lVar2.setHotspot(lVar2.getBounds().centerX(), lVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f77115e = null;
        a aVar = this.f77114d;
        if (aVar != null) {
            removeCallbacks(aVar);
            a aVar2 = this.f77114d;
            l.d(aVar2);
            aVar2.run();
        } else {
            l lVar = this.f77111a;
            if (lVar != null) {
                lVar.setState(f77110g);
            }
        }
        l lVar2 = this.f77111a;
        if (lVar2 == null) {
            return;
        }
        lVar2.setVisible(false, false);
        unscheduleDrawable(lVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(long j10, int i10, long j11, float f10) {
        l lVar = this.f77111a;
        if (lVar == null) {
            return;
        }
        Integer num = lVar.f77146c;
        if (num == null || num.intValue() != i10) {
            lVar.f77146c = Integer.valueOf(i10);
            lVar.setRadius(i10);
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        long jB = C2558y.b(j11, f10);
        C2558y c2558y = lVar.f77145b;
        if (!(c2558y == null ? false : C2558y.c(c2558y.f23313a, jB))) {
            lVar.f77145b = new C2558y(jB);
            lVar.setColor(ColorStateList.valueOf(F3.m.L(jB)));
        }
        Rect rect = new Rect(0, 0, p347qi.a.b(U0.f.d(j10)), p347qi.a.b(U0.f.b(j10)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        lVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        C2145t c2145t = this.f77115e;
        if (c2145t != null) {
            c2145t.invoke();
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
