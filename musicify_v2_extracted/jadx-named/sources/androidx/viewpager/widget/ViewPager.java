package androidx.viewpager.widget;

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
import com.apple.android.music.utils.EnumC15503K;
import com.google.android.exoplayer2.C16311C;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.WeakHashMap;
import p132G2.AbstractC1485a;
import p138G8.C1592m;
import p174I3.C2212d;
import p195J3.C2491c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.C24879a;
import p943x2.InterfaceC24895q;
import p965y2.C25281j;
import p968y5.AbstractC25286a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: B0 */
    public static final int[] f34405B0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: C0 */
    public static final C9515a f34406C0 = new C9515a();

    /* JADX INFO: renamed from: D0 */
    public static final InterpolatorC9516b f34407D0 = new InterpolatorC9516b();

    /* JADX INFO: renamed from: A0 */
    public int f34408A0;

    /* JADX INFO: renamed from: H */
    public Drawable f34409H;

    /* JADX INFO: renamed from: L */
    public int f34410L;

    /* JADX INFO: renamed from: M */
    public int f34411M;

    /* JADX INFO: renamed from: Q */
    public float f34412Q;

    /* JADX INFO: renamed from: T */
    public float f34413T;

    /* JADX INFO: renamed from: U */
    public int f34414U;

    /* JADX INFO: renamed from: V */
    public boolean f34415V;

    /* JADX INFO: renamed from: W */
    public boolean f34416W;

    /* JADX INFO: renamed from: a */
    public int f34417a;

    /* JADX INFO: renamed from: a0 */
    public boolean f34418a0;

    /* JADX INFO: renamed from: b */
    public final ArrayList<C9520f> f34419b;

    /* JADX INFO: renamed from: b0 */
    public int f34420b0;

    /* JADX INFO: renamed from: c */
    public final C9520f f34421c;

    /* JADX INFO: renamed from: c0 */
    public boolean f34422c0;

    /* JADX INFO: renamed from: d */
    public final Rect f34423d;

    /* JADX INFO: renamed from: d0 */
    public boolean f34424d0;

    /* JADX INFO: renamed from: e */
    public AbstractC25286a f34425e;

    /* JADX INFO: renamed from: e0 */
    public int f34426e0;

    /* JADX INFO: renamed from: f */
    public int f34427f;

    /* JADX INFO: renamed from: f0 */
    public int f34428f0;

    /* JADX INFO: renamed from: g */
    public int f34429g;

    /* JADX INFO: renamed from: g0 */
    public int f34430g0;

    /* JADX INFO: renamed from: h */
    public Parcelable f34431h;

    /* JADX INFO: renamed from: h0 */
    public float f34432h0;

    /* JADX INFO: renamed from: i0 */
    public float f34433i0;

    /* JADX INFO: renamed from: j */
    public ClassLoader f34434j;

    /* JADX INFO: renamed from: j0 */
    public float f34435j0;

    /* JADX INFO: renamed from: k */
    public Scroller f34436k;

    /* JADX INFO: renamed from: k0 */
    public float f34437k0;

    /* JADX INFO: renamed from: l */
    public boolean f34438l;

    /* JADX INFO: renamed from: l0 */
    public int f34439l0;

    /* JADX INFO: renamed from: m0 */
    public VelocityTracker f34440m0;

    /* JADX INFO: renamed from: n0 */
    public int f34441n0;

    /* JADX INFO: renamed from: o0 */
    public int f34442o0;

    /* JADX INFO: renamed from: p0 */
    public int f34443p0;

    /* JADX INFO: renamed from: q0 */
    public int f34444q0;

    /* JADX INFO: renamed from: r0 */
    public EdgeEffect f34445r0;

    /* JADX INFO: renamed from: s0 */
    public EdgeEffect f34446s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f34447t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f34448u0;

    /* JADX INFO: renamed from: v0 */
    public int f34449v0;

    /* JADX INFO: renamed from: w0 */
    public ArrayList f34450w0;

    /* JADX INFO: renamed from: x */
    public C9525k f34451x;

    /* JADX INFO: renamed from: x0 */
    public InterfaceC9524j f34452x0;

    /* JADX INFO: renamed from: y */
    public int f34453y;

    /* JADX INFO: renamed from: y0 */
    public ArrayList f34454y0;

    /* JADX INFO: renamed from: z0 */
    public final RunnableC9517c f34455z0;

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9515a implements Comparator<C9520f> {
        @Override // java.util.Comparator
        public final int compare(C9520f c9520f, C9520f c9520f2) {
            return c9520f.f34460b - c9520f2.f34460b;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class InterpolatorC9516b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$c */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC9517c implements Runnable {
        public RunnableC9517c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager viewPager = ViewPager.this;
            viewPager.setScrollState(0);
            viewPager.m13892r();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C9518d implements InterfaceC24895q {

        /* JADX INFO: renamed from: a */
        public final Rect f34457a = new Rect();

        public C9518d() {
        }

        @Override // p943x2.InterfaceC24895q
        /* JADX INFO: renamed from: f */
        public final C24877V mo223f(View view, C24877V c24877v) {
            C24877V c24877vM30922g = C24861E.m30922g(view, c24877v);
            if (c24877vM30922g.f84666a.mo31014o()) {
                return c24877vM30922g;
            }
            int iM30980b = c24877vM30922g.m30980b();
            Rect rect = this.f34457a;
            rect.left = iM30980b;
            rect.top = c24877vM30922g.m30982d();
            rect.right = c24877vM30922g.m30981c();
            rect.bottom = c24877vM30922g.m30979a();
            ViewPager viewPager = ViewPager.this;
            int childCount = viewPager.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                C24877V c24877vM30918c = C24861E.m30918c(viewPager.getChildAt(i10), c24877vM30922g);
                rect.left = Math.min(c24877vM30918c.m30980b(), rect.left);
                rect.top = Math.min(c24877vM30918c.m30982d(), rect.top);
                rect.right = Math.min(c24877vM30918c.m30981c(), rect.right);
                rect.bottom = Math.min(c24877vM30918c.m30979a(), rect.bottom);
            }
            return c24877vM30922g.m30983f(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$e */
    /* JADX INFO: compiled from: MusicApp */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC9519e {
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9520f {

        /* JADX INFO: renamed from: a */
        public Object f34459a;

        /* JADX INFO: renamed from: b */
        public int f34460b;

        /* JADX INFO: renamed from: c */
        public boolean f34461c;

        /* JADX INFO: renamed from: d */
        public float f34462d;

        /* JADX INFO: renamed from: e */
        public float f34463e;
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9521g extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a */
        public boolean f34464a;

        /* JADX INFO: renamed from: b */
        public int f34465b;

        /* JADX INFO: renamed from: c */
        public float f34466c;

        /* JADX INFO: renamed from: d */
        public boolean f34467d;

        public C9521g() {
            super(-1, -1);
            this.f34466c = 0.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$h */
    /* JADX INFO: compiled from: MusicApp */
    public class C9522h extends C24879a {
        public C9522h() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: c */
        public final void mo11664c(View view, AccessibilityEvent accessibilityEvent) {
            boolean z10;
            AbstractC25286a abstractC25286a;
            super.mo11664c(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            AbstractC25286a abstractC25286a2 = viewPager.f34425e;
            if (abstractC25286a2 != null) {
                z10 = abstractC25286a2.mo16520c() > 1;
            }
            accessibilityEvent.setScrollable(z10);
            if (accessibilityEvent.getEventType() != 4096 || (abstractC25286a = viewPager.f34425e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC25286a.mo16520c());
            accessibilityEvent.setFromIndex(viewPager.f34427f);
            accessibilityEvent.setToIndex(viewPager.f34427f);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
            c25281j.m31342h(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            AbstractC25286a abstractC25286a = viewPager.f34425e;
            c25281j.m31345k(abstractC25286a != null && abstractC25286a.mo16520c() > 1);
            if (viewPager.canScrollHorizontally(1)) {
                c25281j.m31336a(4096);
            }
            if (viewPager.canScrollHorizontally(-1)) {
                c25281j.m31336a(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: g */
        public final boolean mo1514g(View view, int i10, Bundle bundle) {
            if (super.mo1514g(view, i10, bundle)) {
                return true;
            }
            ViewPager viewPager = ViewPager.this;
            if (i10 == 4096) {
                if (!viewPager.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager.setCurrentItem(viewPager.f34427f + 1);
                return true;
            }
            if (i10 != 8192 || !viewPager.canScrollHorizontally(-1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.f34427f - 1);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9523i {
        /* JADX INFO: renamed from: a */
        void mo13899a(ViewPager viewPager, AbstractC25286a abstractC25286a);
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$j */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9524j {
        /* JADX INFO: renamed from: a */
        void mo13900a(float f10, int i10, int i11);

        /* JADX INFO: renamed from: b */
        void mo13901b(int i10);

        /* JADX INFO: renamed from: c */
        void mo13902c(int i10);
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$k */
    /* JADX INFO: compiled from: MusicApp */
    public class C9525k extends DataSetObserver {
        public C9525k() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ViewPager.this.m13880f();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ViewPager.this.m13880f();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9526l extends AbstractC1485a {
        public static final Parcelable.Creator<C9526l> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f34470c;

        /* JADX INFO: renamed from: d */
        public Parcelable f34471d;

        /* JADX INFO: renamed from: e */
        public final ClassLoader f34472e;

        /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$l$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Parcelable.ClassLoaderCreator<C9526l> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C9526l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C9526l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C9526l[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C9526l(parcel, null);
            }
        }

        public C9526l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? C9526l.class.getClassLoader() : classLoader;
            this.f34470c = parcel.readInt();
            this.f34471d = parcel.readParcelable(classLoader);
            this.f34472e = classLoader;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return C1592m.m2677b(this.f34470c, "}", sb2);
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f34470c);
            parcel.writeParcelable(this.f34471d, i10);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f34419b = new ArrayList<>();
        this.f34421c = new C9520f();
        this.f34423d = new Rect();
        this.f34429g = -1;
        this.f34431h = null;
        this.f34434j = null;
        this.f34412Q = -3.4028235E38f;
        this.f34413T = Float.MAX_VALUE;
        this.f34420b0 = 1;
        this.f34439l0 = -1;
        this.f34447t0 = true;
        this.f34455z0 = new RunnableC9517c();
        this.f34408A0 = 0;
        m13886l();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m13875d(int i10, int i11, int i12, View view, boolean z10) {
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
            if (i14 < childAt.getLeft() || i14 >= childAt.getRight() || (i13 = i12 + scrollY) < childAt.getTop() || i13 >= childAt.getBottom() || !m13875d(i10, i14 - childAt.getLeft(), i13 - childAt.getTop(), childAt, true)) {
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
        if (this.f34416W != z10) {
            this.f34416W = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C9520f m13876a(int i10, int i11) {
        C9520f c9520f = new C9520f();
        c9520f.f34460b = i10;
        c9520f.f34459a = this.f34425e.mo12237f(this, i10);
        this.f34425e.getClass();
        c9520f.f34462d = 1.0f;
        ArrayList<C9520f> arrayList = this.f34419b;
        if (i11 < 0 || i11 >= arrayList.size()) {
            arrayList.add(c9520f);
            return c9520f;
        }
        arrayList.add(i11, c9520f);
        return c9520f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        C9520f c9520fM13883i;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (c9520fM13883i = m13883i(childAt)) != null && c9520fM13883i.f34460b == this.f34427f) {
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
        C9520f c9520fM13883i;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (c9520fM13883i = m13883i(childAt)) != null && c9520fM13883i.f34460b == this.f34427f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new C9521g();
        }
        C9521g c9521g = (C9521g) layoutParams;
        boolean z10 = c9521g.f34464a | (view.getClass().getAnnotation(InterfaceC9519e.class) != null);
        c9521g.f34464a = z10;
        if (!this.f34415V) {
            super.addView(view, i10, layoutParams);
        } else {
            if (z10) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c9521g.f34467d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13877b(InterfaceC9524j interfaceC9524j) {
        if (this.f34450w0 == null) {
            this.f34450w0 = new ArrayList();
        }
        this.f34450w0.add(interfaceC9524j);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13878c(int i10) {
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
        boolean zM13889o = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f34423d;
            if (i10 == 17) {
                int i11 = m13882h(rect, viewFindNextFocus).left;
                int i12 = m13882h(rect, viewFindFocus).left;
                if (viewFindFocus == null || i11 < i12) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                    zM13889o = zRequestFocus;
                } else {
                    int i13 = this.f34427f;
                    if (i13 > 0) {
                        mo13897w(i13 - 1, true);
                        zM13889o = true;
                    }
                }
            } else if (i10 == 66) {
                zRequestFocus = (viewFindFocus == null || m13882h(rect, viewFindNextFocus).left > m13882h(rect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m13889o();
                zM13889o = zRequestFocus;
            }
        } else if (i10 == 17 || i10 == 1) {
            int i14 = this.f34427f;
            if (i14 > 0) {
                mo13897w(i14 - 1, true);
                zM13889o = true;
            }
        } else if (i10 == 66 || i10 == 2) {
            zM13889o = m13889o();
        }
        if (zM13889o) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return zM13889o;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        if (this.f34425e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f34412Q));
        }
        return i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.f34413T));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C9521g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f34438l = true;
        if (this.f34436k.isFinished() || !this.f34436k.computeScrollOffset()) {
            m13879e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f34436k.getCurrX();
        int currY = this.f34436k.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m13890p(currX)) {
                this.f34436k.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM13878c;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zM13878c = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode == 22) {
                        zM13878c = keyEvent.hasModifiers(2) ? m13889o() : m13878c(66);
                    } else if (keyCode != 61) {
                        zM13878c = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zM13878c = m13878c(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zM13878c = m13878c(1);
                    } else {
                        zM13878c = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    int i10 = this.f34427f;
                    if (i10 > 0) {
                        mo13897w(i10 - 1, true);
                        zM13878c = true;
                    } else {
                        zM13878c = false;
                    }
                } else {
                    zM13878c = m13878c(17);
                }
            }
            if (!zM13878c) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C9520f c9520fM13883i;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (c9520fM13883i = m13883i(childAt)) != null && c9520fM13883i.f34460b == this.f34427f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        AbstractC25286a abstractC25286a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC25286a = this.f34425e) != null && abstractC25286a.mo16520c() > 1)) {
            if (!this.f34445r0.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f34412Q * width);
                this.f34445r0.setSize(height, width);
                zDraw = this.f34445r0.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f34446s0.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f34413T + 1.0f)) * width2);
                this.f34446s0.setSize(height2, width2);
                zDraw |= this.f34446s0.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f34445r0.finish();
            this.f34446s0.finish();
        }
        if (zDraw) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f34409H;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    public final void m13879e(boolean z10) {
        boolean z11 = this.f34408A0 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f34436k.isFinished()) {
                this.f34436k.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f34436k.getCurrX();
                int currY = this.f34436k.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m13890p(currX);
                    }
                }
            }
        }
        this.f34418a0 = false;
        int i10 = 0;
        while (true) {
            ArrayList<C9520f> arrayList = this.f34419b;
            if (i10 >= arrayList.size()) {
                break;
            }
            C9520f c9520f = arrayList.get(i10);
            if (c9520f.f34461c) {
                c9520f.f34461c = false;
                z11 = true;
            }
            i10++;
        }
        if (z11) {
            RunnableC9517c runnableC9517c = this.f34455z0;
            if (!z10) {
                runnableC9517c.run();
            } else {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                postOnAnimation(runnableC9517c);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13880f() {
        int iMo16520c = this.f34425e.mo16520c();
        this.f34417a = iMo16520c;
        ArrayList<C9520f> arrayList = this.f34419b;
        boolean z10 = arrayList.size() < (this.f34420b0 * 2) + 1 && arrayList.size() < iMo16520c;
        int iMax = this.f34427f;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < arrayList.size()) {
            C9520f c9520f = arrayList.get(i10);
            int iMo24072d = this.f34425e.mo24072d(c9520f.f34459a);
            if (iMo24072d != -1) {
                if (iMo24072d == -2) {
                    arrayList.remove(i10);
                    i10--;
                    if (!z11) {
                        this.f34425e.mo12242k(this);
                        z11 = true;
                    }
                    this.f34425e.mo12235a(c9520f.f34460b, c9520f.f34459a);
                    int i11 = this.f34427f;
                    if (i11 == c9520f.f34460b) {
                        iMax = Math.max(0, Math.min(i11, iMo16520c - 1));
                    }
                } else {
                    int i12 = c9520f.f34460b;
                    if (i12 != iMo24072d) {
                        if (i12 == this.f34427f) {
                            iMax = iMo24072d;
                        }
                        c9520f.f34460b = iMo24072d;
                    }
                }
                z10 = true;
            }
            i10++;
        }
        if (z11) {
            this.f34425e.mo12236b();
        }
        Collections.sort(arrayList, f34406C0);
        if (z10) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                C9521g c9521g = (C9521g) getChildAt(i13).getLayoutParams();
                if (!c9521g.f34464a) {
                    c9521g.f34466c = 0.0f;
                }
            }
            m13898x(iMax, 0, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m13881g(int i10) {
        InterfaceC9524j interfaceC9524j = this.f34452x0;
        if (interfaceC9524j != null) {
            interfaceC9524j.mo13902c(i10);
        }
        ArrayList arrayList = this.f34450w0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC9524j interfaceC9524j2 = (InterfaceC9524j) this.f34450w0.get(i11);
                if (interfaceC9524j2 != null) {
                    interfaceC9524j2.mo13902c(i10);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C9521g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C9521g();
    }

    public AbstractC25286a getAdapter() {
        return this.f34425e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f34427f;
    }

    public int getOffscreenPageLimit() {
        return this.f34420b0;
    }

    public int getPageMargin() {
        return this.f34453y;
    }

    /* JADX INFO: renamed from: h */
    public final Rect m13882h(Rect rect, View view) {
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

    /* JADX INFO: renamed from: i */
    public final C9520f m13883i(View view) {
        int i10 = 0;
        while (true) {
            ArrayList<C9520f> arrayList = this.f34419b;
            if (i10 >= arrayList.size()) {
                return null;
            }
            C9520f c9520f = arrayList.get(i10);
            if (this.f34425e.mo12238g(view, c9520f.f34459a)) {
                return c9520f;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: j */
    public final C9520f m13884j() {
        C9520f c9520f;
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.f34453y / clientWidth : 0.0f;
        int i11 = 0;
        boolean z10 = true;
        C9520f c9520f2 = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (true) {
            ArrayList<C9520f> arrayList = this.f34419b;
            if (i11 >= arrayList.size()) {
                break;
            }
            C9520f c9520f3 = arrayList.get(i11);
            if (z10 || c9520f3.f34460b == (i10 = i12 + 1)) {
                c9520f = c9520f3;
            } else {
                float f13 = f10 + f12 + f11;
                C9520f c9520f4 = this.f34421c;
                c9520f4.f34463e = f13;
                c9520f4.f34460b = i10;
                this.f34425e.getClass();
                c9520f4.f34462d = 1.0f;
                i11--;
                c9520f = c9520f4;
            }
            f10 = c9520f.f34463e;
            float f14 = c9520f.f34462d + f10 + f11;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f14 || i11 == arrayList.size() - 1) {
                return c9520f;
            }
            int i13 = c9520f.f34460b;
            float f15 = c9520f.f34462d;
            i11++;
            C9520f c9520f5 = c9520f;
            i12 = i13;
            f12 = f15;
            c9520f2 = c9520f5;
            z10 = false;
        }
        return c9520f2;
    }

    /* JADX INFO: renamed from: k */
    public final C9520f m13885k(int i10) {
        int i11 = 0;
        while (true) {
            ArrayList<C9520f> arrayList = this.f34419b;
            if (i11 >= arrayList.size()) {
                return null;
            }
            C9520f c9520f = arrayList.get(i11);
            if (c9520f.f34460b == i10) {
                return c9520f;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m13886l() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f34436k = new Scroller(context, f34407D0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f34430g0 = viewConfiguration.getScaledPagingTouchSlop();
        this.f34441n0 = (int) (400.0f * f10);
        this.f34442o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f34445r0 = new EdgeEffect(context);
        this.f34446s0 = new EdgeEffect(context);
        this.f34443p0 = (int) (25.0f * f10);
        this.f34444q0 = (int) (2.0f * f10);
        this.f34426e0 = (int) (f10 * 16.0f);
        C24861E.m30926k(this, new C9522h());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        C24861E.d.m30944m(this, new C9518d());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX INFO: renamed from: m */
    public final void m13887m(float f10, int i10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.f34449v0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                C9521g c9521g = (C9521g) childAt.getLayoutParams();
                if (c9521g.f34464a) {
                    int i13 = c9521g.f34465b & 7;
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
        InterfaceC9524j interfaceC9524j = this.f34452x0;
        if (interfaceC9524j != null) {
            interfaceC9524j.mo13900a(f10, i10, i11);
        }
        ArrayList arrayList = this.f34450w0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                InterfaceC9524j interfaceC9524j2 = (InterfaceC9524j) this.f34450w0.get(i15);
                if (interfaceC9524j2 != null) {
                    interfaceC9524j2.mo13900a(f10, i10, i11);
                }
            }
        }
        this.f34448u0 = true;
    }

    /* JADX INFO: renamed from: n */
    public final void m13888n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f34439l0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f34432h0 = motionEvent.getX(i10);
            this.f34439l0 = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f34440m0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m13889o() {
        AbstractC25286a abstractC25286a = this.f34425e;
        if (abstractC25286a == null || this.f34427f >= abstractC25286a.mo16520c() - 1) {
            return false;
        }
        mo13897w(this.f34427f + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f34447t0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f34455z0);
        Scroller scroller = this.f34436k;
        if (scroller != null && !scroller.isFinished()) {
            this.f34436k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        float f10;
        super.onDraw(canvas);
        if (this.f34453y <= 0 || this.f34409H == null) {
            return;
        }
        ArrayList<C9520f> arrayList = this.f34419b;
        if (arrayList.size() <= 0 || this.f34425e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f11 = width;
        float f12 = this.f34453y / f11;
        int i11 = 0;
        C9520f c9520f = arrayList.get(0);
        float f13 = c9520f.f34463e;
        int size = arrayList.size();
        int i12 = c9520f.f34460b;
        int i13 = arrayList.get(size - 1).f34460b;
        while (i12 < i13) {
            while (true) {
                i10 = c9520f.f34460b;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                c9520f = arrayList.get(i11);
            }
            if (i12 == i10) {
                float f14 = c9520f.f34463e;
                float f15 = c9520f.f34462d;
                f10 = (f14 + f15) * f11;
                f13 = f14 + f15 + f12;
            } else {
                this.f34425e.getClass();
                f10 = (f13 + 1.0f) * f11;
                f13 = 1.0f + f12 + f13;
            }
            if (this.f34453y + f10 > scrollX) {
                this.f34409H.setBounds(Math.round(f10), this.f34410L, Math.round(this.f34453y + f10), this.f34411M);
                this.f34409H.draw(canvas);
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
            m13895u();
            return false;
        }
        if (action != 0) {
            if (this.f34422c0) {
                return true;
            }
            if (this.f34424d0) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.f34435j0 = x10;
            this.f34432h0 = x10;
            float y10 = motionEvent.getY();
            this.f34437k0 = y10;
            this.f34433i0 = y10;
            this.f34439l0 = motionEvent.getPointerId(0);
            this.f34424d0 = false;
            this.f34438l = true;
            this.f34436k.computeScrollOffset();
            if (this.f34408A0 != 2 || Math.abs(this.f34436k.getFinalX() - this.f34436k.getCurrX()) <= this.f34444q0) {
                m13879e(false);
                this.f34422c0 = false;
            } else {
                this.f34436k.abortAnimation();
                this.f34418a0 = false;
                m13892r();
                this.f34422c0 = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.f34439l0;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float f10 = x11 - this.f34432h0;
                float fAbs = Math.abs(f10);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.f34437k0);
                if (f10 != 0.0f) {
                    float f11 = this.f34432h0;
                    if ((f11 >= this.f34428f0 || f10 <= 0.0f) && ((f11 <= getWidth() - this.f34428f0 || f10 >= 0.0f) && m13875d((int) f10, (int) x11, (int) y11, this, false))) {
                        this.f34432h0 = x11;
                        this.f34433i0 = y11;
                        this.f34424d0 = true;
                        return false;
                    }
                }
                float f12 = this.f34430g0;
                if (fAbs > f12 && fAbs * 0.5f > fAbs2) {
                    this.f34422c0 = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f13 = this.f34435j0;
                    float f14 = this.f34430g0;
                    this.f34432h0 = f10 > 0.0f ? f13 + f14 : f13 - f14;
                    this.f34433i0 = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f12) {
                    this.f34424d0 = true;
                }
                if (this.f34422c0 && m13891q(x11)) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            m13888n(motionEvent);
        }
        if (this.f34440m0 == null) {
            this.f34440m0 = VelocityTracker.obtain();
        }
        this.f34440m0.addMovement(motionEvent);
        return this.f34422c0;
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
        C9520f c9520fM13883i;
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
                C9521g c9521g = (C9521g) childAt.getLayoutParams();
                if (c9521g.f34464a) {
                    int i18 = c9521g.f34465b;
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
                C9521g c9521g2 = (C9521g) childAt2.getLayoutParams();
                if (!c9521g2.f34464a && (c9520fM13883i = m13883i(childAt2)) != null) {
                    float f10 = i28;
                    int i30 = ((int) (c9520fM13883i.f34463e * f10)) + paddingLeft;
                    if (c9521g2.f34467d) {
                        c9521g2.f34467d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * c9521g2.f34466c), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, C16311C.BUFFER_FLAG_ENCRYPTED));
                    }
                    childAt2.layout(i30, paddingTop, childAt2.getMeasuredWidth() + i30, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f34410L = paddingTop;
        this.f34411M = i15 - paddingBottom;
        this.f34449v0 = i16;
        if (this.f34447t0) {
            z11 = false;
            m13896v(this.f34427f, 0, false, false);
        } else {
            z11 = false;
        }
        this.f34447t0 = z11;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        C9521g c9521g;
        C9521g c9521g2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.f34428f0 = Math.min(measuredWidth / 10, this.f34426e0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = C16311C.BUFFER_FLAG_ENCRYPTED;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (c9521g2 = (C9521g) childAt.getLayoutParams()) != null && c9521g2.f34464a) {
                int i15 = c9521g2.f34465b;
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
                int i19 = ((ViewGroup.LayoutParams) c9521g2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) c9521g2).height;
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
        View.MeasureSpec.makeMeasureSpec(paddingLeft, C16311C.BUFFER_FLAG_ENCRYPTED);
        this.f34414U = View.MeasureSpec.makeMeasureSpec(measuredHeight, C16311C.BUFFER_FLAG_ENCRYPTED);
        this.f34415V = true;
        m13892r();
        this.f34415V = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((c9521g = (C9521g) childAt2.getLayoutParams()) == null || !c9521g.f34464a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c9521g.f34466c), C16311C.BUFFER_FLAG_ENCRYPTED), this.f34414U);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        C9520f c9520fM13883i;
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
            if (childAt.getVisibility() == 0 && (c9520fM13883i = m13883i(childAt)) != null && c9520fM13883i.f34460b == this.f34427f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C9526l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C9526l c9526l = (C9526l) parcelable;
        super.onRestoreInstanceState(c9526l.f4562a);
        AbstractC25286a abstractC25286a = this.f34425e;
        ClassLoader classLoader = c9526l.f34472e;
        if (abstractC25286a != null) {
            abstractC25286a.mo12239h(c9526l.f34471d, classLoader);
            m13898x(c9526l.f34470c, 0, false, true);
        } else {
            this.f34429g = c9526l.f34470c;
            this.f34431h = c9526l.f34471d;
            this.f34434j = classLoader;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C9526l c9526l = new C9526l(super.onSaveInstanceState());
        c9526l.f34470c = this.f34427f;
        AbstractC25286a abstractC25286a = this.f34425e;
        if (abstractC25286a != null) {
            c9526l.f34471d = abstractC25286a.mo12240i();
        }
        return c9526l;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f34453y;
            m13894t(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC25286a abstractC25286a;
        boolean zM13895u = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC25286a = this.f34425e) == null || abstractC25286a.mo16520c() == 0) {
            return false;
        }
        if (this.f34440m0 == null) {
            this.f34440m0 = VelocityTracker.obtain();
        }
        this.f34440m0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f34436k.abortAnimation();
            this.f34418a0 = false;
            m13892r();
            float x10 = motionEvent.getX();
            this.f34435j0 = x10;
            this.f34432h0 = x10;
            float y10 = motionEvent.getY();
            this.f34437k0 = y10;
            this.f34433i0 = y10;
            this.f34439l0 = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f34432h0 = motionEvent.getX(actionIndex);
                        this.f34439l0 = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m13888n(motionEvent);
                        this.f34432h0 = motionEvent.getX(motionEvent.findPointerIndex(this.f34439l0));
                    }
                } else if (this.f34422c0) {
                    m13896v(this.f34427f, 0, true, false);
                    zM13895u = m13895u();
                }
            } else if (!this.f34422c0) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f34439l0);
                if (iFindPointerIndex == -1) {
                    zM13895u = m13895u();
                } else {
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x11 - this.f34432h0);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y11 - this.f34433i0);
                    if (fAbs > this.f34430g0 && fAbs > fAbs2) {
                        this.f34422c0 = true;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        float f10 = this.f34435j0;
                        this.f34432h0 = x11 - f10 > 0.0f ? f10 + this.f34430g0 : f10 - this.f34430g0;
                        this.f34433i0 = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f34422c0) {
                        zM13895u = m13891q(motionEvent.getX(motionEvent.findPointerIndex(this.f34439l0)));
                    }
                }
            } else if (this.f34422c0) {
                zM13895u = m13891q(motionEvent.getX(motionEvent.findPointerIndex(this.f34439l0)));
            }
        } else if (this.f34422c0) {
            VelocityTracker velocityTracker = this.f34440m0;
            velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, this.f34442o0);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f34439l0);
            this.f34418a0 = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C9520f c9520fM13884j = m13884j();
            float f11 = clientWidth;
            float f12 = this.f34453y / f11;
            int iMax = c9520fM13884j.f34460b;
            float f13 = ((scrollX / f11) - c9520fM13884j.f34463e) / (c9520fM13884j.f34462d + f12);
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.f34439l0)) - this.f34435j0)) <= this.f34443p0 || Math.abs(xVelocity) <= this.f34441n0) {
                iMax += (int) (f13 + (iMax >= this.f34427f ? 0.4f : 0.6f));
            } else if (xVelocity <= 0) {
                iMax++;
            }
            ArrayList<C9520f> arrayList = this.f34419b;
            if (arrayList.size() > 0) {
                iMax = Math.max(arrayList.get(0).f34460b, Math.min(iMax, ((C9520f) C2491c.m3973b(1, arrayList)).f34460b));
            }
            m13898x(iMax, xVelocity, true, true);
            zM13895u = m13895u();
        }
        if (zM13895u) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m13890p(int i10) {
        if (this.f34419b.size() == 0) {
            if (!this.f34447t0) {
                this.f34448u0 = false;
                m13887m(0.0f, 0, 0);
                if (!this.f34448u0) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        C9520f c9520fM13884j = m13884j();
        int clientWidth = getClientWidth();
        int i11 = this.f34453y;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = c9520fM13884j.f34460b;
        float f11 = ((i10 / f10) - c9520fM13884j.f34463e) / (c9520fM13884j.f34462d + (i11 / f10));
        this.f34448u0 = false;
        m13887m(f11, i13, (int) (i12 * f11));
        if (this.f34448u0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX INFO: renamed from: q */
    public final boolean m13891q(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.f34432h0 - f10;
        this.f34432h0 = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f34412Q * clientWidth;
        float f13 = this.f34413T * clientWidth;
        ArrayList<C9520f> arrayList = this.f34419b;
        boolean z12 = false;
        C9520f c9520f = arrayList.get(0);
        C9520f c9520f2 = (C9520f) C2491c.m3973b(1, arrayList);
        if (c9520f.f34460b != 0) {
            f12 = c9520f.f34463e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (c9520f2.f34460b != this.f34425e.mo16520c() - 1) {
            f13 = c9520f2.f34463e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.f34445r0.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.f34446s0.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.f34432h0 = (scrollX - i10) + this.f34432h0;
        scrollTo(i10, getScrollY());
        m13890p(i10);
        return z12;
    }

    /* JADX INFO: renamed from: r */
    public final void m13892r() {
        m13893s(this.f34427f);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f34415V) {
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
    /* JADX INFO: renamed from: s */
    public final void m13893s(int i10) {
        C9520f c9520fM13885k;
        String hexString;
        ArrayList<C9520f> arrayList;
        C9520f c9520fM13876a;
        float f10;
        C9520f c9520fM13883i;
        C9520f c9520fM13883i2;
        int i11;
        int i12;
        C9520f c9520f;
        C9520f c9520f2;
        C9520f c9520f3;
        int i13 = this.f34427f;
        if (i13 != i10) {
            c9520fM13885k = m13885k(i13);
            this.f34427f = i10;
        } else {
            c9520fM13885k = null;
        }
        if (this.f34425e == null || this.f34418a0 || getWindowToken() == null) {
            return;
        }
        this.f34425e.mo12242k(this);
        int i14 = this.f34420b0;
        int iMax = Math.max(0, this.f34427f - i14);
        int iMo16520c = this.f34425e.mo16520c();
        int iMin = Math.min(iMo16520c - 1, this.f34427f + i14);
        if (iMo16520c != this.f34417a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb2 = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            C2212d.m3579f(sb2, this.f34417a, ", found: ", iMo16520c, " Pager id: ");
            sb2.append(hexString);
            sb2.append(" Pager class: ");
            sb2.append(getClass());
            sb2.append(" Problematic adapter: ");
            sb2.append(this.f34425e.getClass());
            throw new IllegalStateException(sb2.toString());
        }
        int i15 = 0;
        while (true) {
            arrayList = this.f34419b;
            if (i15 < arrayList.size()) {
                c9520fM13876a = arrayList.get(i15);
                int i16 = c9520fM13876a.f34460b;
                int i17 = this.f34427f;
                if (i16 >= i17) {
                    if (i16 != i17) {
                        break;
                    } else {
                        break;
                    }
                }
                i15++;
            }
            c9520fM13876a = null;
            break;
        }
        if (c9520fM13876a == null && iMo16520c > 0) {
            c9520fM13876a = m13876a(this.f34427f, i15);
        }
        if (c9520fM13876a != null) {
            int i18 = i15 - 1;
            C9520f c9520f4 = i18 >= 0 ? arrayList.get(i18) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - c9520fM13876a.f34462d);
            float f11 = 0.0f;
            for (int i19 = this.f34427f - 1; i19 >= 0; i19--) {
                if (f11 < paddingLeft || i19 >= iMax) {
                    if (c9520f4 == null || i19 != c9520f4.f34460b) {
                        f11 += m13876a(i19, i18 + 1).f34462d;
                        i15++;
                        if (i18 >= 0) {
                            c9520f3 = arrayList.get(i18);
                        } else {
                            c9520f3 = null;
                        }
                    } else {
                        f11 += c9520f4.f34462d;
                        i18--;
                        if (i18 >= 0) {
                            c9520f3 = arrayList.get(i18);
                        } else {
                            c9520f3 = null;
                        }
                    }
                    c9520f4 = c9520f3;
                } else {
                    if (c9520f4 == null) {
                        break;
                    }
                    if (i19 == c9520f4.f34460b && !c9520f4.f34461c) {
                        arrayList.remove(i18);
                        this.f34425e.mo12235a(i19, c9520f4.f34459a);
                        i18--;
                        i15--;
                        if (i18 >= 0) {
                            c9520f3 = arrayList.get(i18);
                        } else {
                            c9520f3 = null;
                        }
                        c9520f4 = c9520f3;
                    }
                }
            }
            f10 = 0.0f;
            float f12 = c9520fM13876a.f34462d;
            int i20 = i15 + 1;
            if (f12 < 2.0f) {
                C9520f c9520f5 = i20 < arrayList.size() ? arrayList.get(i20) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i21 = i20;
                for (int i22 = this.f34427f + 1; i22 < iMo16520c; i22++) {
                    if (f12 >= paddingRight && i22 > iMin) {
                        if (c9520f5 == null) {
                            break;
                        }
                        if (i22 == c9520f5.f34460b && !c9520f5.f34461c) {
                            arrayList.remove(i21);
                            this.f34425e.mo12235a(i22, c9520f5.f34459a);
                            if (i21 < arrayList.size()) {
                                c9520f5 = arrayList.get(i21);
                            } else {
                                c9520f5 = null;
                            }
                        }
                    } else if (c9520f5 == null || i22 != c9520f5.f34460b) {
                        C9520f c9520fM13876a2 = m13876a(i22, i21);
                        i21++;
                        f12 += c9520fM13876a2.f34462d;
                        if (i21 < arrayList.size()) {
                            c9520f5 = arrayList.get(i21);
                        } else {
                            c9520f5 = null;
                        }
                    } else {
                        f12 += c9520f5.f34462d;
                        i21++;
                        if (i21 < arrayList.size()) {
                            c9520f5 = arrayList.get(i21);
                        } else {
                            c9520f5 = null;
                        }
                    }
                }
            }
            int iMo16520c2 = this.f34425e.mo16520c();
            int clientWidth2 = getClientWidth();
            float f13 = clientWidth2 > 0 ? this.f34453y / clientWidth2 : 0.0f;
            if (c9520fM13885k != null) {
                int i23 = c9520fM13885k.f34460b;
                int i24 = c9520fM13876a.f34460b;
                if (i23 < i24) {
                    float f14 = c9520fM13885k.f34463e + c9520fM13885k.f34462d + f13;
                    int i25 = i23 + 1;
                    int i26 = 0;
                    while (i25 <= c9520fM13876a.f34460b && i26 < arrayList.size()) {
                        C9520f c9520f6 = arrayList.get(i26);
                        while (true) {
                            c9520f2 = c9520f6;
                            if (i25 <= c9520f2.f34460b || i26 >= arrayList.size() - 1) {
                                break;
                            }
                            i26++;
                            c9520f6 = arrayList.get(i26);
                        }
                        while (i25 < c9520f2.f34460b) {
                            this.f34425e.getClass();
                            f14 += 1.0f + f13;
                            i25++;
                        }
                        c9520f2.f34463e = f14;
                        f14 += c9520f2.f34462d + f13;
                        i25++;
                    }
                } else if (i23 > i24) {
                    int size = arrayList.size() - 1;
                    float f15 = c9520fM13885k.f34463e;
                    while (true) {
                        i23--;
                        if (i23 < c9520fM13876a.f34460b || size < 0) {
                            break;
                        }
                        C9520f c9520f7 = arrayList.get(size);
                        while (true) {
                            c9520f = c9520f7;
                            if (i23 >= c9520f.f34460b || size <= 0) {
                                break;
                            }
                            size--;
                            c9520f7 = arrayList.get(size);
                        }
                        while (i23 > c9520f.f34460b) {
                            this.f34425e.getClass();
                            f15 -= 1.0f + f13;
                            i23--;
                        }
                        f15 -= c9520f.f34462d + f13;
                        c9520f.f34463e = f15;
                    }
                }
            }
            int size2 = arrayList.size();
            float f16 = c9520fM13876a.f34463e;
            int i27 = c9520fM13876a.f34460b;
            int i28 = i27 - 1;
            this.f34412Q = i27 == 0 ? f16 : -3.4028235E38f;
            int i29 = iMo16520c2 - 1;
            this.f34413T = i27 == i29 ? (c9520fM13876a.f34462d + f16) - 1.0f : Float.MAX_VALUE;
            int i30 = i15 - 1;
            while (i30 >= 0) {
                C9520f c9520f8 = arrayList.get(i30);
                while (true) {
                    i12 = c9520f8.f34460b;
                    if (i28 <= i12) {
                        break;
                    }
                    i28--;
                    this.f34425e.getClass();
                    f16 -= 1.0f + f13;
                }
                f16 -= c9520f8.f34462d + f13;
                c9520f8.f34463e = f16;
                if (i12 == 0) {
                    this.f34412Q = f16;
                }
                i30--;
                i28--;
            }
            float f17 = c9520fM13876a.f34463e + c9520fM13876a.f34462d + f13;
            int i31 = c9520fM13876a.f34460b;
            while (true) {
                i31++;
                if (i20 >= size2) {
                    break;
                }
                C9520f c9520f9 = arrayList.get(i20);
                while (true) {
                    i11 = c9520f9.f34460b;
                    if (i31 >= i11) {
                        break;
                    }
                    i31++;
                    this.f34425e.getClass();
                    f17 += 1.0f + f13;
                }
                if (i11 == i29) {
                    this.f34413T = (c9520f9.f34462d + f17) - 1.0f;
                }
                c9520f9.f34463e = f17;
                f17 += c9520f9.f34462d + f13;
                i20++;
            }
            this.f34425e.mo12241j(c9520fM13876a.f34459a);
        } else {
            f10 = 0.0f;
        }
        this.f34425e.mo12236b();
        int childCount = getChildCount();
        for (int i32 = 0; i32 < childCount; i32++) {
            View childAt = getChildAt(i32);
            C9521g c9521g = (C9521g) childAt.getLayoutParams();
            c9521g.getClass();
            if (!c9521g.f34464a && c9521g.f34466c == f10 && (c9520fM13883i2 = m13883i(childAt)) != null) {
                c9521g.f34466c = c9520fM13883i2.f34462d;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == null) {
                c9520fM13883i = null;
                break;
            }
            while (true) {
                Object parent = viewFindFocus.getParent();
                if (parent == this) {
                    c9520fM13883i = m13883i(viewFindFocus);
                    break;
                } else {
                    if (parent == null || !(parent instanceof View)) {
                        c9520fM13883i = null;
                        break;
                    }
                    viewFindFocus = (View) parent;
                }
            }
            if (c9520fM13883i == null || c9520fM13883i.f34460b != this.f34427f) {
                for (int i33 = 0; i33 < getChildCount(); i33++) {
                    View childAt2 = getChildAt(i33);
                    C9520f c9520fM13883i3 = m13883i(childAt2);
                    if (c9520fM13883i3 != null && c9520fM13883i3.f34460b == this.f34427f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void setAdapter(AbstractC25286a abstractC25286a) {
        ArrayList<C9520f> arrayList;
        AbstractC25286a abstractC25286a2 = this.f34425e;
        if (abstractC25286a2 != null) {
            synchronized (abstractC25286a2) {
                abstractC25286a2.f86761b = null;
            }
            this.f34425e.mo12242k(this);
            int i10 = 0;
            while (true) {
                arrayList = this.f34419b;
                if (i10 >= arrayList.size()) {
                    break;
                }
                C9520f c9520f = arrayList.get(i10);
                this.f34425e.mo12235a(c9520f.f34460b, c9520f.f34459a);
                i10++;
            }
            this.f34425e.mo12236b();
            arrayList.clear();
            int i11 = 0;
            while (i11 < getChildCount()) {
                if (!((C9521g) getChildAt(i11).getLayoutParams()).f34464a) {
                    removeViewAt(i11);
                    i11--;
                }
                i11++;
            }
            this.f34427f = 0;
            scrollTo(0, 0);
        }
        this.f34425e = abstractC25286a;
        this.f34417a = 0;
        if (abstractC25286a != null) {
            if (this.f34451x == null) {
                this.f34451x = new C9525k();
            }
            AbstractC25286a abstractC25286a3 = this.f34425e;
            C9525k c9525k = this.f34451x;
            synchronized (abstractC25286a3) {
                abstractC25286a3.f86761b = c9525k;
            }
            this.f34418a0 = false;
            boolean z10 = this.f34447t0;
            this.f34447t0 = true;
            this.f34417a = this.f34425e.mo16520c();
            if (this.f34429g >= 0) {
                this.f34425e.mo12239h(this.f34431h, this.f34434j);
                m13898x(this.f34429g, 0, false, true);
                this.f34429g = -1;
                this.f34431h = null;
                this.f34434j = null;
            } else if (z10) {
                requestLayout();
            } else {
                m13892r();
            }
        }
        ArrayList arrayList2 = this.f34454y0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.f34454y0.size();
        for (int i12 = 0; i12 < size; i12++) {
            ((InterfaceC9523i) this.f34454y0.get(i12)).mo13899a(this, abstractC25286a);
        }
    }

    public void setCurrentItem(int i10) {
        this.f34418a0 = false;
        m13898x(i10, 0, !this.f34447t0, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 != this.f34420b0) {
            this.f34420b0 = i10;
            m13892r();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC9524j interfaceC9524j) {
        this.f34452x0 = interfaceC9524j;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f34453y;
        this.f34453y = i10;
        int width = getWidth();
        m13894t(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f34409H = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i10) {
        if (this.f34408A0 == i10) {
            return;
        }
        this.f34408A0 = i10;
        InterfaceC9524j interfaceC9524j = this.f34452x0;
        if (interfaceC9524j != null) {
            interfaceC9524j.mo13901b(i10);
        }
        ArrayList arrayList = this.f34450w0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC9524j interfaceC9524j2 = (InterfaceC9524j) this.f34450w0.get(i11);
                if (interfaceC9524j2 != null) {
                    interfaceC9524j2.mo13901b(i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m13894t(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.f34419b.isEmpty()) {
            if (!this.f34436k.isFinished()) {
                this.f34436k.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        C9520f c9520fM13885k = m13885k(this.f34427f);
        int iMin = (int) ((c9520fM13885k != null ? Math.min(c9520fM13885k.f34463e, this.f34413T) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m13879e(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m13895u() {
        this.f34439l0 = -1;
        this.f34422c0 = false;
        this.f34424d0 = false;
        VelocityTracker velocityTracker = this.f34440m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f34440m0 = null;
        }
        this.f34445r0.onRelease();
        this.f34446s0.onRelease();
        return this.f34445r0.isFinished() || this.f34446s0.isFinished();
    }

    /* JADX INFO: renamed from: v */
    public final void m13896v(int i10, int i11, boolean z10, boolean z11) {
        int iMax;
        int scrollX;
        int iAbs;
        C9520f c9520fM13885k = m13885k(i10);
        if (c9520fM13885k != null) {
            iMax = (int) (Math.max(this.f34412Q, Math.min(c9520fM13885k.f34463e, this.f34413T)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z10) {
            if (z11) {
                m13881g(i10);
            }
            m13879e(false);
            scrollTo(iMax, 0);
            m13890p(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.f34436k;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                scrollX = this.f34438l ? this.f34436k.getCurrX() : this.f34436k.getStartX();
                this.f34436k.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i12 = scrollX;
            int scrollY = getScrollY();
            int i13 = iMax - i12;
            int i14 = 0 - scrollY;
            if (i13 == 0 && i14 == 0) {
                m13879e(false);
                m13892r();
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
                    this.f34425e.getClass();
                    iAbs = (int) (((Math.abs(i13) / ((f10 * 1.0f) + this.f34453y)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, EnumC15503K.SMALLEST_WIDTH_TABLET);
                this.f34438l = false;
                this.f34436k.startScroll(i12, scrollY, i13, i14, iMin);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                postInvalidateOnAnimation();
            }
        }
        if (z11) {
            m13881g(i10);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f34409H;
    }

    /* JADX INFO: renamed from: w */
    public void mo13897w(int i10, boolean z10) {
        this.f34418a0 = false;
        m13898x(i10, 0, z10, false);
    }

    /* JADX INFO: renamed from: x */
    public final void m13898x(int i10, int i11, boolean z10, boolean z11) {
        AbstractC25286a abstractC25286a = this.f34425e;
        if (abstractC25286a == null || abstractC25286a.mo16520c() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList<C9520f> arrayList = this.f34419b;
        if (!z11 && this.f34427f == i10 && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.f34425e.mo16520c()) {
            i10 = this.f34425e.mo16520c() - 1;
        }
        int i12 = this.f34420b0;
        int i13 = this.f34427f;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                arrayList.get(i14).f34461c = true;
            }
        }
        boolean z12 = this.f34427f != i10;
        if (!this.f34447t0) {
            m13893s(i10);
            m13896v(i10, i11, z10, z12);
        } else {
            this.f34427f = i10;
            if (z12) {
                m13881g(i10);
            }
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C9521g c9521g = new C9521g(context, attributeSet);
        c9521g.f34466c = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f34405B0);
        c9521g.f34465b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return c9521g;
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(getContext().getDrawable(i10));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34419b = new ArrayList<>();
        this.f34421c = new C9520f();
        this.f34423d = new Rect();
        this.f34429g = -1;
        this.f34431h = null;
        this.f34434j = null;
        this.f34412Q = -3.4028235E38f;
        this.f34413T = Float.MAX_VALUE;
        this.f34420b0 = 1;
        this.f34439l0 = -1;
        this.f34447t0 = true;
        this.f34455z0 = new RunnableC9517c();
        this.f34408A0 = 0;
        m13886l();
    }
}
