package p808p1;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p419U0.C6542b;
import p438V0.C6981a0;
import p438V0.C6985c0;
import p438V0.C7003l0;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p498Y0.C7880e;
import p786o1.AbstractC20995d0;
import p786o1.InterfaceC21019p0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class C21478q1 extends View implements InterfaceC21019p0 {

    /* JADX INFO: renamed from: f */
    public static Method f69700f;

    /* JADX INFO: renamed from: g */
    public static Field f69701g;

    /* JADX INFO: renamed from: h */
    public static boolean f69702h;

    /* JADX INFO: renamed from: j */
    public static boolean f69703j;

    /* JADX INFO: renamed from: a */
    public boolean f69704a;

    /* JADX INFO: renamed from: b */
    public Rect f69705b;

    /* JADX INFO: renamed from: c */
    public boolean f69706c;

    /* JADX INFO: renamed from: d */
    public float f69707d;

    /* JADX INFO: renamed from: e */
    public long f69708e;

    /* JADX INFO: renamed from: p1.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            C19981l.m26523e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            throw null;
        }
    }

    /* JADX INFO: renamed from: p1.q1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<View, Matrix, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f69709a = new b(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
            return Unit.f64582a;
        }
    }

    static {
        new a();
    }

    public C21478q1() {
        throw null;
    }

    private final InterfaceC6977X getManualClipPath() {
        if (getClipToOutline()) {
            throw null;
        }
        return null;
    }

    private final void setInvalidated(boolean z10) {
        if (z10 == this.f69706c) {
            return;
        }
        this.f69706c = z10;
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: a */
    public final void mo27784a(float[] fArr) {
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: b */
    public final void mo27785b(C6542b c6542b, boolean z10) {
        if (!z10) {
            throw null;
        }
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: c */
    public final long mo27786c(long j10, boolean z10) {
        if (z10) {
            throw null;
        }
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: d */
    public final void mo27787d(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (i10 == getWidth() && i11 == getHeight()) {
            return;
        }
        setPivotX(C7003l0.m9446b(this.f69708e) * i10);
        setPivotY(C7003l0.m9447c(this.f69708e) * i11);
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    public final void destroy() {
        setInvalidated(false);
        throw null;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: e */
    public final void mo27788e(C6985c0 c6985c0) {
        Rect rect;
        int i10 = c6985c0.f23529a | 0;
        if ((i10 & 4096) != 0) {
            long j10 = c6985c0.f23519H;
            this.f69708e = j10;
            setPivotX(C7003l0.m9446b(j10) * getWidth());
            setPivotY(C7003l0.m9447c(this.f69708e) * getHeight());
        }
        if ((i10 & 1) != 0) {
            setScaleX(c6985c0.f23530b);
        }
        if ((i10 & 2) != 0) {
            setScaleY(c6985c0.f23531c);
        }
        if ((i10 & 4) != 0) {
            setAlpha(c6985c0.f23532d);
        }
        if ((i10 & 8) != 0) {
            setTranslationX(c6985c0.f23533e);
        }
        if ((i10 & 16) != 0) {
            setTranslationY(c6985c0.f23534f);
        }
        if ((i10 & 32) != 0) {
            setElevation(c6985c0.f23535g);
        }
        if ((i10 & 1024) != 0) {
            setRotation(c6985c0.f23540x);
        }
        if ((i10 & 256) != 0) {
            setRotationX(c6985c0.f23538k);
        }
        if ((i10 & 512) != 0) {
            setRotationY(c6985c0.f23539l);
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            setCameraDistancePx(c6985c0.f23541y);
        }
        getManualClipPath();
        boolean z10 = c6985c0.f23521M;
        C6981a0.a aVar = C6981a0.f23513a;
        boolean z11 = z10 && c6985c0.f23520L != aVar;
        if ((i10 & 24576) != 0) {
            this.f69704a = z10 && c6985c0.f23520L == aVar;
            if (this.f69704a) {
                Rect rect2 = this.f69705b;
                if (rect2 == null) {
                    this.f69705b = new Rect(0, 0, getWidth(), getHeight());
                } else {
                    C19981l.m26522d(rect2);
                    rect2.set(0, 0, getWidth(), getHeight());
                }
                rect = this.f69705b;
            } else {
                rect = null;
            }
            setClipBounds(rect);
            setClipToOutline(z11);
        }
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: f */
    public final void mo27789f(InterfaceC7016x interfaceC7016x, C7880e c7880e) {
        if (getElevation() > 0.0f) {
            interfaceC7016x.mo9414i();
        }
        getDrawingTime();
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: g */
    public final boolean mo27790g(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (this.f69704a) {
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

    public final C21495w0 getContainer() {
        return null;
    }

    public float getFrameRate() {
        return this.f69707d;
    }

    public long getLayerId() {
        return 0L;
    }

    public final ViewTreeObserverOnGlobalLayoutListenerC8824a getOwnerView() {
        return null;
    }

    public long getOwnerViewId() {
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo32872getUnderlyingMatrixsQKQjiQ() {
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: h */
    public final void mo27791h(InterfaceC21237p interfaceC21237p, AbstractC20995d0.f fVar) {
        throw null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: i */
    public final void mo27792i(float[] fArr) {
        throw null;
    }

    @Override // android.view.View, p786o1.InterfaceC21019p0
    public final void invalidate() {
        if (this.f69706c) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        throw null;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: j */
    public final void mo27793j(long j10) {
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

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: k */
    public final void mo27794k() {
        if (!this.f69706c || f69703j) {
            return;
        }
        try {
            if (!f69702h) {
                f69702h = true;
                f69700f = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                f69701g = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                Method method = f69700f;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = f69701g;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = f69701g;
            if (field2 != null) {
                field2.setBoolean(this, true);
            }
            Method method2 = f69700f;
            if (method2 != null) {
                method2.invoke(this, new Object[0]);
            }
        } catch (Throwable unused) {
            f69703j = true;
        }
        setInvalidated(false);
    }

    public final void setCameraDistancePx(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    public void setFrameRate(float f10) {
        this.f69707d = f10;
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
