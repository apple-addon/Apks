package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.utils.EnumC15503K;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import nf.C20870a;
import p035Bd.C0354c;
import p037Bf.C0385g;
import p041Bj.C0433a;
import p108F.C1202b0;
import p111F2.C1236a;
import p132G2.AbstractC1485a;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7829b;
import p511Ye.AbstractC7986d;
import p511Ye.AbstractC7987e;
import p511Ye.C7989g;
import p511Ye.C7990h;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.InterfaceC24890l;
import p943x2.InterfaceC24895q;
import p956xf.C25115b;
import p956xf.C25116c;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC8843b {

    /* JADX INFO: renamed from: e0 */
    public static final /* synthetic */ int f55665e0 = 0;

    /* JADX INFO: renamed from: H */
    public WeakReference<View> f55666H;

    /* JADX INFO: renamed from: L */
    public final boolean f55667L;

    /* JADX INFO: renamed from: M */
    public ValueAnimator f55668M;

    /* JADX INFO: renamed from: Q */
    public final ValueAnimator.AnimatorUpdateListener f55669Q;

    /* JADX INFO: renamed from: T */
    public final ArrayList f55670T;

    /* JADX INFO: renamed from: U */
    public final long f55671U;

    /* JADX INFO: renamed from: V */
    public final TimeInterpolator f55672V;

    /* JADX INFO: renamed from: W */
    public int[] f55673W;

    /* JADX INFO: renamed from: a */
    public int f55674a;

    /* JADX INFO: renamed from: a0 */
    public Drawable f55675a0;

    /* JADX INFO: renamed from: b */
    public int f55676b;

    /* JADX INFO: renamed from: b0 */
    public Integer f55677b0;

    /* JADX INFO: renamed from: c */
    public int f55678c;

    /* JADX INFO: renamed from: c0 */
    public final float f55679c0;

    /* JADX INFO: renamed from: d */
    public int f55680d;

    /* JADX INFO: renamed from: d0 */
    public Behavior f55681d0;

    /* JADX INFO: renamed from: e */
    public boolean f55682e;

    /* JADX INFO: renamed from: f */
    public int f55683f;

    /* JADX INFO: renamed from: g */
    public C24877V f55684g;

    /* JADX INFO: renamed from: h */
    public ArrayList f55685h;

    /* JADX INFO: renamed from: j */
    public boolean f55686j;

    /* JADX INFO: renamed from: k */
    public boolean f55687k;

    /* JADX INFO: renamed from: l */
    public boolean f55688l;

    /* JADX INFO: renamed from: x */
    public boolean f55689x;

    /* JADX INFO: renamed from: y */
    public int f55690y;

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC7986d<T> {

        /* JADX INFO: renamed from: H */
        public WeakReference<View> f55691H;

        /* JADX INFO: renamed from: k */
        public int f55692k;

        /* JADX INFO: renamed from: l */
        public int f55693l;

        /* JADX INFO: renamed from: x */
        public ValueAnimator f55694x;

        /* JADX INFO: renamed from: y */
        public C17530a f55695y;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class C17530a extends AbstractC1485a {
            public static final Parcelable.Creator<C17530a> CREATOR = new a();

            /* JADX INFO: renamed from: c */
            public boolean f55696c;

            /* JADX INFO: renamed from: d */
            public boolean f55697d;

            /* JADX INFO: renamed from: e */
            public int f55698e;

            /* JADX INFO: renamed from: f */
            public float f55699f;

            /* JADX INFO: renamed from: g */
            public boolean f55700g;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements Parcelable.ClassLoaderCreator<C17530a> {
                @Override // android.os.Parcelable.ClassLoaderCreator
                public final C17530a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C17530a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public final Object[] newArray(int i10) {
                    return new C17530a[i10];
                }

                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(Parcel parcel) {
                    return new C17530a(parcel, null);
                }
            }

            public C17530a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f55696c = parcel.readByte() != 0;
                this.f55697d = parcel.readByte() != 0;
                this.f55698e = parcel.readInt();
                this.f55699f = parcel.readFloat();
                this.f55700g = parcel.readByte() != 0;
            }

            @Override // p132G2.AbstractC1485a, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f55696c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f55697d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f55698e);
                parcel.writeFloat(this.f55699f);
                parcel.writeByte(this.f55700g ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        /* JADX INFO: renamed from: G */
        public static View m22195G(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            baseBehavior.getClass();
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.C8847f) childAt.getLayoutParams()).f30910a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: I */
        public static View m22196I(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof InterfaceC24890l) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        /* JADX INFO: renamed from: N */
        public static void m22197N(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, boolean z10) {
            View childAt;
            boolean zM22193h;
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i12);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i12++;
                }
            }
            if (childAt != null) {
                int i13 = ((C17535e) childAt.getLayoutParams()).f55704a;
                if ((i13 & 1) != 0) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    int minimumHeight = childAt.getMinimumHeight();
                    if (i11 <= 0 || (i13 & 12) == 0 ? (i13 & 2) == 0 || (-i10) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i10) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zM22193h = false;
                    } else {
                        zM22193h = true;
                    }
                } else {
                    zM22193h = false;
                }
            } else {
                zM22193h = false;
            }
            if (appBarLayout.f55689x) {
                zM22193h = appBarLayout.m22193h(m22196I(coordinatorLayout));
            }
            boolean zM22192g = appBarLayout.m22192g(zM22193h);
            if (!z10) {
                if (zM22192g) {
                    ArrayList arrayList = (ArrayList) ((C1202b0) coordinatorLayout.f30896b.f61115b).get(appBarLayout);
                    List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
                    if (arrayList2 == null) {
                        arrayList2 = Collections.EMPTY_LIST;
                    }
                    int size = arrayList2.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        CoordinatorLayout.AbstractC8844c abstractC8844c = ((CoordinatorLayout.C8847f) ((View) arrayList2.get(i14)).getLayoutParams()).f30910a;
                        if (abstractC8844c instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) abstractC8844c).f27334f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        @Override // p511Ye.AbstractC7986d
        /* JADX INFO: renamed from: A */
        public final boolean mo10428A(View view) {
            WeakReference<View> weakReference = this.f55691H;
            if (weakReference == null) {
                return true;
            }
            View view2 = weakReference.get();
            return (view2 == null || !view2.isShown() || view2.canScrollVertically(-1)) ? false : true;
        }

        @Override // p511Ye.AbstractC7986d
        /* JADX INFO: renamed from: B */
        public final int mo10429B(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            return appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange());
        }

        @Override // p511Ye.AbstractC7986d
        /* JADX INFO: renamed from: C */
        public final int mo10430C(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // p511Ye.AbstractC7986d
        /* JADX INFO: renamed from: D */
        public final void mo10431D(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            m22201M(coordinatorLayout, appBarLayout);
            if (appBarLayout.f55689x) {
                appBarLayout.m22192g(appBarLayout.m22193h(m22196I(coordinatorLayout)));
            }
        }

        @Override // p511Ye.AbstractC7986d
        /* JADX INFO: renamed from: E */
        public final int mo10432E(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            int top;
            boolean zM10445b;
            int topInset;
            int i13 = 1;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iMo10443y = mo10443y();
            int i14 = 0;
            if (i11 == 0 || iMo10443y < i11 || iMo10443y > i12) {
                this.f55692k = 0;
            } else {
                int iM562f = C0354c.m562f(i10, i11, i12);
                if (iMo10443y != iM562f) {
                    if (!appBarLayout.f55682e) {
                        top = iM562f;
                        break;
                    }
                    int iAbs = Math.abs(iM562f);
                    int childCount = appBarLayout.getChildCount();
                    int i15 = 0;
                    while (true) {
                        if (i15 < childCount) {
                            View childAt = appBarLayout.getChildAt(i15);
                            C17535e c17535e = (C17535e) childAt.getLayoutParams();
                            Interpolator interpolator = c17535e.f55706c;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i16 = c17535e.f55704a;
                                    if ((i16 & 1) != 0) {
                                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c17535e).topMargin + ((LinearLayout.LayoutParams) c17535e).bottomMargin;
                                        if ((i16 & 2) != 0) {
                                            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                                            topInset -= childAt.getMinimumHeight();
                                        }
                                    } else {
                                        topInset = 0;
                                    }
                                    WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                                    if (childAt.getFitsSystemWindows()) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f10 = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f10) * f10)) * Integer.signum(iM562f);
                                        break;
                                    }
                                }
                            } else {
                                i15++;
                            }
                        }
                        top = iM562f;
                        break;
                    }
                    C7989g c7989g = this.f27335a;
                    if (c7989g != null) {
                        zM10445b = c7989g.m10445b(top);
                    } else {
                        this.f27336b = top;
                        zM10445b = false;
                    }
                    int i17 = iMo10443y - iM562f;
                    this.f55692k = iM562f - top;
                    if (zM10445b) {
                        int i18 = 0;
                        while (i18 < appBarLayout.getChildCount()) {
                            C17535e c17535e2 = (C17535e) appBarLayout.getChildAt(i18).getLayoutParams();
                            C17534d c17534d = c17535e2.f55705b;
                            if (c17534d != null && (c17535e2.f55704a & i13) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i18);
                                float fM10442x = m10442x();
                                Rect rect = c17534d.f55702a;
                                childAt2.getDrawingRect(rect);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect);
                                rect.offset(0, -appBarLayout.getTopInset());
                                float fAbs = rect.top - Math.abs(fM10442x);
                                if (fAbs <= 0.0f) {
                                    float fM561e = 1.0f - C0354c.m561e(Math.abs(fAbs / rect.height()), 0.0f, 1.0f);
                                    float fHeight = (-fAbs) - ((rect.height() * 0.3f) * (1.0f - (fM561e * fM561e)));
                                    childAt2.setTranslationY(fHeight);
                                    Rect rect2 = c17534d.f55703b;
                                    childAt2.getDrawingRect(rect2);
                                    rect2.offset(0, (int) (-fHeight));
                                    if (fHeight >= rect2.height()) {
                                        childAt2.setVisibility(4);
                                    } else {
                                        childAt2.setVisibility(0);
                                    }
                                    WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                                    childAt2.setClipBounds(rect2);
                                } else {
                                    WeakHashMap<View, C24873Q> weakHashMap4 = C24861E.f84630a;
                                    childAt2.setClipBounds(null);
                                    childAt2.setTranslationY(0.0f);
                                    childAt2.setVisibility(0);
                                }
                            }
                            i18++;
                            i13 = i13;
                        }
                    }
                    int i19 = i13;
                    if (!zM10445b && appBarLayout.f55682e) {
                        coordinatorLayout.m11599c(appBarLayout);
                    }
                    appBarLayout.m22190e(m10442x());
                    m22197N(coordinatorLayout, appBarLayout, iM562f, iM562f < iMo10443y ? -1 : i19, false);
                    i14 = i17;
                }
            }
            WeakHashMap<View, C24873Q> weakHashMap5 = C24861E.f84630a;
            if (C24861E.i.m30958a(coordinatorLayout) != null) {
                return i14;
            }
            C24861E.m30926k(coordinatorLayout, new C17543b(coordinatorLayout, this, appBarLayout));
            return i14;
        }

        /* JADX INFO: renamed from: H */
        public final void m22198H(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(mo10443y() - i10);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iMo10443y = mo10443y();
            if (iMo10443y == i10) {
                ValueAnimator valueAnimator = this.f55694x;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f55694x.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f55694x;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f55694x = valueAnimator3;
                valueAnimator3.setInterpolator(C7829b.f26712e);
                this.f55694x.addUpdateListener(new C17542a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f55694x.setDuration(Math.min(iRound, EnumC15503K.SMALLEST_WIDTH_TABLET));
            this.f55694x.setIntValues(iMo10443y, i10);
            this.f55694x.start();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        /* JADX INFO: renamed from: J */
        public final void m22199J(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int[] iArr) {
            AppBarLayout appBarLayout2;
            int i11;
            int downNestedPreScrollRange;
            if (i10 == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i10 < 0) {
                    i11 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i11;
                } else {
                    i11 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i12 = i11;
                int i13 = downNestedPreScrollRange;
                if (i12 != i13) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = mo10432E(coordinatorLayout, appBarLayout2, mo10443y() - i10, i12, i13);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.f55689x) {
                appBarLayout2.m22192g(appBarLayout2.m22193h(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public boolean mo11625u(CoordinatorLayout coordinatorLayout, T t9, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t9.f55689x || (t9.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view.getHeight() <= t9.getHeight()));
            if (z10 && (valueAnimator = this.f55694x) != null) {
                valueAnimator.cancel();
            }
            this.f55691H = null;
            this.f55693l = i11;
            return z10;
        }

        /* JADX INFO: renamed from: L */
        public final C17530a m22200L(Parcelable parcelable, T t9) {
            int iM10442x = m10442x();
            int childCount = t9.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t9.getChildAt(i10);
                int bottom = childAt.getBottom() + iM10442x;
                if (childAt.getTop() + iM10442x <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbstractC1485a.f4561b;
                    }
                    C17530a c17530a = new C17530a(parcelable);
                    boolean z10 = iM10442x == 0;
                    c17530a.f55697d = z10;
                    c17530a.f55696c = !z10 && (-iM10442x) >= t9.getTotalScrollRange();
                    c17530a.f55698e = i10;
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    c17530a.f55700g = bottom == t9.getTopInset() + childAt.getMinimumHeight();
                    c17530a.f55699f = bottom / childAt.getHeight();
                    return c17530a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: M */
        public final void m22201M(CoordinatorLayout coordinatorLayout, T t9) {
            int paddingTop = t9.getPaddingTop() + t9.getTopInset();
            int iMo10443y = mo10443y() - paddingTop;
            int childCount = t9.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    i10 = -1;
                    break;
                }
                View childAt = t9.getChildAt(i10);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C17535e c17535e = (C17535e) childAt.getLayoutParams();
                if ((c17535e.f55704a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) c17535e).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c17535e).bottomMargin;
                }
                int i11 = -iMo10443y;
                if (top <= i11 && bottom >= i11) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                View childAt2 = t9.getChildAt(i10);
                C17535e c17535e2 = (C17535e) childAt2.getLayoutParams();
                int i12 = c17535e2.f55704a;
                if ((i12 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i10 == 0) {
                        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                        if (t9.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= t9.getTopInset();
                        }
                    }
                    if ((i12 & 2) == 2) {
                        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i12 & 5) == 5) {
                        WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iMo10443y < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i12 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) c17535e2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) c17535e2).bottomMargin;
                    }
                    if (iMo10443y < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    m22198H(coordinatorLayout, t9, C0354c.m562f(topInset + paddingTop, -t9.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // p511Ye.C7988f, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: m */
        public final boolean mo10441m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.mo10441m(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            C17530a c17530a = this.f55695y;
            if (c17530a == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z10) {
                            m22198H(coordinatorLayout, appBarLayout, i11);
                        } else {
                            m10433F(coordinatorLayout, appBarLayout, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            m22198H(coordinatorLayout, appBarLayout, 0);
                        } else {
                            m10433F(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (c17530a.f55696c) {
                m10433F(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (c17530a.f55697d) {
                m10433F(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(c17530a.f55698e);
                int i12 = -childAt.getBottom();
                if (this.f55695y.f55700g) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i12;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f55695y.f55699f) + i12;
                }
                m10433F(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f55683f = 0;
            this.f55695y = null;
            int iM562f = C0354c.m562f(m10442x(), -appBarLayout.getTotalScrollRange(), 0);
            C7989g c7989g = this.f27335a;
            if (c7989g != null) {
                c7989g.m10445b(iM562f);
            } else {
                this.f27336b = iM562f;
            }
            m22197N(coordinatorLayout, appBarLayout, m10442x(), 0, true);
            appBarLayout.m22190e(m10442x());
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            if (C24861E.i.m30958a(coordinatorLayout) != null) {
                return true;
            }
            C24861E.m30926k(coordinatorLayout, new C17543b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: n */
        public final boolean mo10439n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C8847f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.m11606r(i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: p */
        public final /* bridge */ /* synthetic */ void mo11620p(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            m22199J(coordinatorLayout, (AppBarLayout) view, view2, i11, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: q */
        public final void mo11621q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i12 < 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = baseBehavior.mo10432E(coordinatorLayout2, appBarLayout, mo10443y() - i12, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i12 == 0) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (C24861E.i.m30958a(coordinatorLayout2) != null) {
                    return;
                }
                C24861E.m30926k(coordinatorLayout2, new C17543b(coordinatorLayout2, baseBehavior, appBarLayout));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: s */
        public final void mo11623s(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            if (parcelable instanceof C17530a) {
                this.f55695y = (C17530a) parcelable;
            } else {
                this.f55695y = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: t */
        public final Parcelable mo11624t(CoordinatorLayout coordinatorLayout, View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            C17530a c17530aM22200L = m22200L(absSavedState, (AppBarLayout) view);
            return c17530aM22200L == null ? absSavedState : c17530aM22200L;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: v */
        public final void mo11626v(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f55693l == 0 || i10 == 1) {
                m22201M(coordinatorLayout, appBarLayout);
                if (appBarLayout.f55689x) {
                    appBarLayout.m22192g(appBarLayout.m22193h(view2));
                }
            }
            this.f55691H = new WeakReference<>(view2);
        }

        @Override // p511Ye.C7988f
        /* JADX INFO: renamed from: y */
        public final int mo10443y() {
            return m10442x() + this.f55692k;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ScrollingViewBehavior extends AbstractC7987e {
        public ScrollingViewBehavior() {
        }

        @Override // p511Ye.AbstractC7987e
        /* JADX INFO: renamed from: A */
        public final AppBarLayout mo10436A(List list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // p511Ye.AbstractC7987e
        /* JADX INFO: renamed from: B */
        public final float mo10437B(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.AbstractC8844c abstractC8844c = ((CoordinatorLayout.C8847f) appBarLayout.getLayoutParams()).f30910a;
                int iMo10443y = abstractC8844c instanceof BaseBehavior ? ((BaseBehavior) abstractC8844c).mo10443y() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iMo10443y > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iMo10443y / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // p511Ye.AbstractC7987e
        /* JADX INFO: renamed from: C */
        public final int mo10438C(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: g */
        public boolean mo11614g(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: i */
        public boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int iM562f;
            CoordinatorLayout.AbstractC8844c abstractC8844c = ((CoordinatorLayout.C8847f) view2.getLayoutParams()).f30910a;
            if (abstractC8844c instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC8844c).f55692k + this.f27333e;
                if (this.f27334f == 0) {
                    iM562f = 0;
                } else {
                    float fMo10437B = mo10437B(view2);
                    int i10 = this.f27334f;
                    iM562f = C0354c.m562f((int) (fMo10437B * i10), 0, i10);
                }
                int i11 = bottom - iM562f;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                view.offsetTopAndBottom(i11);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f55689x) {
                    appBarLayout.m22192g(appBarLayout.m22193h(view));
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: j */
        public final void mo11617j(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                C24861E.m30926k(coordinatorLayout, null);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: r */
        public final boolean mo11622r(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayout;
            List<View> listM11601e = coordinatorLayout.m11601e(view);
            int size = listM11601e.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    appBarLayout = null;
                    break;
                }
                View view2 = listM11601e.get(i10);
                if (view2 instanceof AppBarLayout) {
                    appBarLayout = (AppBarLayout) view2;
                    break;
                }
                i10++;
            }
            if (appBarLayout != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f27331c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayout.m22191f(false, !z10, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25354O);
            this.f27334f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17531a implements InterfaceC24895q {
        public C17531a() {
        }

        @Override // p943x2.InterfaceC24895q
        /* JADX INFO: renamed from: f */
        public final C24877V mo223f(View view, C24877V c24877v) {
            AppBarLayout appBarLayout = AppBarLayout.this;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24877V c24877v2 = appBarLayout.getFitsSystemWindows() ? c24877v : null;
            if (!Objects.equals(appBarLayout.f55684g, c24877v2)) {
                appBarLayout.f55684g = c24877v2;
                appBarLayout.setWillNotDraw(!(appBarLayout.f55675a0 != null && appBarLayout.getTopInset() > 0));
                appBarLayout.requestLayout();
            }
            return c24877v;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17532b<T extends AppBarLayout> {
        /* JADX INFO: renamed from: p */
        void mo15477p(T t9, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC17533c {
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17534d extends AbstractC17533c {

        /* JADX INFO: renamed from: a */
        public final Rect f55702a = new Rect();

        /* JADX INFO: renamed from: b */
        public final Rect f55703b = new Rect();
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17535e extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        public int f55704a;

        /* JADX INFO: renamed from: b */
        public C17534d f55705b;

        /* JADX INFO: renamed from: c */
        public Interpolator f55706c;
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17536f {
        /* JADX INFO: renamed from: a */
        void m22202a();
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17537g extends InterfaceC17532b<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: c */
    public static C17535e m22186c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            C17535e c17535e = new C17535e((LinearLayout.LayoutParams) layoutParams);
            c17535e.f55704a = 1;
            return c17535e;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C17535e c17535e2 = new C17535e((ViewGroup.MarginLayoutParams) layoutParams);
            c17535e2.f55704a = 1;
            return c17535e2;
        }
        C17535e c17535e3 = new C17535e(layoutParams);
        c17535e3.f55704a = 1;
        return c17535e3;
    }

    /* JADX INFO: renamed from: a */
    public final void m22187a(InterfaceC17537g interfaceC17537g) {
        if (this.f55685h == null) {
            this.f55685h = new ArrayList();
        }
        if (interfaceC17537g == null || this.f55685h.contains(interfaceC17537g)) {
            return;
        }
        this.f55685h.add(interfaceC17537g);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C17535e generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C17535e c17535e = new C17535e(context, attributeSet);
        c17535e.f55704a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25368b);
        c17535e.f55704a = typedArrayObtainStyledAttributes.getInt(1, 0);
        c17535e.f55705b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new C17534d();
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            c17535e.f55706c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return c17535e;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C17535e;
    }

    /* JADX INFO: renamed from: d */
    public final void m22189d() {
        Behavior behavior = this.f55681d0;
        BaseBehavior.C17530a c17530aM22200L = (behavior == null || this.f55676b == -1 || this.f55683f != 0) ? null : behavior.m22200L(AbstractC1485a.f4561b, this);
        this.f55676b = -1;
        this.f55678c = -1;
        this.f55680d = -1;
        if (c17530aM22200L != null) {
            Behavior behavior2 = this.f55681d0;
            if (behavior2.f55695y != null) {
                return;
            }
            behavior2.f55695y = c17530aM22200L;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f55675a0 == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f55674a);
        this.f55675a0.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f55675a0;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22190e(int i10) {
        this.f55674a = i10;
        if (!willNotDraw()) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.f55685h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC17532b interfaceC17532b = (InterfaceC17532b) this.f55685h.get(i11);
                if (interfaceC17532b != null) {
                    interfaceC17532b.mo15477p(this, i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22191f(boolean z10, boolean z11, boolean z12) {
        this.f55683f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m22192g(boolean z10) {
        if (this.f55686j || this.f55688l == z10) {
            return false;
        }
        this.f55688l = z10;
        refreshDrawableState();
        if (!(getBackground() instanceof C0385g)) {
            return true;
        }
        if (this.f55667L) {
            m22194i(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f55689x) {
            return true;
        }
        float f10 = this.f55679c0;
        m22194i(z10 ? 0.0f : f10, z10 ? f10 : 0.0f);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C17535e c17535e = new C17535e(-1, -2);
        c17535e.f55704a = 1;
        return c17535e;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC8843b
    public CoordinatorLayout.AbstractC8844c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f55681d0 = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i10 = this.f55678c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C17535e c17535e = (C17535e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = c17535e.f55704a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) c17535e).topMargin + ((LinearLayout.LayoutParams) c17535e).bottomMargin;
                    if ((i12 & 8) != 0) {
                        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i12 & 2) != 0) {
                            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                            if (childAt.getFitsSystemWindows()) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i11 += iMin;
                    }
                    iMin = minimumHeight + i13;
                    if (childCount == 0) {
                        WeakHashMap<View, C24873Q> weakHashMap4 = C24861E.f84630a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f55678c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f55680d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C17535e c17535e = (C17535e) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) c17535e).topMargin + ((LinearLayout.LayoutParams) c17535e).bottomMargin + childAt.getMeasuredHeight();
                int i12 = c17535e.f55704a;
                if ((i12 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i12 & 2) != 0) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f55680d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f55690y;
    }

    public C0385g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C0385g) {
            return (C0385g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f55683f;
    }

    public Drawable getStatusBarForeground() {
        return this.f55675a0;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        C24877V c24877v = this.f55684g;
        if (c24877v != null) {
            return c24877v.m30982d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f55676b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C17535e c17535e = (C17535e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = c17535e.f55704a;
                if ((i12 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) c17535e).topMargin + ((LinearLayout.LayoutParams) c17535e).bottomMargin + minimumHeight;
                if (i11 == 0) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i12 & 2) != 0) {
                    WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f55676b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22193h(View view) {
        int i10;
        if (this.f55666H == null && (i10 = this.f55690y) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f55690y);
            }
            if (viewFindViewById != null) {
                this.f55666H = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f55666H;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m22194i(float f10, float f11) {
        ValueAnimator valueAnimator = this.f55668M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f55668M = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f55671U);
        this.f55668M.setInterpolator(this.f55672V);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f55669Q;
        if (animatorUpdateListener != null) {
            this.f55668M.addUpdateListener(animatorUpdateListener);
        }
        this.f55668M.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5967l(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        if (this.f55673W == null) {
            this.f55673W = new int[4];
        }
        int[] iArr = this.f55673W;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f55687k;
        iArr[0] = z10 ? R.attr.state_liftable : -2130969910;
        iArr[1] = (z10 && this.f55688l) ? R.attr.state_lifted : -2130969911;
        iArr[2] = z10 ? R.attr.state_collapsible : -2130969905;
        iArr[3] = (z10 && this.f55688l) ? R.attr.state_collapsed : -2130969904;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f55666H;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f55666H = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11 = true;
        super.onLayout(z10, i10, i11, i12, i13);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        m22189d();
        this.f55682e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((C17535e) getChildAt(i14).getLayoutParams()).f55706c != null) {
                this.f55682e = true;
                break;
            }
        }
        Drawable drawable = this.f55675a0;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f55686j) {
            return;
        }
        if (!this.f55689x) {
            int childCount3 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount3) {
                    z11 = false;
                    break;
                }
                int i16 = ((C17535e) getChildAt(i15).getLayoutParams()).f55704a;
                if ((i16 & 1) == 1 && (i16 & 10) != 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        if (this.f55687k != z11) {
            this.f55687k = z11;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = C0354c.m562f(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i11));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        m22189d();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C3874b0.m5965j(this, f10);
    }

    public void setExpanded(boolean z10) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        m22191f(z10, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f55689x = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f55690y = -1;
        if (view != null) {
            this.f55666H = new WeakReference<>(view);
            return;
        }
        WeakReference<View> weakReference = this.f55666H;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f55666H = null;
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f55690y = i10;
        WeakReference<View> weakReference = this.f55666H;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f55666H = null;
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f55686j = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f55675a0;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f55675a0 = drawableMutate;
            if (drawableMutate instanceof C0385g) {
                numValueOf = Integer.valueOf(((C0385g) drawableMutate).f1296W);
            } else {
                ColorStateList colorStateListM27437a = C20870a.m27437a(drawableMutate);
                if (colorStateListM27437a != null) {
                    numValueOf = Integer.valueOf(colorStateListM27437a.getDefaultColor());
                }
            }
            this.f55677b0 = numValueOf;
            Drawable drawable3 = this.f55675a0;
            boolean z10 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f55675a0.setState(getDrawableState());
                }
                Drawable drawable4 = this.f55675a0;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.f55675a0.setVisible(getVisibility() == 0, false);
                this.f55675a0.setCallback(this);
            }
            if (this.f55675a0 != null && getTopInset() > 0) {
                z10 = true;
            }
            setWillNotDraw(!z10);
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(C0433a.m810f(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        C7990h.m10446a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f55675a0;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f55675a0;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m22186c(layoutParams);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i10) {
        final AppBarLayout appBarLayout;
        Integer numValueOf;
        int color;
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_Design_AppBarLayout), attributeSet, i10);
        this.f55676b = -1;
        this.f55678c = -1;
        this.f55680d = -1;
        this.f55683f = 0;
        this.f55670T = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context3, attributeSet, C7990h.f27341a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayM29318d.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayM29318d.getResourceId(0, 0)));
            }
            typedArrayM29318d.recycle();
            TypedArray typedArrayM29318d2 = C22984x.m29318d(context2, attributeSet, C7477a.f25366a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayM29318d2.getDrawable(0);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setBackground(drawable);
            final ColorStateList colorStateListM31232a = C25116c.m31232a(context2, typedArrayM29318d2, 6);
            this.f55667L = colorStateListM31232a != null;
            final ColorStateList colorStateListM27437a = C20870a.m27437a(getBackground());
            if (colorStateListM27437a != null) {
                final C0385g c0385g = new C0385g();
                c0385g.m667m(colorStateListM27437a);
                if (colorStateListM31232a != null) {
                    Context context4 = getContext();
                    TypedValue typedValueM31229a = C25115b.m31229a(context4, R.attr.colorSurface);
                    if (typedValueM31229a != null) {
                        int i11 = typedValueM31229a.resourceId;
                        if (i11 != 0) {
                            color = context4.getColor(i11);
                        } else {
                            color = typedValueM31229a.data;
                        }
                        numValueOf = Integer.valueOf(color);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    appBarLayout = this;
                    appBarLayout.f55669Q = new ValueAnimator.AnimatorUpdateListener() { // from class: Ye.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            int i12 = AppBarLayout.f55665e0;
                            AppBarLayout appBarLayout2 = this.f27313a;
                            int iM2158j = C1236a.m2158j(((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListM27437a.getDefaultColor(), colorStateListM31232a.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM2158j);
                            C0385g c0385g2 = c0385g;
                            c0385g2.m667m(colorStateListValueOf);
                            if (appBarLayout2.f55675a0 != null && (num2 = appBarLayout2.f55677b0) != null && num2.equals(num)) {
                                appBarLayout2.f55675a0.setTint(iM2158j);
                            }
                            ArrayList<AppBarLayout.InterfaceC17536f> arrayList = appBarLayout2.f55670T;
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            for (AppBarLayout.InterfaceC17536f interfaceC17536f : arrayList) {
                                if (c0385g2.f1299a.f1315c != null) {
                                    interfaceC17536f.m22202a();
                                }
                            }
                        }
                    };
                    appBarLayout.setBackground(c0385g);
                } else {
                    appBarLayout = this;
                    c0385g.m665k(context2);
                    appBarLayout.f55669Q = new ValueAnimator.AnimatorUpdateListener() { // from class: Ye.b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i12 = AppBarLayout.f55665e0;
                            AppBarLayout appBarLayout2 = this.f27318a;
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            c0385g.m666l(fFloatValue);
                            Drawable drawable2 = appBarLayout2.f55675a0;
                            if (drawable2 instanceof C0385g) {
                                ((C0385g) drawable2).m666l(fFloatValue);
                            }
                            Iterator it = appBarLayout2.f55670T.iterator();
                            while (it.hasNext()) {
                                ((AppBarLayout.InterfaceC17536f) it.next()).m22202a();
                            }
                        }
                    };
                    appBarLayout.setBackground(c0385g);
                }
            } else {
                appBarLayout = this;
            }
            appBarLayout.f55671U = C23338k.m29646c(context2, R.attr.motionDurationMedium2, appBarLayout.getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            appBarLayout.f55672V = C23338k.m29647d(context2, R.attr.motionEasingStandardInterpolator, C7829b.f26708a);
            if (typedArrayM29318d2.hasValue(4)) {
                appBarLayout.m22191f(typedArrayM29318d2.getBoolean(4, false), false, false);
            }
            if (typedArrayM29318d2.hasValue(3)) {
                C7990h.m10446a(appBarLayout, typedArrayM29318d2.getDimensionPixelSize(3, 0));
            }
            if (typedArrayM29318d2.hasValue(2)) {
                appBarLayout.setKeyboardNavigationCluster(typedArrayM29318d2.getBoolean(2, false));
            }
            if (typedArrayM29318d2.hasValue(1)) {
                appBarLayout.setTouchscreenBlocksFocus(typedArrayM29318d2.getBoolean(1, false));
            }
            appBarLayout.f55679c0 = appBarLayout.getResources().getDimension(R.dimen.design_appbar_elevation);
            appBarLayout.f55689x = typedArrayM29318d2.getBoolean(5, false);
            appBarLayout.f55690y = typedArrayM29318d2.getResourceId(7, -1);
            appBarLayout.setStatusBarForeground(typedArrayM29318d2.getDrawable(8));
            typedArrayM29318d2.recycle();
            C24861E.d.m30944m(appBarLayout, appBarLayout.new C17531a());
        } catch (Throwable th2) {
            typedArrayM29318d.recycle();
            throw th2;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        C17535e c17535e = new C17535e(-1, -2);
        c17535e.f55704a = 1;
        return c17535e;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m22186c(layoutParams);
    }
}
