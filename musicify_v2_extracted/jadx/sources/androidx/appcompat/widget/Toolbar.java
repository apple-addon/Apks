package androidx.appcompat.widget;

import X3.x;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import androidx.fragment.app.G;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import p212k.v;
import p330q.A;
import p330q.C5734m;
import p330q.C5736o;
import p330q.E;
import p330q.P;
import p330q.X;
import p330q.b0;
import p468x2.C6766j;
import p468x2.InterfaceC6764h;
import p468x2.InterfaceC6767k;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC6764h {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f29731H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f29732L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29733M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f29734Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f29735T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f29736U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public P f29737V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f29738W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f29739a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f29740a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f29741b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f29742b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f29743c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CharSequence f29744c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C5734m f29745d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CharSequence f29746d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C5736o f29747e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f29748e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f29749f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorStateList f29750f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f29751g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f29752g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C5734m f29753h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f29754h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ArrayList<View> f29755i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f29756j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ArrayList<View> f29757j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f29758k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int[] f29759k0;
    public int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final C6766j f29760l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ArrayList<MenuItem> f29761m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public h f29762n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final a f29763o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public androidx.appcompat.widget.c f29764p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public androidx.appcompat.widget.a f29765q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public f f29766r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public v.c f29767s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public v.d f29768t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f29769u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public OnBackInvokedCallback f29770v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public OnBackInvokedDispatcher f29771w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29772x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f29773x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29774y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final b f29775y0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toolbar.this.v();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements androidx.appcompat.view.menu.f.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            v.d dVar = Toolbar.this.f29768t0;
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f fVar) {
            Toolbar toolbar = Toolbar.this;
            androidx.appcompat.widget.a aVar = toolbar.f29739a.f29575V;
            if (aVar == null || !aVar.m()) {
                Iterator<InterfaceC6767k> it = toolbar.f29760l0.f82868b.iterator();
                while (it.hasNext()) {
                    it.next().b(fVar);
                }
            }
            v.d dVar = toolbar.f29768t0;
            if (dVar != null) {
                dVar.b(fVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f fVar = Toolbar.this.f29766r0;
            androidx.appcompat.view.menu.h hVar = fVar == null ? null : fVar.f29781b;
            if (hVar != null) {
                hVar.collapseActionView();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        public static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: q.Z
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        public static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        public static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends p212k.a.C0734a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29783b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface h {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends G2.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29785d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<i> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new i[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f29784c = parcel.readInt();
            this.f29785d = parcel.readInt() != 0;
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f29784c);
            parcel.writeInt(this.f29785d ? 1 : 0);
        }
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new p289o.g(getContext());
    }

    public static g h() {
        g gVar = new g(-2, -2);
        gVar.f29783b = 0;
        gVar.f61547a = 8388627;
        return gVar;
    }

    public static g i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            g gVar = (g) layoutParams;
            g gVar2 = new g(gVar);
            gVar2.f29783b = 0;
            gVar2.f29783b = gVar.f29783b;
            return gVar2;
        }
        if (layoutParams instanceof p212k.a.C0734a) {
            g gVar3 = new g((p212k.a.C0734a) layoutParams);
            gVar3.f29783b = 0;
            return gVar3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            g gVar4 = new g(layoutParams);
            gVar4.f29783b = 0;
            return gVar4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        g gVar5 = new g(marginLayoutParams);
        gVar5.f29783b = 0;
        ((ViewGroup.MarginLayoutParams) gVar5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) gVar5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) gVar5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin = marginLayoutParams.bottomMargin;
        return gVar5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i10, ArrayList arrayList) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        arrayList.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f29783b == 0 && u(childAt)) {
                    int i12 = gVar.f61547a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i12, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i13 = childCount - 1; i13 >= 0; i13--) {
            View childAt2 = getChildAt(i13);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f29783b == 0 && u(childAt2)) {
                int i14 = gVar2.f61547a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i14, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z10) {
        g gVarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarI = h();
        } else {
            gVarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (g) layoutParams;
        }
        gVarI.f29783b = 1;
        if (!z10 || this.f29756j == null) {
            addView(view, gVarI);
        } else {
            view.setLayoutParams(gVarI);
            this.f29757j0.add(view);
        }
    }

    public final void c() {
        if (this.f29753h == null) {
            C5734m c5734m = new C5734m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f29753h = c5734m;
            c5734m.setImageDrawable(this.f29749f);
            this.f29753h.setContentDescription(this.f29751g);
            g gVarH = h();
            gVarH.f61547a = (this.f29731H & 112) | 8388611;
            gVarH.f29783b = 2;
            this.f29753h.setLayoutParams(gVarH);
            this.f29753h.setOnClickListener(new d());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public final void d() {
        if (this.f29737V == null) {
            P p8 = new P();
            p8.f68747a = 0;
            p8.f68748b = 0;
            p8.f68749c = Integer.MIN_VALUE;
            p8.f68750d = Integer.MIN_VALUE;
            p8.f68751e = 0;
            p8.f68752f = 0;
            p8.f68753g = false;
            p8.f68754h = false;
            this.f29737V = p8;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f29739a;
        if (actionMenuView.f29571M == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) actionMenuView.getMenu();
            if (this.f29766r0 == null) {
                this.f29766r0 = new f();
            }
            this.f29739a.setExpandedActionViewsExclusive(true);
            fVar.b(this.f29766r0, this.f29758k);
            w();
        }
    }

    public final void f() {
        if (this.f29739a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f29739a = actionMenuView;
            actionMenuView.setPopupTheme(this.l);
            this.f29739a.setOnMenuItemClickListener(this.f29763o0);
            ActionMenuView actionMenuView2 = this.f29739a;
            v.c cVar = this.f29767s0;
            c cVar2 = new c();
            actionMenuView2.f29576W = cVar;
            actionMenuView2.f29577a0 = cVar2;
            g gVarH = h();
            gVarH.f61547a = (this.f29731H & 112) | 8388613;
            this.f29739a.setLayoutParams(gVarH);
            b(this.f29739a, false);
        }
    }

    public final void g() {
        if (this.f29745d == null) {
            this.f29745d = new C5734m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            g gVarH = h();
            gVarH.f61547a = (this.f29731H & 112) | 8388611;
            this.f29745d.setLayoutParams(gVarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C5734m c5734m = this.f29753h;
        if (c5734m != null) {
            return c5734m.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C5734m c5734m = this.f29753h;
        if (c5734m != null) {
            return c5734m.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        P p8 = this.f29737V;
        if (p8 != null) {
            return p8.f68753g ? p8.f68747a : p8.f68748b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f29740a0;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        P p8 = this.f29737V;
        if (p8 != null) {
            return p8.f68747a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        P p8 = this.f29737V;
        if (p8 != null) {
            return p8.f68748b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        P p8 = this.f29737V;
        if (p8 != null) {
            return p8.f68753g ? p8.f68748b : p8.f68747a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f29738W;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.f fVar;
        ActionMenuView actionMenuView = this.f29739a;
        return (actionMenuView == null || (fVar = actionMenuView.f29571M) == null || !fVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f29740a0, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f29738W, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C5736o c5736o = this.f29747e;
        if (c5736o != null) {
            return c5736o.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C5736o c5736o = this.f29747e;
        if (c5736o != null) {
            return c5736o.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f29739a.getMenu();
    }

    public View getNavButtonView() {
        return this.f29745d;
    }

    public CharSequence getNavigationContentDescription() {
        C5734m c5734m = this.f29745d;
        if (c5734m != null) {
            return c5734m.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C5734m c5734m = this.f29745d;
        if (c5734m != null) {
            return c5734m.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.a getOuterActionMenuPresenter() {
        return this.f29765q0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f29739a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f29758k;
    }

    public int getPopupTheme() {
        return this.l;
    }

    public CharSequence getSubtitle() {
        return this.f29746d0;
    }

    public final TextView getSubtitleTextView() {
        return this.f29743c;
    }

    public CharSequence getTitle() {
        return this.f29744c0;
    }

    public int getTitleMarginBottom() {
        return this.f29736U;
    }

    public int getTitleMarginEnd() {
        return this.f29734Q;
    }

    public int getTitleMarginStart() {
        return this.f29733M;
    }

    public int getTitleMarginTop() {
        return this.f29735T;
    }

    public final TextView getTitleTextView() {
        return this.f29741b;
    }

    public E getWrapper() {
        if (this.f29764p0 == null) {
            this.f29764p0 = new androidx.appcompat.widget.c(this, true);
        }
        return this.f29764p0;
    }

    public final int j(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int i12 = gVar.f61547a & 112;
        if (i12 != 16 && i12 != 48 && i12 != 80) {
            i12 = this.f29742b0 & 112;
        }
        if (i12 == 48) {
            return getPaddingTop() - i11;
        }
        if (i12 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i13) {
            iMax = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i14 < i15) {
                iMax = Math.max(0, iMax - (i15 - i14));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    @Override // p468x2.InterfaceC6764h
    public final void n(G.c cVar) {
        this.f29760l0.a(cVar);
    }

    public final void o() {
        Iterator<MenuItem> it = this.f29761m0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator<InterfaceC6767k> it2 = this.f29760l0.f82868b.iterator();
        while (it2.hasNext()) {
            it2.next().d(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f29761m0 = currentMenuItems2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f29775y0);
        w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f29754h0 = false;
        }
        if (!this.f29754h0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f29754h0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f29754h0 = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c8 A[LOOP:2: B:108:0x02c6->B:109:0x02c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0311  */
    /* JADX WARN: Code duplicated, block: B:118:0x0318 A[LOOP:3: B:117:0x0316->B:118:0x0318, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        A a10;
        A a11;
        g gVar;
        g gVar2;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int iMax2;
        int i23;
        int i24;
        int i25;
        int i26;
        ArrayList<View> arrayList;
        int size;
        int iQ2;
        int i27;
        int size2;
        int i28;
        int size3;
        int i29;
        int i30;
        int i31;
        int measuredWidth;
        int i32;
        int i33;
        int i34;
        int size4;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i35 = width - paddingRight;
        int[] iArr = this.f29759k0;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i13 - i11) : 0;
        if (u(this.f29745d)) {
            if (z12) {
                iR = r(this.f29745d, i35, iMin2, iArr);
                iQ = paddingLeft;
            } else {
                iQ = q(this.f29745d, paddingLeft, iMin2, iArr);
            }
            if (u(this.f29753h)) {
                if (z12) {
                    iR = r(this.f29753h, iR, iMin2, iArr);
                } else {
                    iQ = q(this.f29753h, iQ, iMin2, iArr);
                }
            }
            if (u(this.f29739a)) {
                if (z12) {
                    iQ = q(this.f29739a, iQ, iMin2, iArr);
                } else {
                    iR = r(this.f29739a, iR, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i35 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i35 - currentContentInsetRight);
            if (u(this.f29756j)) {
                if (z12) {
                    iMin = r(this.f29756j, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f29756j, iMax, iMin2, iArr);
                }
            }
            if (u(this.f29747e)) {
                if (z12) {
                    iMin = r(this.f29747e, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f29747e, iMax, iMin2, iArr);
                }
            }
            zU = u(this.f29741b);
            zU2 = u(this.f29743c);
            if (zU) {
                g gVar3 = (g) this.f29741b.getLayoutParams();
                measuredHeight = this.f29741b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                g gVar4 = (g) this.f29743c.getLayoutParams();
                measuredHeight = this.f29743c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).topMargin + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin + measuredHeight;
            }
            if (zU || zU2) {
                if (zU) {
                    a10 = this.f29741b;
                } else {
                    a10 = this.f29743c;
                }
                if (zU2) {
                    a11 = this.f29743c;
                } else {
                    a11 = this.f29741b;
                }
                gVar = (g) a10.getLayoutParams();
                gVar2 = (g) a11.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zU && this.f29741b.getMeasuredWidth() > 0) || (zU2 && this.f29743c.getMeasuredWidth() > 0);
                i15 = this.f29742b0 & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f29735T;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i23 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f29735T;
                    if (iMax2 < i23) {
                        iMax2 = i23;
                    } else {
                        i24 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i25 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i26 = this.f29736U;
                        if (i24 < i25 + i26) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i26) - i24));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f29736U) - i14;
                }
                if (z12) {
                    if (z11) {
                        i20 = this.f29733M;
                    } else {
                        i20 = 0;
                    }
                    int i36 = i20 - iArr[1];
                    iMin -= Math.max(0, i36);
                    iArr[1] = Math.max(0, -i36);
                    if (zU) {
                        g gVar5 = (g) this.f29741b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f29741b.getMeasuredWidth();
                        int measuredHeight2 = this.f29741b.getMeasuredHeight() + paddingTop;
                        this.f29741b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i21 = measuredWidth2 - this.f29734Q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i21 = iMin;
                    }
                    if (zU2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f29743c.getLayoutParams())).topMargin;
                        this.f29743c.layout(iMin - this.f29743c.getMeasuredWidth(), i37, iMin, this.f29743c.getMeasuredHeight() + i37);
                        i22 = iMin - this.f29734Q;
                    } else {
                        i22 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i21, i22);
                    }
                    iMax = i16;
                } else {
                    if (z11) {
                        i17 = this.f29733M;
                    } else {
                        i17 = 0;
                    }
                    int i38 = i17 - iArr[0];
                    iMax = Math.max(0, i38) + i16;
                    iArr[0] = Math.max(0, -i38);
                    if (zU) {
                        g gVar6 = (g) this.f29741b.getLayoutParams();
                        int measuredWidth3 = this.f29741b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f29741b.getMeasuredHeight() + paddingTop;
                        this.f29741b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i18 = measuredWidth3 + this.f29734Q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i18 = iMax;
                    }
                    if (zU2) {
                        int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f29743c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f29743c.getMeasuredWidth() + iMax;
                        this.f29743c.layout(iMax, i39, measuredWidth4, this.f29743c.getMeasuredHeight() + i39);
                        i19 = measuredWidth4 + this.f29734Q;
                    } else {
                        i19 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i18, i19);
                    }
                }
            }
            arrayList = this.f29755i0;
            a(3, arrayList);
            size = arrayList.size();
            iQ2 = iMax;
            for (i27 = 0; i27 < size; i27++) {
                iQ2 = q(arrayList.get(i27), iQ2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i28 = 0; i28 < size2; i28++) {
                iMin = r(arrayList.get(i28), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i40 = iArr[0];
            int i41 = iArr[1];
            size3 = arrayList.size();
            i29 = i41;
            i30 = i40;
            i31 = 0;
            measuredWidth = 0;
            while (i31 < size3) {
                View view = arrayList.get(i31);
                g gVar7 = (g) view.getLayoutParams();
                int i42 = i31;
                int i43 = ((ViewGroup.MarginLayoutParams) gVar7).leftMargin - i30;
                int i44 = ((ViewGroup.MarginLayoutParams) gVar7).rightMargin - i29;
                int iMax3 = Math.max(0, i43);
                int iMax4 = Math.max(0, i44);
                int iMax5 = Math.max(0, -i43);
                int iMax6 = Math.max(0, -i44);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i29 = iMax6;
                i30 = iMax5;
                i31 = i42 + 1;
            }
            i33 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i34 = measuredWidth + i33;
            if (i33 >= iQ2) {
                if (i34 > iMin) {
                    iQ2 = i33 - (i34 - iMin);
                } else {
                    iQ2 = i33;
                }
            }
            size4 = arrayList.size();
            for (i32 = 0; i32 < size4; i32++) {
                iQ2 = q(arrayList.get(i32), iQ2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iQ = paddingLeft;
        iR = i35;
        if (u(this.f29753h)) {
            if (z12) {
                iR = r(this.f29753h, iR, iMin2, iArr);
            } else {
                iQ = q(this.f29753h, iQ, iMin2, iArr);
            }
        }
        if (u(this.f29739a)) {
            if (z12) {
                iQ = q(this.f29739a, iQ, iMin2, iArr);
            } else {
                iR = r(this.f29739a, iR, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i35 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i35 - currentContentInsetRight2);
        if (u(this.f29756j)) {
            if (z12) {
                iMin = r(this.f29756j, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f29756j, iMax, iMin2, iArr);
            }
        }
        if (u(this.f29747e)) {
            if (z12) {
                iMin = r(this.f29747e, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f29747e, iMax, iMin2, iArr);
            }
        }
        zU = u(this.f29741b);
        zU2 = u(this.f29743c);
        if (zU) {
            g gVar8 = (g) this.f29741b.getLayoutParams();
            measuredHeight = this.f29741b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).topMargin + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            g gVar9 = (g) this.f29743c.getLayoutParams();
            measuredHeight = this.f29743c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar9).topMargin + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin + measuredHeight;
        }
        if (zU) {
            if (zU) {
                a10 = this.f29741b;
            } else {
                a10 = this.f29743c;
            }
            if (zU2) {
                a11 = this.f29743c;
            } else {
                a11 = this.f29741b;
            }
            gVar = (g) a10.getLayoutParams();
            gVar2 = (g) a11.getLayoutParams();
            i14 = measuredHeight;
            if (zU) {
            }
            i15 = this.f29742b0 & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f29735T;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i23 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f29735T;
                if (iMax2 < i23) {
                    iMax2 = i23;
                } else {
                    i24 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i25 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i26 = this.f29736U;
                    if (i24 < i25 + i26) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i26) - i24));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f29736U) - i14;
            }
            if (z12) {
                if (z11) {
                    i20 = this.f29733M;
                } else {
                    i20 = 0;
                }
                int i310 = i20 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zU) {
                    g gVar10 = (g) this.f29741b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f29741b.getMeasuredWidth();
                    int measuredHeight4 = this.f29741b.getMeasuredHeight() + paddingTop;
                    this.f29741b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i21 = measuredWidth5 - this.f29734Q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i21 = iMin;
                }
                if (zU2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f29743c.getLayoutParams())).topMargin;
                    this.f29743c.layout(iMin - this.f29743c.getMeasuredWidth(), i311, iMin, this.f29743c.getMeasuredHeight() + i311);
                    i22 = iMin - this.f29734Q;
                } else {
                    i22 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i21, i22);
                }
                iMax = i16;
            } else {
                if (z11) {
                    i17 = this.f29733M;
                } else {
                    i17 = 0;
                }
                int i312 = i17 - iArr[0];
                iMax = Math.max(0, i312) + i16;
                iArr[0] = Math.max(0, -i312);
                if (zU) {
                    g gVar11 = (g) this.f29741b.getLayoutParams();
                    int measuredWidth6 = this.f29741b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f29741b.getMeasuredHeight() + paddingTop;
                    this.f29741b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i18 = measuredWidth6 + this.f29734Q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i18 = iMax;
                }
                if (zU2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f29743c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f29743c.getMeasuredWidth() + iMax;
                    this.f29743c.layout(iMax, i313, measuredWidth7, this.f29743c.getMeasuredHeight() + i313);
                    i19 = measuredWidth7 + this.f29734Q;
                } else {
                    i19 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i18, i19);
                }
            }
        } else {
            if (zU) {
                a10 = this.f29741b;
            } else {
                a10 = this.f29743c;
            }
            if (zU2) {
                a11 = this.f29743c;
            } else {
                a11 = this.f29741b;
            }
            gVar = (g) a10.getLayoutParams();
            gVar2 = (g) a11.getLayoutParams();
            i14 = measuredHeight;
            if (zU) {
            }
            i15 = this.f29742b0 & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f29735T;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i23 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f29735T;
                if (iMax2 < i23) {
                    iMax2 = i23;
                } else {
                    i24 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i25 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i26 = this.f29736U;
                    if (i24 < i25 + i26) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i26) - i24));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f29736U) - i14;
            }
            if (z12) {
                if (z11) {
                    i20 = this.f29733M;
                } else {
                    i20 = 0;
                }
                int i314 = i20 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zU) {
                    g gVar12 = (g) this.f29741b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f29741b.getMeasuredWidth();
                    int measuredHeight6 = this.f29741b.getMeasuredHeight() + paddingTop;
                    this.f29741b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i21 = measuredWidth8 - this.f29734Q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i21 = iMin;
                }
                if (zU2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f29743c.getLayoutParams())).topMargin;
                    this.f29743c.layout(iMin - this.f29743c.getMeasuredWidth(), i315, iMin, this.f29743c.getMeasuredHeight() + i315);
                    i22 = iMin - this.f29734Q;
                } else {
                    i22 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i21, i22);
                }
                iMax = i16;
            } else {
                if (z11) {
                    i17 = this.f29733M;
                } else {
                    i17 = 0;
                }
                int i316 = i17 - iArr[0];
                iMax = Math.max(0, i316) + i16;
                iArr[0] = Math.max(0, -i316);
                if (zU) {
                    g gVar13 = (g) this.f29741b.getLayoutParams();
                    int measuredWidth9 = this.f29741b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f29741b.getMeasuredHeight() + paddingTop;
                    this.f29741b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i18 = measuredWidth9 + this.f29734Q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar13).bottomMargin;
                } else {
                    i18 = iMax;
                }
                if (zU2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f29743c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f29743c.getMeasuredWidth() + iMax;
                    this.f29743c.layout(iMax, i317, measuredWidth10, this.f29743c.getMeasuredHeight() + i317);
                    i19 = measuredWidth10 + this.f29734Q;
                } else {
                    i19 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i18, i19);
                }
            }
        }
        arrayList = this.f29755i0;
        a(3, arrayList);
        size = arrayList.size();
        iQ2 = iMax;
        while (i27 < size) {
            iQ2 = q(arrayList.get(i27), iQ2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i28 < size2) {
            iMin = r(arrayList.get(i28), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i45 = iArr[0];
        int i46 = iArr[1];
        size3 = arrayList.size();
        i29 = i46;
        i30 = i45;
        i31 = 0;
        measuredWidth = 0;
        while (i31 < size3) {
            View view2 = arrayList.get(i31);
            g gVar14 = (g) view2.getLayoutParams();
            int i47 = i31;
            int i48 = ((ViewGroup.MarginLayoutParams) gVar14).leftMargin - i30;
            int i49 = ((ViewGroup.MarginLayoutParams) gVar14).rightMargin - i29;
            int iMax7 = Math.max(0, i48);
            int iMax8 = Math.max(0, i49);
            int iMax9 = Math.max(0, -i48);
            int iMax10 = Math.max(0, -i49);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i29 = iMax10;
            i30 = iMax9;
            i31 = i47 + 1;
        }
        i33 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i34 = measuredWidth + i33;
        if (i33 >= iQ2) {
            if (i34 > iMin) {
                iQ2 = i33 - (i34 - iMin);
            } else {
                iQ2 = i33;
            }
        }
        size4 = arrayList.size();
        while (i32 < size4) {
            iQ2 = q(arrayList.get(i32), iQ2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        char c10;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        int i12 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c10 = 0;
        } else {
            c10 = 1;
            objArr = false;
        }
        if (u(this.f29745d)) {
            t(this.f29745d, i10, 0, i11, this.f29732L);
            iK = k(this.f29745d) + this.f29745d.getMeasuredWidth();
            iMax = Math.max(0, l(this.f29745d) + this.f29745d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f29745d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f29753h)) {
            t(this.f29753h, i10, 0, i11, this.f29732L);
            iK = k(this.f29753h) + this.f29753h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f29753h) + this.f29753h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f29753h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.f29759k0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (u(this.f29739a)) {
            t(this.f29739a, i10, iMax3, i11, this.f29732L);
            iK2 = k(this.f29739a) + this.f29739a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f29739a) + this.f29739a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f29739a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c10] = Math.max(0, currentContentInsetEnd - iK2);
        if (u(this.f29756j)) {
            iMax5 += s(this.f29756j, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, l(this.f29756j) + this.f29756j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f29756j.getMeasuredState());
        }
        if (u(this.f29747e)) {
            iMax5 += s(this.f29747e, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, l(this.f29747e) + this.f29747e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f29747e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f29783b == 0 && u(childAt)) {
                iMax5 += s(childAt, i10, iMax5, i11, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i14 = iMax5;
        int i15 = this.f29735T + this.f29736U;
        int i16 = this.f29733M + this.f29734Q;
        if (u(this.f29741b)) {
            s(this.f29741b, i10, i14 + i16, i11, i15, iArr);
            int iK3 = k(this.f29741b) + this.f29741b.getMeasuredWidth();
            iL = l(this.f29741b) + this.f29741b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f29741b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.f29743c)) {
            iMax2 = Math.max(iMax2, s(this.f29743c, i10, i14 + i16, i11, i15 + iL, iArr));
            iL += l(this.f29743c) + this.f29743c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f29743c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i14 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16);
        if (!this.f29769u0) {
            i12 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            View childAt2 = getChildAt(i17);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i12 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i12);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.f4542a);
        ActionMenuView actionMenuView = this.f29739a;
        androidx.appcompat.view.menu.f fVar = actionMenuView != null ? actionMenuView.f29571M : null;
        int i10 = iVar.f29784c;
        if (i10 != 0 && this.f29766r0 != null && fVar != null && (menuItemFindItem = fVar.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f29785d) {
            b bVar = this.f29775y0;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        d();
        P p8 = this.f29737V;
        boolean z10 = i10 == 1;
        if (z10 == p8.f68753g) {
            return;
        }
        p8.f68753g = z10;
        if (!p8.f68754h) {
            p8.f68747a = p8.f68751e;
            p8.f68748b = p8.f68752f;
            return;
        }
        if (z10) {
            int i11 = p8.f68750d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = p8.f68751e;
            }
            p8.f68747a = i11;
            int i12 = p8.f68749c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = p8.f68752f;
            }
            p8.f68748b = i12;
            return;
        }
        int i13 = p8.f68749c;
        if (i13 == Integer.MIN_VALUE) {
            i13 = p8.f68751e;
        }
        p8.f68747a = i13;
        int i14 = p8.f68750d;
        if (i14 == Integer.MIN_VALUE) {
            i14 = p8.f68752f;
        }
        p8.f68748b = i14;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.widget.a aVar;
        androidx.appcompat.view.menu.h hVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.f29766r0;
        if (fVar != null && (hVar = fVar.f29781b) != null) {
            iVar.f29784c = hVar.f29457a;
        }
        ActionMenuView actionMenuView = this.f29739a;
        iVar.f29785d = (actionMenuView == null || (aVar = actionMenuView.f29575V) == null || !aVar.m()) ? false : true;
        return iVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f29752g0 = false;
        }
        if (!this.f29752g0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f29752g0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f29752g0 = false;
        return true;
    }

    public final boolean p(View view) {
        return view.getParent() == this || this.f29757j0.contains(view);
    }

    public final int q(View view, int i10, int i11, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int iJ = j(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin + iMax;
    }

    public final int r(View view, int i10, int i11, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iJ = j(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    public final int s(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f29773x0 != z10) {
            this.f29773x0 = z10;
            w();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(Bj.a.f(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f29769u0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f29740a0) {
            this.f29740a0 = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f29738W) {
            this.f29738W = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(Bj.a.f(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(Bj.a.f(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f29745d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f29762n0 = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f29739a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.l != i10) {
            this.l = i10;
            if (i10 == 0) {
                this.f29758k = getContext();
            } else {
                this.f29758k = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f29736U = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f29734Q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f29733M = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f29735T = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public final void t(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, C.BUFFER_FLAG_ENCRYPTED);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean v() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f29739a;
        return (actionMenuView == null || (aVar = actionMenuView.f29575V) == null || !aVar.n()) ? false : true;
    }

    public final void w() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            f fVar = this.f29766r0;
            boolean z10 = (fVar == null || fVar.f29781b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.f29773x0) ? false : true;
            if (z10 && this.f29771w0 == null) {
                if (this.f29770v0 == null) {
                    this.f29770v0 = e.b(new x(this, 3));
                }
                e.c(onBackInvokedDispatcherA, this.f29770v0);
                this.f29771w0 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f29771w0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f29770v0);
            this.f29771w0 = null;
        }
    }

    @Override // p468x2.InterfaceC6764h
    public final void z(G.c cVar) {
        C6766j c6766j = this.f29760l0;
        c6766j.f82868b.add(cVar);
        c6766j.f82867a.run();
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        gVar.f61547a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p191j.a.f59945b);
        gVar.f61547a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        gVar.f29783b = 0;
        return gVar;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C5734m c5734m = this.f29753h;
        if (c5734m != null) {
            c5734m.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f29753h.setImageDrawable(drawable);
        } else {
            C5734m c5734m = this.f29753h;
            if (c5734m != null) {
                c5734m.setImageDrawable(this.f29749f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f29747e == null) {
                this.f29747e = new C5736o(getContext());
            }
            if (!p(this.f29747e)) {
                b(this.f29747e, true);
            }
        } else {
            C5736o c5736o = this.f29747e;
            if (c5736o != null && p(c5736o)) {
                removeView(this.f29747e);
                this.f29757j0.remove(this.f29747e);
            }
        }
        C5736o c5736o2 = this.f29747e;
        if (c5736o2 != null) {
            c5736o2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f29747e == null) {
            this.f29747e = new C5736o(getContext());
        }
        C5736o c5736o = this.f29747e;
        if (c5736o != null) {
            c5736o.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C5734m c5734m = this.f29745d;
        if (c5734m != null) {
            c5734m.setContentDescription(charSequence);
            b0.a(this.f29745d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!p(this.f29745d)) {
                b(this.f29745d, true);
            }
        } else {
            C5734m c5734m = this.f29745d;
            if (c5734m != null && p(c5734m)) {
                removeView(this.f29745d);
                this.f29757j0.remove(this.f29745d);
            }
        }
        C5734m c5734m2 = this.f29745d;
        if (c5734m2 != null) {
            c5734m2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            A a10 = this.f29743c;
            if (a10 != null && p(a10)) {
                removeView(this.f29743c);
                this.f29757j0.remove(this.f29743c);
            }
        } else {
            if (this.f29743c == null) {
                Context context = getContext();
                A a11 = new A(context);
                this.f29743c = a11;
                a11.setSingleLine();
                this.f29743c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f29774y;
                if (i10 != 0) {
                    this.f29743c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f29750f0;
                if (colorStateList != null) {
                    this.f29743c.setTextColor(colorStateList);
                }
            }
            if (!p(this.f29743c)) {
                b(this.f29743c, true);
            }
        }
        A a12 = this.f29743c;
        if (a12 != null) {
            a12.setText(charSequence);
        }
        this.f29746d0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f29750f0 = colorStateList;
        A a10 = this.f29743c;
        if (a10 != null) {
            a10.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            A a10 = this.f29741b;
            if (a10 != null && p(a10)) {
                removeView(this.f29741b);
                this.f29757j0.remove(this.f29741b);
            }
        } else {
            if (this.f29741b == null) {
                Context context = getContext();
                A a11 = new A(context);
                this.f29741b = a11;
                a11.setSingleLine();
                this.f29741b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f29772x;
                if (i10 != 0) {
                    this.f29741b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f29748e0;
                if (colorStateList != null) {
                    this.f29741b.setTextColor(colorStateList);
                }
            }
            if (!p(this.f29741b)) {
                b(this.f29741b, true);
            }
        }
        A a12 = this.f29741b;
        if (a12 != null) {
            a12.setText(charSequence);
        }
        this.f29744c0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f29748e0 = colorStateList;
        A a10 = this.f29741b;
        if (a10 != null) {
            a10.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29742b0 = 8388627;
        this.f29755i0 = new ArrayList<>();
        this.f29757j0 = new ArrayList<>();
        this.f29759k0 = new int[2];
        this.f29760l0 = new C6766j(new Runnable() { // from class: q.Y
            @Override // java.lang.Runnable
            public final void run() {
                this.f68788a.o();
            }
        });
        this.f29761m0 = new ArrayList<>();
        this.f29763o0 = new a();
        this.f29775y0 = new b();
        Context context2 = getContext();
        int[] iArr = p191j.a.f59967z;
        X xF = X.f(context2, attributeSet, iArr, i10);
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        x2.E.i.b(this, context, iArr, attributeSet, xF.f68786b, i10, 0);
        TypedArray typedArray = xF.f68786b;
        this.f29772x = typedArray.getResourceId(28, 0);
        this.f29774y = typedArray.getResourceId(19, 0);
        this.f29742b0 = typedArray.getInteger(0, 8388627);
        this.f29731H = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f29736U = dimensionPixelOffset;
        this.f29735T = dimensionPixelOffset;
        this.f29734Q = dimensionPixelOffset;
        this.f29733M = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f29733M = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f29734Q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f29735T = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f29736U = dimensionPixelOffset5;
        }
        this.f29732L = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        P p8 = this.f29737V;
        p8.f68754h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            p8.f68751e = dimensionPixelSize;
            p8.f68747a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            p8.f68752f = dimensionPixelSize2;
            p8.f68748b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            p8.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f29738W = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f29740a0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f29749f = xF.b(4);
        this.f29751g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f29758k = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableB = xF.b(16);
        if (drawableB != null) {
            setNavigationIcon(drawableB);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableB2 = xF.b(11);
        if (drawableB2 != null) {
            setLogo(drawableB2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(xF.a(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(xF.a(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        xF.g();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f29780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f29781b;

        public f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean e(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f29756j;
            if (callback instanceof p289o.c) {
                ((p289o.c) callback).e();
            }
            toolbar.removeView(toolbar.f29756j);
            toolbar.removeView(toolbar.f29753h);
            toolbar.f29756j = null;
            ArrayList<View> arrayList = toolbar.f29757j0;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                toolbar.addView(arrayList.get(size));
            }
            arrayList.clear();
            this.f29781b = null;
            toolbar.requestLayout();
            hVar.f29456C = false;
            hVar.f29469n.p(false);
            toolbar.w();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean g(m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.j
        public final Parcelable h() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean i(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.f29753h.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f29753h);
                }
                toolbar.addView(toolbar.f29753h);
            }
            View actionView = hVar.getActionView();
            toolbar.f29756j = actionView;
            this.f29781b = hVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f29756j);
                }
                g gVarH = Toolbar.h();
                gVarH.f61547a = (toolbar.f29731H & 112) | 8388611;
                gVarH.f29783b = 2;
                toolbar.f29756j.setLayoutParams(gVarH);
                toolbar.addView(toolbar.f29756j);
            }
            for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = toolbar.getChildAt(childCount);
                if (((g) childAt.getLayoutParams()).f29783b != 2 && childAt != toolbar.f29739a) {
                    toolbar.removeViewAt(childCount);
                    toolbar.f29757j0.add(childAt);
                }
            }
            toolbar.requestLayout();
            hVar.f29456C = true;
            hVar.f29469n.p(false);
            KeyEvent.Callback callback = toolbar.f29756j;
            if (callback instanceof p289o.c) {
                ((p289o.c) callback).b();
            }
            toolbar.w();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void j(boolean z10) {
            if (this.f29781b != null) {
                androidx.appcompat.view.menu.f fVar = this.f29780a;
                if (fVar != null) {
                    int size = fVar.f29434f.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f29780a.getItem(i10) == this.f29781b) {
                            return;
                        }
                    }
                }
                e(this.f29781b);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean k() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void l(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.f29780a;
            if (fVar2 != null && (hVar = this.f29781b) != null) {
                fVar2.d(hVar);
            }
            this.f29780a = fVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.j
        public final void c(androidx.appcompat.view.menu.f fVar, boolean z10) {
        }
    }
}
