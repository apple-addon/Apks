package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.C6757a;
import p468x2.E;
import p468x2.Q;
import p468x2.V;
import p488y2.j;
import p488y2.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements H2.c {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int[] f30771h0 = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f30772i0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f30773H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f30774L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f30775M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f30776Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public e f30777T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ArrayList f30778U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f30779V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f30780W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f30781a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f30782a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30783b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public WindowInsets f30784b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30785c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f30786c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f30787d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ArrayList<View> f30788d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f30789e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Rect f30790e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H2.d f30791f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Matrix f30792f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H2.d f30793g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final a f30794g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f30795h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f30796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f30797k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f30798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f30799y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements l {
        public a() {
        }

        @Override // p488y2.l
        public final boolean a(View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (!DrawerLayout.l(view) || drawerLayout.h(view) == 2) {
                return false;
            }
            drawerLayout.c(view, true);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DrawerLayout drawerLayout = (DrawerLayout) view;
            boolean z10 = false;
            boolean z11 = windowInsets.getSystemWindowInsetTop() > 0;
            drawerLayout.f30784b0 = windowInsets;
            drawerLayout.f30786c0 = z11;
            if (!z11 && drawerLayout.getBackground() == null) {
                z10 = true;
            }
            drawerLayout.setWillNotDraw(z10);
            drawerLayout.requestLayout();
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends C6757a {
        public c() {
            new Rect();
        }

        @Override // p468x2.C6757a
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return this.f82839a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText();
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewG = drawerLayout.g();
            if (viewG == null) {
                return true;
            }
            int i10 = drawerLayout.i(viewG);
            drawerLayout.getClass();
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            Gravity.getAbsoluteGravity(i10, drawerLayout.getLayoutDirection());
            return true;
        }

        @Override // p468x2.C6757a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            super.c(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // p468x2.C6757a
        public final void d(View view, j jVar) {
            int[] iArr = DrawerLayout.f30771h0;
            View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            jVar.h("androidx.drawerlayout.widget.DrawerLayout");
            accessibilityNodeInfo.setFocusable(false);
            accessibilityNodeInfo.setFocused(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j.a.f84801e.f84814a);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j.a.f84802f.f84814a);
        }

        @Override // p468x2.C6757a
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            int[] iArr = DrawerLayout.f30771h0;
            return this.f82839a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends C6757a {
        @Override // p468x2.C6757a
        public final void d(View view, j jVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            int[] iArr = DrawerLayout.f30771h0;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) {
                jVar.f84799b = -1;
                accessibilityNodeInfo.setParent(null);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void a(View view);

        void b(View view);

        void c(View view, float f10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f30803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30805d;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends G2.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30810g;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new g[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f30806c = 0;
            this.f30806c = parcel.readInt();
            this.f30807d = parcel.readInt();
            this.f30808e = parcel.readInt();
            this.f30809f = parcel.readInt();
            this.f30810g = parcel.readInt();
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f30806c);
            parcel.writeInt(this.f30807d);
            parcel.writeInt(this.f30808e);
            parcel.writeInt(this.f30809f);
            parcel.writeInt(this.f30810g);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends H2.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public H2.d f30812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f30813c = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewE;
                int width;
                i iVar = i.this;
                int i10 = iVar.f30812b.f6044o;
                int i11 = iVar.f30811a;
                boolean z10 = i11 == 3;
                DrawerLayout drawerLayout = DrawerLayout.this;
                if (z10) {
                    viewE = drawerLayout.e(3);
                    width = (viewE != null ? -viewE.getWidth() : 0) + i10;
                } else {
                    viewE = drawerLayout.e(5);
                    width = drawerLayout.getWidth() - i10;
                }
                if (viewE != null) {
                    if (((!z10 || viewE.getLeft() >= width) && (z10 || viewE.getLeft() <= width)) || drawerLayout.h(viewE) != 0) {
                        return;
                    }
                    f fVar = (f) viewE.getLayoutParams();
                    iVar.f30812b.r(viewE, width, viewE.getTop());
                    fVar.f30804c = true;
                    drawerLayout.invalidate();
                    View viewE2 = drawerLayout.e(i11 == 3 ? 5 : 3);
                    if (viewE2 != null) {
                        drawerLayout.c(viewE2, true);
                    }
                    if (drawerLayout.f30776Q) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        drawerLayout.getChildAt(i12).dispatchTouchEvent(motionEventObtain);
                    }
                    motionEventObtain.recycle();
                    drawerLayout.f30776Q = true;
                }
            }
        }

        public i(int i10) {
            this.f30811a = i10;
        }

        @Override // H2.d.c
        public final int a(View view, int i10) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (drawerLayout.b(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = drawerLayout.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // H2.d.c
        public final int b(View view, int i10) {
            return view.getTop();
        }

        @Override // H2.d.c
        public final int c(View view) {
            if (DrawerLayout.m(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // H2.d.c
        public final void e(int i10, int i11) {
            int i12 = i10 & 1;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewE = i12 == 1 ? drawerLayout.e(3) : drawerLayout.e(5);
            if (viewE == null || drawerLayout.h(viewE) != 0) {
                return;
            }
            this.f30812b.b(viewE, i11);
        }

        @Override // H2.d.c
        public final void f() {
            DrawerLayout.this.postDelayed(this.f30813c, 160L);
        }

        @Override // H2.d.c
        public final void g(View view, int i10) {
            ((f) view.getLayoutParams()).f30804c = false;
            int i11 = this.f30811a == 3 ? 5 : 3;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewE = drawerLayout.e(i11);
            if (viewE != null) {
                drawerLayout.c(viewE, true);
            }
        }

        @Override // H2.d.c
        public final void h(int i10) {
            DrawerLayout.this.t(this.f30812b.f6049t, i10);
        }

        @Override // H2.d.c
        public final void i(View view, int i10, int i11) {
            int width = view.getWidth();
            DrawerLayout drawerLayout = DrawerLayout.this;
            float width2 = (drawerLayout.b(view, 3) ? i10 + width : drawerLayout.getWidth() - i10) / width;
            drawerLayout.q(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            drawerLayout.invalidate();
        }

        @Override // H2.d.c
        public final void j(View view, float f10, float f11) {
            int i10;
            DrawerLayout drawerLayout = DrawerLayout.this;
            int[] iArr = DrawerLayout.f30771h0;
            float f12 = ((f) view.getLayoutParams()).f30803b;
            int width = view.getWidth();
            if (drawerLayout.b(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && f12 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = drawerLayout.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && f12 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f30812b.p(i10, view.getTop());
            drawerLayout.invalidate();
        }

        @Override // H2.d.c
        public final boolean k(View view, int i10) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            return DrawerLayout.m(view) && drawerLayout.b(view, this.f30811a) && drawerLayout.h(view) == 0;
        }
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public static String j(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    public static boolean k(View view) {
        return ((f) view.getLayoutParams()).f30802a == 0;
    }

    public static boolean l(View view) {
        if (m(view)) {
            return (((f) view.getLayoutParams()).f30805d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean m(View view) {
        int i10 = ((f) view.getLayoutParams()).f30802a;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final void a(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f30778U == null) {
            this.f30778U = new ArrayList();
        }
        this.f30778U.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        ArrayList<View> arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        boolean z10 = false;
        while (true) {
            arrayList2 = this.f30788d0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (!m(childAt)) {
                arrayList2.add(childAt);
            } else if (l(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
            i12++;
        }
        if (!z10) {
            int size = arrayList2.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = arrayList2.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (f() != null || m(view)) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            view.setImportantForAccessibility(1);
        }
    }

    public final boolean b(View view, int i10) {
        return (i(view) & i10) == i10;
    }

    public final void c(View view, boolean z10) {
        if (!m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f30798x) {
            fVar.f30803b = 0.0f;
            fVar.f30805d = 0;
        } else if (z10) {
            fVar.f30805d |= 4;
            if (b(view, 3)) {
                this.f30791f.r(view, -view.getWidth(), view.getTop());
            } else {
                this.f30793g.r(view, getWidth(), view.getTop());
            }
        } else {
            float f10 = ((f) view.getLayoutParams()).f30803b;
            float width = view.getWidth();
            int i10 = ((int) (width * 0.0f)) - ((int) (f10 * width));
            if (!b(view, 3)) {
                i10 = -i10;
            }
            view.offsetLeftAndRight(i10);
            q(view, 0.0f);
            t(view, 0);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // H2.c
    public final void close() {
        View viewE = e(8388611);
        if (viewE != null) {
            c(viewE, true);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + j(8388611));
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((f) getChildAt(i10).getLayoutParams()).f30803b);
        }
        this.f30787d = fMax;
        boolean zG = this.f30791f.g();
        boolean zG2 = this.f30793g.g();
        if (zG || zG2) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public final void d(boolean z10) {
        int childCount = getChildCount();
        boolean zR = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (m(childAt) && (!z10 || fVar.f30804c)) {
                zR |= b(childAt, 3) ? this.f30791f.r(childAt, -childAt.getWidth(), childAt.getTop()) : this.f30793g.r(childAt, getWidth(), childAt.getTop());
                fVar.f30804c = false;
            }
        }
        i iVar = this.f30795h;
        DrawerLayout.this.removeCallbacks(iVar.f30813c);
        i iVar2 = this.f30796j;
        DrawerLayout.this.removeCallbacks(iVar2.f30813c);
        if (zR) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f30787d <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (this.f30790e0 == null) {
                this.f30790e0 = new Rect();
            }
            childAt.getHitRect(this.f30790e0);
            if (this.f30790e0.contains((int) x10, (int) y10) && !k(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.f30792f0 == null) {
                            this.f30792f0 = new Matrix();
                        }
                        matrix.invert(this.f30792f0);
                        motionEventObtain.transform(this.f30792f0);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        Drawable background;
        int height = getHeight();
        boolean zK = k(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zK) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && m(childAt) && childAt.getHeight() >= height) {
                    if (b(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f30787d;
        if (f10 > 0.0f && zK) {
            int i13 = this.f30785c;
            Paint paint = this.f30789e;
            paint.setColor((((int) ((((-16777216) & i13) >>> 24) * f10)) << 24) | (i13 & 16777215));
            canvas.drawRect(i10, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e(int i10) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((i(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f30805d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View g() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m(childAt)) {
                if (!m(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((f) childAt.getLayoutParams()).f30803b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        f fVar = new f(-1, -1);
        fVar.f30802a = 0;
        return fVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            f fVar = (f) layoutParams;
            f fVar2 = new f(fVar);
            fVar2.f30802a = 0;
            fVar2.f30802a = fVar.f30802a;
            return fVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            f fVar3 = new f((ViewGroup.MarginLayoutParams) layoutParams);
            fVar3.f30802a = 0;
            return fVar3;
        }
        f fVar4 = new f(layoutParams);
        fVar4.f30802a = 0;
        return fVar4;
    }

    public float getDrawerElevation() {
        return this.f30781a;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f30782a0;
    }

    public final int h(View view) {
        if (!m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i10 = ((f) view.getLayoutParams()).f30802a;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int layoutDirection = getLayoutDirection();
        if (i10 == 3) {
            int i11 = this.f30799y;
            if (i11 != 3) {
                return i11;
            }
            int i12 = layoutDirection == 0 ? this.f30774L : this.f30775M;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f30773H;
            if (i13 != 3) {
                return i13;
            }
            int i14 = layoutDirection == 0 ? this.f30775M : this.f30774L;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f30774L;
            if (i15 != 3) {
                return i15;
            }
            int i16 = layoutDirection == 0 ? this.f30799y : this.f30773H;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f30775M;
        if (i17 != 3) {
            return i17;
        }
        int i18 = layoutDirection == 0 ? this.f30773H : this.f30799y;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    public final int i(View view) {
        int i10 = ((f) view.getLayoutParams()).f30802a;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return Gravity.getAbsoluteGravity(i10, getLayoutDirection());
    }

    public final void n() {
        View viewE = e(8388611);
        if (viewE != null) {
            o(viewE);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + j(8388611));
        }
    }

    public final void o(View view) {
        if (!m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f30798x) {
            fVar.f30803b = 1.0f;
            fVar.f30805d = 1;
            s(view, true);
            r(view);
        } else {
            fVar.f30805d |= 2;
            if (b(view, 3)) {
                this.f30791f.r(view, 0, view.getTop());
            } else {
                this.f30793g.r(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f30798x = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f30798x = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f30786c0 || this.f30782a0 == null) {
            return;
        }
        WindowInsets windowInsets = this.f30784b0;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f30782a0.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f30782a0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        H2.d dVar = this.f30791f;
        boolean zQ = dVar.q(motionEvent) | this.f30793g.q(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d(true);
                this.f30776Q = false;
            } else if (actionMasked == 2) {
                int length = dVar.f6034d.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if ((dVar.f6041k & (1 << i10)) != 0) {
                        float f10 = dVar.f6036f[i10] - dVar.f6034d[i10];
                        float f11 = dVar.f6037g[i10] - dVar.f6035e[i10];
                        float f12 = (f11 * f11) + (f10 * f10);
                        int i11 = dVar.f6032b;
                        if (f12 > i11 * i11) {
                            i iVar = this.f30795h;
                            DrawerLayout.this.removeCallbacks(iVar.f30813c);
                            i iVar2 = this.f30796j;
                            DrawerLayout.this.removeCallbacks(iVar2.f30813c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                d(true);
                this.f30776Q = false;
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f30779V = x10;
            this.f30780W = y10;
            z10 = this.f30787d > 0.0f && (viewH = dVar.h((int) x10, (int) y10)) != null && k(viewH);
            this.f30776Q = false;
        }
        if (!zQ && !z10) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (!((f) getChildAt(i12).getLayoutParams()).f30804c) {
                }
            }
            if (!this.f30776Q) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || g() == null) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewG = g();
        if (viewG != null && h(viewG) == 0) {
            d(false);
        }
        return viewG != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        int i14;
        boolean z11 = true;
        this.l = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (k(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (fVar.f30803b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (fVar.f30803b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != fVar.f30803b ? z11 : false;
                    int i19 = fVar.f30802a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = i20 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i23 > i24) {
                                i21 = i24 - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z12) {
                        q(childAt, f10);
                    }
                    int i27 = fVar.f30803b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (rootWindowInsets != null) {
            p272n2.b bVarK = V.h(null, rootWindowInsets).f82818a.k();
            H2.d dVar = this.f30791f;
            dVar.f6044o = Math.max(dVar.f6045p, bVarK.f65670a);
            H2.d dVar2 = this.f30793g;
            dVar2.f6044o = Math.max(dVar2.f6045p, bVarK.f65672c);
        }
        this.l = false;
        this.f30798x = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        int i13 = 0;
        if (this.f30784b0 != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (getFitsSystemWindows()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar.f30802a, layoutDirection);
                    i12 = 1;
                    if (childAt.getFitsSystemWindows()) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = this.f30784b0;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i13, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i13, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = this.f30784b0;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i13, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i13, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                } else {
                    i12 = 1;
                }
                if (k(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, C.BUFFER_FLAG_ENCRYPTED));
                } else {
                    if (!m(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i14 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fD = E.d.d(childAt);
                    float f10 = this.f30781a;
                    if (fD != f10) {
                        E.d.k(childAt, f10);
                    }
                    int i17 = i(childAt) & 7;
                    int i18 = i17 == 3 ? i12 : i13;
                    if ((i18 != 0 && i15 != 0) || (i18 == 0 && i16 != 0)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + j(i17) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (i18 != 0) {
                        i15 = i12;
                    } else {
                        i16 = i12;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f30783b + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
                i14++;
                i13 = 0;
            }
            i14++;
            i13 = 0;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewE;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f4542a);
        int i10 = gVar.f30806c;
        if (i10 != 0 && (viewE = e(i10)) != null) {
            o(viewE);
        }
        int i11 = gVar.f30807d;
        if (i11 != 3) {
            p(i11, 3);
        }
        int i12 = gVar.f30808e;
        if (i12 != 3) {
            p(i12, 5);
        }
        int i13 = gVar.f30809f;
        if (i13 != 3) {
            p(i13, 8388611);
        }
        int i14 = gVar.f30810g;
        if (i14 != 3) {
            p(i14, 8388613);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        gVar.f30806c = 0;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f30805d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                gVar.f30806c = fVar.f30802a;
                break;
            }
        }
        gVar.f30807d = this.f30799y;
        gVar.f30808e = this.f30773H;
        gVar.f30809f = this.f30774L;
        gVar.f30810g = this.f30775M;
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewF;
        H2.d dVar = this.f30791f;
        dVar.j(motionEvent);
        this.f30793g.j(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f30779V = x10;
            this.f30780W = y10;
            this.f30776Q = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            d(true);
            this.f30776Q = false;
            return true;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        View viewH = dVar.h((int) x11, (int) y11);
        if (viewH != null && k(viewH)) {
            float f10 = x11 - this.f30779V;
            float f11 = y11 - this.f30780W;
            int i10 = dVar.f6032b;
            z10 = (f11 * f11) + (f10 * f10) >= ((float) (i10 * i10)) || (viewF = f()) == null || h(viewF) == 2;
        }
        d(z10);
        return true;
    }

    public final void p(int i10, int i11) {
        View viewE;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, getLayoutDirection());
        if (i11 == 3) {
            this.f30799y = i10;
        } else if (i11 == 5) {
            this.f30773H = i10;
        } else if (i11 == 8388611) {
            this.f30774L = i10;
        } else if (i11 == 8388613) {
            this.f30775M = i10;
        }
        if (i10 != 0) {
            (absoluteGravity == 3 ? this.f30791f : this.f30793g).a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewE = e(absoluteGravity)) != null) {
                o(viewE);
                return;
            }
            return;
        }
        View viewE2 = e(absoluteGravity);
        if (viewE2 != null) {
            c(viewE2, true);
        }
    }

    public final void q(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 == fVar.f30803b) {
            return;
        }
        fVar.f30803b = f10;
        ArrayList arrayList = this.f30778U;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((e) this.f30778U.get(size)).c(view, f10);
            }
        }
    }

    public final void r(View view) {
        j.a aVar = j.a.f84809n;
        E.i(view, aVar.a());
        E.f(view, 0);
        if (!l(view) || h(view) == 2) {
            return;
        }
        E.j(view, aVar, this.f30794g0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            d(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l) {
            return;
        }
        super.requestLayout();
    }

    public final void s(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || m(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    public void setDrawerElevation(float f10) {
        this.f30781a = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (m(childAt)) {
                float f11 = this.f30781a;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                E.d.k(childAt, f11);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        ArrayList arrayList;
        e eVar2 = this.f30777T;
        if (eVar2 != null && (arrayList = this.f30778U) != null) {
            arrayList.remove(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f30777T = eVar;
    }

    public void setDrawerLockMode(int i10) {
        p(i10, 3);
        p(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f30785c = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f30782a0 = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f30782a0 = new ColorDrawable(i10);
        invalidate();
    }

    public final void t(View view, int i10) {
        int i11;
        View rootView;
        int i12 = this.f30791f.f6031a;
        int i13 = this.f30793g.f6031a;
        if (i12 == 1 || i13 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (i12 != 2 && i13 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f30803b;
            if (f10 == 0.0f) {
                f fVar = (f) view.getLayoutParams();
                if ((fVar.f30805d & 1) == 1) {
                    fVar.f30805d = 0;
                    ArrayList arrayList = this.f30778U;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ((e) this.f30778U.get(size)).b(view);
                        }
                    }
                    s(view, false);
                    r(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f10 == 1.0f) {
                f fVar2 = (f) view.getLayoutParams();
                if ((fVar2.f30805d & 1) == 0) {
                    fVar2.f30805d = 1;
                    ArrayList arrayList2 = this.f30778U;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            ((e) this.f30778U.get(size2)).a(view);
                        }
                    }
                    s(view, true);
                    r(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i11 != this.f30797k) {
            this.f30797k = i11;
            ArrayList arrayList3 = this.f30778U;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    ((e) this.f30778U.get(size3)).getClass();
                }
            }
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new d();
        this.f30785c = -1728053248;
        this.f30789e = new Paint();
        this.f30798x = true;
        this.f30799y = 3;
        this.f30773H = 3;
        this.f30774L = 3;
        this.f30775M = 3;
        this.f30794g0 = new a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f30783b = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        i iVar = new i(3);
        this.f30795h = iVar;
        i iVar2 = new i(5);
        this.f30796j = iVar2;
        H2.d dVar = new H2.d(getContext(), this, iVar);
        dVar.f6032b = (int) (dVar.f6032b * 1.0f);
        this.f30791f = dVar;
        dVar.f6046q = 1;
        dVar.f6043n = f11;
        iVar.f30812b = dVar;
        H2.d dVar2 = new H2.d(getContext(), this, iVar2);
        dVar2.f6032b = (int) (1.0f * dVar2.f6032b);
        this.f30793g = dVar2;
        dVar2.f6046q = 2;
        dVar2.f6043n = f11;
        iVar2.f30812b = dVar2;
        setFocusableInTouchMode(true);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setImportantForAccessibility(1);
        E.k(this, new c());
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(CFTypes.kCFStringEncodingWindowsLatin1);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f30771h0);
            try {
                this.f30782a0 = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, P2.a.f15283a, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.f30781a = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f30781a = getResources().getDimension(com.apple.android.music.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f30788d0 = new ArrayList<>();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th3;
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f30782a0 = i10 != 0 ? getContext().getDrawable(i10) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        f fVar = new f(context, attributeSet);
        fVar.f30802a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f30772i0);
        fVar.f30802a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return fVar;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h implements e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void c(View view, float f10) {
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
    }
}
