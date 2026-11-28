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
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p132G2.AbstractC1485a;
import p153H2.C1884d;
import p153H2.InterfaceC1883c;
import p317P2.C4576a;
import p771n2.C20728b;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.C24879a;
import p965y2.C25281j;
import p965y2.InterfaceC25283l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements InterfaceC1883c {

    /* JADX INFO: renamed from: h0 */
    public static final int[] f31227h0 = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: i0 */
    public static final int[] f31228i0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: H */
    public int f31229H;

    /* JADX INFO: renamed from: L */
    public int f31230L;

    /* JADX INFO: renamed from: M */
    public int f31231M;

    /* JADX INFO: renamed from: Q */
    public boolean f31232Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC8965e f31233T;

    /* JADX INFO: renamed from: U */
    public ArrayList f31234U;

    /* JADX INFO: renamed from: V */
    public float f31235V;

    /* JADX INFO: renamed from: W */
    public float f31236W;

    /* JADX INFO: renamed from: a */
    public float f31237a;

    /* JADX INFO: renamed from: a0 */
    public Drawable f31238a0;

    /* JADX INFO: renamed from: b */
    public final int f31239b;

    /* JADX INFO: renamed from: b0 */
    public WindowInsets f31240b0;

    /* JADX INFO: renamed from: c */
    public int f31241c;

    /* JADX INFO: renamed from: c0 */
    public boolean f31242c0;

    /* JADX INFO: renamed from: d */
    public float f31243d;

    /* JADX INFO: renamed from: d0 */
    public final ArrayList<View> f31244d0;

    /* JADX INFO: renamed from: e */
    public final Paint f31245e;

    /* JADX INFO: renamed from: e0 */
    public Rect f31246e0;

    /* JADX INFO: renamed from: f */
    public final C1884d f31247f;

    /* JADX INFO: renamed from: f0 */
    public Matrix f31248f0;

    /* JADX INFO: renamed from: g */
    public final C1884d f31249g;

    /* JADX INFO: renamed from: g0 */
    public final C8961a f31250g0;

    /* JADX INFO: renamed from: h */
    public final C8969i f31251h;

    /* JADX INFO: renamed from: j */
    public final C8969i f31252j;

    /* JADX INFO: renamed from: k */
    public int f31253k;

    /* JADX INFO: renamed from: l */
    public boolean f31254l;

    /* JADX INFO: renamed from: x */
    public boolean f31255x;

    /* JADX INFO: renamed from: y */
    public int f31256y;

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8961a implements InterfaceC25283l {
        public C8961a() {
        }

        @Override // p965y2.InterfaceC25283l
        /* JADX INFO: renamed from: a */
        public final boolean mo1208a(View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (!DrawerLayout.m12092l(view) || drawerLayout.m12101h(view) == 2) {
                return false;
            }
            drawerLayout.m12096c(view, true);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnApplyWindowInsetsListenerC8962b implements View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DrawerLayout drawerLayout = (DrawerLayout) view;
            boolean z10 = false;
            boolean z11 = windowInsets.getSystemWindowInsetTop() > 0;
            drawerLayout.f31240b0 = windowInsets;
            drawerLayout.f31242c0 = z11;
            if (!z11 && drawerLayout.getBackground() == null) {
                z10 = true;
            }
            drawerLayout.setWillNotDraw(z10);
            drawerLayout.requestLayout();
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C8963c extends C24879a {
        public C8963c() {
            new Rect();
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: a */
        public final boolean mo12110a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return this.f84688a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText();
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewM12100g = drawerLayout.m12100g();
            if (viewM12100g == null) {
                return true;
            }
            int iM12102i = drawerLayout.m12102i(viewM12100g);
            drawerLayout.getClass();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            Gravity.getAbsoluteGravity(iM12102i, drawerLayout.getLayoutDirection());
            return true;
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: c */
        public final void mo11664c(View view, AccessibilityEvent accessibilityEvent) {
            super.mo11664c(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            int[] iArr = DrawerLayout.f31227h0;
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            c25281j.m31342h("androidx.drawerlayout.widget.DrawerLayout");
            accessibilityNodeInfo.setFocusable(false);
            accessibilityNodeInfo.setFocused(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C25281j.a.f86686e.f86700a);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C25281j.a.f86687f.f86700a);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: f */
        public final boolean mo12111f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            int[] iArr = DrawerLayout.f31227h0;
            return this.f84688a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8964d extends C24879a {
        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            int[] iArr = DrawerLayout.f31227h0;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) {
                c25281j.f86684b = -1;
                accessibilityNodeInfo.setParent(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8965e {
        /* JADX INFO: renamed from: a */
        void mo12112a(View view);

        /* JADX INFO: renamed from: b */
        void mo12113b(View view);

        /* JADX INFO: renamed from: c */
        void mo12114c(View view, float f10);
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8966f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f31259a;

        /* JADX INFO: renamed from: b */
        public float f31260b;

        /* JADX INFO: renamed from: c */
        public boolean f31261c;

        /* JADX INFO: renamed from: d */
        public int f31262d;
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8967g extends AbstractC1485a {
        public static final Parcelable.Creator<C8967g> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f31263c;

        /* JADX INFO: renamed from: d */
        public int f31264d;

        /* JADX INFO: renamed from: e */
        public int f31265e;

        /* JADX INFO: renamed from: f */
        public int f31266f;

        /* JADX INFO: renamed from: g */
        public int f31267g;

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C8967g> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C8967g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C8967g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C8967g[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C8967g(parcel, null);
            }
        }

        public C8967g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f31263c = 0;
            this.f31263c = parcel.readInt();
            this.f31264d = parcel.readInt();
            this.f31265e = parcel.readInt();
            this.f31266f = parcel.readInt();
            this.f31267g = parcel.readInt();
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f31263c);
            parcel.writeInt(this.f31264d);
            parcel.writeInt(this.f31265e);
            parcel.writeInt(this.f31266f);
            parcel.writeInt(this.f31267g);
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$i */
    /* JADX INFO: compiled from: MusicApp */
    public class C8969i extends C1884d.c {

        /* JADX INFO: renamed from: a */
        public final int f31268a;

        /* JADX INFO: renamed from: b */
        public C1884d f31269b;

        /* JADX INFO: renamed from: c */
        public final a f31270c = new a();

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewM12098e;
                int width;
                C8969i c8969i = C8969i.this;
                int i10 = c8969i.f31269b.f6093o;
                int i11 = c8969i.f31268a;
                boolean z10 = i11 == 3;
                DrawerLayout drawerLayout = DrawerLayout.this;
                if (z10) {
                    viewM12098e = drawerLayout.m12098e(3);
                    width = (viewM12098e != null ? -viewM12098e.getWidth() : 0) + i10;
                } else {
                    viewM12098e = drawerLayout.m12098e(5);
                    width = drawerLayout.getWidth() - i10;
                }
                if (viewM12098e != null) {
                    if (((!z10 || viewM12098e.getLeft() >= width) && (z10 || viewM12098e.getLeft() <= width)) || drawerLayout.m12101h(viewM12098e) != 0) {
                        return;
                    }
                    C8966f c8966f = (C8966f) viewM12098e.getLayoutParams();
                    c8969i.f31269b.m3163r(viewM12098e, width, viewM12098e.getTop());
                    c8966f.f31261c = true;
                    drawerLayout.invalidate();
                    View viewM12098e2 = drawerLayout.m12098e(i11 == 3 ? 5 : 3);
                    if (viewM12098e2 != null) {
                        drawerLayout.m12096c(viewM12098e2, true);
                    }
                    if (drawerLayout.f31232Q) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        drawerLayout.getChildAt(i12).dispatchTouchEvent(motionEventObtain);
                    }
                    motionEventObtain.recycle();
                    drawerLayout.f31232Q = true;
                }
            }
        }

        public C8969i(int i10) {
            this.f31268a = i10;
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: a */
        public final int mo3165a(View view, int i10) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (drawerLayout.m12095b(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = drawerLayout.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: b */
        public final int mo3166b(View view, int i10) {
            return view.getTop();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: c */
        public final int mo3167c(View view) {
            if (DrawerLayout.m12093m(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: e */
        public final void mo3169e(int i10, int i11) {
            int i12 = i10 & 1;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewM12098e = i12 == 1 ? drawerLayout.m12098e(3) : drawerLayout.m12098e(5);
            if (viewM12098e == null || drawerLayout.m12101h(viewM12098e) != 0) {
                return;
            }
            this.f31269b.m3147b(viewM12098e, i11);
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: f */
        public final void mo3170f() {
            DrawerLayout.this.postDelayed(this.f31270c, 160L);
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: g */
        public final void mo3171g(View view, int i10) {
            ((C8966f) view.getLayoutParams()).f31261c = false;
            int i11 = this.f31268a == 3 ? 5 : 3;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewM12098e = drawerLayout.m12098e(i11);
            if (viewM12098e != null) {
                drawerLayout.m12096c(viewM12098e, true);
            }
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: h */
        public final void mo3172h(int i10) {
            DrawerLayout.this.m12109t(this.f31269b.f6098t, i10);
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: i */
        public final void mo3173i(View view, int i10, int i11) {
            int width = view.getWidth();
            DrawerLayout drawerLayout = DrawerLayout.this;
            float width2 = (drawerLayout.m12095b(view, 3) ? i10 + width : drawerLayout.getWidth() - i10) / width;
            drawerLayout.m12106q(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            drawerLayout.invalidate();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: j */
        public final void mo3174j(View view, float f10, float f11) {
            int i10;
            DrawerLayout drawerLayout = DrawerLayout.this;
            int[] iArr = DrawerLayout.f31227h0;
            float f12 = ((C8966f) view.getLayoutParams()).f31260b;
            int width = view.getWidth();
            if (drawerLayout.m12095b(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && f12 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = drawerLayout.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && f12 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f31269b.m3161p(i10, view.getTop());
            drawerLayout.invalidate();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: k */
        public final boolean mo3175k(View view, int i10) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            return DrawerLayout.m12093m(view) && drawerLayout.m12095b(view, this.f31268a) && drawerLayout.m12101h(view) == 0;
        }
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: j */
    public static String m12090j(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m12091k(View view) {
        return ((C8966f) view.getLayoutParams()).f31259a == 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m12092l(View view) {
        if (m12093m(view)) {
            return (((C8966f) view.getLayoutParams()).f31262d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m12093m(View view) {
        int i10 = ((C8966f) view.getLayoutParams()).f31259a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final void m12094a(InterfaceC8965e interfaceC8965e) {
        if (interfaceC8965e == null) {
            return;
        }
        if (this.f31234U == null) {
            this.f31234U = new ArrayList();
        }
        this.f31234U.add(interfaceC8965e);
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
            arrayList2 = this.f31244d0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (!m12093m(childAt)) {
                arrayList2.add(childAt);
            } else if (m12092l(childAt)) {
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
        if (m12099f() != null || m12093m(view)) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12095b(View view, int i10) {
        return (m12102i(view) & i10) == i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m12096c(View view, boolean z10) {
        if (!m12093m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C8966f c8966f = (C8966f) view.getLayoutParams();
        if (this.f31255x) {
            c8966f.f31260b = 0.0f;
            c8966f.f31262d = 0;
        } else if (z10) {
            c8966f.f31262d |= 4;
            if (m12095b(view, 3)) {
                this.f31247f.m3163r(view, -view.getWidth(), view.getTop());
            } else {
                this.f31249g.m3163r(view, getWidth(), view.getTop());
            }
        } else {
            float f10 = ((C8966f) view.getLayoutParams()).f31260b;
            float width = view.getWidth();
            int i10 = ((int) (width * 0.0f)) - ((int) (f10 * width));
            if (!m12095b(view, 3)) {
                i10 = -i10;
            }
            view.offsetLeftAndRight(i10);
            m12106q(view, 0.0f);
            m12109t(view, 0);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C8966f) && super.checkLayoutParams(layoutParams);
    }

    @Override // p153H2.InterfaceC1883c
    public final void close() {
        View viewM12098e = m12098e(8388611);
        if (viewM12098e != null) {
            m12096c(viewM12098e, true);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + m12090j(8388611));
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((C8966f) getChildAt(i10).getLayoutParams()).f31260b);
        }
        this.f31243d = fMax;
        boolean zM3152g = this.f31247f.m3152g();
        boolean zM3152g2 = this.f31249g.m3152g();
        if (zM3152g || zM3152g2) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12097d(boolean z10) {
        int childCount = getChildCount();
        boolean zM3163r = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C8966f c8966f = (C8966f) childAt.getLayoutParams();
            if (m12093m(childAt) && (!z10 || c8966f.f31261c)) {
                zM3163r |= m12095b(childAt, 3) ? this.f31247f.m3163r(childAt, -childAt.getWidth(), childAt.getTop()) : this.f31249g.m3163r(childAt, getWidth(), childAt.getTop());
                c8966f.f31261c = false;
            }
        }
        C8969i c8969i = this.f31251h;
        DrawerLayout.this.removeCallbacks(c8969i.f31270c);
        C8969i c8969i2 = this.f31252j;
        DrawerLayout.this.removeCallbacks(c8969i2.f31270c);
        if (zM3163r) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f31243d <= 0.0f) {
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
            if (this.f31246e0 == null) {
                this.f31246e0 = new Rect();
            }
            childAt.getHitRect(this.f31246e0);
            if (this.f31246e0.contains((int) x10, (int) y10) && !m12091k(childAt)) {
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
                        if (this.f31248f0 == null) {
                            this.f31248f0 = new Matrix();
                        }
                        matrix.invert(this.f31248f0);
                        motionEventObtain.transform(this.f31248f0);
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
        boolean zM12091k = m12091k(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zM12091k) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && m12093m(childAt) && childAt.getHeight() >= height) {
                    if (m12095b(childAt, 3)) {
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
        float f10 = this.f31243d;
        if (f10 > 0.0f && zM12091k) {
            int i13 = this.f31241c;
            Paint paint = this.f31245e;
            paint.setColor((((int) ((((-16777216) & i13) >>> 24) * f10)) << 24) | (i13 & 16777215));
            canvas.drawRect(i10, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    public final View m12098e(int i10) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((m12102i(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final View m12099f() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((C8966f) childAt.getLayoutParams()).f31262d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final View m12100g() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m12093m(childAt)) {
                if (!m12093m(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((C8966f) childAt.getLayoutParams()).f31260b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C8966f c8966f = new C8966f(-1, -1);
        c8966f.f31259a = 0;
        return c8966f;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C8966f) {
            C8966f c8966f = (C8966f) layoutParams;
            C8966f c8966f2 = new C8966f(c8966f);
            c8966f2.f31259a = 0;
            c8966f2.f31259a = c8966f.f31259a;
            return c8966f2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C8966f c8966f3 = new C8966f((ViewGroup.MarginLayoutParams) layoutParams);
            c8966f3.f31259a = 0;
            return c8966f3;
        }
        C8966f c8966f4 = new C8966f(layoutParams);
        c8966f4.f31259a = 0;
        return c8966f4;
    }

    public float getDrawerElevation() {
        return this.f31237a;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f31238a0;
    }

    /* JADX INFO: renamed from: h */
    public final int m12101h(View view) {
        if (!m12093m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i10 = ((C8966f) view.getLayoutParams()).f31259a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int layoutDirection = getLayoutDirection();
        if (i10 == 3) {
            int i11 = this.f31256y;
            if (i11 != 3) {
                return i11;
            }
            int i12 = layoutDirection == 0 ? this.f31230L : this.f31231M;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f31229H;
            if (i13 != 3) {
                return i13;
            }
            int i14 = layoutDirection == 0 ? this.f31231M : this.f31230L;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f31230L;
            if (i15 != 3) {
                return i15;
            }
            int i16 = layoutDirection == 0 ? this.f31256y : this.f31229H;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f31231M;
        if (i17 != 3) {
            return i17;
        }
        int i18 = layoutDirection == 0 ? this.f31229H : this.f31256y;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final int m12102i(View view) {
        int i10 = ((C8966f) view.getLayoutParams()).f31259a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return Gravity.getAbsoluteGravity(i10, getLayoutDirection());
    }

    /* JADX INFO: renamed from: n */
    public final void m12103n() {
        View viewM12098e = m12098e(8388611);
        if (viewM12098e != null) {
            m12104o(viewM12098e);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + m12090j(8388611));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m12104o(View view) {
        if (!m12093m(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C8966f c8966f = (C8966f) view.getLayoutParams();
        if (this.f31255x) {
            c8966f.f31260b = 1.0f;
            c8966f.f31262d = 1;
            m12108s(view, true);
            m12107r(view);
        } else {
            c8966f.f31262d |= 2;
            if (m12095b(view, 3)) {
                this.f31247f.m3163r(view, 0, view.getTop());
            } else {
                this.f31249g.m3163r(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f31255x = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f31255x = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f31242c0 || this.f31238a0 == null) {
            return;
        }
        WindowInsets windowInsets = this.f31240b0;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f31238a0.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f31238a0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewM3153h;
        int actionMasked = motionEvent.getActionMasked();
        C1884d c1884d = this.f31247f;
        boolean zM3162q = c1884d.m3162q(motionEvent) | this.f31249g.m3162q(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m12097d(true);
                this.f31232Q = false;
            } else if (actionMasked == 2) {
                int length = c1884d.f6082d.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if ((c1884d.f6089k & (1 << i10)) != 0) {
                        float f10 = c1884d.f6084f[i10] - c1884d.f6082d[i10];
                        float f11 = c1884d.f6085g[i10] - c1884d.f6083e[i10];
                        float f12 = (f11 * f11) + (f10 * f10);
                        int i11 = c1884d.f6080b;
                        if (f12 > i11 * i11) {
                            C8969i c8969i = this.f31251h;
                            DrawerLayout.this.removeCallbacks(c8969i.f31270c);
                            C8969i c8969i2 = this.f31252j;
                            DrawerLayout.this.removeCallbacks(c8969i2.f31270c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                m12097d(true);
                this.f31232Q = false;
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f31235V = x10;
            this.f31236W = y10;
            z10 = this.f31243d > 0.0f && (viewM3153h = c1884d.m3153h((int) x10, (int) y10)) != null && m12091k(viewM3153h);
            this.f31232Q = false;
        }
        if (!zM3162q && !z10) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (!((C8966f) getChildAt(i12).getLayoutParams()).f31261c) {
                }
            }
            if (!this.f31232Q) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || m12100g() == null) {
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
        View viewM12100g = m12100g();
        if (viewM12100g != null && m12101h(viewM12100g) == 0) {
            m12097d(false);
        }
        return viewM12100g != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        int i14;
        boolean z11 = true;
        this.f31254l = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C8966f c8966f = (C8966f) childAt.getLayoutParams();
                if (m12091k(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) c8966f).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) c8966f).topMargin, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8966f).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m12095b(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (c8966f.f31260b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (c8966f.f31260b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != c8966f.f31260b ? z11 : false;
                    int i19 = c8966f.f31259a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) c8966f).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = i20 - ((ViewGroup.MarginLayoutParams) c8966f).bottomMargin;
                            if (i23 > i24) {
                                i21 = i24 - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) c8966f).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) c8966f).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) c8966f).bottomMargin);
                    }
                    if (z12) {
                        m12106q(childAt, f10);
                    }
                    int i27 = c8966f.f31260b > 0.0f ? 0 : 4;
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
            C20728b c20728bMo31018k = C24877V.m30978h(null, rootWindowInsets).f84666a.mo31018k();
            C1884d c1884d = this.f31247f;
            c1884d.f6093o = Math.max(c1884d.f6094p, c20728bMo31018k.f67326a);
            C1884d c1884d2 = this.f31249g;
            c1884d2.f6093o = Math.max(c1884d2.f6094p, c20728bMo31018k.f67328c);
        }
        this.f31254l = false;
        this.f31255x = false;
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
        if (this.f31240b0 != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (getFitsSystemWindows()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C8966f c8966f = (C8966f) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(c8966f.f31259a, layoutDirection);
                    i12 = 1;
                    if (childAt.getFitsSystemWindows()) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = this.f31240b0;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i13, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i13, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = this.f31240b0;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i13, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i13, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c8966f).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c8966f).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c8966f).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c8966f).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                } else {
                    i12 = 1;
                }
                if (m12091k(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c8966f).leftMargin) - ((ViewGroup.MarginLayoutParams) c8966f).rightMargin, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c8966f).topMargin) - ((ViewGroup.MarginLayoutParams) c8966f).bottomMargin, C16311C.BUFFER_FLAG_ENCRYPTED));
                } else {
                    if (!m12093m(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i14 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fM30935d = C24861E.d.m30935d(childAt);
                    float f10 = this.f31237a;
                    if (fM30935d != f10) {
                        C24861E.d.m30942k(childAt, f10);
                    }
                    int iM12102i = m12102i(childAt) & 7;
                    int i17 = iM12102i == 3 ? i12 : i13;
                    if ((i17 != 0 && i15 != 0) || (i17 == 0 && i16 != 0)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m12090j(iM12102i) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (i17 != 0) {
                        i15 = i12;
                    } else {
                        i16 = i12;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f31239b + ((ViewGroup.MarginLayoutParams) c8966f).leftMargin + ((ViewGroup.MarginLayoutParams) c8966f).rightMargin, ((ViewGroup.MarginLayoutParams) c8966f).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) c8966f).topMargin + ((ViewGroup.MarginLayoutParams) c8966f).bottomMargin, ((ViewGroup.MarginLayoutParams) c8966f).height));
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
        View viewM12098e;
        if (!(parcelable instanceof C8967g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8967g c8967g = (C8967g) parcelable;
        super.onRestoreInstanceState(c8967g.f4562a);
        int i10 = c8967g.f31263c;
        if (i10 != 0 && (viewM12098e = m12098e(i10)) != null) {
            m12104o(viewM12098e);
        }
        int i11 = c8967g.f31264d;
        if (i11 != 3) {
            m12105p(i11, 3);
        }
        int i12 = c8967g.f31265e;
        if (i12 != 3) {
            m12105p(i12, 5);
        }
        int i13 = c8967g.f31266f;
        if (i13 != 3) {
            m12105p(i13, 8388611);
        }
        int i14 = c8967g.f31267g;
        if (i14 != 3) {
            m12105p(i14, 8388613);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8967g c8967g = new C8967g(super.onSaveInstanceState());
        c8967g.f31263c = 0;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C8966f c8966f = (C8966f) getChildAt(i10).getLayoutParams();
            int i11 = c8966f.f31262d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                c8967g.f31263c = c8966f.f31259a;
                break;
            }
        }
        c8967g.f31264d = this.f31256y;
        c8967g.f31265e = this.f31229H;
        c8967g.f31266f = this.f31230L;
        c8967g.f31267g = this.f31231M;
        return c8967g;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewM12099f;
        C1884d c1884d = this.f31247f;
        c1884d.m3155j(motionEvent);
        this.f31249g.m3155j(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f31235V = x10;
            this.f31236W = y10;
            this.f31232Q = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            m12097d(true);
            this.f31232Q = false;
            return true;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        View viewM3153h = c1884d.m3153h((int) x11, (int) y11);
        if (viewM3153h != null && m12091k(viewM3153h)) {
            float f10 = x11 - this.f31235V;
            float f11 = y11 - this.f31236W;
            int i10 = c1884d.f6080b;
            z10 = (f11 * f11) + (f10 * f10) >= ((float) (i10 * i10)) || (viewM12099f = m12099f()) == null || m12101h(viewM12099f) == 2;
        }
        m12097d(z10);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m12105p(int i10, int i11) {
        View viewM12098e;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, getLayoutDirection());
        if (i11 == 3) {
            this.f31256y = i10;
        } else if (i11 == 5) {
            this.f31229H = i10;
        } else if (i11 == 8388611) {
            this.f31230L = i10;
        } else if (i11 == 8388613) {
            this.f31231M = i10;
        }
        if (i10 != 0) {
            (absoluteGravity == 3 ? this.f31247f : this.f31249g).m3146a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewM12098e = m12098e(absoluteGravity)) != null) {
                m12104o(viewM12098e);
                return;
            }
            return;
        }
        View viewM12098e2 = m12098e(absoluteGravity);
        if (viewM12098e2 != null) {
            m12096c(viewM12098e2, true);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m12106q(View view, float f10) {
        C8966f c8966f = (C8966f) view.getLayoutParams();
        if (f10 == c8966f.f31260b) {
            return;
        }
        c8966f.f31260b = f10;
        ArrayList arrayList = this.f31234U;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC8965e) this.f31234U.get(size)).mo12114c(view, f10);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m12107r(View view) {
        C25281j.a aVar = C25281j.a.f86695n;
        C24861E.m30924i(view, aVar.m31347a());
        C24861E.m30921f(view, 0);
        if (!m12092l(view) || m12101h(view) == 2) {
            return;
        }
        C24861E.m30925j(view, aVar, this.f31250g0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            m12097d(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f31254l) {
            return;
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final void m12108s(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || m12093m(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    public void setDrawerElevation(float f10) {
        this.f31237a = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (m12093m(childAt)) {
                float f11 = this.f31237a;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.d.m30942k(childAt, f11);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC8965e interfaceC8965e) {
        ArrayList arrayList;
        InterfaceC8965e interfaceC8965e2 = this.f31233T;
        if (interfaceC8965e2 != null && (arrayList = this.f31234U) != null) {
            arrayList.remove(interfaceC8965e2);
        }
        if (interfaceC8965e != null) {
            m12094a(interfaceC8965e);
        }
        this.f31233T = interfaceC8965e;
    }

    public void setDrawerLockMode(int i10) {
        m12105p(i10, 3);
        m12105p(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f31241c = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f31238a0 = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f31238a0 = new ColorDrawable(i10);
        invalidate();
    }

    /* JADX INFO: renamed from: t */
    public final void m12109t(View view, int i10) {
        int i11;
        View rootView;
        int i12 = this.f31247f.f6079a;
        int i13 = this.f31249g.f6079a;
        if (i12 == 1 || i13 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (i12 != 2 && i13 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((C8966f) view.getLayoutParams()).f31260b;
            if (f10 == 0.0f) {
                C8966f c8966f = (C8966f) view.getLayoutParams();
                if ((c8966f.f31262d & 1) == 1) {
                    c8966f.f31262d = 0;
                    ArrayList arrayList = this.f31234U;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ((InterfaceC8965e) this.f31234U.get(size)).mo12113b(view);
                        }
                    }
                    m12108s(view, false);
                    m12107r(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f10 == 1.0f) {
                C8966f c8966f2 = (C8966f) view.getLayoutParams();
                if ((c8966f2.f31262d & 1) == 0) {
                    c8966f2.f31262d = 1;
                    ArrayList arrayList2 = this.f31234U;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            ((InterfaceC8965e) this.f31234U.get(size2)).mo12112a(view);
                        }
                    }
                    m12108s(view, true);
                    m12107r(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i11 != this.f31253k) {
            this.f31253k = i11;
            ArrayList arrayList3 = this.f31234U;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    ((InterfaceC8965e) this.f31234U.get(size3)).getClass();
                }
            }
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new C8964d();
        this.f31241c = -1728053248;
        this.f31245e = new Paint();
        this.f31255x = true;
        this.f31256y = 3;
        this.f31229H = 3;
        this.f31230L = 3;
        this.f31231M = 3;
        this.f31250g0 = new C8961a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f31239b = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        C8969i c8969i = new C8969i(3);
        this.f31251h = c8969i;
        C8969i c8969i2 = new C8969i(5);
        this.f31252j = c8969i2;
        C1884d c1884d = new C1884d(getContext(), this, c8969i);
        c1884d.f6080b = (int) (c1884d.f6080b * 1.0f);
        this.f31247f = c1884d;
        c1884d.f6095q = 1;
        c1884d.f6092n = f11;
        c8969i.f31269b = c1884d;
        C1884d c1884d2 = new C1884d(getContext(), this, c8969i2);
        c1884d2.f6080b = (int) (1.0f * c1884d2.f6080b);
        this.f31249g = c1884d2;
        c1884d2.f6095q = 2;
        c1884d2.f6092n = f11;
        c8969i2.f31269b = c1884d2;
        setFocusableInTouchMode(true);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setImportantForAccessibility(1);
        C24861E.m30926k(this, new C8963c());
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC8962b());
            setSystemUiVisibility(CFTypes.kCFStringEncodingWindowsLatin1);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f31227h0);
            try {
                this.f31238a0 = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C4576a.f15472a, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.f31237a = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f31237a = getResources().getDimension(com.apple.android.music.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f31244d0 = new ArrayList<>();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th3;
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f31238a0 = i10 != 0 ? getContext().getDrawable(i10) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C8966f c8966f = new C8966f(context, attributeSet);
        c8966f.f31259a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f31228i0);
        c8966f.f31259a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return c8966f;
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$h */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC8968h implements InterfaceC8965e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
        /* JADX INFO: renamed from: a */
        public void mo12112a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
        /* JADX INFO: renamed from: b */
        public void mo12113b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
        /* JADX INFO: renamed from: c */
        public void mo12114c(View view, float f10) {
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
    }
}
