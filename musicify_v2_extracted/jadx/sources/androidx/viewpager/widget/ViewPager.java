package androidx.viewpager.widget;

import G8.m;
import I3.C1283d;
import J3.C1330c;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.K;
import com.google.android.exoplayer2.C;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.WeakHashMap;
import p468x2.C6757a;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final int[] f33888B0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final a f33889C0 = new a();

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final b f33890D0 = new b();

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f33891A0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Drawable f33892H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f33893L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f33894M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f33895Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f33896T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f33897U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f33898V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f33899W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33900a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f33901a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<f> f33902b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f33903b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f33904c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f33905c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f33906d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f33907d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p491y5.a f33908e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f33909e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33910f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f33911f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33912g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f33913g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Parcelable f33914h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f33915h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f33916i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ClassLoader f33917j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f33918j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Scroller f33919k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f33920k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f33921l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public VelocityTracker f33922m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f33923n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f33924o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f33925p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f33926q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public EdgeEffect f33927r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public EdgeEffect f33928s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f33929t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f33930u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f33931v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ArrayList f33932w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k f33933x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public j f33934x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33935y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ArrayList f33936y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final c f33937z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Comparator<f> {
        @Override // java.util.Comparator
        public final int compare(f fVar, f fVar2) {
            return fVar.f33942b - fVar2.f33942b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager viewPager = ViewPager.this;
            viewPager.setScrollState(0);
            viewPager.r();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f33939a = new Rect();

        public d() {
        }

        @Override // p468x2.InterfaceC6773q
        public final V f(View view, V v9) {
            V vG = E.g(view, v9);
            if (vG.f82818a.o()) {
                return vG;
            }
            int iB = vG.b();
            Rect rect = this.f33939a;
            rect.left = iB;
            rect.top = vG.d();
            rect.right = vG.c();
            rect.bottom = vG.a();
            ViewPager viewPager = ViewPager.this;
            int childCount = viewPager.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                V vC = E.c(viewPager.getChildAt(i10), vG);
                rect.left = Math.min(vC.b(), rect.left);
                rect.top = Math.min(vC.d(), rect.top);
                rect.right = Math.min(vC.c(), rect.right);
                rect.bottom = Math.min(vC.a(), rect.bottom);
            }
            return vG.f(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f33941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f33944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f33945e;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f33948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33949d;

        public g() {
            super(-1, -1);
            this.f33948c = 0.0f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends C6757a {
        public h() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // p468x2.C6757a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            boolean z10;
            p491y5.a aVar;
            super.c(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            p491y5.a aVar2 = viewPager.f33908e;
            if (aVar2 != null) {
                z10 = aVar2.c() > 1;
            }
            accessibilityEvent.setScrollable(z10);
            if (accessibilityEvent.getEventType() != 4096 || (aVar = viewPager.f33908e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.c());
            accessibilityEvent.setFromIndex(viewPager.f33910f);
            accessibilityEvent.setToIndex(viewPager.f33910f);
        }

        @Override // p468x2.C6757a
        public final void d(View view, p488y2.j jVar) {
            this.f82839a.onInitializeAccessibilityNodeInfo(view, jVar.f84798a);
            jVar.h(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            p491y5.a aVar = viewPager.f33908e;
            jVar.k(aVar != null && aVar.c() > 1);
            if (viewPager.canScrollHorizontally(1)) {
                jVar.a(4096);
            }
            if (viewPager.canScrollHorizontally(-1)) {
                jVar.a(C.ROLE_FLAG_EASY_TO_READ);
            }
        }

        @Override // p468x2.C6757a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (super.g(view, i10, bundle)) {
                return true;
            }
            ViewPager viewPager = ViewPager.this;
            if (i10 == 4096) {
                if (!viewPager.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager.setCurrentItem(viewPager.f33910f + 1);
                return true;
            }
            if (i10 != 8192 || !viewPager.canScrollHorizontally(-1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.f33910f - 1);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        void a(ViewPager viewPager, p491y5.a aVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface j {
        void a(float f10, int i10, int i11);

        void b(int i10);

        void c(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k extends DataSetObserver {
        public k() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ViewPager.this.f();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ViewPager.this.f();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends G2.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Parcelable f33953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ClassLoader f33954e;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Parcelable.ClassLoaderCreator<l> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new l[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new l(parcel, null);
            }
        }

        public l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? l.class.getClassLoader() : classLoader;
            this.f33952c = parcel.readInt();
            this.f33953d = parcel.readParcelable(classLoader);
            this.f33954e = classLoader;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return m.b(this.f33952c, "}", sb2);
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f33952c);
            parcel.writeParcelable(this.f33953d, i10);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f33902b = new ArrayList<>();
        this.f33904c = new f();
        this.f33906d = new Rect();
        this.f33912g = -1;
        this.f33914h = null;
        this.f33917j = null;
        this.f33895Q = -3.4028235E38f;
        this.f33896T = Float.MAX_VALUE;
        this.f33903b0 = 1;
        this.f33921l0 = -1;
        this.f33929t0 = true;
        this.f33937z0 = new c();
        this.f33891A0 = 0;
        l();
    }

    public static boolean d(int i10, int i11, int i12, View view, boolean z10) {
        int i13;
        if (!(view instanceof ViewGroup)) {
            return z10 ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i14 = i11 + scrollX;
            if (i14 < childAt.getLeft() || i14 >= childAt.getRight() || (i13 = i12 + scrollY) < childAt.getTop() || i13 >= childAt.getBottom() || !d(i10, i14 - childAt.getLeft(), i13 - childAt.getTop(), childAt, true)) {
            }
        }
        if (z10 || !view.canScrollHorizontally(-i10)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f33899W != z10) {
            this.f33899W = z10;
        }
    }

    public final f a(int i10, int i11) {
        f fVar = new f();
        fVar.f33942b = i10;
        fVar.f33941a = this.f33908e.f(this, i10);
        this.f33908e.getClass();
        fVar.f33944d = 1.0f;
        ArrayList<f> arrayList = this.f33902b;
        if (i11 < 0 || i11 >= arrayList.size()) {
            arrayList.add(fVar);
            return fVar;
        }
        arrayList.add(i11, fVar);
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        f fVarI;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (fVarI = i(childAt)) != null && fVarI.f33942b == this.f33910f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        f fVarI;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarI = i(childAt)) != null && fVarI.f33942b == this.f33910f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new g();
        }
        g gVar = (g) layoutParams;
        boolean z10 = gVar.f33946a | (view.getClass().getAnnotation(e.class) != null);
        gVar.f33946a = z10;
        if (!this.f33898V) {
            super.addView(view, i10, layoutParams);
        } else {
            if (z10) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f33949d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    public final void b(j jVar) {
        if (this.f33932w0 == null) {
            this.f33932w0 = new ArrayList();
        }
        this.f33932w0.add(jVar);
    }

    public final boolean c(int i10) {
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        parent2.getClass();
                    }
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        boolean zO = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f33906d;
            if (i10 == 17) {
                int i11 = h(rect, viewFindNextFocus).left;
                int i12 = h(rect, viewFindFocus).left;
                if (viewFindFocus == null || i11 < i12) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                    zO = zRequestFocus;
                } else {
                    int i13 = this.f33910f;
                    if (i13 > 0) {
                        w(i13 - 1, true);
                        zO = true;
                    }
                }
            } else if (i10 == 66) {
                zRequestFocus = (viewFindFocus == null || h(rect, viewFindNextFocus).left > h(rect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : o();
                zO = zRequestFocus;
            }
        } else if (i10 == 17 || i10 == 1) {
            int i14 = this.f33910f;
            if (i14 > 0) {
                w(i14 - 1, true);
                zO = true;
            }
        } else if (i10 == 66 || i10 == 2) {
            zO = o();
        }
        if (zO) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return zO;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        if (this.f33908e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f33895Q));
        }
        return i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.f33896T));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.l = true;
        if (this.f33919k.isFinished() || !this.f33919k.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f33919k.getCurrX();
        int currY = this.f33919k.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!p(currX)) {
                this.f33919k.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zC;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zC = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode == 22) {
                        zC = keyEvent.hasModifiers(2) ? o() : c(66);
                    } else if (keyCode != 61) {
                        zC = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zC = c(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zC = c(1);
                    } else {
                        zC = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    int i10 = this.f33910f;
                    if (i10 > 0) {
                        w(i10 - 1, true);
                        zC = true;
                    } else {
                        zC = false;
                    }
                } else {
                    zC = c(17);
                }
            }
            if (!zC) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarI;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarI = i(childAt)) != null && fVarI.f33942b == this.f33910f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        p491y5.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f33908e) != null && aVar.c() > 1)) {
            if (!this.f33927r0.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f33895Q * width);
                this.f33927r0.setSize(height, width);
                zDraw = this.f33927r0.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f33928s0.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f33896T + 1.0f)) * width2);
                this.f33928s0.setSize(height2, width2);
                zDraw |= this.f33928s0.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f33927r0.finish();
            this.f33928s0.finish();
        }
        if (zDraw) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f33892H;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e(boolean z10) {
        boolean z11 = this.f33891A0 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f33919k.isFinished()) {
                this.f33919k.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f33919k.getCurrX();
                int currY = this.f33919k.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        p(currX);
                    }
                }
            }
        }
        this.f33901a0 = false;
        int i10 = 0;
        while (true) {
            ArrayList<f> arrayList = this.f33902b;
            if (i10 >= arrayList.size()) {
                break;
            }
            f fVar = arrayList.get(i10);
            if (fVar.f33943c) {
                fVar.f33943c = false;
                z11 = true;
            }
            i10++;
        }
        if (z11) {
            c cVar = this.f33937z0;
            if (!z10) {
                cVar.run();
            } else {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                postOnAnimation(cVar);
            }
        }
    }

    public final void f() {
        int iC = this.f33908e.c();
        this.f33900a = iC;
        ArrayList<f> arrayList = this.f33902b;
        boolean z10 = arrayList.size() < (this.f33903b0 * 2) + 1 && arrayList.size() < iC;
        int iMax = this.f33910f;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < arrayList.size()) {
            f fVar = arrayList.get(i10);
            int iD = this.f33908e.d(fVar.f33941a);
            if (iD != -1) {
                if (iD == -2) {
                    arrayList.remove(i10);
                    i10--;
                    if (!z11) {
                        this.f33908e.k(this);
                        z11 = true;
                    }
                    this.f33908e.a(fVar.f33942b, fVar.f33941a);
                    int i11 = this.f33910f;
                    if (i11 == fVar.f33942b) {
                        iMax = Math.max(0, Math.min(i11, iC - 1));
                    }
                } else {
                    int i12 = fVar.f33942b;
                    if (i12 != iD) {
                        if (i12 == this.f33910f) {
                            iMax = iD;
                        }
                        fVar.f33942b = iD;
                    }
                }
                z10 = true;
            }
            i10++;
        }
        if (z11) {
            this.f33908e.b();
        }
        Collections.sort(arrayList, f33889C0);
        if (z10) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                g gVar = (g) getChildAt(i13).getLayoutParams();
                if (!gVar.f33946a) {
                    gVar.f33948c = 0.0f;
                }
            }
            x(iMax, 0, false, true);
            requestLayout();
        }
    }

    public final void g(int i10) {
        j jVar = this.f33934x0;
        if (jVar != null) {
            jVar.c(i10);
        }
        ArrayList arrayList = this.f33932w0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = (j) this.f33932w0.get(i11);
                if (jVar2 != null) {
                    jVar2.c(i10);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new g();
    }

    public p491y5.a getAdapter() {
        return this.f33908e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f33910f;
    }

    public int getOffscreenPageLimit() {
        return this.f33903b0;
    }

    public int getPageMargin() {
        return this.f33935y;
    }

    public final Rect h(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final f i(View view) {
        int i10 = 0;
        while (true) {
            ArrayList<f> arrayList = this.f33902b;
            if (i10 >= arrayList.size()) {
                return null;
            }
            f fVar = arrayList.get(i10);
            if (this.f33908e.g(view, fVar.f33941a)) {
                return fVar;
            }
            i10++;
        }
    }

    public final f j() {
        f fVar;
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.f33935y / clientWidth : 0.0f;
        int i11 = 0;
        boolean z10 = true;
        f fVar2 = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (true) {
            ArrayList<f> arrayList = this.f33902b;
            if (i11 >= arrayList.size()) {
                break;
            }
            f fVar3 = arrayList.get(i11);
            if (z10 || fVar3.f33942b == (i10 = i12 + 1)) {
                fVar = fVar3;
            } else {
                float f13 = f10 + f12 + f11;
                f fVar4 = this.f33904c;
                fVar4.f33945e = f13;
                fVar4.f33942b = i10;
                this.f33908e.getClass();
                fVar4.f33944d = 1.0f;
                i11--;
                fVar = fVar4;
            }
            f10 = fVar.f33945e;
            float f14 = fVar.f33944d + f10 + f11;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f14 || i11 == arrayList.size() - 1) {
                return fVar;
            }
            int i13 = fVar.f33942b;
            float f15 = fVar.f33944d;
            i11++;
            f fVar5 = fVar;
            i12 = i13;
            f12 = f15;
            fVar2 = fVar5;
            z10 = false;
        }
        return fVar2;
    }

    public final f k(int i10) {
        int i11 = 0;
        while (true) {
            ArrayList<f> arrayList = this.f33902b;
            if (i11 >= arrayList.size()) {
                return null;
            }
            f fVar = arrayList.get(i11);
            if (fVar.f33942b == i10) {
                return fVar;
            }
            i11++;
        }
    }

    public final void l() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f33919k = new Scroller(context, f33890D0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f33913g0 = viewConfiguration.getScaledPagingTouchSlop();
        this.f33923n0 = (int) (400.0f * f10);
        this.f33924o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f33927r0 = new EdgeEffect(context);
        this.f33928s0 = new EdgeEffect(context);
        this.f33925p0 = (int) (25.0f * f10);
        this.f33926q0 = (int) (2.0f * f10);
        this.f33909e0 = (int) (f10 * 16.0f);
        E.k(this, new h());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        E.d.m(this, new d());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public final void m(float f10, int i10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.f33931v0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f33946a) {
                    int i13 = gVar.f33947b & 7;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    width = paddingLeft;
                    paddingLeft = i14;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j jVar = this.f33934x0;
        if (jVar != null) {
            jVar.a(f10, i10, i11);
        }
        ArrayList arrayList = this.f33932w0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                j jVar2 = (j) this.f33932w0.get(i15);
                if (jVar2 != null) {
                    jVar2.a(f10, i10, i11);
                }
            }
        }
        this.f33930u0 = true;
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f33921l0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f33915h0 = motionEvent.getX(i10);
            this.f33921l0 = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f33922m0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o() {
        p491y5.a aVar = this.f33908e;
        if (aVar == null || this.f33910f >= aVar.c() - 1) {
            return false;
        }
        w(this.f33910f + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33929t0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f33937z0);
        Scroller scroller = this.f33919k;
        if (scroller != null && !scroller.isFinished()) {
            this.f33919k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        float f10;
        super.onDraw(canvas);
        if (this.f33935y <= 0 || this.f33892H == null) {
            return;
        }
        ArrayList<f> arrayList = this.f33902b;
        if (arrayList.size() <= 0 || this.f33908e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f11 = width;
        float f12 = this.f33935y / f11;
        int i11 = 0;
        f fVar = arrayList.get(0);
        float f13 = fVar.f33945e;
        int size = arrayList.size();
        int i12 = fVar.f33942b;
        int i13 = arrayList.get(size - 1).f33942b;
        while (i12 < i13) {
            while (true) {
                i10 = fVar.f33942b;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                fVar = arrayList.get(i11);
            }
            if (i12 == i10) {
                float f14 = fVar.f33945e;
                float f15 = fVar.f33944d;
                f10 = (f14 + f15) * f11;
                f13 = f14 + f15 + f12;
            } else {
                this.f33908e.getClass();
                f10 = (f13 + 1.0f) * f11;
                f13 = 1.0f + f12 + f13;
            }
            if (this.f33935y + f10 > scrollX) {
                this.f33892H.setBounds(Math.round(f10), this.f33893L, Math.round(this.f33935y + f10), this.f33894M);
                this.f33892H.draw(canvas);
            }
            if (f10 > scrollX + width) {
                return;
            }
            i12++;
            arrayList = arrayList;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            u();
            return false;
        }
        if (action != 0) {
            if (this.f33905c0) {
                return true;
            }
            if (this.f33907d0) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.f33918j0 = x10;
            this.f33915h0 = x10;
            float y10 = motionEvent.getY();
            this.f33920k0 = y10;
            this.f33916i0 = y10;
            this.f33921l0 = motionEvent.getPointerId(0);
            this.f33907d0 = false;
            this.l = true;
            this.f33919k.computeScrollOffset();
            if (this.f33891A0 != 2 || Math.abs(this.f33919k.getFinalX() - this.f33919k.getCurrX()) <= this.f33926q0) {
                e(false);
                this.f33905c0 = false;
            } else {
                this.f33919k.abortAnimation();
                this.f33901a0 = false;
                r();
                this.f33905c0 = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.f33921l0;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float f10 = x11 - this.f33915h0;
                float fAbs = Math.abs(f10);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.f33920k0);
                if (f10 != 0.0f) {
                    float f11 = this.f33915h0;
                    if ((f11 >= this.f33911f0 || f10 <= 0.0f) && ((f11 <= getWidth() - this.f33911f0 || f10 >= 0.0f) && d((int) f10, (int) x11, (int) y11, this, false))) {
                        this.f33915h0 = x11;
                        this.f33916i0 = y11;
                        this.f33907d0 = true;
                        return false;
                    }
                }
                float f12 = this.f33913g0;
                if (fAbs > f12 && fAbs * 0.5f > fAbs2) {
                    this.f33905c0 = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f13 = this.f33918j0;
                    float f14 = this.f33913g0;
                    this.f33915h0 = f10 > 0.0f ? f13 + f14 : f13 - f14;
                    this.f33916i0 = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f12) {
                    this.f33907d0 = true;
                }
                if (this.f33905c0 && q(x11)) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            n(motionEvent);
        }
        if (this.f33922m0 == null) {
            this.f33922m0 = VelocityTracker.obtain();
        }
        this.f33922m0.addMovement(motionEvent);
        return this.f33905c0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        f fVarI;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f33946a) {
                    int i18 = gVar.f33947b;
                    int i19 = i18 & 7;
                    int i20 = i18 & 112;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i19 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i14 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i20 != 16) {
                            if (i20 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i20 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i21 = paddingLeft + scrollX;
                            childAt.layout(i21, paddingTop, childAt.getMeasuredWidth() + i21, childAt.getMeasuredHeight() + paddingTop);
                            i16++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i22 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i22;
                        int i23 = paddingLeft + scrollX;
                        childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, childAt.getMeasuredHeight() + paddingTop);
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i14 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i24 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i24;
                    if (i20 != 16) {
                        if (i20 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i20 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i25 = paddingLeft + scrollX;
                        childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, childAt.getMeasuredHeight() + paddingTop);
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i26 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i26;
                    int i27 = paddingLeft + scrollX;
                    childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, childAt.getMeasuredHeight() + paddingTop);
                    i16++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i28 = (i14 - paddingLeft) - paddingRight;
        for (int i29 = 0; i29 < childCount; i29++) {
            View childAt2 = getChildAt(i29);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.f33946a && (fVarI = i(childAt2)) != null) {
                    float f10 = i28;
                    int i30 = ((int) (fVarI.f33945e * f10)) + paddingLeft;
                    if (gVar2.f33949d) {
                        gVar2.f33949d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * gVar2.f33948c), C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, C.BUFFER_FLAG_ENCRYPTED));
                    }
                    childAt2.layout(i30, paddingTop, childAt2.getMeasuredWidth() + i30, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f33893L = paddingTop;
        this.f33894M = i15 - paddingBottom;
        this.f33931v0 = i16;
        if (this.f33929t0) {
            z11 = false;
            v(this.f33910f, 0, false, false);
        } else {
            z11 = false;
        }
        this.f33929t0 = z11;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        g gVar;
        g gVar2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.f33911f0 = Math.min(measuredWidth / 10, this.f33909e0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = C.BUFFER_FLAG_ENCRYPTED;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f33946a) {
                int i15 = gVar2.f33947b;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                boolean z11 = i17 == 48 || i17 == 80;
                if (i16 != 3 && i16 != 5) {
                    z10 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z11) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i20 == -2) {
                    i20 = measuredHeight;
                    i14 = i12;
                } else if (i20 == -1) {
                    i20 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, C.BUFFER_FLAG_ENCRYPTED);
        this.f33897U = View.MeasureSpec.makeMeasureSpec(measuredHeight, C.BUFFER_FLAG_ENCRYPTED);
        this.f33898V = true;
        r();
        this.f33898V = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f33946a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f33948c), C.BUFFER_FLAG_ENCRYPTED), this.f33897U);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        f fVarI;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (fVarI = i(childAt)) != null && fVarI.f33942b == this.f33910f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.f4542a);
        p491y5.a aVar = this.f33908e;
        ClassLoader classLoader = lVar.f33954e;
        if (aVar != null) {
            aVar.h(lVar.f33953d, classLoader);
            x(lVar.f33952c, 0, false, true);
        } else {
            this.f33912g = lVar.f33952c;
            this.f33914h = lVar.f33953d;
            this.f33917j = classLoader;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f33952c = this.f33910f;
        p491y5.a aVar = this.f33908e;
        if (aVar != null) {
            lVar.f33953d = aVar.i();
        }
        return lVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f33935y;
            t(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p491y5.a aVar;
        boolean zU = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f33908e) == null || aVar.c() == 0) {
            return false;
        }
        if (this.f33922m0 == null) {
            this.f33922m0 = VelocityTracker.obtain();
        }
        this.f33922m0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f33919k.abortAnimation();
            this.f33901a0 = false;
            r();
            float x10 = motionEvent.getX();
            this.f33918j0 = x10;
            this.f33915h0 = x10;
            float y10 = motionEvent.getY();
            this.f33920k0 = y10;
            this.f33916i0 = y10;
            this.f33921l0 = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f33915h0 = motionEvent.getX(actionIndex);
                        this.f33921l0 = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        n(motionEvent);
                        this.f33915h0 = motionEvent.getX(motionEvent.findPointerIndex(this.f33921l0));
                    }
                } else if (this.f33905c0) {
                    v(this.f33910f, 0, true, false);
                    zU = u();
                }
            } else if (!this.f33905c0) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f33921l0);
                if (iFindPointerIndex == -1) {
                    zU = u();
                } else {
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x11 - this.f33915h0);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y11 - this.f33916i0);
                    if (fAbs > this.f33913g0 && fAbs > fAbs2) {
                        this.f33905c0 = true;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        float f10 = this.f33918j0;
                        this.f33915h0 = x11 - f10 > 0.0f ? f10 + this.f33913g0 : f10 - this.f33913g0;
                        this.f33916i0 = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f33905c0) {
                        zU = q(motionEvent.getX(motionEvent.findPointerIndex(this.f33921l0)));
                    }
                }
            } else if (this.f33905c0) {
                zU = q(motionEvent.getX(motionEvent.findPointerIndex(this.f33921l0)));
            }
        } else if (this.f33905c0) {
            VelocityTracker velocityTracker = this.f33922m0;
            velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, this.f33924o0);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f33921l0);
            this.f33901a0 = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            f fVarJ = j();
            float f11 = clientWidth;
            float f12 = this.f33935y / f11;
            int iMax = fVarJ.f33942b;
            float f13 = ((scrollX / f11) - fVarJ.f33945e) / (fVarJ.f33944d + f12);
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.f33921l0)) - this.f33918j0)) <= this.f33925p0 || Math.abs(xVelocity) <= this.f33923n0) {
                iMax += (int) (f13 + (iMax >= this.f33910f ? 0.4f : 0.6f));
            } else if (xVelocity <= 0) {
                iMax++;
            }
            ArrayList<f> arrayList = this.f33902b;
            if (arrayList.size() > 0) {
                iMax = Math.max(arrayList.get(0).f33942b, Math.min(iMax, ((f) C1330c.b(1, arrayList)).f33942b));
            }
            x(iMax, xVelocity, true, true);
            zU = u();
        }
        if (zU) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    public final boolean p(int i10) {
        if (this.f33902b.size() == 0) {
            if (!this.f33929t0) {
                this.f33930u0 = false;
                m(0.0f, 0, 0);
                if (!this.f33930u0) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        f fVarJ = j();
        int clientWidth = getClientWidth();
        int i11 = this.f33935y;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = fVarJ.f33942b;
        float f11 = ((i10 / f10) - fVarJ.f33945e) / (fVarJ.f33944d + (i11 / f10));
        this.f33930u0 = false;
        m(f11, i13, (int) (i12 * f11));
        if (this.f33930u0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final boolean q(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.f33915h0 - f10;
        this.f33915h0 = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f33895Q * clientWidth;
        float f13 = this.f33896T * clientWidth;
        ArrayList<f> arrayList = this.f33902b;
        boolean z12 = false;
        f fVar = arrayList.get(0);
        f fVar2 = (f) C1330c.b(1, arrayList);
        if (fVar.f33942b != 0) {
            f12 = fVar.f33945e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (fVar2.f33942b != this.f33908e.c() - 1) {
            f13 = fVar2.f33945e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.f33927r0.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.f33928s0.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.f33915h0 = (scrollX - i10) + this.f33915h0;
        scrollTo(i10, getScrollY());
        p(i10);
        return z12;
    }

    public final void r() {
        s(this.f33910f);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f33898V) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c3 A[PHI: r7 r11 r15
      0x00c3: PHI (r7v16 int) = (r7v15 int), (r7v5 int), (r7v19 int) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r11v32 int) = (r11v1 int), (r11v31 int), (r11v35 int) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r15v6 float) = (r15v4 float), (r15v5 float), (r15v3 float) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0145 A[PHI: r3 r12
      0x0145: PHI (r3v20 float) = (r3v18 float), (r3v19 float), (r3v17 float) binds: [B:96:0x016c, B:93:0x0156, B:86:0x013c] A[DONT_GENERATE, DONT_INLINE]
      0x0145: PHI (r12v25 int) = (r12v23 int), (r12v24 int), (r12v22 int) binds: [B:96:0x016c, B:93:0x0156, B:86:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    public final void s(int i10) {
        f fVarK;
        String hexString;
        ArrayList<f> arrayList;
        f fVarA;
        float f10;
        f fVarI;
        f fVarI2;
        int i11;
        int i12;
        f fVar;
        f fVar2;
        f fVar3;
        int i13 = this.f33910f;
        if (i13 != i10) {
            fVarK = k(i13);
            this.f33910f = i10;
        } else {
            fVarK = null;
        }
        if (this.f33908e == null || this.f33901a0 || getWindowToken() == null) {
            return;
        }
        this.f33908e.k(this);
        int i14 = this.f33903b0;
        int iMax = Math.max(0, this.f33910f - i14);
        int iC = this.f33908e.c();
        int iMin = Math.min(iC - 1, this.f33910f + i14);
        if (iC != this.f33900a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb2 = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            C1283d.f(sb2, this.f33900a, ", found: ", iC, " Pager id: ");
            sb2.append(hexString);
            sb2.append(" Pager class: ");
            sb2.append(getClass());
            sb2.append(" Problematic adapter: ");
            sb2.append(this.f33908e.getClass());
            throw new IllegalStateException(sb2.toString());
        }
        int i15 = 0;
        while (true) {
            arrayList = this.f33902b;
            if (i15 < arrayList.size()) {
                fVarA = arrayList.get(i15);
                int i16 = fVarA.f33942b;
                int i17 = this.f33910f;
                if (i16 >= i17) {
                    if (i16 != i17) {
                        break;
                    } else {
                        break;
                    }
                }
                i15++;
            }
            fVarA = null;
            break;
        }
        if (fVarA == null && iC > 0) {
            fVarA = a(this.f33910f, i15);
        }
        if (fVarA != null) {
            int i18 = i15 - 1;
            f fVar4 = i18 >= 0 ? arrayList.get(i18) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - fVarA.f33944d);
            float f11 = 0.0f;
            for (int i19 = this.f33910f - 1; i19 >= 0; i19--) {
                if (f11 < paddingLeft || i19 >= iMax) {
                    if (fVar4 == null || i19 != fVar4.f33942b) {
                        f11 += a(i19, i18 + 1).f33944d;
                        i15++;
                        if (i18 >= 0) {
                            fVar3 = arrayList.get(i18);
                        } else {
                            fVar3 = null;
                        }
                    } else {
                        f11 += fVar4.f33944d;
                        i18--;
                        if (i18 >= 0) {
                            fVar3 = arrayList.get(i18);
                        } else {
                            fVar3 = null;
                        }
                    }
                    fVar4 = fVar3;
                } else {
                    if (fVar4 == null) {
                        break;
                    }
                    if (i19 == fVar4.f33942b && !fVar4.f33943c) {
                        arrayList.remove(i18);
                        this.f33908e.a(i19, fVar4.f33941a);
                        i18--;
                        i15--;
                        if (i18 >= 0) {
                            fVar3 = arrayList.get(i18);
                        } else {
                            fVar3 = null;
                        }
                        fVar4 = fVar3;
                    }
                }
            }
            f10 = 0.0f;
            float f12 = fVarA.f33944d;
            int i20 = i15 + 1;
            if (f12 < 2.0f) {
                f fVar5 = i20 < arrayList.size() ? arrayList.get(i20) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i21 = i20;
                for (int i22 = this.f33910f + 1; i22 < iC; i22++) {
                    if (f12 >= paddingRight && i22 > iMin) {
                        if (fVar5 == null) {
                            break;
                        }
                        if (i22 == fVar5.f33942b && !fVar5.f33943c) {
                            arrayList.remove(i21);
                            this.f33908e.a(i22, fVar5.f33941a);
                            if (i21 < arrayList.size()) {
                                fVar5 = arrayList.get(i21);
                            } else {
                                fVar5 = null;
                            }
                        }
                    } else if (fVar5 == null || i22 != fVar5.f33942b) {
                        f fVarA2 = a(i22, i21);
                        i21++;
                        f12 += fVarA2.f33944d;
                        if (i21 < arrayList.size()) {
                            fVar5 = arrayList.get(i21);
                        } else {
                            fVar5 = null;
                        }
                    } else {
                        f12 += fVar5.f33944d;
                        i21++;
                        if (i21 < arrayList.size()) {
                            fVar5 = arrayList.get(i21);
                        } else {
                            fVar5 = null;
                        }
                    }
                }
            }
            int iC2 = this.f33908e.c();
            int clientWidth2 = getClientWidth();
            float f13 = clientWidth2 > 0 ? this.f33935y / clientWidth2 : 0.0f;
            if (fVarK != null) {
                int i23 = fVarK.f33942b;
                int i24 = fVarA.f33942b;
                if (i23 < i24) {
                    float f14 = fVarK.f33945e + fVarK.f33944d + f13;
                    int i25 = i23 + 1;
                    int i26 = 0;
                    while (i25 <= fVarA.f33942b && i26 < arrayList.size()) {
                        f fVar6 = arrayList.get(i26);
                        while (true) {
                            fVar2 = fVar6;
                            if (i25 <= fVar2.f33942b || i26 >= arrayList.size() - 1) {
                                break;
                            }
                            i26++;
                            fVar6 = arrayList.get(i26);
                        }
                        while (i25 < fVar2.f33942b) {
                            this.f33908e.getClass();
                            f14 += 1.0f + f13;
                            i25++;
                        }
                        fVar2.f33945e = f14;
                        f14 += fVar2.f33944d + f13;
                        i25++;
                    }
                } else if (i23 > i24) {
                    int size = arrayList.size() - 1;
                    float f15 = fVarK.f33945e;
                    while (true) {
                        i23--;
                        if (i23 < fVarA.f33942b || size < 0) {
                            break;
                        }
                        f fVar7 = arrayList.get(size);
                        while (true) {
                            fVar = fVar7;
                            if (i23 >= fVar.f33942b || size <= 0) {
                                break;
                            }
                            size--;
                            fVar7 = arrayList.get(size);
                        }
                        while (i23 > fVar.f33942b) {
                            this.f33908e.getClass();
                            f15 -= 1.0f + f13;
                            i23--;
                        }
                        f15 -= fVar.f33944d + f13;
                        fVar.f33945e = f15;
                    }
                }
            }
            int size2 = arrayList.size();
            float f16 = fVarA.f33945e;
            int i27 = fVarA.f33942b;
            int i28 = i27 - 1;
            this.f33895Q = i27 == 0 ? f16 : -3.4028235E38f;
            int i29 = iC2 - 1;
            this.f33896T = i27 == i29 ? (fVarA.f33944d + f16) - 1.0f : Float.MAX_VALUE;
            int i30 = i15 - 1;
            while (i30 >= 0) {
                f fVar8 = arrayList.get(i30);
                while (true) {
                    i12 = fVar8.f33942b;
                    if (i28 <= i12) {
                        break;
                    }
                    i28--;
                    this.f33908e.getClass();
                    f16 -= 1.0f + f13;
                }
                f16 -= fVar8.f33944d + f13;
                fVar8.f33945e = f16;
                if (i12 == 0) {
                    this.f33895Q = f16;
                }
                i30--;
                i28--;
            }
            float f17 = fVarA.f33945e + fVarA.f33944d + f13;
            int i31 = fVarA.f33942b;
            while (true) {
                i31++;
                if (i20 >= size2) {
                    break;
                }
                f fVar9 = arrayList.get(i20);
                while (true) {
                    i11 = fVar9.f33942b;
                    if (i31 >= i11) {
                        break;
                    }
                    i31++;
                    this.f33908e.getClass();
                    f17 += 1.0f + f13;
                }
                if (i11 == i29) {
                    this.f33896T = (fVar9.f33944d + f17) - 1.0f;
                }
                fVar9.f33945e = f17;
                f17 += fVar9.f33944d + f13;
                i20++;
            }
            this.f33908e.j(fVarA.f33941a);
        } else {
            f10 = 0.0f;
        }
        this.f33908e.b();
        int childCount = getChildCount();
        for (int i32 = 0; i32 < childCount; i32++) {
            View childAt = getChildAt(i32);
            g gVar = (g) childAt.getLayoutParams();
            gVar.getClass();
            if (!gVar.f33946a && gVar.f33948c == f10 && (fVarI2 = i(childAt)) != null) {
                gVar.f33948c = fVarI2.f33944d;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == null) {
                fVarI = null;
                break;
            }
            while (true) {
                Object parent = viewFindFocus.getParent();
                if (parent == this) {
                    fVarI = i(viewFindFocus);
                    break;
                } else {
                    if (parent == null || !(parent instanceof View)) {
                        fVarI = null;
                        break;
                    }
                    viewFindFocus = (View) parent;
                }
            }
            if (fVarI == null || fVarI.f33942b != this.f33910f) {
                for (int i33 = 0; i33 < getChildCount(); i33++) {
                    View childAt2 = getChildAt(i33);
                    f fVarI3 = i(childAt2);
                    if (fVarI3 != null && fVarI3.f33942b == this.f33910f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void setAdapter(p491y5.a aVar) {
        ArrayList<f> arrayList;
        p491y5.a aVar2 = this.f33908e;
        if (aVar2 != null) {
            synchronized (aVar2) {
                aVar2.f84875b = null;
            }
            this.f33908e.k(this);
            int i10 = 0;
            while (true) {
                arrayList = this.f33902b;
                if (i10 >= arrayList.size()) {
                    break;
                }
                f fVar = arrayList.get(i10);
                this.f33908e.a(fVar.f33942b, fVar.f33941a);
                i10++;
            }
            this.f33908e.b();
            arrayList.clear();
            int i11 = 0;
            while (i11 < getChildCount()) {
                if (!((g) getChildAt(i11).getLayoutParams()).f33946a) {
                    removeViewAt(i11);
                    i11--;
                }
                i11++;
            }
            this.f33910f = 0;
            scrollTo(0, 0);
        }
        this.f33908e = aVar;
        this.f33900a = 0;
        if (aVar != null) {
            if (this.f33933x == null) {
                this.f33933x = new k();
            }
            p491y5.a aVar3 = this.f33908e;
            k kVar = this.f33933x;
            synchronized (aVar3) {
                aVar3.f84875b = kVar;
            }
            this.f33901a0 = false;
            boolean z10 = this.f33929t0;
            this.f33929t0 = true;
            this.f33900a = this.f33908e.c();
            if (this.f33912g >= 0) {
                this.f33908e.h(this.f33914h, this.f33917j);
                x(this.f33912g, 0, false, true);
                this.f33912g = -1;
                this.f33914h = null;
                this.f33917j = null;
            } else if (z10) {
                requestLayout();
            } else {
                r();
            }
        }
        ArrayList arrayList2 = this.f33936y0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.f33936y0.size();
        for (int i12 = 0; i12 < size; i12++) {
            ((i) this.f33936y0.get(i12)).a(this, aVar);
        }
    }

    public void setCurrentItem(int i10) {
        this.f33901a0 = false;
        x(i10, 0, !this.f33929t0, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 != this.f33903b0) {
            this.f33903b0 = i10;
            r();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.f33934x0 = jVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f33935y;
        this.f33935y = i10;
        int width = getWidth();
        t(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f33892H = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i10) {
        if (this.f33891A0 == i10) {
            return;
        }
        this.f33891A0 = i10;
        j jVar = this.f33934x0;
        if (jVar != null) {
            jVar.b(i10);
        }
        ArrayList arrayList = this.f33932w0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = (j) this.f33932w0.get(i11);
                if (jVar2 != null) {
                    jVar2.b(i10);
                }
            }
        }
    }

    public final void t(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.f33902b.isEmpty()) {
            if (!this.f33919k.isFinished()) {
                this.f33919k.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        f fVarK = k(this.f33910f);
        int iMin = (int) ((fVarK != null ? Math.min(fVarK.f33945e, this.f33896T) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            e(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public final boolean u() {
        this.f33921l0 = -1;
        this.f33905c0 = false;
        this.f33907d0 = false;
        VelocityTracker velocityTracker = this.f33922m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f33922m0 = null;
        }
        this.f33927r0.onRelease();
        this.f33928s0.onRelease();
        return this.f33927r0.isFinished() || this.f33928s0.isFinished();
    }

    public final void v(int i10, int i11, boolean z10, boolean z11) {
        int iMax;
        int scrollX;
        int iAbs;
        f fVarK = k(i10);
        if (fVarK != null) {
            iMax = (int) (Math.max(this.f33895Q, Math.min(fVarK.f33945e, this.f33896T)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z10) {
            if (z11) {
                g(i10);
            }
            e(false);
            scrollTo(iMax, 0);
            p(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.f33919k;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                scrollX = this.l ? this.f33919k.getCurrX() : this.f33919k.getStartX();
                this.f33919k.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i12 = scrollX;
            int scrollY = getScrollY();
            int i13 = iMax - i12;
            int i14 = 0 - scrollY;
            if (i13 == 0 && i14 == 0) {
                e(false);
                r();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i15 = clientWidth / 2;
                float f10 = clientWidth;
                float f11 = i15;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i13) * 1.0f) / f10) - 0.5f) * 0.47123894f)) * f11) + f11;
                int iAbs2 = Math.abs(i11);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.f33908e.getClass();
                    iAbs = (int) (((Math.abs(i13) / ((f10 * 1.0f) + this.f33935y)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, K.SMALLEST_WIDTH_TABLET);
                this.l = false;
                this.f33919k.startScroll(i12, scrollY, i13, i14, iMin);
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                postInvalidateOnAnimation();
            }
        }
        if (z11) {
            g(i10);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f33892H;
    }

    public void w(int i10, boolean z10) {
        this.f33901a0 = false;
        x(i10, 0, z10, false);
    }

    public final void x(int i10, int i11, boolean z10, boolean z11) {
        p491y5.a aVar = this.f33908e;
        if (aVar == null || aVar.c() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList<f> arrayList = this.f33902b;
        if (!z11 && this.f33910f == i10 && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.f33908e.c()) {
            i10 = this.f33908e.c() - 1;
        }
        int i12 = this.f33903b0;
        int i13 = this.f33910f;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                arrayList.get(i14).f33943c = true;
            }
        }
        boolean z12 = this.f33910f != i10;
        if (!this.f33929t0) {
            s(i10);
            v(i10, i11, z10, z12);
        } else {
            this.f33910f = i10;
            if (z12) {
                g(i10);
            }
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        gVar.f33948c = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f33888B0);
        gVar.f33947b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(getContext().getDrawable(i10));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33902b = new ArrayList<>();
        this.f33904c = new f();
        this.f33906d = new Rect();
        this.f33912g = -1;
        this.f33914h = null;
        this.f33917j = null;
        this.f33895Q = -3.4028235E38f;
        this.f33896T = Float.MAX_VALUE;
        this.f33903b0 = 1;
        this.f33921l0 = -1;
        this.f33929t0 = true;
        this.f33937z0 = new c();
        this.f33891A0 = 0;
        l();
    }
}
