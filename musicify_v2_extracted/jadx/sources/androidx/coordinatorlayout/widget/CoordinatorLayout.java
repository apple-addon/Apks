package androidx.coordinatorlayout.widget;

import F.b0;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import p468x2.C6772p;
import p468x2.E;
import p468x2.InterfaceC6770n;
import p468x2.InterfaceC6771o;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC6770n, InterfaceC6771o {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final String f30434V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final Class<?>[] f30435W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ThreadLocal<Map<String, Constructor<c>>> f30436a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final i f30437b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final p448w2.d f30438c0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public V f30439H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f30440L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f30441M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f30442Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public a f30443T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final C6772p f30444U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p174i2.a f30446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f30447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f30448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f30449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f30450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30452h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f30453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f30454k;
    public View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g f30455x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f30456y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC6773q {
        public a() {
        }

        @Override // p468x2.InterfaceC6773q
        public final V f(View view, V v9) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f30439H, v9)) {
                coordinatorLayout.f30439H = v9;
                boolean z10 = v9.d() > 0;
                coordinatorLayout.f30440L = z10;
                coordinatorLayout.setWillNotDraw(!z10 && coordinatorLayout.getBackground() == null);
                V.k kVar = v9.f82818a;
                if (!kVar.o()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = coordinatorLayout.getChildAt(i10);
                        WeakHashMap<View, Q> weakHashMap = E.f82782a;
                        if (childAt.getFitsSystemWindows() && ((f) childAt.getLayoutParams()).f30459a != null && kVar.o()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return v9;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        c getBehavior();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean e(Rect rect, View view) {
            return false;
        }

        public float f(View view) {
            return 0.0f;
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v9, View view) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, V v9, View view) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            return false;
        }

        public boolean o(View view) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            iArr[0] = iArr[0] + i11;
            iArr[1] = iArr[1] + i12;
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v9, Rect rect, boolean z10) {
            return false;
        }

        public Parcelable t(CoordinatorLayout coordinatorLayout, V v9) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
            return false;
        }

        public boolean w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public void k() {
        }

        public void h(f fVar) {
        }

        public void j(CoordinatorLayout coordinatorLayout, View view) {
        }

        public void s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        }

        public void v(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        }

        public void p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f30442Q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.p(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.f30442Q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.p(0);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends G2.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SparseArray<Parcelable> f30476c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new h[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f30476c = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f30476c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.f30476c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f30476c.keyAt(i11);
                parcelableArr[i11] = this.f30476c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            float fG = E.d.g(view);
            float fG2 = E.d.g(view2);
            if (fG > fG2) {
                return -1;
            }
            return fG < fG2 ? 1 : 0;
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        f30434V = r10 != null ? r10.getName() : null;
        f30437b0 = new i();
        f30435W = new Class[]{Context.class, AttributeSet.class};
        f30436a0 = new ThreadLocal<>();
        f30438c0 = new p448w2.d(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public static Rect a() {
        Rect rect = (Rect) f30438c0.a();
        return rect == null ? new Rect() : rect;
    }

    public static void g(int i10, Rect rect, Rect rect2, f fVar, int i11, int i12) {
        int iWidth;
        int iHeight;
        int i13 = fVar.f30461c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = fVar.f30462d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & 112;
        if (i17 != 1) {
            iWidth = i17 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i18 != 16) {
            iHeight = i18 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i15 == 1) {
            iWidth -= i11 / 2;
        } else if (i15 != 5) {
            iWidth -= i11;
        }
        if (i16 == 16) {
            iHeight -= i12 / 2;
        } else if (i16 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f h(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f30460b) {
            if (view instanceof b) {
                fVar.b(((b) view).getBehavior());
                fVar.f30460b = true;
                return fVar;
            }
            d dVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                dVar = (d) superclass.getAnnotation(d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    fVar.b(dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    dVar.value().getClass();
                }
            }
            fVar.f30460b = true;
        }
        return fVar;
    }

    public static void w(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f30467i;
        if (i11 != i10) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view.offsetLeftAndRight(i10 - i11);
            fVar.f30467i = i10;
        }
    }

    public static void x(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f30468j;
        if (i11 != i10) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view.offsetTopAndBottom(i10 - i11);
            fVar.f30468j = i10;
        }
    }

    public final void b(f fVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) ((b0) this.f30446b.f59552b).get(view);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View view2 = (View) arrayList.get(i10);
            c cVar = ((f) view2.getLayoutParams()).f30459a;
            if (cVar != null) {
                cVar.i(this, view2, view);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public final void d(View view, Rect rect, boolean z10) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            f(rect, view);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f30459a;
        if (cVar != null) {
            float f10 = cVar.f(view);
            if (f10 > 0.0f) {
                if (this.f30448d == null) {
                    this.f30448d = new Paint();
                }
                Paint paint = this.f30448d;
                fVar.f30459a.getClass();
                paint.setColor(-16777216);
                Paint paint2 = this.f30448d;
                int iRound = Math.round(f10 * 255.0f);
                if (iRound < 0) {
                    iRound = 0;
                } else if (iRound > 255) {
                    iRound = 255;
                }
                paint2.setAlpha(iRound);
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f30448d);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f30441M;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final List<View> e(View view) {
        b0 b0Var = (b0) this.f30446b.f59552b;
        int i10 = b0Var.f3590c;
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList arrayList2 = (ArrayList) b0Var.l(i11);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(b0Var.h(i11));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    public final void f(Rect rect, View view) {
        ThreadLocal<Matrix> threadLocal = p174i2.b.f59555a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = p174i2.b.f59555a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        p174i2.b.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = p174i2.b.f59556b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.f30445a);
    }

    public final V getLastWindowInsets() {
        return this.f30439H;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6772p c6772p = this.f30444U;
        return c6772p.f82878b | c6772p.f82877a;
    }

    public Drawable getStatusBarBackground() {
        return this.f30441M;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(View view, View view2, int i10, int i11) {
        C6772p c6772p = this.f30444U;
        if (i11 == 1) {
            c6772p.f82878b = i10;
        } else {
            c6772p.f82877a = i10;
        }
        this.l = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ((f) getChildAt(i12).getLayoutParams()).getClass();
        }
    }

    @Override // p468x2.InterfaceC6770n
    public void j(View view, int i10) {
        C6772p c6772p = this.f30444U;
        if (i10 == 1) {
            c6772p.f82878b = 0;
        } else {
            c6772p.f82877a = 0;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i10)) {
                c cVar = fVar.f30459a;
                if (cVar != null) {
                    cVar.v(this, childAt, view, i10);
                }
                if (i10 == 0) {
                    fVar.f30471n = false;
                } else if (i10 == 1) {
                    fVar.f30472o = false;
                }
                fVar.f30473p = false;
            }
        }
        this.l = null;
    }

    @Override // p468x2.InterfaceC6770n
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
        c cVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i12) && (cVar = fVar.f30459a) != null) {
                    int[] iArr2 = this.f30449e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.p(this, childAt, view, i10, i11, iArr2, i12);
                    iMax = i10 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            p(1);
        }
    }

    public final boolean l(View view, int i10, int i11) {
        p448w2.d dVar = f30438c0;
        Rect rectA = a();
        f(rectA, view);
        try {
            return rectA.contains(i10, i11);
        } finally {
            rectA.setEmpty();
            dVar.b(rectA);
        }
    }

    @Override // p468x2.InterfaceC6771o
    public void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z10 = false;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i14) && (cVar = fVar.f30459a) != null) {
                    int[] iArr2 = this.f30449e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.q(this, childAt, i11, i12, i13, iArr2);
                    iMax = i12 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            p(1);
        }
    }

    @Override // p468x2.InterfaceC6770n
    public void n(View view, int i10, int i11, int i12, int i13, int i14) {
        m(view, i10, i11, i12, i13, 0, this.f30450f);
    }

    @Override // p468x2.InterfaceC6770n
    public boolean o(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f30459a;
                if (cVar != null) {
                    boolean zU = cVar.u(this, childAt, view, view2, i10, i11);
                    z10 |= zU;
                    if (i11 == 0) {
                        fVar.f30471n = zU;
                    } else if (i11 == 1) {
                        fVar.f30472o = zU;
                    }
                } else if (i11 == 0) {
                    fVar.f30471n = false;
                } else if (i11 == 1) {
                    fVar.f30472o = false;
                }
            }
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        if (this.f30456y) {
            if (this.f30455x == null) {
                this.f30455x = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f30455x);
        }
        if (this.f30439H == null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (getFitsSystemWindows()) {
                E.c.b(this);
            }
        }
        this.f30452h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
        if (this.f30456y && this.f30455x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f30455x);
        }
        View view = this.l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f30452h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f30440L || this.f30441M == null) {
            return;
        }
        V v9 = this.f30439H;
        int iD = v9 != null ? v9.d() : 0;
        if (iD > 0) {
            this.f30441M.setBounds(0, 0, getWidth(), iD);
            this.f30441M.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v();
        }
        boolean zT = t(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zT;
        }
        this.f30454k = null;
        v();
        return zT;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        c cVar;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f30445a;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) arrayList.get(i14);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f30459a) == null || !cVar.m(this, view, layoutDirection))) {
                q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0105  */
    /* JADX WARN: Code duplicated, block: B:70:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x0199  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c  */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        ArrayList arrayList;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVar;
        int i13;
        View view;
        int i14;
        int i15;
        int i16;
        boolean z11;
        int i17;
        int i18;
        int i19;
        boolean zN;
        int i20;
        int i21;
        int absoluteGravity;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.u();
        int childCount = coordinatorLayout.getChildCount();
        int i22 = 0;
        loop0: while (true) {
            if (i22 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i22);
            b0 b0Var = (b0) coordinatorLayout.f30446b.f59552b;
            int i23 = b0Var.f3590c;
            for (int i24 = 0; i24 < i23; i24++) {
                ArrayList arrayList2 = (ArrayList) b0Var.l(i24);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z10 = true;
                    break loop0;
                }
            }
            i22++;
        }
        if (z10 != coordinatorLayout.f30456y) {
            if (z10) {
                if (coordinatorLayout.f30452h) {
                    if (coordinatorLayout.f30455x == null) {
                        coordinatorLayout.f30455x = coordinatorLayout.new g();
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f30455x);
                }
                coordinatorLayout.f30456y = true;
            } else {
                if (coordinatorLayout.f30452h && coordinatorLayout.f30455x != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f30455x);
                }
                coordinatorLayout.f30456y = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z12 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i25 = paddingLeft + paddingRight;
        int i26 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z13 = coordinatorLayout.f30439H != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.f30445a;
        int size3 = arrayList3.size();
        int i27 = 0;
        int iCombineMeasuredStates = 0;
        while (i27 < size3) {
            View view2 = (View) arrayList3.get(i27);
            int i28 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i14 = size3;
                i17 = paddingLeft;
                i15 = paddingRight;
                suggestedMinimumWidth = i28;
                z11 = false;
                i19 = i27;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i29 = fVar.f30463e;
                if (i29 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                    arrayList = arrayList3;
                } else {
                    i12 = suggestedMinimumHeight;
                    int[] iArr = coordinatorLayout.f30453j;
                    if (iArr == null) {
                        coordinatorLayout.toString();
                        arrayList = arrayList3;
                    } else {
                        arrayList = arrayList3;
                        if (i29 < 0 || i29 >= iArr.length) {
                            coordinatorLayout.toString();
                        } else {
                            i20 = iArr[i29];
                        }
                        i21 = fVar.f30461c;
                        if (i21 == 0) {
                            i21 = 8388661;
                        }
                        absoluteGravity = Gravity.getAbsoluteGravity(i21, layoutDirection) & 7;
                        if (!(absoluteGravity == 3 || z12) || (absoluteGravity == 5 && z12)) {
                            iMax = Math.max(0, (size - paddingRight) - i20);
                        } else if ((absoluteGravity != 5 && !z12) || (absoluteGravity == 3 && z12)) {
                            iMax = Math.max(0, i20 - paddingLeft);
                        }
                        if (z13 || view2.getFitsSystemWindows()) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int iC = coordinatorLayout.f30439H.c() + coordinatorLayout.f30439H.b();
                            int iA = coordinatorLayout.f30439H.a() + coordinatorLayout.f30439H.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        cVar = fVar.f30459a;
                        if (cVar != null) {
                            int i30 = iMax;
                            int i31 = iMakeMeasureSpec;
                            i14 = size3;
                            z11 = false;
                            i15 = paddingRight;
                            i16 = i12;
                            i17 = paddingLeft;
                            i18 = i28;
                            i19 = i27;
                            int i32 = iMakeMeasureSpec2;
                            zN = cVar.n(this, view2, i31, i30, i32);
                            view = view2;
                            iMakeMeasureSpec = i31;
                            iMax = i30;
                            i13 = i32;
                            if (zN) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                            int iMax3 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            int i33 = size3;
                            i13 = iMakeMeasureSpec2;
                            view = view2;
                            i14 = i33;
                            i15 = paddingRight;
                            i16 = i12;
                            z11 = false;
                            i17 = paddingLeft;
                            i18 = i28;
                            i19 = i27;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, iMax, i13, 0);
                        int iMax4 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax5 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    }
                    i20 = 0;
                    i21 = fVar.f30461c;
                    if (i21 == 0) {
                        i21 = 8388661;
                    }
                    absoluteGravity = Gravity.getAbsoluteGravity(i21, layoutDirection) & 7;
                    if (absoluteGravity == 3) {
                        if (absoluteGravity != 5) {
                        }
                    } else if (absoluteGravity != 5) {
                    }
                    if (z13) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    cVar = fVar.f30459a;
                    if (cVar != null) {
                        int i34 = iMax;
                        int i35 = iMakeMeasureSpec;
                        i14 = size3;
                        z11 = false;
                        i15 = paddingRight;
                        i16 = i12;
                        i17 = paddingLeft;
                        i18 = i28;
                        i19 = i27;
                        int i36 = iMakeMeasureSpec2;
                        zN = cVar.n(this, view2, i35, i34, i36);
                        view = view2;
                        iMakeMeasureSpec = i35;
                        iMax = i34;
                        i13 = i36;
                        if (zN) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax7 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        int i37 = size3;
                        i13 = iMakeMeasureSpec2;
                        view = view2;
                        i14 = i37;
                        i15 = paddingRight;
                        i16 = i12;
                        z11 = false;
                        i17 = paddingLeft;
                        i18 = i28;
                        i19 = i27;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, iMax, i13, 0);
                    int iMax8 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax9 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                iMax = 0;
                if (z13) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                cVar = fVar.f30459a;
                if (cVar != null) {
                    int i38 = iMax;
                    int i39 = iMakeMeasureSpec;
                    i14 = size3;
                    z11 = false;
                    i15 = paddingRight;
                    i16 = i12;
                    i17 = paddingLeft;
                    i18 = i28;
                    i19 = i27;
                    int i310 = iMakeMeasureSpec2;
                    zN = cVar.n(this, view2, i39, i38, i310);
                    view = view2;
                    iMakeMeasureSpec = i39;
                    iMax = i38;
                    i13 = i310;
                    if (zN) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax11 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    int i311 = size3;
                    i13 = iMakeMeasureSpec2;
                    view = view2;
                    i14 = i311;
                    i15 = paddingRight;
                    i16 = i12;
                    z11 = false;
                    i17 = paddingLeft;
                    i18 = i28;
                    i19 = i27;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, iMax, i13, 0);
                int iMax12 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax13 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i27 = i19 + 1;
            size3 = i14;
            paddingLeft = i17;
            arrayList3 = arrayList;
            paddingRight = i15;
        }
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(suggestedMinimumHeight, i11, iCombineMeasuredStates << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f30459a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        c cVar;
        int childCount = getChildCount();
        boolean zO = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f30459a) != null) {
                    zO |= cVar.o(view);
                }
            }
        }
        return zO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        k(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        n(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        i(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f4542a);
        SparseArray<Parcelable> sparseArray = hVar.f30476c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c cVar = h(childAt).f30459a;
            if (id2 != -1 && cVar != null && (parcelable2 = sparseArray.get(id2)) != null) {
                cVar.s(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableT;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f30459a;
            if (id2 != -1 && cVar != null && (parcelableT = cVar.t(this, childAt)) != null) {
                sparseArray.append(id2, parcelableT);
            }
        }
        hVar.f30476c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return o(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        j(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zT;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f30454k;
        boolean z10 = false;
        if (view != null) {
            c cVar = ((f) view.getLayoutParams()).f30459a;
            zT = cVar != null ? cVar.w(this, this.f30454k, motionEvent) : false;
        } else {
            zT = t(motionEvent, 1);
            if (actionMasked != 0 && zT) {
                z10 = true;
            }
        }
        if (this.f30454k == null || actionMasked == 3) {
            zT |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zT;
        }
        this.f30454k = null;
        v();
        return zT;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0271  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    public final void p(int i10) {
        Rect rect;
        int i11;
        Rect rect2;
        int i12;
        ArrayList arrayList;
        int i13;
        boolean zI;
        boolean z10;
        boolean z11;
        int width;
        int i14;
        int i15;
        int i16;
        int height;
        int i17;
        int i18;
        int i19;
        Rect rect3;
        p448w2.d dVar;
        c cVar;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f30445a;
        int size = arrayList2.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i20 = 0;
        while (true) {
            p448w2.d dVar2 = f30438c0;
            if (i20 >= size) {
                Rect rect4 = rectA2;
                Rect rect5 = rectA3;
                rectA.setEmpty();
                dVar2.b(rectA);
                rect4.setEmpty();
                dVar2.b(rect4);
                rect5.setEmpty();
                dVar2.b(rect5);
                return;
            }
            View view = (View) arrayList2.get(i20);
            f fVar = (f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                int i21 = 0;
                while (i21 < i20) {
                    if (fVar.l == ((View) arrayList2.get(i21))) {
                        f fVar2 = (f) view.getLayoutParams();
                        if (fVar2.f30469k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            Rect rect6 = rectA3;
                            Rect rectA6 = a();
                            f(rectA4, fVar2.f30469k);
                            d(view, rectA5, false);
                            int measuredWidth = view.getMeasuredWidth();
                            p448w2.d dVar3 = dVar2;
                            int measuredHeight = view.getMeasuredHeight();
                            dVar = dVar3;
                            g(layoutDirection, rectA4, rectA6, fVar2, measuredWidth, measuredHeight);
                            rect3 = rect6;
                            boolean z12 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(fVar2, rectA6, measuredWidth, measuredHeight);
                            int i22 = rectA6.left - rectA5.left;
                            int i23 = rectA6.top - rectA5.top;
                            if (i22 != 0) {
                                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                                view.offsetLeftAndRight(i22);
                            }
                            if (i23 != 0) {
                                WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
                                view.offsetTopAndBottom(i23);
                            }
                            if (z12 && (cVar = fVar2.f30459a) != null) {
                                cVar.i(this, view, fVar2.f30469k);
                            }
                            rectA4.setEmpty();
                            dVar.b(rectA4);
                            rectA5.setEmpty();
                            dVar.b(rectA5);
                            rectA6.setEmpty();
                            dVar.b(rectA6);
                        } else {
                            rect3 = rectA3;
                            dVar = dVar2;
                        }
                    } else {
                        rect3 = rectA3;
                        dVar = dVar2;
                    }
                    dVar2 = dVar;
                    i21++;
                    rectA2 = rectA2;
                    i20 = i20;
                    arrayList2 = arrayList2;
                    size = size;
                    rectA3 = rect3;
                }
                ArrayList arrayList3 = arrayList2;
                rect = rectA2;
                Rect rect7 = rectA3;
                i11 = i20;
                p448w2.d dVar4 = dVar2;
                int i24 = size;
                d(view, rect, true);
                if (fVar.f30465g != 0 && !rect.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar.f30465g, layoutDirection);
                    int i25 = absoluteGravity & 112;
                    if (i25 == 48) {
                        rectA.top = Math.max(rectA.top, rect.bottom);
                    } else if (i25 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rect.top);
                    }
                    int i26 = absoluteGravity & 7;
                    if (i26 == 3) {
                        rectA.left = Math.max(rectA.left, rect.right);
                    } else if (i26 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rect.left);
                    }
                }
                if (fVar.f30466h != 0 && view.getVisibility() == 0) {
                    WeakHashMap<View, Q> weakHashMap4 = E.f82782a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        f fVar3 = (f) view.getLayoutParams();
                        c cVar2 = fVar3.f30459a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (cVar2 == null || !cVar2.e(rectA7, view)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA7.toShortString() + " | Bounds:" + rectA8.toShortString());
                        }
                        rectA8.setEmpty();
                        dVar4.b(rectA8);
                        if (rectA7.isEmpty()) {
                            rectA7.setEmpty();
                            dVar4.b(rectA7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar3.f30466h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i18 = (rectA7.top - ((ViewGroup.MarginLayoutParams) fVar3).topMargin) - fVar3.f30468j) >= (i19 = rectA.top)) {
                                z10 = false;
                            } else {
                                x(view, i19 - i18);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin) + fVar3.f30468j) < (i17 = rectA.bottom)) {
                                x(view, height - i17);
                                z10 = true;
                            }
                            if (!z10) {
                                x(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i15 = (rectA7.left - ((ViewGroup.MarginLayoutParams) fVar3).leftMargin) - fVar3.f30467i) >= (i16 = rectA.left)) {
                                z11 = false;
                            } else {
                                w(view, i16 - i15);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin) + fVar3.f30467i) < (i14 = rectA.right)) {
                                w(view, width - i14);
                                z11 = true;
                            }
                            if (!z11) {
                                w(view, 0);
                            }
                            rectA7.setEmpty();
                            dVar4.b(rectA7);
                        }
                    }
                }
                if (i10 != 2) {
                    rect2 = rect7;
                    rect2.set(((f) view.getLayoutParams()).f30474q);
                    if (rect2.equals(rect)) {
                        arrayList = arrayList3;
                        i12 = i24;
                    } else {
                        ((f) view.getLayoutParams()).f30474q.set(rect);
                    }
                } else {
                    rect2 = rect7;
                }
                int i27 = i11 + 1;
                i12 = i24;
                while (true) {
                    arrayList = arrayList3;
                    if (i27 >= i12) {
                        break;
                    }
                    View view2 = (View) arrayList.get(i27);
                    f fVar4 = (f) view2.getLayoutParams();
                    c cVar3 = fVar4.f30459a;
                    if (cVar3 == null || !cVar3.g(this, view2, view)) {
                        i13 = 1;
                    } else if (i10 == 0 && fVar4.f30473p) {
                        fVar4.f30473p = false;
                        i13 = 1;
                    } else {
                        if (i10 != 2) {
                            zI = cVar3.i(this, view2, view);
                        } else {
                            cVar3.j(this, view);
                            zI = true;
                        }
                        i13 = 1;
                        if (i10 == 1) {
                            fVar4.f30473p = zI;
                        }
                    }
                    i27 += i13;
                    arrayList3 = arrayList;
                }
            } else {
                int i28 = size;
                arrayList = arrayList2;
                i12 = i28;
                rect = rectA2;
                rect2 = rectA3;
                i11 = i20;
            }
            i20 = i11 + 1;
            ArrayList arrayList4 = arrayList;
            size = i12;
            arrayList2 = arrayList4;
            rectA3 = rect2;
            rectA2 = rect;
        }
    }

    public final void q(View view, int i10) {
        int i11;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f30469k;
        if (view2 == null && fVar.f30464f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        p448w2.d dVar = f30438c0;
        if (view2 != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            try {
                f(rectA, view2);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                g(i10, rectA, rectA2, fVar2, measuredWidth, measuredHeight);
                b(fVar2, rectA2, measuredWidth, measuredHeight);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                dVar.b(rectA);
                rectA2.setEmpty();
                dVar.b(rectA2);
            }
        }
        int i12 = fVar.f30463e;
        if (i12 < 0) {
            f fVar3 = (f) view.getLayoutParams();
            Rect rectA3 = a();
            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
            if (this.f30439H != null) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA3.left = this.f30439H.b() + rectA3.left;
                    rectA3.top = this.f30439H.d() + rectA3.top;
                    rectA3.right -= this.f30439H.c();
                    rectA3.bottom -= this.f30439H.a();
                }
            }
            Rect rectA4 = a();
            int i13 = fVar3.f30461c;
            if ((i13 & 7) == 0) {
                i13 |= 8388611;
            }
            if ((i13 & 112) == 0) {
                i13 |= 48;
            }
            Gravity.apply(i13, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA3, rectA4, i10);
            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
            rectA3.setEmpty();
            dVar.b(rectA3);
            rectA4.setEmpty();
            dVar.b(rectA4);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        int i14 = fVar4.f30461c;
        if (i14 == 0) {
            i14 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i10 == 1) {
            i12 = width - i12;
        }
        int[] iArr = this.f30453j;
        int i17 = 0;
        if (iArr != null && i12 >= 0 && i12 < iArr.length) {
            i11 = iArr[i12];
        } else {
            toString();
            i11 = 0;
        }
        int i18 = i11 - measuredWidth2;
        if (i15 == 1) {
            i18 += measuredWidth2 / 2;
        } else if (i15 == 5) {
            i18 += measuredWidth2;
        }
        if (i16 == 16) {
            i17 = measuredHeight2 / 2;
        } else if (i16 == 80) {
            i17 = measuredHeight2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, Math.min(i18, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, Math.min(i17, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final void r(int i10, int i11, int i12, View view) {
        measureChildWithMargins(view, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        c cVar = ((f) view.getLayoutParams()).f30459a;
        if (cVar == null || !cVar.r(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f30451g) {
            return;
        }
        if (this.f30454k == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                c cVar = ((f) childAt.getLayoutParams()).f30459a;
                if (cVar != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    cVar.l(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        v();
        this.f30451g = true;
    }

    public final boolean s(c cVar, View view, MotionEvent motionEvent, int i10) {
        if (i10 == 0) {
            return cVar.l(this, view, motionEvent);
        }
        if (i10 == 1) {
            return cVar.w(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f30442Q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f30441M;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f30441M = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f30441M.setState(getDrawableState());
                }
                Drawable drawable3 = this.f30441M;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f30441M.setVisible(getVisibility() == 0, false);
                this.f30441M.setCallback(this);
            }
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? getContext().getDrawable(i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f30441M;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f30441M.setVisible(z10, false);
    }

    public final boolean t(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f30447c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
        }
        i iVar = f30437b0;
        if (iVar != null) {
            Collections.sort(arrayList, iVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        int i12 = 0;
        boolean zS = false;
        boolean z12 = false;
        while (i12 < size) {
            View view = (View) arrayList.get(i12);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f30459a;
            if (!(zS || z12) || actionMasked == 0) {
                if (!z12 && !zS && cVar != null) {
                    zS = s(cVar, view, motionEvent, i10);
                    if (zS) {
                        this.f30454k = view;
                        if (actionMasked != 3 && actionMasked != 1) {
                            for (int i13 = 0; i13 < i12; i13++) {
                                View view2 = (View) arrayList.get(i13);
                                c cVar2 = ((f) view2.getLayoutParams()).f30459a;
                                if (cVar2 != null) {
                                    if (motionEventObtain == null) {
                                        motionEventObtain = MotionEvent.obtain(motionEvent);
                                        motionEventObtain.setAction(3);
                                    }
                                    s(cVar2, view2, motionEventObtain, i10);
                                }
                            }
                        }
                    }
                }
                c cVar3 = fVar.f30459a;
                if (cVar3 == null) {
                    fVar.f30470m = false;
                }
                boolean z13 = fVar.f30470m;
                if (z13) {
                    z11 = true;
                } else {
                    z11 = (cVar3 != null && cVar3.f(view) > 0.0f) | z13;
                    fVar.f30470m = z11;
                }
                z10 = z11 && !z13;
                if (z11 && !z10) {
                    break;
                }
            } else {
                if (cVar != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    s(cVar, view, motionEventObtain, i10);
                }
                z10 = z12;
            }
            i12++;
            z12 = z10;
        }
        arrayList.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zS;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:40:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void u() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.u():void");
    }

    public final void v() {
        View view = this.f30454k;
        if (view != null) {
            c cVar = ((f) view.getLayoutParams()).f30459a;
            if (cVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                cVar.w(this, this.f30454k, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f30454k = null;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((f) getChildAt(i10).getLayoutParams()).f30470m = false;
        }
        this.f30451g = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f30441M;
    }

    public final void y() {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (!getFitsSystemWindows()) {
            E.d.m(this, null);
            return;
        }
        if (this.f30443T == null) {
            this.f30443T = new a();
        }
        E.d.m(this, this.f30443T);
        setSystemUiVisibility(CFTypes.kCFStringEncodingWindowsLatin1);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i10);
        this.f30445a = new ArrayList();
        this.f30446b = new p174i2.a();
        this.f30447c = new ArrayList();
        this.f30449e = new int[2];
        this.f30450f = new int[2];
        this.f30444U = new C6772p();
        int[] iArr = p155h2.a.f59034a;
        if (i10 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i10 == 0) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            coordinatorLayout = this;
            context2 = context;
            E.i.b(coordinatorLayout, context2, iArr, attributeSet, typedArray, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            E.i.b(coordinatorLayout, context2, iArr, attributeSet, typedArray, i10, 0);
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f30453j = intArray;
            float f10 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr2 = coordinatorLayout.f30453j;
                iArr2[i11] = (int) (iArr2[i11] * f10);
            }
        }
        coordinatorLayout.f30441M = typedArray.getDrawable(1);
        typedArray.recycle();
        coordinatorLayout.y();
        super.setOnHierarchyChangeListener(coordinatorLayout.new e());
        WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
        if (coordinatorLayout.getImportantForAccessibility() == 0) {
            coordinatorLayout.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f30459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f30460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30463e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f30464f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30465g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30466h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30467i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30468j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f30469k;
        public View l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f30470m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f30471n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f30472o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f30473p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Rect f30474q;

        public f() {
            super(-2, -2);
            this.f30460b = false;
            this.f30461c = 0;
            this.f30462d = 0;
            this.f30463e = -1;
            this.f30464f = -1;
            this.f30465g = 0;
            this.f30466h = 0;
            this.f30474q = new Rect();
        }

        public final boolean a(int i10) {
            if (i10 == 0) {
                return this.f30471n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f30472o;
        }

        public final void b(c cVar) {
            c cVar2 = this.f30459a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.k();
                }
                this.f30459a = cVar;
                this.f30460b = true;
                if (cVar != null) {
                    cVar.h(this);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Context context, AttributeSet attributeSet) {
            c cVarNewInstance;
            super(context, attributeSet);
            this.f30460b = false;
            this.f30461c = 0;
            this.f30462d = 0;
            this.f30463e = -1;
            this.f30464f = -1;
            this.f30465g = 0;
            this.f30466h = 0;
            this.f30474q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p155h2.a.f59035b);
            this.f30461c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f30464f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.f30462d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f30463e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.f30465g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f30466h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f30460b = zHasValue;
            if (zHasValue) {
                String string = typedArrayObtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f30434V;
                if (TextUtils.isEmpty(string)) {
                    cVarNewInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f30434V;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.f30436a0;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f30435W);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        cVarNewInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e10) {
                        throw new RuntimeException(A.b.e("Could not inflate Behavior subclass ", string), e10);
                    }
                }
                this.f30459a = cVarNewInstance;
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f30459a;
            if (cVar != null) {
                cVar.h(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f30460b = false;
            this.f30461c = 0;
            this.f30462d = 0;
            this.f30463e = -1;
            this.f30464f = -1;
            this.f30465g = 0;
            this.f30466h = 0;
            this.f30474q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f30460b = false;
            this.f30461c = 0;
            this.f30462d = 0;
            this.f30463e = -1;
            this.f30464f = -1;
            this.f30465g = 0;
            this.f30466h = 0;
            this.f30474q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30460b = false;
            this.f30461c = 0;
            this.f30462d = 0;
            this.f30463e = -1;
            this.f30464f = -1;
            this.f30465g = 0;
            this.f30466h = 0;
            this.f30474q = new Rect();
        }
    }
}
