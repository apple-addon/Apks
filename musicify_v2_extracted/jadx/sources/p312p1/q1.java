package p312p1;

import V0.InterfaceC2557x;
import V0.X;
import V0.a0;
import V0.c0;
import V0.l0;
import Y0.e;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.exoplayer2.C;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p291o1.AbstractC5558d0;
import p291o1.p0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class q1 extends View implements p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f68013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f68014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f68015h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f68016j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f68018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f68020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f68021e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            l.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p<View, Matrix, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f68022a = new b(2);

        @Override // p308oi.p
        public final Unit invoke(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
            return Unit.f62964a;
        }
    }

    static {
        new a();
    }

    public q1() {
        throw null;
    }

    private final X getManualClipPath() {
        if (getClipToOutline()) {
            throw null;
        }
        return null;
    }

    private final void setInvalidated(boolean z10) {
        if (z10 == this.f68019c) {
            return;
        }
        this.f68019c = z10;
        throw null;
    }

    @Override // p291o1.p0
    public final void a(float[] fArr) {
        throw null;
    }

    @Override // p291o1.p0
    public final void b(U0.b bVar, boolean z10) {
        if (!z10) {
            throw null;
        }
        throw null;
    }

    @Override // p291o1.p0
    public final long c(long j10, boolean z10) {
        if (z10) {
            throw null;
        }
        throw null;
    }

    @Override // p291o1.p0
    public final void d(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (i10 == getWidth() && i11 == getHeight()) {
            return;
        }
        setPivotX(l0.b(this.f68021e) * i10);
        setPivotY(l0.c(this.f68021e) * i11);
        throw null;
    }

    @Override // p291o1.p0
    public final void destroy() {
        setInvalidated(false);
        throw null;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        throw null;
    }

    @Override // p291o1.p0
    public final void e(c0 c0Var) {
        Rect rect;
        int i10 = c0Var.f23229a | 0;
        if ((i10 & 4096) != 0) {
            long j10 = c0Var.f23219H;
            this.f68021e = j10;
            setPivotX(l0.b(j10) * getWidth());
            setPivotY(l0.c(this.f68021e) * getHeight());
        }
        if ((i10 & 1) != 0) {
            setScaleX(c0Var.f23230b);
        }
        if ((i10 & 2) != 0) {
            setScaleY(c0Var.f23231c);
        }
        if ((i10 & 4) != 0) {
            setAlpha(c0Var.f23232d);
        }
        if ((i10 & 8) != 0) {
            setTranslationX(c0Var.f23233e);
        }
        if ((i10 & 16) != 0) {
            setTranslationY(c0Var.f23234f);
        }
        if ((i10 & 32) != 0) {
            setElevation(c0Var.f23235g);
        }
        if ((i10 & 1024) != 0) {
            setRotation(c0Var.f23239x);
        }
        if ((i10 & 256) != 0) {
            setRotationX(c0Var.f23238k);
        }
        if ((i10 & 512) != 0) {
            setRotationY(c0Var.l);
        }
        if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            setCameraDistancePx(c0Var.f23240y);
        }
        getManualClipPath();
        boolean z10 = c0Var.f23221M;
        a0.a aVar = a0.f23213a;
        boolean z11 = z10 && c0Var.f23220L != aVar;
        if ((i10 & 24576) != 0) {
            this.f68017a = z10 && c0Var.f23220L == aVar;
            if (this.f68017a) {
                Rect rect2 = this.f68018b;
                if (rect2 == null) {
                    this.f68018b = new Rect(0, 0, getWidth(), getHeight());
                } else {
                    l.d(rect2);
                    rect2.set(0, 0, getWidth(), getHeight());
                }
                rect = this.f68018b;
            } else {
                rect = null;
            }
            setClipBounds(rect);
            setClipToOutline(z11);
        }
        throw null;
    }

    @Override // p291o1.p0
    public final void f(InterfaceC2557x interfaceC2557x, e eVar) {
        if (getElevation() > 0.0f) {
            interfaceC2557x.i();
        }
        getDrawingTime();
        throw null;
    }

    @Override // p291o1.p0
    public final boolean g(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (this.f68017a) {
            return 0.0f <= fIntBitsToFloat && fIntBitsToFloat < ((float) getWidth()) && 0.0f <= fIntBitsToFloat2 && fIntBitsToFloat2 < ((float) getHeight());
        }
        if (getClipToOutline()) {
            throw null;
        }
        return true;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C5690w0 getContainer() {
        return null;
    }

    public float getFrameRate() {
        return this.f68020d;
    }

    public long getLayerId() {
        return 0L;
    }

    public final androidx.compose.ui.platform.a getOwnerView() {
        return null;
    }

    public long getOwnerViewId() {
        throw null;
    }

    @Override // p291o1.p0
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo570getUnderlyingMatrixsQKQjiQ() {
        throw null;
    }

    @Override // p291o1.p0
    public final void h(p pVar, AbstractC5558d0.f fVar) {
        throw null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // p291o1.p0
    public final void i(float[] fArr) {
        throw null;
    }

    @Override // android.view.View, p291o1.p0
    public final void invalidate() {
        if (this.f68019c) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        throw null;
    }

    @Override // p291o1.p0
    public final void j(long j10) {
        int i10 = (int) (j10 >> 32);
        if (i10 != getLeft()) {
            offsetLeftAndRight(i10 - getLeft());
            throw null;
        }
        int i11 = (int) (j10 & 4294967295L);
        if (i11 == getTop()) {
            return;
        }
        offsetTopAndBottom(i11 - getTop());
        throw null;
    }

    @Override // p291o1.p0
    public final void k() {
        if (!this.f68019c || f68016j) {
            return;
        }
        try {
            if (!f68015h) {
                f68015h = true;
                f68013f = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                f68014g = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                Method method = f68013f;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = f68014g;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = f68014g;
            if (field2 != null) {
                field2.setBoolean(this, true);
            }
            Method method2 = f68013f;
            if (method2 != null) {
                method2.invoke(this, new Object[0]);
            }
        } catch (Throwable unused) {
            f68016j = true;
        }
        setInvalidated(false);
    }

    public final void setCameraDistancePx(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    public void setFrameRate(float f10) {
        this.f68020d = f10;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public void setFrameRateFromParent(boolean z10) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
