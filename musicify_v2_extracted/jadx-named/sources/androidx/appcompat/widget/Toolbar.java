package androidx.appcompat.widget;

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
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.view.menu.SubMenuC8613m;
import androidx.fragment.app.AbstractC8989G;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import p041Bj.C0433a;
import p132G2.AbstractC1485a;
import p481X3.RunnableC7657x;
import p701j.C19253a;
import p722k.AbstractC19606a;
import p722k.C19627v;
import p784o.C20928g;
import p784o.InterfaceC20924c;
import p821q.C21673A;
import p821q.C21688P;
import p821q.C21695X;
import p821q.C21701b0;
import p821q.C21715m;
import p821q.C21717o;
import p821q.InterfaceC21677E;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24888j;
import p943x2.InterfaceC24886h;
import p943x2.InterfaceC24889k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC24886h {

    /* JADX INFO: renamed from: H */
    public final int f30163H;

    /* JADX INFO: renamed from: L */
    public final int f30164L;

    /* JADX INFO: renamed from: M */
    public int f30165M;

    /* JADX INFO: renamed from: Q */
    public int f30166Q;

    /* JADX INFO: renamed from: T */
    public int f30167T;

    /* JADX INFO: renamed from: U */
    public int f30168U;

    /* JADX INFO: renamed from: V */
    public C21688P f30169V;

    /* JADX INFO: renamed from: W */
    public int f30170W;

    /* JADX INFO: renamed from: a */
    public ActionMenuView f30171a;

    /* JADX INFO: renamed from: a0 */
    public int f30172a0;

    /* JADX INFO: renamed from: b */
    public C21673A f30173b;

    /* JADX INFO: renamed from: b0 */
    public final int f30174b0;

    /* JADX INFO: renamed from: c */
    public C21673A f30175c;

    /* JADX INFO: renamed from: c0 */
    public CharSequence f30176c0;

    /* JADX INFO: renamed from: d */
    public C21715m f30177d;

    /* JADX INFO: renamed from: d0 */
    public CharSequence f30178d0;

    /* JADX INFO: renamed from: e */
    public C21717o f30179e;

    /* JADX INFO: renamed from: e0 */
    public ColorStateList f30180e0;

    /* JADX INFO: renamed from: f */
    public final Drawable f30181f;

    /* JADX INFO: renamed from: f0 */
    public ColorStateList f30182f0;

    /* JADX INFO: renamed from: g */
    public final CharSequence f30183g;

    /* JADX INFO: renamed from: g0 */
    public boolean f30184g0;

    /* JADX INFO: renamed from: h */
    public C21715m f30185h;

    /* JADX INFO: renamed from: h0 */
    public boolean f30186h0;

    /* JADX INFO: renamed from: i0 */
    public final ArrayList<View> f30187i0;

    /* JADX INFO: renamed from: j */
    public View f30188j;

    /* JADX INFO: renamed from: j0 */
    public final ArrayList<View> f30189j0;

    /* JADX INFO: renamed from: k */
    public Context f30190k;

    /* JADX INFO: renamed from: k0 */
    public final int[] f30191k0;

    /* JADX INFO: renamed from: l */
    public int f30192l;

    /* JADX INFO: renamed from: l0 */
    public final C24888j f30193l0;

    /* JADX INFO: renamed from: m0 */
    public ArrayList<MenuItem> f30194m0;

    /* JADX INFO: renamed from: n0 */
    public InterfaceC8654h f30195n0;

    /* JADX INFO: renamed from: o0 */
    public final C8647a f30196o0;

    /* JADX INFO: renamed from: p0 */
    public C8659c f30197p0;

    /* JADX INFO: renamed from: q0 */
    public C8657a f30198q0;

    /* JADX INFO: renamed from: r0 */
    public C8652f f30199r0;

    /* JADX INFO: renamed from: s0 */
    public C19627v.c f30200s0;

    /* JADX INFO: renamed from: t0 */
    public C19627v.d f30201t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f30202u0;

    /* JADX INFO: renamed from: v0 */
    public OnBackInvokedCallback f30203v0;

    /* JADX INFO: renamed from: w0 */
    public OnBackInvokedDispatcher f30204w0;

    /* JADX INFO: renamed from: x */
    public int f30205x;

    /* JADX INFO: renamed from: x0 */
    public boolean f30206x0;

    /* JADX INFO: renamed from: y */
    public int f30207y;

    /* JADX INFO: renamed from: y0 */
    public final RunnableC8648b f30208y0;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8647a implements ActionMenuView.InterfaceC8625e {
        public C8647a() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8648b implements Runnable {
        public RunnableC8648b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toolbar.this.m11343v();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C8649c implements C8606f.a {
        public C8649c() {
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: a */
        public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
            C19627v.d dVar = Toolbar.this.f30201t0;
            return false;
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: b */
        public final void mo11259b(C8606f c8606f) {
            Toolbar toolbar = Toolbar.this;
            C8657a c8657a = toolbar.f30171a.f30005V;
            if (c8657a == null || !c8657a.m11353m()) {
                Iterator<InterfaceC24889k> it = toolbar.f30193l0.f84717b.iterator();
                while (it.hasNext()) {
                    it.next().mo12216b(c8606f);
                }
            }
            C19627v.d dVar = toolbar.f30201t0;
            if (dVar != null) {
                dVar.mo11259b(c8606f);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$d */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC8650d implements View.OnClickListener {
        public ViewOnClickListenerC8650d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C8652f c8652f = Toolbar.this.f30199r0;
            C8608h c8608h = c8652f == null ? null : c8652f.f30214b;
            if (c8608h != null) {
                c8608h.collapseActionView();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8651e {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m11346a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        public static OnBackInvokedCallback m11347b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: q.Z
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* JADX INFO: renamed from: c */
        public static void m11348c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: d */
        public static void m11349d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8653g extends AbstractC19606a.a {

        /* JADX INFO: renamed from: b */
        public int f30216b;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$h */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8654h {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8655i extends AbstractC1485a {
        public static final Parcelable.Creator<C8655i> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f30217c;

        /* JADX INFO: renamed from: d */
        public boolean f30218d;

        /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C8655i> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C8655i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C8655i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C8655i[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C8655i(parcel, null);
            }
        }

        public C8655i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f30217c = parcel.readInt();
            this.f30218d = parcel.readInt() != 0;
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f30217c);
            parcel.writeInt(this.f30218d ? 1 : 0);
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
        return new C20928g(getContext());
    }

    /* JADX INFO: renamed from: h */
    public static C8653g m11322h() {
        C8653g c8653g = new C8653g(-2, -2);
        c8653g.f30216b = 0;
        c8653g.f63145a = 8388627;
        return c8653g;
    }

    /* JADX INFO: renamed from: i */
    public static C8653g m11323i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C8653g) {
            C8653g c8653g = (C8653g) layoutParams;
            C8653g c8653g2 = new C8653g(c8653g);
            c8653g2.f30216b = 0;
            c8653g2.f30216b = c8653g.f30216b;
            return c8653g2;
        }
        if (layoutParams instanceof AbstractC19606a.a) {
            C8653g c8653g3 = new C8653g((AbstractC19606a.a) layoutParams);
            c8653g3.f30216b = 0;
            return c8653g3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C8653g c8653g4 = new C8653g(layoutParams);
            c8653g4.f30216b = 0;
            return c8653g4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C8653g c8653g5 = new C8653g(marginLayoutParams);
        c8653g5.f30216b = 0;
        ((ViewGroup.MarginLayoutParams) c8653g5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c8653g5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c8653g5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c8653g5).bottomMargin = marginLayoutParams.bottomMargin;
        return c8653g5;
    }

    /* JADX INFO: renamed from: k */
    public static int m11324k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: l */
    public static int m11325l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: a */
    public final void m11326a(int i10, ArrayList arrayList) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        arrayList.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C8653g c8653g = (C8653g) childAt.getLayoutParams();
                if (c8653g.f30216b == 0 && m11342u(childAt)) {
                    int i12 = c8653g.f63145a;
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
            C8653g c8653g2 = (C8653g) childAt2.getLayoutParams();
            if (c8653g2.f30216b == 0 && m11342u(childAt2)) {
                int i14 = c8653g2.f63145a;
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

    /* JADX INFO: renamed from: b */
    public final void m11327b(View view, boolean z10) {
        C8653g c8653gM11323i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c8653gM11323i = m11322h();
        } else {
            c8653gM11323i = !checkLayoutParams(layoutParams) ? m11323i(layoutParams) : (C8653g) layoutParams;
        }
        c8653gM11323i.f30216b = 1;
        if (!z10 || this.f30188j == null) {
            addView(view, c8653gM11323i);
        } else {
            view.setLayoutParams(c8653gM11323i);
            this.f30189j0.add(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11328c() {
        if (this.f30185h == null) {
            C21715m c21715m = new C21715m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f30185h = c21715m;
            c21715m.setImageDrawable(this.f30181f);
            this.f30185h.setContentDescription(this.f30183g);
            C8653g c8653gM11322h = m11322h();
            c8653gM11322h.f63145a = (this.f30163H & 112) | 8388611;
            c8653gM11322h.f30216b = 2;
            this.f30185h.setLayoutParams(c8653gM11322h);
            this.f30185h.setOnClickListener(new ViewOnClickListenerC8650d());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C8653g);
    }

    /* JADX INFO: renamed from: d */
    public final void m11329d() {
        if (this.f30169V == null) {
            C21688P c21688p = new C21688P();
            c21688p.f70441a = 0;
            c21688p.f70442b = 0;
            c21688p.f70443c = Integer.MIN_VALUE;
            c21688p.f70444d = Integer.MIN_VALUE;
            c21688p.f70445e = 0;
            c21688p.f70446f = 0;
            c21688p.f70447g = false;
            c21688p.f70448h = false;
            this.f30169V = c21688p;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11330e() {
        m11331f();
        ActionMenuView actionMenuView = this.f30171a;
        if (actionMenuView.f30001M == null) {
            C8606f c8606f = (C8606f) actionMenuView.getMenu();
            if (this.f30199r0 == null) {
                this.f30199r0 = new C8652f();
            }
            this.f30171a.setExpandedActionViewsExclusive(true);
            c8606f.m11234b(this.f30199r0, this.f30190k);
            m11344w();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11331f() {
        if (this.f30171a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f30171a = actionMenuView;
            actionMenuView.setPopupTheme(this.f30192l);
            this.f30171a.setOnMenuItemClickListener(this.f30196o0);
            ActionMenuView actionMenuView2 = this.f30171a;
            C19627v.c cVar = this.f30200s0;
            C8649c c8649c = new C8649c();
            actionMenuView2.f30006W = cVar;
            actionMenuView2.f30007a0 = c8649c;
            C8653g c8653gM11322h = m11322h();
            c8653gM11322h.f63145a = (this.f30163H & 112) | 8388613;
            this.f30171a.setLayoutParams(c8653gM11322h);
            m11327b(this.f30171a, false);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11332g() {
        if (this.f30177d == null) {
            this.f30177d = new C21715m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            C8653g c8653gM11322h = m11322h();
            c8653gM11322h.f63145a = (this.f30163H & 112) | 8388611;
            this.f30177d.setLayoutParams(c8653gM11322h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m11322h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m11323i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C21715m c21715m = this.f30185h;
        if (c21715m != null) {
            return c21715m.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C21715m c21715m = this.f30185h;
        if (c21715m != null) {
            return c21715m.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C21688P c21688p = this.f30169V;
        if (c21688p != null) {
            return c21688p.f70447g ? c21688p.f70441a : c21688p.f70442b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f30172a0;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C21688P c21688p = this.f30169V;
        if (c21688p != null) {
            return c21688p.f70441a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C21688P c21688p = this.f30169V;
        if (c21688p != null) {
            return c21688p.f70442b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C21688P c21688p = this.f30169V;
        if (c21688p != null) {
            return c21688p.f70447g ? c21688p.f70442b : c21688p.f70441a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f30170W;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C8606f c8606f;
        ActionMenuView actionMenuView = this.f30171a;
        return (actionMenuView == null || (c8606f = actionMenuView.f30001M) == null || !c8606f.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f30172a0, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f30170W, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C21717o c21717o = this.f30179e;
        if (c21717o != null) {
            return c21717o.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C21717o c21717o = this.f30179e;
        if (c21717o != null) {
            return c21717o.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m11330e();
        return this.f30171a.getMenu();
    }

    public View getNavButtonView() {
        return this.f30177d;
    }

    public CharSequence getNavigationContentDescription() {
        C21715m c21715m = this.f30177d;
        if (c21715m != null) {
            return c21715m.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C21715m c21715m = this.f30177d;
        if (c21715m != null) {
            return c21715m.getDrawable();
        }
        return null;
    }

    public C8657a getOuterActionMenuPresenter() {
        return this.f30198q0;
    }

    public Drawable getOverflowIcon() {
        m11330e();
        return this.f30171a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f30190k;
    }

    public int getPopupTheme() {
        return this.f30192l;
    }

    public CharSequence getSubtitle() {
        return this.f30178d0;
    }

    public final TextView getSubtitleTextView() {
        return this.f30175c;
    }

    public CharSequence getTitle() {
        return this.f30176c0;
    }

    public int getTitleMarginBottom() {
        return this.f30168U;
    }

    public int getTitleMarginEnd() {
        return this.f30166Q;
    }

    public int getTitleMarginStart() {
        return this.f30165M;
    }

    public int getTitleMarginTop() {
        return this.f30167T;
    }

    public final TextView getTitleTextView() {
        return this.f30173b;
    }

    public InterfaceC21677E getWrapper() {
        if (this.f30197p0 == null) {
            this.f30197p0 = new C8659c(this, true);
        }
        return this.f30197p0;
    }

    /* JADX INFO: renamed from: j */
    public final int m11333j(View view, int i10) {
        C8653g c8653g = (C8653g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int i12 = c8653g.f63145a & 112;
        if (i12 != 16 && i12 != 48 && i12 != 80) {
            i12 = this.f30174b0 & 112;
        }
        if (i12 == 48) {
            return getPaddingTop() - i11;
        }
        if (i12 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c8653g).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) c8653g).topMargin;
        if (iMax < i13) {
            iMax = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) c8653g).bottomMargin;
            if (i14 < i15) {
                iMax = Math.max(0, iMax - (i15 - i14));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: m */
    public void mo11334m(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    @Override // p943x2.InterfaceC24886h
    /* JADX INFO: renamed from: n */
    public final void mo11335n(AbstractC8989G.c cVar) {
        this.f30193l0.m31037a(cVar);
    }

    /* JADX INFO: renamed from: o */
    public final void m11336o() {
        Iterator<MenuItem> it = this.f30194m0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator<InterfaceC24889k> it2 = this.f30193l0.f84717b.iterator();
        while (it2.hasNext()) {
            it2.next().mo12218d(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f30194m0 = currentMenuItems2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m11344w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f30208y0);
        m11344w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f30186h0 = false;
        }
        if (!this.f30186h0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f30186h0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f30186h0 = false;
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
        int iM11338q;
        int iM11339r;
        int iMax;
        int iMin;
        boolean zM11342u;
        boolean zM11342u2;
        int measuredHeight;
        C21673A c21673a;
        C21673A c21673a2;
        C8653g c8653g;
        C8653g c8653g2;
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
        int iM11338q2;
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
        int[] iArr = this.f30191k0;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i13 - i11) : 0;
        if (m11342u(this.f30177d)) {
            if (z12) {
                iM11339r = m11339r(this.f30177d, i35, iMin2, iArr);
                iM11338q = paddingLeft;
            } else {
                iM11338q = m11338q(this.f30177d, paddingLeft, iMin2, iArr);
            }
            if (m11342u(this.f30185h)) {
                if (z12) {
                    iM11339r = m11339r(this.f30185h, iM11339r, iMin2, iArr);
                } else {
                    iM11338q = m11338q(this.f30185h, iM11338q, iMin2, iArr);
                }
            }
            if (m11342u(this.f30171a)) {
                if (z12) {
                    iM11338q = m11338q(this.f30171a, iM11338q, iMin2, iArr);
                } else {
                    iM11339r = m11339r(this.f30171a, iM11339r, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM11338q);
            iArr[1] = Math.max(0, currentContentInsetRight - (i35 - iM11339r));
            iMax = Math.max(iM11338q, currentContentInsetLeft);
            iMin = Math.min(iM11339r, i35 - currentContentInsetRight);
            if (m11342u(this.f30188j)) {
                if (z12) {
                    iMin = m11339r(this.f30188j, iMin, iMin2, iArr);
                } else {
                    iMax = m11338q(this.f30188j, iMax, iMin2, iArr);
                }
            }
            if (m11342u(this.f30179e)) {
                if (z12) {
                    iMin = m11339r(this.f30179e, iMin, iMin2, iArr);
                } else {
                    iMax = m11338q(this.f30179e, iMax, iMin2, iArr);
                }
            }
            zM11342u = m11342u(this.f30173b);
            zM11342u2 = m11342u(this.f30175c);
            if (zM11342u) {
                C8653g c8653g3 = (C8653g) this.f30173b.getLayoutParams();
                measuredHeight = this.f30173b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8653g3).topMargin + ((ViewGroup.MarginLayoutParams) c8653g3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zM11342u2) {
                C8653g c8653g4 = (C8653g) this.f30175c.getLayoutParams();
                measuredHeight = this.f30175c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8653g4).topMargin + ((ViewGroup.MarginLayoutParams) c8653g4).bottomMargin + measuredHeight;
            }
            if (zM11342u || zM11342u2) {
                if (zM11342u) {
                    c21673a = this.f30173b;
                } else {
                    c21673a = this.f30175c;
                }
                if (zM11342u2) {
                    c21673a2 = this.f30175c;
                } else {
                    c21673a2 = this.f30173b;
                }
                c8653g = (C8653g) c21673a.getLayoutParams();
                c8653g2 = (C8653g) c21673a2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zM11342u && this.f30173b.getMeasuredWidth() > 0) || (zM11342u2 && this.f30175c.getMeasuredWidth() > 0);
                i15 = this.f30174b0 & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c8653g).topMargin + this.f30167T;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i23 = ((ViewGroup.MarginLayoutParams) c8653g).topMargin + this.f30167T;
                    if (iMax2 < i23) {
                        iMax2 = i23;
                    } else {
                        i24 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i25 = ((ViewGroup.MarginLayoutParams) c8653g).bottomMargin;
                        i26 = this.f30168U;
                        if (i24 < i25 + i26) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c8653g2).bottomMargin + i26) - i24));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c8653g2).bottomMargin) - this.f30168U) - i14;
                }
                if (z12) {
                    if (z11) {
                        i20 = this.f30165M;
                    } else {
                        i20 = 0;
                    }
                    int i36 = i20 - iArr[1];
                    iMin -= Math.max(0, i36);
                    iArr[1] = Math.max(0, -i36);
                    if (zM11342u) {
                        C8653g c8653g5 = (C8653g) this.f30173b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f30173b.getMeasuredWidth();
                        int measuredHeight2 = this.f30173b.getMeasuredHeight() + paddingTop;
                        this.f30173b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i21 = measuredWidth2 - this.f30166Q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c8653g5).bottomMargin;
                    } else {
                        i21 = iMin;
                    }
                    if (zM11342u2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C8653g) this.f30175c.getLayoutParams())).topMargin;
                        this.f30175c.layout(iMin - this.f30175c.getMeasuredWidth(), i37, iMin, this.f30175c.getMeasuredHeight() + i37);
                        i22 = iMin - this.f30166Q;
                    } else {
                        i22 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i21, i22);
                    }
                    iMax = i16;
                } else {
                    if (z11) {
                        i17 = this.f30165M;
                    } else {
                        i17 = 0;
                    }
                    int i38 = i17 - iArr[0];
                    iMax = Math.max(0, i38) + i16;
                    iArr[0] = Math.max(0, -i38);
                    if (zM11342u) {
                        C8653g c8653g6 = (C8653g) this.f30173b.getLayoutParams();
                        int measuredWidth3 = this.f30173b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f30173b.getMeasuredHeight() + paddingTop;
                        this.f30173b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i18 = measuredWidth3 + this.f30166Q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c8653g6).bottomMargin;
                    } else {
                        i18 = iMax;
                    }
                    if (zM11342u2) {
                        int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C8653g) this.f30175c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f30175c.getMeasuredWidth() + iMax;
                        this.f30175c.layout(iMax, i39, measuredWidth4, this.f30175c.getMeasuredHeight() + i39);
                        i19 = measuredWidth4 + this.f30166Q;
                    } else {
                        i19 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i18, i19);
                    }
                }
            }
            arrayList = this.f30187i0;
            m11326a(3, arrayList);
            size = arrayList.size();
            iM11338q2 = iMax;
            for (i27 = 0; i27 < size; i27++) {
                iM11338q2 = m11338q(arrayList.get(i27), iM11338q2, iMin2, iArr);
            }
            m11326a(5, arrayList);
            size2 = arrayList.size();
            for (i28 = 0; i28 < size2; i28++) {
                iMin = m11339r(arrayList.get(i28), iMin, iMin2, iArr);
            }
            m11326a(1, arrayList);
            int i40 = iArr[0];
            int i41 = iArr[1];
            size3 = arrayList.size();
            i29 = i41;
            i30 = i40;
            i31 = 0;
            measuredWidth = 0;
            while (i31 < size3) {
                View view = arrayList.get(i31);
                C8653g c8653g7 = (C8653g) view.getLayoutParams();
                int i42 = i31;
                int i43 = ((ViewGroup.MarginLayoutParams) c8653g7).leftMargin - i30;
                int i44 = ((ViewGroup.MarginLayoutParams) c8653g7).rightMargin - i29;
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
            if (i33 >= iM11338q2) {
                if (i34 > iMin) {
                    iM11338q2 = i33 - (i34 - iMin);
                } else {
                    iM11338q2 = i33;
                }
            }
            size4 = arrayList.size();
            for (i32 = 0; i32 < size4; i32++) {
                iM11338q2 = m11338q(arrayList.get(i32), iM11338q2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iM11338q = paddingLeft;
        iM11339r = i35;
        if (m11342u(this.f30185h)) {
            if (z12) {
                iM11339r = m11339r(this.f30185h, iM11339r, iMin2, iArr);
            } else {
                iM11338q = m11338q(this.f30185h, iM11338q, iMin2, iArr);
            }
        }
        if (m11342u(this.f30171a)) {
            if (z12) {
                iM11338q = m11338q(this.f30171a, iM11338q, iMin2, iArr);
            } else {
                iM11339r = m11339r(this.f30171a, iM11339r, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM11338q);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i35 - iM11339r));
        iMax = Math.max(iM11338q, currentContentInsetLeft2);
        iMin = Math.min(iM11339r, i35 - currentContentInsetRight2);
        if (m11342u(this.f30188j)) {
            if (z12) {
                iMin = m11339r(this.f30188j, iMin, iMin2, iArr);
            } else {
                iMax = m11338q(this.f30188j, iMax, iMin2, iArr);
            }
        }
        if (m11342u(this.f30179e)) {
            if (z12) {
                iMin = m11339r(this.f30179e, iMin, iMin2, iArr);
            } else {
                iMax = m11338q(this.f30179e, iMax, iMin2, iArr);
            }
        }
        zM11342u = m11342u(this.f30173b);
        zM11342u2 = m11342u(this.f30175c);
        if (zM11342u) {
            C8653g c8653g8 = (C8653g) this.f30173b.getLayoutParams();
            measuredHeight = this.f30173b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8653g8).topMargin + ((ViewGroup.MarginLayoutParams) c8653g8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zM11342u2) {
            C8653g c8653g9 = (C8653g) this.f30175c.getLayoutParams();
            measuredHeight = this.f30175c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8653g9).topMargin + ((ViewGroup.MarginLayoutParams) c8653g9).bottomMargin + measuredHeight;
        }
        if (zM11342u) {
            if (zM11342u) {
                c21673a = this.f30173b;
            } else {
                c21673a = this.f30175c;
            }
            if (zM11342u2) {
                c21673a2 = this.f30175c;
            } else {
                c21673a2 = this.f30173b;
            }
            c8653g = (C8653g) c21673a.getLayoutParams();
            c8653g2 = (C8653g) c21673a2.getLayoutParams();
            i14 = measuredHeight;
            if (zM11342u) {
            }
            i15 = this.f30174b0 & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c8653g).topMargin + this.f30167T;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i23 = ((ViewGroup.MarginLayoutParams) c8653g).topMargin + this.f30167T;
                if (iMax2 < i23) {
                    iMax2 = i23;
                } else {
                    i24 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i25 = ((ViewGroup.MarginLayoutParams) c8653g).bottomMargin;
                    i26 = this.f30168U;
                    if (i24 < i25 + i26) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c8653g2).bottomMargin + i26) - i24));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c8653g2).bottomMargin) - this.f30168U) - i14;
            }
            if (z12) {
                if (z11) {
                    i20 = this.f30165M;
                } else {
                    i20 = 0;
                }
                int i310 = i20 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zM11342u) {
                    C8653g c8653g10 = (C8653g) this.f30173b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f30173b.getMeasuredWidth();
                    int measuredHeight4 = this.f30173b.getMeasuredHeight() + paddingTop;
                    this.f30173b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i21 = measuredWidth5 - this.f30166Q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c8653g10).bottomMargin;
                } else {
                    i21 = iMin;
                }
                if (zM11342u2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C8653g) this.f30175c.getLayoutParams())).topMargin;
                    this.f30175c.layout(iMin - this.f30175c.getMeasuredWidth(), i311, iMin, this.f30175c.getMeasuredHeight() + i311);
                    i22 = iMin - this.f30166Q;
                } else {
                    i22 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i21, i22);
                }
                iMax = i16;
            } else {
                if (z11) {
                    i17 = this.f30165M;
                } else {
                    i17 = 0;
                }
                int i312 = i17 - iArr[0];
                iMax = Math.max(0, i312) + i16;
                iArr[0] = Math.max(0, -i312);
                if (zM11342u) {
                    C8653g c8653g11 = (C8653g) this.f30173b.getLayoutParams();
                    int measuredWidth6 = this.f30173b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f30173b.getMeasuredHeight() + paddingTop;
                    this.f30173b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i18 = measuredWidth6 + this.f30166Q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c8653g11).bottomMargin;
                } else {
                    i18 = iMax;
                }
                if (zM11342u2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C8653g) this.f30175c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f30175c.getMeasuredWidth() + iMax;
                    this.f30175c.layout(iMax, i313, measuredWidth7, this.f30175c.getMeasuredHeight() + i313);
                    i19 = measuredWidth7 + this.f30166Q;
                } else {
                    i19 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i18, i19);
                }
            }
        } else {
            if (zM11342u) {
                c21673a = this.f30173b;
            } else {
                c21673a = this.f30175c;
            }
            if (zM11342u2) {
                c21673a2 = this.f30175c;
            } else {
                c21673a2 = this.f30173b;
            }
            c8653g = (C8653g) c21673a.getLayoutParams();
            c8653g2 = (C8653g) c21673a2.getLayoutParams();
            i14 = measuredHeight;
            if (zM11342u) {
            }
            i15 = this.f30174b0 & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c8653g).topMargin + this.f30167T;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i23 = ((ViewGroup.MarginLayoutParams) c8653g).topMargin + this.f30167T;
                if (iMax2 < i23) {
                    iMax2 = i23;
                } else {
                    i24 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i25 = ((ViewGroup.MarginLayoutParams) c8653g).bottomMargin;
                    i26 = this.f30168U;
                    if (i24 < i25 + i26) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c8653g2).bottomMargin + i26) - i24));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c8653g2).bottomMargin) - this.f30168U) - i14;
            }
            if (z12) {
                if (z11) {
                    i20 = this.f30165M;
                } else {
                    i20 = 0;
                }
                int i314 = i20 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zM11342u) {
                    C8653g c8653g12 = (C8653g) this.f30173b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f30173b.getMeasuredWidth();
                    int measuredHeight6 = this.f30173b.getMeasuredHeight() + paddingTop;
                    this.f30173b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i21 = measuredWidth8 - this.f30166Q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c8653g12).bottomMargin;
                } else {
                    i21 = iMin;
                }
                if (zM11342u2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C8653g) this.f30175c.getLayoutParams())).topMargin;
                    this.f30175c.layout(iMin - this.f30175c.getMeasuredWidth(), i315, iMin, this.f30175c.getMeasuredHeight() + i315);
                    i22 = iMin - this.f30166Q;
                } else {
                    i22 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i21, i22);
                }
                iMax = i16;
            } else {
                if (z11) {
                    i17 = this.f30165M;
                } else {
                    i17 = 0;
                }
                int i316 = i17 - iArr[0];
                iMax = Math.max(0, i316) + i16;
                iArr[0] = Math.max(0, -i316);
                if (zM11342u) {
                    C8653g c8653g13 = (C8653g) this.f30173b.getLayoutParams();
                    int measuredWidth9 = this.f30173b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f30173b.getMeasuredHeight() + paddingTop;
                    this.f30173b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i18 = measuredWidth9 + this.f30166Q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c8653g13).bottomMargin;
                } else {
                    i18 = iMax;
                }
                if (zM11342u2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C8653g) this.f30175c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f30175c.getMeasuredWidth() + iMax;
                    this.f30175c.layout(iMax, i317, measuredWidth10, this.f30175c.getMeasuredHeight() + i317);
                    i19 = measuredWidth10 + this.f30166Q;
                } else {
                    i19 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i18, i19);
                }
            }
        }
        arrayList = this.f30187i0;
        m11326a(3, arrayList);
        size = arrayList.size();
        iM11338q2 = iMax;
        while (i27 < size) {
            iM11338q2 = m11338q(arrayList.get(i27), iM11338q2, iMin2, iArr);
        }
        m11326a(5, arrayList);
        size2 = arrayList.size();
        while (i28 < size2) {
            iMin = m11339r(arrayList.get(i28), iMin, iMin2, iArr);
        }
        m11326a(1, arrayList);
        int i45 = iArr[0];
        int i46 = iArr[1];
        size3 = arrayList.size();
        i29 = i46;
        i30 = i45;
        i31 = 0;
        measuredWidth = 0;
        while (i31 < size3) {
            View view2 = arrayList.get(i31);
            C8653g c8653g14 = (C8653g) view2.getLayoutParams();
            int i47 = i31;
            int i48 = ((ViewGroup.MarginLayoutParams) c8653g14).leftMargin - i30;
            int i49 = ((ViewGroup.MarginLayoutParams) c8653g14).rightMargin - i29;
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
        if (i33 >= iM11338q2) {
            if (i34 > iMin) {
                iM11338q2 = i33 - (i34 - iMin);
            } else {
                iM11338q2 = i33;
            }
        }
        size4 = arrayList.size();
        while (i32 < size4) {
            iM11338q2 = m11338q(arrayList.get(i32), iM11338q2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        char c10;
        Object[] objArr;
        int iM11324k;
        int iMax;
        int iCombineMeasuredStates;
        int iM11324k2;
        int iM11325l;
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
        if (m11342u(this.f30177d)) {
            m11341t(this.f30177d, i10, 0, i11, this.f30164L);
            iM11324k = m11324k(this.f30177d) + this.f30177d.getMeasuredWidth();
            iMax = Math.max(0, m11325l(this.f30177d) + this.f30177d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f30177d.getMeasuredState());
        } else {
            iM11324k = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m11342u(this.f30185h)) {
            m11341t(this.f30185h, i10, 0, i11, this.f30164L);
            iM11324k = m11324k(this.f30185h) + this.f30185h.getMeasuredWidth();
            iMax = Math.max(iMax, m11325l(this.f30185h) + this.f30185h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f30185h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iM11324k);
        int iMax4 = Math.max(0, currentContentInsetStart - iM11324k);
        Object[] objArr2 = objArr;
        int[] iArr = this.f30191k0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (m11342u(this.f30171a)) {
            m11341t(this.f30171a, i10, iMax3, i11, this.f30164L);
            iM11324k2 = m11324k(this.f30171a) + this.f30171a.getMeasuredWidth();
            iMax = Math.max(iMax, m11325l(this.f30171a) + this.f30171a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f30171a.getMeasuredState());
        } else {
            iM11324k2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iM11324k2);
        iArr[c10] = Math.max(0, currentContentInsetEnd - iM11324k2);
        if (m11342u(this.f30188j)) {
            iMax5 += m11340s(this.f30188j, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, m11325l(this.f30188j) + this.f30188j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f30188j.getMeasuredState());
        }
        if (m11342u(this.f30179e)) {
            iMax5 += m11340s(this.f30179e, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, m11325l(this.f30179e) + this.f30179e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f30179e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((C8653g) childAt.getLayoutParams()).f30216b == 0 && m11342u(childAt)) {
                iMax5 += m11340s(childAt, i10, iMax5, i11, 0, iArr);
                int iMax6 = Math.max(iMax, m11325l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i14 = iMax5;
        int i15 = this.f30167T + this.f30168U;
        int i16 = this.f30165M + this.f30166Q;
        if (m11342u(this.f30173b)) {
            m11340s(this.f30173b, i10, i14 + i16, i11, i15, iArr);
            int iM11324k3 = m11324k(this.f30173b) + this.f30173b.getMeasuredWidth();
            iM11325l = m11325l(this.f30173b) + this.f30173b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f30173b.getMeasuredState());
            iMax2 = iM11324k3;
        } else {
            iM11325l = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m11342u(this.f30175c)) {
            iMax2 = Math.max(iMax2, m11340s(this.f30175c, i10, i14 + i16, i11, i15 + iM11325l, iArr));
            iM11325l += m11325l(this.f30175c) + this.f30175c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f30175c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iM11325l);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i14 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16);
        if (!this.f30202u0) {
            i12 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            View childAt2 = getChildAt(i17);
            if (m11342u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i12 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i12);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C8655i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8655i c8655i = (C8655i) parcelable;
        super.onRestoreInstanceState(c8655i.f4562a);
        ActionMenuView actionMenuView = this.f30171a;
        C8606f c8606f = actionMenuView != null ? actionMenuView.f30001M : null;
        int i10 = c8655i.f30217c;
        if (i10 != 0 && this.f30199r0 != null && c8606f != null && (menuItemFindItem = c8606f.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c8655i.f30218d) {
            RunnableC8648b runnableC8648b = this.f30208y0;
            removeCallbacks(runnableC8648b);
            post(runnableC8648b);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        m11329d();
        C21688P c21688p = this.f30169V;
        boolean z10 = i10 == 1;
        if (z10 == c21688p.f70447g) {
            return;
        }
        c21688p.f70447g = z10;
        if (!c21688p.f70448h) {
            c21688p.f70441a = c21688p.f70445e;
            c21688p.f70442b = c21688p.f70446f;
            return;
        }
        if (z10) {
            int i11 = c21688p.f70444d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = c21688p.f70445e;
            }
            c21688p.f70441a = i11;
            int i12 = c21688p.f70443c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = c21688p.f70446f;
            }
            c21688p.f70442b = i12;
            return;
        }
        int i13 = c21688p.f70443c;
        if (i13 == Integer.MIN_VALUE) {
            i13 = c21688p.f70445e;
        }
        c21688p.f70441a = i13;
        int i14 = c21688p.f70444d;
        if (i14 == Integer.MIN_VALUE) {
            i14 = c21688p.f70446f;
        }
        c21688p.f70442b = i14;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C8657a c8657a;
        C8608h c8608h;
        C8655i c8655i = new C8655i(super.onSaveInstanceState());
        C8652f c8652f = this.f30199r0;
        if (c8652f != null && (c8608h = c8652f.f30214b) != null) {
            c8655i.f30217c = c8608h.f29882a;
        }
        ActionMenuView actionMenuView = this.f30171a;
        c8655i.f30218d = (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null || !c8657a.m11353m()) ? false : true;
        return c8655i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f30184g0 = false;
        }
        if (!this.f30184g0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f30184g0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f30184g0 = false;
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11337p(View view) {
        return view.getParent() == this || this.f30189j0.contains(view);
    }

    /* JADX INFO: renamed from: q */
    public final int m11338q(View view, int i10, int i11, int[] iArr) {
        C8653g c8653g = (C8653g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c8653g).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int iM11333j = m11333j(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM11333j, iMax + measuredWidth, view.getMeasuredHeight() + iM11333j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c8653g).rightMargin + iMax;
    }

    /* JADX INFO: renamed from: r */
    public final int m11339r(View view, int i10, int i11, int[] iArr) {
        C8653g c8653g = (C8653g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c8653g).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iM11333j = m11333j(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM11333j, iMax, view.getMeasuredHeight() + iM11333j);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c8653g).leftMargin);
    }

    /* JADX INFO: renamed from: s */
    public final int m11340s(View view, int i10, int i11, int i12, int i13, int[] iArr) {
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
        if (this.f30206x0 != z10) {
            this.f30206x0 = z10;
            m11344w();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(C0433a.m810f(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f30202u0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f30172a0) {
            this.f30172a0 = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f30170W) {
            this.f30170W = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(C0433a.m810f(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(C0433a.m810f(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m11332g();
        this.f30177d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC8654h interfaceC8654h) {
        this.f30195n0 = interfaceC8654h;
    }

    public void setOverflowIcon(Drawable drawable) {
        m11330e();
        this.f30171a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f30192l != i10) {
            this.f30192l = i10;
            if (i10 == 0) {
                this.f30190k = getContext();
            } else {
                this.f30190k = new ContextThemeWrapper(getContext(), i10);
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
        this.f30168U = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f30166Q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f30165M = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f30167T = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* JADX INFO: renamed from: t */
    public final void m11341t(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m11342u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11343v() {
        C8657a c8657a;
        ActionMenuView actionMenuView = this.f30171a;
        return (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null || !c8657a.m11354n()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public final void m11344w() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM11346a = C8651e.m11346a(this);
            C8652f c8652f = this.f30199r0;
            boolean z10 = (c8652f == null || c8652f.f30214b == null || onBackInvokedDispatcherM11346a == null || !isAttachedToWindow() || !this.f30206x0) ? false : true;
            if (z10 && this.f30204w0 == null) {
                if (this.f30203v0 == null) {
                    this.f30203v0 = C8651e.m11347b(new RunnableC7657x(this, 3));
                }
                C8651e.m11348c(onBackInvokedDispatcherM11346a, this.f30203v0);
                this.f30204w0 = onBackInvokedDispatcherM11346a;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f30204w0) == null) {
                return;
            }
            C8651e.m11349d(onBackInvokedDispatcher, this.f30203v0);
            this.f30204w0 = null;
        }
    }

    @Override // p943x2.InterfaceC24886h
    /* JADX INFO: renamed from: z */
    public final void mo11345z(AbstractC8989G.c cVar) {
        C24888j c24888j = this.f30193l0;
        c24888j.f84717b.add(cVar);
        c24888j.f84716a.run();
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C8653g c8653g = new C8653g(context, attributeSet);
        c8653g.f63145a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19253a.f61513b);
        c8653g.f63145a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c8653g.f30216b = 0;
        return c8653g;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m11328c();
        }
        C21715m c21715m = this.f30185h;
        if (c21715m != null) {
            c21715m.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m11328c();
            this.f30185h.setImageDrawable(drawable);
        } else {
            C21715m c21715m = this.f30185h;
            if (c21715m != null) {
                c21715m.setImageDrawable(this.f30181f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f30179e == null) {
                this.f30179e = new C21717o(getContext());
            }
            if (!m11337p(this.f30179e)) {
                m11327b(this.f30179e, true);
            }
        } else {
            C21717o c21717o = this.f30179e;
            if (c21717o != null && m11337p(c21717o)) {
                removeView(this.f30179e);
                this.f30189j0.remove(this.f30179e);
            }
        }
        C21717o c21717o2 = this.f30179e;
        if (c21717o2 != null) {
            c21717o2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f30179e == null) {
            this.f30179e = new C21717o(getContext());
        }
        C21717o c21717o = this.f30179e;
        if (c21717o != null) {
            c21717o.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m11332g();
        }
        C21715m c21715m = this.f30177d;
        if (c21715m != null) {
            c21715m.setContentDescription(charSequence);
            C21701b0.m28391a(this.f30177d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m11332g();
            if (!m11337p(this.f30177d)) {
                m11327b(this.f30177d, true);
            }
        } else {
            C21715m c21715m = this.f30177d;
            if (c21715m != null && m11337p(c21715m)) {
                removeView(this.f30177d);
                this.f30189j0.remove(this.f30177d);
            }
        }
        C21715m c21715m2 = this.f30177d;
        if (c21715m2 != null) {
            c21715m2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C21673A c21673a = this.f30175c;
            if (c21673a != null && m11337p(c21673a)) {
                removeView(this.f30175c);
                this.f30189j0.remove(this.f30175c);
            }
        } else {
            if (this.f30175c == null) {
                Context context = getContext();
                C21673A c21673a2 = new C21673A(context);
                this.f30175c = c21673a2;
                c21673a2.setSingleLine();
                this.f30175c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f30207y;
                if (i10 != 0) {
                    this.f30175c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f30182f0;
                if (colorStateList != null) {
                    this.f30175c.setTextColor(colorStateList);
                }
            }
            if (!m11337p(this.f30175c)) {
                m11327b(this.f30175c, true);
            }
        }
        C21673A c21673a3 = this.f30175c;
        if (c21673a3 != null) {
            c21673a3.setText(charSequence);
        }
        this.f30178d0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f30182f0 = colorStateList;
        C21673A c21673a = this.f30175c;
        if (c21673a != null) {
            c21673a.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C21673A c21673a = this.f30173b;
            if (c21673a != null && m11337p(c21673a)) {
                removeView(this.f30173b);
                this.f30189j0.remove(this.f30173b);
            }
        } else {
            if (this.f30173b == null) {
                Context context = getContext();
                C21673A c21673a2 = new C21673A(context);
                this.f30173b = c21673a2;
                c21673a2.setSingleLine();
                this.f30173b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f30205x;
                if (i10 != 0) {
                    this.f30173b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f30180e0;
                if (colorStateList != null) {
                    this.f30173b.setTextColor(colorStateList);
                }
            }
            if (!m11337p(this.f30173b)) {
                m11327b(this.f30173b, true);
            }
        }
        C21673A c21673a3 = this.f30173b;
        if (c21673a3 != null) {
            c21673a3.setText(charSequence);
        }
        this.f30176c0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f30180e0 = colorStateList;
        C21673A c21673a = this.f30173b;
        if (c21673a != null) {
            c21673a.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30174b0 = 8388627;
        this.f30187i0 = new ArrayList<>();
        this.f30189j0 = new ArrayList<>();
        this.f30191k0 = new int[2];
        this.f30193l0 = new C24888j(new Runnable() { // from class: q.Y
            @Override // java.lang.Runnable
            public final void run() {
                this.f70483a.m11336o();
            }
        });
        this.f30194m0 = new ArrayList<>();
        this.f30196o0 = new C8647a();
        this.f30208y0 = new RunnableC8648b();
        Context context2 = getContext();
        int[] iArr = C19253a.f61537z;
        C21695X c21695xM28380f = C21695X.m28380f(context2, attributeSet, iArr, i10);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(this, context, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        TypedArray typedArray = c21695xM28380f.f70481b;
        this.f30205x = typedArray.getResourceId(28, 0);
        this.f30207y = typedArray.getResourceId(19, 0);
        this.f30174b0 = typedArray.getInteger(0, 8388627);
        this.f30163H = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f30168U = dimensionPixelOffset;
        this.f30167T = dimensionPixelOffset;
        this.f30166Q = dimensionPixelOffset;
        this.f30165M = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f30165M = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f30166Q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f30167T = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f30168U = dimensionPixelOffset5;
        }
        this.f30164L = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m11329d();
        C21688P c21688p = this.f30169V;
        c21688p.f70448h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c21688p.f70445e = dimensionPixelSize;
            c21688p.f70441a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c21688p.f70446f = dimensionPixelSize2;
            c21688p.f70442b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c21688p.m28368a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f30170W = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f30172a0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f30181f = c21695xM28380f.m28382b(4);
        this.f30183g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f30190k = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableM28382b = c21695xM28380f.m28382b(16);
        if (drawableM28382b != null) {
            setNavigationIcon(drawableM28382b);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM28382b2 = c21695xM28380f.m28382b(11);
        if (drawableM28382b2 != null) {
            setLogo(drawableM28382b2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c21695xM28380f.m28381a(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c21695xM28380f.m28381a(20));
        }
        if (typedArray.hasValue(14)) {
            mo11334m(typedArray.getResourceId(14, 0));
        }
        c21695xM28380f.m28385g();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C8652f implements InterfaceC8610j {

        /* JADX INFO: renamed from: a */
        public C8606f f30213a;

        /* JADX INFO: renamed from: b */
        public C8608h f30214b;

        public C8652f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: e */
        public final boolean mo11205e(C8608h c8608h) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f30188j;
            if (callback instanceof InterfaceC20924c) {
                ((InterfaceC20924c) callback).mo11301e();
            }
            toolbar.removeView(toolbar.f30188j);
            toolbar.removeView(toolbar.f30185h);
            toolbar.f30188j = null;
            ArrayList<View> arrayList = toolbar.f30189j0;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                toolbar.addView(arrayList.get(size));
            }
            arrayList.clear();
            this.f30214b = null;
            toolbar.requestLayout();
            c8608h.f29881C = false;
            c8608h.f29895n.mo11248p(false);
            toolbar.m11344w();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: g */
        public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        public final int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: h */
        public final Parcelable mo11213h() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: i */
        public final boolean mo11206i(C8608h c8608h) {
            Toolbar toolbar = Toolbar.this;
            toolbar.m11328c();
            ViewParent parent = toolbar.f30185h.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f30185h);
                }
                toolbar.addView(toolbar.f30185h);
            }
            View actionView = c8608h.getActionView();
            toolbar.f30188j = actionView;
            this.f30214b = c8608h;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f30188j);
                }
                C8653g c8653gM11322h = Toolbar.m11322h();
                c8653gM11322h.f63145a = (toolbar.f30163H & 112) | 8388611;
                c8653gM11322h.f30216b = 2;
                toolbar.f30188j.setLayoutParams(c8653gM11322h);
                toolbar.addView(toolbar.f30188j);
            }
            for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = toolbar.getChildAt(childCount);
                if (((C8653g) childAt.getLayoutParams()).f30216b != 2 && childAt != toolbar.f30171a) {
                    toolbar.removeViewAt(childCount);
                    toolbar.f30189j0.add(childAt);
                }
            }
            toolbar.requestLayout();
            c8608h.f29881C = true;
            c8608h.f29895n.mo11248p(false);
            KeyEvent.Callback callback = toolbar.f30188j;
            if (callback instanceof InterfaceC20924c) {
                ((InterfaceC20924c) callback).mo11300b();
            }
            toolbar.m11344w();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: j */
        public final void mo11214j(boolean z10) {
            if (this.f30214b != null) {
                C8606f c8606f = this.f30213a;
                if (c8606f != null) {
                    int size = c8606f.f29857f.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f30213a.getItem(i10) == this.f30214b) {
                            return;
                        }
                    }
                }
                mo11205e(this.f30214b);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: k */
        public final boolean mo11215k() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: l */
        public final void mo11228l(Context context, C8606f c8606f) {
            C8608h c8608h;
            C8606f c8606f2 = this.f30213a;
            if (c8606f2 != null && (c8608h = this.f30214b) != null) {
                c8606f2.mo11236d(c8608h);
            }
            this.f30213a = c8606f;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: f */
        public final void mo11211f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j
        /* JADX INFO: renamed from: c */
        public final void mo11209c(C8606f c8606f, boolean z10) {
        }
    }
}
