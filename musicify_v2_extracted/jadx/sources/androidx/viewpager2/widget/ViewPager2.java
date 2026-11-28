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
import androidx.recyclerview.widget.A;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public B5.c f33955H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public androidx.viewpager2.widget.c f33956L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public RecyclerView.k f33957M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f33958Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f33959T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f33960U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public h f33961V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f33962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f33963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager2.widget.a f33964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f33967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f33968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33969h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Parcelable f33970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f33971k;
    public j l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.viewpager2.widget.d f33972x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.viewpager2.widget.a f33973y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends e {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e, androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f33966e = true;
            viewPager2.f33972x.l = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends g {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void a(int i10) {
            if (i10 == 0) {
                ViewPager2.this.f();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f33965d != i10) {
                viewPager2.f33965d = i10;
                viewPager2.f33961V.a();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends g {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.clearFocus();
            if (viewPager2.hasFocus()) {
                viewPager2.f33971k.requestFocus(2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends RecyclerView.h {
        @Override // androidx.recyclerview.widget.RecyclerView.h
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends LinearLayoutManager {
        public f() {
            super(1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final boolean E0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void U0(RecyclerView.z zVar, int[] iArr) {
            ViewPager2 viewPager2 = ViewPager2.this;
            int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.U0(zVar, iArr);
                return;
            }
            int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final void k0(RecyclerView.u uVar, RecyclerView.z zVar, p488y2.j jVar) {
            super.k0(uVar, zVar, jVar);
            ViewPager2.this.f33961V.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final boolean y0(RecyclerView.u uVar, RecyclerView.z zVar, int i10, Bundle bundle) {
            ViewPager2.this.f33961V.getClass();
            return super.y0(uVar, zVar, i10, bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f33978a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f33979b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.viewpager2.widget.e f33980c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements p488y2.l {
            public a() {
            }

            @Override // p488y2.l
            public final boolean a(View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f33959T) {
                    viewPager2.e(currentItem, true);
                }
                return true;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements p488y2.l {
            public b() {
            }

            @Override // p488y2.l
            public final boolean a(View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f33959T) {
                    viewPager2.e(currentItem, true);
                }
                return true;
            }
        }

        public h() {
        }

        public final void a() {
            int iD;
            int i10 = R.id.accessibilityActionPageLeft;
            ViewPager2 viewPager2 = ViewPager2.this;
            E.i(viewPager2, R.id.accessibilityActionPageLeft);
            E.f(viewPager2, 0);
            E.i(viewPager2, R.id.accessibilityActionPageRight);
            E.f(viewPager2, 0);
            E.i(viewPager2, R.id.accessibilityActionPageUp);
            E.f(viewPager2, 0);
            E.i(viewPager2, R.id.accessibilityActionPageDown);
            E.f(viewPager2, 0);
            if (viewPager2.getAdapter() == null || (iD = viewPager2.getAdapter().d()) == 0 || !viewPager2.f33959T) {
                return;
            }
            int orientation = viewPager2.getOrientation();
            b bVar = this.f33979b;
            a aVar = this.f33978a;
            if (orientation != 0) {
                if (viewPager2.f33965d < iD - 1) {
                    E.j(viewPager2, new y2.j.a(R.id.accessibilityActionPageDown, (String) null), aVar);
                }
                if (viewPager2.f33965d > 0) {
                    E.j(viewPager2, new y2.j.a(R.id.accessibilityActionPageUp, (String) null), bVar);
                    return;
                }
                return;
            }
            boolean z10 = viewPager2.f33968g.U() == 1;
            int i11 = z10 ? 16908360 : 16908361;
            if (z10) {
                i10 = 16908361;
            }
            if (viewPager2.f33965d < iD - 1) {
                E.j(viewPager2, new y2.j.a(i11, (String) null), aVar);
            }
            if (viewPager2.f33965d > 0) {
                E.j(viewPager2, new y2.j.a(i10, (String) null), bVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        void a(View view, float f10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j extends A {
        public j() {
        }

        @Override // androidx.recyclerview.widget.A, androidx.recyclerview.widget.G
        public final View f(RecyclerView.n nVar) {
            Object obj = ViewPager2.this.f33955H.f898b;
            return super.f(nVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k extends RecyclerView {
        public k(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public final CharSequence getAccessibilityClassName() {
            ViewPager2.this.f33961V.getClass();
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            ViewPager2 viewPager2 = ViewPager2.this;
            accessibilityEvent.setFromIndex(viewPager2.f33965d);
            accessibilityEvent.setToIndex(viewPager2.f33965d);
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f33959T && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f33959T && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k f33990b;

        public m(int i10, k kVar) {
            this.f33989a = i10;
            this.f33990b = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f33990b.u0(this.f33989a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f33962a = new Rect();
        this.f33963b = new Rect();
        this.f33964c = new androidx.viewpager2.widget.a();
        this.f33966e = false;
        this.f33967f = new a();
        this.f33969h = -1;
        this.f33957M = null;
        this.f33958Q = false;
        this.f33959T = true;
        this.f33960U = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        int i10 = 0;
        this.f33961V = new h();
        k kVar = new k(context);
        this.f33971k = kVar;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        kVar.setId(View.generateViewId());
        this.f33971k.setDescendantFocusability(131072);
        f fVar = new f();
        this.f33968g = fVar;
        this.f33971k.setLayoutManager(fVar);
        this.f33971k.setScrollingTouchSlop(1);
        int[] iArr = p511z5.a.f87242a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f33971k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f33971k.h(new B5.d());
            androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this);
            this.f33972x = dVar;
            this.f33955H = new B5.c(dVar, i10);
            j jVar = new j();
            this.l = jVar;
            jVar.b(this.f33971k);
            this.f33971k.j(this.f33972x);
            androidx.viewpager2.widget.a aVar = new androidx.viewpager2.widget.a();
            this.f33973y = aVar;
            this.f33972x.f33995a = aVar;
            b bVar = new b();
            c cVar = new c();
            this.f33973y.f33991a.add(bVar);
            this.f33973y.f33991a.add(cVar);
            h hVar = this.f33961V;
            k kVar2 = this.f33971k;
            hVar.getClass();
            kVar2.setImportantForAccessibility(2);
            hVar.f33980c = new androidx.viewpager2.widget.e(hVar);
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            androidx.viewpager2.widget.a aVar2 = this.f33973y;
            aVar2.f33991a.add(this.f33964c);
            androidx.viewpager2.widget.c cVar2 = new androidx.viewpager2.widget.c(this.f33968g);
            this.f33956L = cVar2;
            this.f33973y.f33991a.add(cVar2);
            k kVar3 = this.f33971k;
            attachViewToParent(kVar3, 0, kVar3.getLayoutParams());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void b(g gVar) {
        this.f33964c.f33991a.add(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        RecyclerView.f adapter;
        if (this.f33969h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f33970j;
        if (parcelable != null) {
            if (adapter instanceof A5.j) {
                ((A5.j) adapter).b(parcelable);
            }
            this.f33970j = null;
        }
        int iMax = Math.max(0, Math.min(this.f33969h, adapter.d() - 1));
        this.f33965d = iMax;
        this.f33969h = -1;
        this.f33971k.q0(iMax);
        this.f33961V.a();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f33971k.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f33971k.canScrollVertically(i10);
    }

    public final void d(int i10, boolean z10) {
        Object obj = this.f33955H.f898b;
        e(i10, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof l) {
            int i10 = ((l) parcelable).f33986a;
            sparseArray.put(this.f33971k.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        c();
    }

    public final void e(int i10, boolean z10) {
        androidx.viewpager2.widget.a aVar;
        RecyclerView.f adapter = getAdapter();
        if (adapter == null) {
            if (this.f33969h != -1) {
                this.f33969h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.d() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.d() - 1);
        int i11 = this.f33965d;
        if (iMin == i11 && this.f33972x.f34000f == 0) {
            return;
        }
        if (iMin == i11 && z10) {
            return;
        }
        double d10 = i11;
        this.f33965d = iMin;
        this.f33961V.a();
        androidx.viewpager2.widget.d dVar = this.f33972x;
        if (dVar.f34000f != 0) {
            dVar.g();
            androidx.viewpager2.widget.d.a aVar2 = dVar.f34001g;
            d10 = ((double) aVar2.f34006a) + ((double) aVar2.f34007b);
        }
        androidx.viewpager2.widget.d dVar2 = this.f33972x;
        dVar2.getClass();
        dVar2.f33999e = z10 ? 2 : 3;
        boolean z11 = dVar2.f34003i != iMin;
        dVar2.f34003i = iMin;
        dVar2.e(2);
        if (z11 && (aVar = dVar2.f33995a) != null) {
            aVar.c(iMin);
        }
        if (!z10) {
            this.f33971k.q0(iMin);
            return;
        }
        double d11 = iMin;
        if (Math.abs(d11 - d10) <= 3.0d) {
            this.f33971k.u0(iMin);
            return;
        }
        this.f33971k.q0(d11 > d10 ? iMin - 3 : iMin + 3);
        k kVar = this.f33971k;
        kVar.post(new m(iMin, kVar));
    }

    public final void f() {
        j jVar = this.l;
        if (jVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewF = jVar.f(this.f33968g);
        if (viewF == null) {
            return;
        }
        this.f33968g.getClass();
        int iV = RecyclerView.n.V(viewF);
        if (iV != this.f33965d && getScrollState() == 0) {
            this.f33973y.c(iV);
        }
        this.f33966e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f33961V.getClass();
        this.f33961V.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.f getAdapter() {
        return this.f33971k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f33965d;
    }

    public int getItemDecorationCount() {
        return this.f33971k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f33960U;
    }

    public int getOrientation() {
        return this.f33968g.f33085M;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        k kVar = this.f33971k;
        if (getOrientation() == 0) {
            height = kVar.getWidth() - kVar.getPaddingLeft();
            paddingBottom = kVar.getPaddingRight();
        } else {
            height = kVar.getHeight() - kVar.getPaddingTop();
            paddingBottom = kVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f33972x.f34000f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iD;
        int iD2;
        int iD3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = ViewPager2.this;
        if (viewPager2.getAdapter() == null) {
            iD = 0;
            iD2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iD = viewPager2.getAdapter().d();
            iD2 = 0;
        } else {
            iD2 = viewPager2.getAdapter().d();
            iD = 0;
        }
        accessibilityNodeInfo.setCollectionInfo(y2.j.d.a(iD, iD2, 0).f84818a);
        RecyclerView.f adapter = viewPager2.getAdapter();
        if (adapter == null || (iD3 = adapter.d()) == 0 || !viewPager2.f33959T) {
            return;
        }
        if (viewPager2.f33965d > 0) {
            accessibilityNodeInfo.addAction(C.ROLE_FLAG_EASY_TO_READ);
        }
        if (viewPager2.f33965d < iD3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f33971k.getMeasuredWidth();
        int measuredHeight = this.f33971k.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f33962a;
        rect.left = paddingLeft;
        rect.right = (i12 - i10) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i13 - i11) - getPaddingBottom();
        Rect rect2 = this.f33963b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f33971k.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f33966e) {
            f();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChild(this.f33971k, i10, i11);
        int measuredWidth = this.f33971k.getMeasuredWidth();
        int measuredHeight = this.f33971k.getMeasuredHeight();
        int measuredState = this.f33971k.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.getSuperState());
        this.f33969h = lVar.f33987b;
        this.f33970j = lVar.f33988c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f33986a = this.f33971k.getId();
        int i10 = this.f33969h;
        if (i10 == -1) {
            i10 = this.f33965d;
        }
        lVar.f33987b = i10;
        Parcelable parcelable = this.f33970j;
        if (parcelable != null) {
            lVar.f33988c = parcelable;
            return lVar;
        }
        Object adapter = this.f33971k.getAdapter();
        if (adapter instanceof A5.j) {
            lVar.f33988c = ((A5.j) adapter).a();
        }
        return lVar;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        this.f33961V.getClass();
        if (i10 != 8192 && i10 != 4096) {
            return super.performAccessibilityAction(i10, bundle);
        }
        h hVar = this.f33961V;
        hVar.getClass();
        if (i10 != 8192 && i10 != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = ViewPager2.this;
        int currentItem = i10 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.f33959T) {
            viewPager2.e(currentItem, true);
        }
        return true;
    }

    public void setAdapter(RecyclerView.f fVar) {
        RecyclerView.f adapter = this.f33971k.getAdapter();
        h hVar = this.f33961V;
        if (adapter != null) {
            adapter.v(hVar.f33980c);
        } else {
            hVar.getClass();
        }
        a aVar = this.f33967f;
        if (adapter != null) {
            adapter.v(aVar);
        }
        this.f33971k.setAdapter(fVar);
        this.f33965d = 0;
        c();
        h hVar2 = this.f33961V;
        hVar2.a();
        if (fVar != null) {
            fVar.t(hVar2.f33980c);
        }
        if (fVar != null) {
            fVar.t(aVar);
        }
    }

    public void setCurrentItem(int i10) {
        d(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f33961V.a();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f33960U = i10;
        this.f33971k.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f33968g.v1(i10);
        this.f33961V.a();
    }

    public void setPageTransformer(i iVar) {
        if (iVar != null) {
            if (!this.f33958Q) {
                this.f33957M = this.f33971k.getItemAnimator();
                this.f33958Q = true;
            }
            this.f33971k.setItemAnimator(null);
        } else if (this.f33958Q) {
            this.f33971k.setItemAnimator(this.f33957M);
            this.f33957M = null;
            this.f33958Q = false;
        }
        androidx.viewpager2.widget.c cVar = this.f33956L;
        if (iVar == cVar.f33994b) {
            return;
        }
        cVar.f33994b = iVar;
        if (iVar == null) {
            return;
        }
        androidx.viewpager2.widget.d dVar = this.f33972x;
        dVar.g();
        androidx.viewpager2.widget.d.a aVar = dVar.f34001g;
        double d10 = ((double) aVar.f34006a) + ((double) aVar.f34007b);
        int i10 = (int) d10;
        float f10 = (float) (d10 - ((double) i10));
        this.f33956L.b(f10, i10, Math.round(getPageSize() * f10));
    }

    public void setUserInputEnabled(boolean z10) {
        this.f33959T = z10;
        this.f33961V.a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends View.BaseSavedState {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f33988c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f33986a);
            parcel.writeInt(this.f33987b);
            parcel.writeParcelable(this.f33988c, i10);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Parcelable.ClassLoaderCreator<l> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                l lVar = new l(parcel, null);
                lVar.f33986a = parcel.readInt();
                lVar.f33987b = parcel.readInt();
                lVar.f33988c = parcel.readParcelable(null);
                return lVar;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new l[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                l lVar = new l(parcel, classLoader);
                lVar.f33986a = parcel.readInt();
                lVar.f33987b = parcel.readInt();
                lVar.f33988c = parcel.readParcelable(classLoader);
                return lVar;
            }
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33962a = new Rect();
        this.f33963b = new Rect();
        this.f33964c = new androidx.viewpager2.widget.a();
        this.f33966e = false;
        this.f33967f = new a();
        this.f33969h = -1;
        this.f33957M = null;
        this.f33958Q = false;
        this.f33959T = true;
        this.f33960U = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33962a = new Rect();
        this.f33963b = new Rect();
        this.f33964c = new androidx.viewpager2.widget.a();
        this.f33966e = false;
        this.f33967f = new a();
        this.f33969h = -1;
        this.f33957M = null;
        this.f33958Q = false;
        this.f33959T = true;
        this.f33960U = -1;
        a(context, attributeSet);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g {
        public void a(int i10) {
        }

        public void c(int i10) {
        }

        public void b(float f10, int i10, int i11) {
        }
    }
}
