package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.C9379A;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import p005A5.InterfaceC0074j;
import p027B5.C0242c;
import p027B5.C0243d;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;
import p965y2.InterfaceC25283l;
import p989z5.C25749a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: H */
    public C0242c f34473H;

    /* JADX INFO: renamed from: L */
    public C9542c f34474L;

    /* JADX INFO: renamed from: M */
    public RecyclerView.AbstractC9410k f34475M;

    /* JADX INFO: renamed from: Q */
    public boolean f34476Q;

    /* JADX INFO: renamed from: T */
    public boolean f34477T;

    /* JADX INFO: renamed from: U */
    public int f34478U;

    /* JADX INFO: renamed from: V */
    public C9534h f34479V;

    /* JADX INFO: renamed from: a */
    public final Rect f34480a;

    /* JADX INFO: renamed from: b */
    public final Rect f34481b;

    /* JADX INFO: renamed from: c */
    public final C9540a f34482c;

    /* JADX INFO: renamed from: d */
    public int f34483d;

    /* JADX INFO: renamed from: e */
    public boolean f34484e;

    /* JADX INFO: renamed from: f */
    public final C9527a f34485f;

    /* JADX INFO: renamed from: g */
    public C9532f f34486g;

    /* JADX INFO: renamed from: h */
    public int f34487h;

    /* JADX INFO: renamed from: j */
    public Parcelable f34488j;

    /* JADX INFO: renamed from: k */
    public C9537k f34489k;

    /* JADX INFO: renamed from: l */
    public C9536j f34490l;

    /* JADX INFO: renamed from: x */
    public C9543d f34491x;

    /* JADX INFO: renamed from: y */
    public C9540a f34492y;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C9527a extends AbstractC9531e {
        public C9527a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9531e, androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public final void mo206a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f34484e = true;
            viewPager2.f34491x.f34525l = true;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C9528b extends AbstractC9533g {
        public C9528b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: a */
        public final void mo215a(int i10) {
            if (i10 == 0) {
                ViewPager2.this.m13908f();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: c */
        public final void mo216c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f34483d != i10) {
                viewPager2.f34483d = i10;
                viewPager2.f34479V.m13910a();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C9529c extends AbstractC9533g {
        public C9529c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: c */
        public final void mo216c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.clearFocus();
            if (viewPager2.hasFocus()) {
                viewPager2.f34489k.requestFocus(2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$d */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class AbstractC9530d {
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9531e extends RecyclerView.AbstractC9407h {
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public abstract void mo206a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: b */
        public final void mo207b(int i10, int i11) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: c */
        public final void mo208c(int i10, int i11, Object obj) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: e */
        public final void mo210e(int i10, int i11) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            mo206a();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C9532f extends LinearLayoutManager {
        public C9532f() {
            super(1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: E0 */
        public final boolean mo13576E0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: U0 */
        public final void mo13387U0(RecyclerView.C9425z c9425z, int[] iArr) {
            ViewPager2 viewPager2 = ViewPager2.this;
            int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo13387U0(c9425z, iArr);
                return;
            }
            int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: k0 */
        public final void mo13347k0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, C25281j c25281j) {
            super.mo13347k0(c9420u, c9425z, c25281j);
            ViewPager2.this.f34479V.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: y0 */
        public final boolean mo13603y0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, int i10, Bundle bundle) {
            ViewPager2.this.f34479V.getClass();
            return super.mo13603y0(c9420u, c9425z, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$h */
    /* JADX INFO: compiled from: MusicApp */
    public class C9534h extends AbstractC9530d {

        /* JADX INFO: renamed from: a */
        public final a f34497a = new a();

        /* JADX INFO: renamed from: b */
        public final b f34498b = new b();

        /* JADX INFO: renamed from: c */
        public C9544e f34499c;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements InterfaceC25283l {
            public a() {
            }

            @Override // p965y2.InterfaceC25283l
            /* JADX INFO: renamed from: a */
            public final boolean mo1208a(View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f34477T) {
                    viewPager2.m13907e(currentItem, true);
                }
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$h$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements InterfaceC25283l {
            public b() {
            }

            @Override // p965y2.InterfaceC25283l
            /* JADX INFO: renamed from: a */
            public final boolean mo1208a(View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f34477T) {
                    viewPager2.m13907e(currentItem, true);
                }
                return true;
            }
        }

        public C9534h() {
        }

        /* JADX INFO: renamed from: a */
        public final void m13910a() {
            int iMo8627d;
            int i10 = R.id.accessibilityActionPageLeft;
            ViewPager2 viewPager2 = ViewPager2.this;
            C24861E.m30924i(viewPager2, R.id.accessibilityActionPageLeft);
            C24861E.m30921f(viewPager2, 0);
            C24861E.m30924i(viewPager2, R.id.accessibilityActionPageRight);
            C24861E.m30921f(viewPager2, 0);
            C24861E.m30924i(viewPager2, R.id.accessibilityActionPageUp);
            C24861E.m30921f(viewPager2, 0);
            C24861E.m30924i(viewPager2, R.id.accessibilityActionPageDown);
            C24861E.m30921f(viewPager2, 0);
            if (viewPager2.getAdapter() == null || (iMo8627d = viewPager2.getAdapter().mo8627d()) == 0 || !viewPager2.f34477T) {
                return;
            }
            int orientation = viewPager2.getOrientation();
            b bVar = this.f34498b;
            a aVar = this.f34497a;
            if (orientation != 0) {
                if (viewPager2.f34483d < iMo8627d - 1) {
                    C24861E.m30925j(viewPager2, new C25281j.a(R.id.accessibilityActionPageDown, (String) null), aVar);
                }
                if (viewPager2.f34483d > 0) {
                    C24861E.m30925j(viewPager2, new C25281j.a(R.id.accessibilityActionPageUp, (String) null), bVar);
                    return;
                }
                return;
            }
            boolean z10 = viewPager2.f34486g.m13589U() == 1;
            int i11 = z10 ? 16908360 : 16908361;
            if (z10) {
                i10 = 16908361;
            }
            if (viewPager2.f34483d < iMo8627d - 1) {
                C24861E.m30925j(viewPager2, new C25281j.a(i11, (String) null), aVar);
            }
            if (viewPager2.f34483d > 0) {
                C24861E.m30925j(viewPager2, new C25281j.a(i10, (String) null), bVar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9535i {
        /* JADX INFO: renamed from: a */
        void mo13911a(View view, float f10);
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j */
    /* JADX INFO: compiled from: MusicApp */
    public class C9536j extends C9379A {
        public C9536j() {
        }

        @Override // androidx.recyclerview.widget.C9379A, androidx.recyclerview.widget.AbstractC9385G
        /* JADX INFO: renamed from: f */
        public final View mo13290f(RecyclerView.AbstractC9413n abstractC9413n) {
            Object obj = ViewPager2.this.f34473H.f879b;
            return super.mo13290f(abstractC9413n);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$k */
    /* JADX INFO: compiled from: MusicApp */
    public class C9537k extends RecyclerView {
        public C9537k(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public final CharSequence getAccessibilityClassName() {
            ViewPager2.this.f34479V.getClass();
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            ViewPager2 viewPager2 = ViewPager2.this;
            accessibilityEvent.setFromIndex(viewPager2.f34483d);
            accessibilityEvent.setToIndex(viewPager2.f34483d);
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f34477T && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f34477T && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$m */
    /* JADX INFO: compiled from: MusicApp */
    public static class RunnableC9539m implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f34508a;

        /* JADX INFO: renamed from: b */
        public final C9537k f34509b;

        public RunnableC9539m(int i10, C9537k c9537k) {
            this.f34508a = i10;
            this.f34509b = c9537k;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f34509b.m13499u0(this.f34508a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f34480a = new Rect();
        this.f34481b = new Rect();
        this.f34482c = new C9540a();
        this.f34484e = false;
        this.f34485f = new C9527a();
        this.f34487h = -1;
        this.f34475M = null;
        this.f34476Q = false;
        this.f34477T = true;
        this.f34478U = -1;
        m13903a(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m13903a(Context context, AttributeSet attributeSet) {
        int i10 = 0;
        this.f34479V = new C9534h();
        C9537k c9537k = new C9537k(context);
        this.f34489k = c9537k;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c9537k.setId(View.generateViewId());
        this.f34489k.setDescendantFocusability(131072);
        C9532f c9532f = new C9532f();
        this.f34486g = c9532f;
        this.f34489k.setLayoutManager(c9532f);
        this.f34489k.setScrollingTouchSlop(1);
        int[] iArr = C25749a.f89187a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f34489k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f34489k.m13474h(new C0243d());
            C9543d c9543d = new C9543d(this);
            this.f34491x = c9543d;
            this.f34473H = new C0242c(c9543d, i10);
            C9536j c9536j = new C9536j();
            this.f34490l = c9536j;
            c9536j.mo13319b(this.f34489k);
            this.f34489k.m13478j(this.f34491x);
            C9540a c9540a = new C9540a();
            this.f34492y = c9540a;
            this.f34491x.f34514a = c9540a;
            C9528b c9528b = new C9528b();
            C9529c c9529c = new C9529c();
            this.f34492y.f34510a.add(c9528b);
            this.f34492y.f34510a.add(c9529c);
            C9534h c9534h = this.f34479V;
            C9537k c9537k2 = this.f34489k;
            c9534h.getClass();
            c9537k2.setImportantForAccessibility(2);
            c9534h.f34499c = new C9544e(c9534h);
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            C9540a c9540a2 = this.f34492y;
            c9540a2.f34510a.add(this.f34482c);
            C9542c c9542c = new C9542c(this.f34486g);
            this.f34474L = c9542c;
            this.f34492y.f34510a.add(c9542c);
            C9537k c9537k3 = this.f34489k;
            attachViewToParent(c9537k3, 0, c9537k3.getLayoutParams());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13904b(AbstractC9533g abstractC9533g) {
        this.f34482c.f34510a.add(abstractC9533g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m13905c() {
        RecyclerView.AbstractC9405f adapter;
        if (this.f34487h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f34488j;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC0074j) {
                ((InterfaceC0074j) adapter).mo193b(parcelable);
            }
            this.f34488j = null;
        }
        int iMax = Math.max(0, Math.min(this.f34487h, adapter.mo8627d() - 1));
        this.f34483d = iMax;
        this.f34487h = -1;
        this.f34489k.m13491q0(iMax);
        this.f34479V.m13910a();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f34489k.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f34489k.canScrollVertically(i10);
    }

    /* JADX INFO: renamed from: d */
    public final void m13906d(int i10, boolean z10) {
        Object obj = this.f34473H.f879b;
        m13907e(i10, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof C9538l) {
            int i10 = ((C9538l) parcelable).f34505a;
            sparseArray.put(this.f34489k.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m13905c();
    }

    /* JADX INFO: renamed from: e */
    public final void m13907e(int i10, boolean z10) {
        C9540a c9540a;
        RecyclerView.AbstractC9405f adapter = getAdapter();
        if (adapter == null) {
            if (this.f34487h != -1) {
                this.f34487h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.mo8627d() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.mo8627d() - 1);
        int i11 = this.f34483d;
        if (iMin == i11 && this.f34491x.f34519f == 0) {
            return;
        }
        if (iMin == i11 && z10) {
            return;
        }
        double d10 = i11;
        this.f34483d = iMin;
        this.f34479V.m13910a();
        C9543d c9543d = this.f34491x;
        if (c9543d.f34519f != 0) {
            c9543d.m13914g();
            C9543d.a aVar = c9543d.f34520g;
            d10 = ((double) aVar.f34526a) + ((double) aVar.f34527b);
        }
        C9543d c9543d2 = this.f34491x;
        c9543d2.getClass();
        c9543d2.f34518e = z10 ? 2 : 3;
        boolean z11 = c9543d2.f34522i != iMin;
        c9543d2.f34522i = iMin;
        c9543d2.m13912e(2);
        if (z11 && (c9540a = c9543d2.f34514a) != null) {
            c9540a.mo216c(iMin);
        }
        if (!z10) {
            this.f34489k.m13491q0(iMin);
            return;
        }
        double d11 = iMin;
        if (Math.abs(d11 - d10) <= 3.0d) {
            this.f34489k.m13499u0(iMin);
            return;
        }
        this.f34489k.m13491q0(d11 > d10 ? iMin - 3 : iMin + 3);
        C9537k c9537k = this.f34489k;
        c9537k.post(new RunnableC9539m(iMin, c9537k));
    }

    /* JADX INFO: renamed from: f */
    public final void m13908f() {
        C9536j c9536j = this.f34490l;
        if (c9536j == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo13290f = c9536j.mo13290f(this.f34486g);
        if (viewMo13290f == null) {
            return;
        }
        this.f34486g.getClass();
        int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewMo13290f);
        if (iM13566V != this.f34483d && getScrollState() == 0) {
            this.f34492y.mo216c(iM13566V);
        }
        this.f34484e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f34479V.getClass();
        this.f34479V.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.AbstractC9405f getAdapter() {
        return this.f34489k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f34483d;
    }

    public int getItemDecorationCount() {
        return this.f34489k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f34478U;
    }

    public int getOrientation() {
        return this.f34486g.f33586M;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        C9537k c9537k = this.f34489k;
        if (getOrientation() == 0) {
            height = c9537k.getWidth() - c9537k.getPaddingLeft();
            paddingBottom = c9537k.getPaddingRight();
        } else {
            height = c9537k.getHeight() - c9537k.getPaddingTop();
            paddingBottom = c9537k.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f34491x.f34519f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iMo8627d;
        int iMo8627d2;
        int iMo8627d3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = ViewPager2.this;
        if (viewPager2.getAdapter() == null) {
            iMo8627d = 0;
            iMo8627d2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iMo8627d = viewPager2.getAdapter().mo8627d();
            iMo8627d2 = 0;
        } else {
            iMo8627d2 = viewPager2.getAdapter().mo8627d();
            iMo8627d = 0;
        }
        accessibilityNodeInfo.setCollectionInfo(C25281j.d.m31355a(iMo8627d, iMo8627d2, 0).f86704a);
        RecyclerView.AbstractC9405f adapter = viewPager2.getAdapter();
        if (adapter == null || (iMo8627d3 = adapter.mo8627d()) == 0 || !viewPager2.f34477T) {
            return;
        }
        if (viewPager2.f34483d > 0) {
            accessibilityNodeInfo.addAction(C16311C.ROLE_FLAG_EASY_TO_READ);
        }
        if (viewPager2.f34483d < iMo8627d3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f34489k.getMeasuredWidth();
        int measuredHeight = this.f34489k.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f34480a;
        rect.left = paddingLeft;
        rect.right = (i12 - i10) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i13 - i11) - getPaddingBottom();
        Rect rect2 = this.f34481b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f34489k.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f34484e) {
            m13908f();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChild(this.f34489k, i10, i11);
        int measuredWidth = this.f34489k.getMeasuredWidth();
        int measuredHeight = this.f34489k.getMeasuredHeight();
        int measuredState = this.f34489k.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C9538l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C9538l c9538l = (C9538l) parcelable;
        super.onRestoreInstanceState(c9538l.getSuperState());
        this.f34487h = c9538l.f34506b;
        this.f34488j = c9538l.f34507c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C9538l c9538l = new C9538l(super.onSaveInstanceState());
        c9538l.f34505a = this.f34489k.getId();
        int i10 = this.f34487h;
        if (i10 == -1) {
            i10 = this.f34483d;
        }
        c9538l.f34506b = i10;
        Parcelable parcelable = this.f34488j;
        if (parcelable != null) {
            c9538l.f34507c = parcelable;
            return c9538l;
        }
        Object adapter = this.f34489k.getAdapter();
        if (adapter instanceof InterfaceC0074j) {
            c9538l.f34507c = ((InterfaceC0074j) adapter).mo192a();
        }
        return c9538l;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        this.f34479V.getClass();
        if (i10 != 8192 && i10 != 4096) {
            return super.performAccessibilityAction(i10, bundle);
        }
        C9534h c9534h = this.f34479V;
        c9534h.getClass();
        if (i10 != 8192 && i10 != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = ViewPager2.this;
        int currentItem = i10 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.f34477T) {
            viewPager2.m13907e(currentItem, true);
        }
        return true;
    }

    public void setAdapter(RecyclerView.AbstractC9405f abstractC9405f) {
        RecyclerView.AbstractC9405f adapter = this.f34489k.getAdapter();
        C9534h c9534h = this.f34479V;
        if (adapter != null) {
            adapter.m13540v(c9534h.f34499c);
        } else {
            c9534h.getClass();
        }
        C9527a c9527a = this.f34485f;
        if (adapter != null) {
            adapter.m13540v(c9527a);
        }
        this.f34489k.setAdapter(abstractC9405f);
        this.f34483d = 0;
        m13905c();
        C9534h c9534h2 = this.f34479V;
        c9534h2.m13910a();
        if (abstractC9405f != null) {
            abstractC9405f.m13538t(c9534h2.f34499c);
        }
        if (abstractC9405f != null) {
            abstractC9405f.m13538t(c9527a);
        }
    }

    public void setCurrentItem(int i10) {
        m13906d(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f34479V.m13910a();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f34478U = i10;
        this.f34489k.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f34486g.m13420v1(i10);
        this.f34479V.m13910a();
    }

    public void setPageTransformer(InterfaceC9535i interfaceC9535i) {
        if (interfaceC9535i != null) {
            if (!this.f34476Q) {
                this.f34475M = this.f34489k.getItemAnimator();
                this.f34476Q = true;
            }
            this.f34489k.setItemAnimator(null);
        } else if (this.f34476Q) {
            this.f34489k.setItemAnimator(this.f34475M);
            this.f34475M = null;
            this.f34476Q = false;
        }
        C9542c c9542c = this.f34474L;
        if (interfaceC9535i == c9542c.f34513b) {
            return;
        }
        c9542c.f34513b = interfaceC9535i;
        if (interfaceC9535i == null) {
            return;
        }
        C9543d c9543d = this.f34491x;
        c9543d.m13914g();
        C9543d.a aVar = c9543d.f34520g;
        double d10 = ((double) aVar.f34526a) + ((double) aVar.f34527b);
        int i10 = (int) d10;
        float f10 = (float) (d10 - ((double) i10));
        this.f34474L.mo13909b(f10, i10, Math.round(getPageSize() * f10));
    }

    public void setUserInputEnabled(boolean z10) {
        this.f34477T = z10;
        this.f34479V.m13910a();
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9538l extends View.BaseSavedState {
        public static final Parcelable.Creator<C9538l> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f34505a;

        /* JADX INFO: renamed from: b */
        public int f34506b;

        /* JADX INFO: renamed from: c */
        public Parcelable f34507c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f34505a);
            parcel.writeInt(this.f34506b);
            parcel.writeParcelable(this.f34507c, i10);
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$l$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Parcelable.ClassLoaderCreator<C9538l> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                C9538l c9538l = new C9538l(parcel, null);
                c9538l.f34505a = parcel.readInt();
                c9538l.f34506b = parcel.readInt();
                c9538l.f34507c = parcel.readParcelable(null);
                return c9538l;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C9538l[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C9538l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                C9538l c9538l = new C9538l(parcel, classLoader);
                c9538l.f34505a = parcel.readInt();
                c9538l.f34506b = parcel.readInt();
                c9538l.f34507c = parcel.readParcelable(classLoader);
                return c9538l;
            }
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34480a = new Rect();
        this.f34481b = new Rect();
        this.f34482c = new C9540a();
        this.f34484e = false;
        this.f34485f = new C9527a();
        this.f34487h = -1;
        this.f34475M = null;
        this.f34476Q = false;
        this.f34477T = true;
        this.f34478U = -1;
        m13903a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34480a = new Rect();
        this.f34481b = new Rect();
        this.f34482c = new C9540a();
        this.f34484e = false;
        this.f34485f = new C9527a();
        this.f34487h = -1;
        this.f34475M = null;
        this.f34476Q = false;
        this.f34477T = true;
        this.f34478U = -1;
        m13903a(context, attributeSet);
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9533g {
        /* JADX INFO: renamed from: a */
        public void mo215a(int i10) {
        }

        /* JADX INFO: renamed from: c */
        public void mo216c(int i10) {
        }

        /* JADX INFO: renamed from: b */
        public void mo13909b(float f10, int i10, int i11) {
        }
    }
}
