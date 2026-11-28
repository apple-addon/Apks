package com.google.android.material.appbar;

import F.b0;
import Ye.h;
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
import com.apple.android.music.utils.K;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import p365rf.x;
import p404tf.k;
import p468x2.E;
import p468x2.InterfaceC6768l;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f54220e0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public WeakReference<View> f54221H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f54222L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ValueAnimator f54223M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f54224Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ArrayList f54225T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final long f54226U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final TimeInterpolator f54227V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int[] f54228W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54229a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f54230a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54231b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Integer f54232b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54233c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float f54234c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54235d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Behavior f54236d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V f54239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f54240h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f54241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54242k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54243x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54244y;

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseBehavior<T extends AppBarLayout> extends Ye.d<T> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public WeakReference<View> f54245H;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f54246k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public ValueAnimator f54247x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public a f54248y;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends G2.a {
            public static final Parcelable.Creator<a> CREATOR = new C0631a();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f54249c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f54250d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f54251e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public float f54252f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f54253g;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public class C0631a implements Parcelable.ClassLoaderCreator<a> {
                @Override // android.os.Parcelable.ClassLoaderCreator
                public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public final Object[] newArray(int i10) {
                    return new a[i10];
                }

                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(Parcel parcel) {
                    return new a(parcel, null);
                }
            }

            public a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f54249c = parcel.readByte() != 0;
                this.f54250d = parcel.readByte() != 0;
                this.f54251e = parcel.readInt();
                this.f54252f = parcel.readFloat();
                this.f54253g = parcel.readByte() != 0;
            }

            @Override // G2.a, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f54249c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f54250d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f54251e);
                parcel.writeFloat(this.f54252f);
                parcel.writeByte(this.f54253g ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public static View G(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            baseBehavior.getClass();
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f30459a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public static View I(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof InterfaceC6768l) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        public static void N(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, boolean z10) {
            View childAt;
            boolean zH;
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
                int i13 = ((e) childAt.getLayoutParams()).f54257a;
                if ((i13 & 1) != 0) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    int minimumHeight = childAt.getMinimumHeight();
                    if (i11 <= 0 || (i13 & 12) == 0 ? (i13 & 2) == 0 || (-i10) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i10) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zH = false;
                    } else {
                        zH = true;
                    }
                } else {
                    zH = false;
                }
            } else {
                zH = false;
            }
            if (appBarLayout.f54243x) {
                zH = appBarLayout.h(I(coordinatorLayout));
            }
            boolean zG = appBarLayout.g(zH);
            if (!z10) {
                if (zG) {
                    ArrayList arrayList = (ArrayList) ((b0) coordinatorLayout.f30446b.f59552b).get(appBarLayout);
                    List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
                    if (arrayList2 == null) {
                        arrayList2 = Collections.EMPTY_LIST;
                    }
                    int size = arrayList2.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) ((View) arrayList2.get(i14)).getLayoutParams()).f30459a;
                        if (cVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) cVar).f26967f == 0) {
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

        @Override // Ye.d
        public final boolean A(View view) {
            WeakReference<View> weakReference = this.f54245H;
            if (weakReference == null) {
                return true;
            }
            View view2 = weakReference.get();
            return (view2 == null || !view2.isShown() || view2.canScrollVertically(-1)) ? false : true;
        }

        @Override // Ye.d
        public final int B(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            return appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange());
        }

        @Override // Ye.d
        public final int C(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // Ye.d
        public final void D(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            M(coordinatorLayout, appBarLayout);
            if (appBarLayout.f54243x) {
                appBarLayout.g(appBarLayout.h(I(coordinatorLayout)));
            }
        }

        @Override // Ye.d
        public final int E(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            int top;
            boolean zB;
            int topInset;
            int i13 = 1;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iY = y();
            int i14 = 0;
            if (i11 == 0 || iY < i11 || iY > i12) {
                this.f54246k = 0;
            } else {
                int iF = Bd.c.f(i10, i11, i12);
                if (iY != iF) {
                    if (!appBarLayout.f54237e) {
                        top = iF;
                        break;
                    }
                    int iAbs = Math.abs(iF);
                    int childCount = appBarLayout.getChildCount();
                    int i15 = 0;
                    while (true) {
                        if (i15 < childCount) {
                            View childAt = appBarLayout.getChildAt(i15);
                            e eVar = (e) childAt.getLayoutParams();
                            Interpolator interpolator = eVar.f54259c;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i16 = eVar.f54257a;
                                    if ((i16 & 1) != 0) {
                                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                                        if ((i16 & 2) != 0) {
                                            WeakHashMap<View, Q> weakHashMap = E.f82782a;
                                            topInset -= childAt.getMinimumHeight();
                                        }
                                    } else {
                                        topInset = 0;
                                    }
                                    WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                                    if (childAt.getFitsSystemWindows()) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f10 = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f10) * f10)) * Integer.signum(iF);
                                        break;
                                    }
                                }
                            } else {
                                i15++;
                            }
                        }
                        top = iF;
                        break;
                    }
                    Ye.g gVar = this.f26968a;
                    if (gVar != null) {
                        zB = gVar.b(top);
                    } else {
                        this.f26969b = top;
                        zB = false;
                    }
                    int i17 = iY - iF;
                    this.f54246k = iF - top;
                    if (zB) {
                        int i18 = 0;
                        while (i18 < appBarLayout.getChildCount()) {
                            e eVar2 = (e) appBarLayout.getChildAt(i18).getLayoutParams();
                            d dVar = eVar2.f54258b;
                            if (dVar != null && (eVar2.f54257a & i13) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i18);
                                float fX = x();
                                Rect rect = dVar.f54255a;
                                childAt2.getDrawingRect(rect);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect);
                                rect.offset(0, -appBarLayout.getTopInset());
                                float fAbs = rect.top - Math.abs(fX);
                                if (fAbs <= 0.0f) {
                                    float fE = 1.0f - Bd.c.e(Math.abs(fAbs / rect.height()), 0.0f, 1.0f);
                                    float fHeight = (-fAbs) - ((rect.height() * 0.3f) * (1.0f - (fE * fE)));
                                    childAt2.setTranslationY(fHeight);
                                    Rect rect2 = dVar.f54256b;
                                    childAt2.getDrawingRect(rect2);
                                    rect2.offset(0, (int) (-fHeight));
                                    if (fHeight >= rect2.height()) {
                                        childAt2.setVisibility(4);
                                    } else {
                                        childAt2.setVisibility(0);
                                    }
                                    WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
                                    childAt2.setClipBounds(rect2);
                                } else {
                                    WeakHashMap<View, Q> weakHashMap4 = E.f82782a;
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
                    if (!zB && appBarLayout.f54237e) {
                        coordinatorLayout.c(appBarLayout);
                    }
                    appBarLayout.e(x());
                    N(coordinatorLayout, appBarLayout, iF, iF < iY ? -1 : i19, false);
                    i14 = i17;
                }
            }
            WeakHashMap<View, Q> weakHashMap5 = E.f82782a;
            if (E.i.a(coordinatorLayout) != null) {
                return i14;
            }
            E.k(coordinatorLayout, new com.google.android.material.appbar.b(coordinatorLayout, this, appBarLayout));
            return i14;
        }

        public final void H(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(y() - i10);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iY = y();
            if (iY == i10) {
                ValueAnimator valueAnimator = this.f54247x;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f54247x.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f54247x;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f54247x = valueAnimator3;
                valueAnimator3.setInterpolator(Xe.b.f26359e);
                this.f54247x.addUpdateListener(new com.google.android.material.appbar.a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f54247x.setDuration(Math.min(iRound, K.SMALLEST_WIDTH_TABLET));
            this.f54247x.setIntValues(iY, i10);
            this.f54247x.start();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        public final void J(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int[] iArr) {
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
                    iArr[1] = E(coordinatorLayout, appBarLayout2, y() - i10, i12, i13);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.f54243x) {
                appBarLayout2.g(appBarLayout2.h(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public boolean u(CoordinatorLayout coordinatorLayout, T t9, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t9.f54243x || (t9.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view.getHeight() <= t9.getHeight()));
            if (z10 && (valueAnimator = this.f54247x) != null) {
                valueAnimator.cancel();
            }
            this.f54245H = null;
            this.l = i11;
            return z10;
        }

        public final a L(Parcelable parcelable, T t9) {
            int iX = x();
            int childCount = t9.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t9.getChildAt(i10);
                int bottom = childAt.getBottom() + iX;
                if (childAt.getTop() + iX <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = G2.a.f4541b;
                    }
                    a aVar = new a(parcelable);
                    boolean z10 = iX == 0;
                    aVar.f54250d = z10;
                    aVar.f54249c = !z10 && (-iX) >= t9.getTotalScrollRange();
                    aVar.f54251e = i10;
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    aVar.f54253g = bottom == t9.getTopInset() + childAt.getMinimumHeight();
                    aVar.f54252f = bottom / childAt.getHeight();
                    return aVar;
                }
            }
            return null;
        }

        public final void M(CoordinatorLayout coordinatorLayout, T t9) {
            int paddingTop = t9.getPaddingTop() + t9.getTopInset();
            int iY = y() - paddingTop;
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
                e eVar = (e) childAt.getLayoutParams();
                if ((eVar.f54257a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i11 = -iY;
                if (top <= i11 && bottom >= i11) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                View childAt2 = t9.getChildAt(i10);
                e eVar2 = (e) childAt2.getLayoutParams();
                int i12 = eVar2.f54257a;
                if ((i12 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i10 == 0) {
                        WeakHashMap<View, Q> weakHashMap = E.f82782a;
                        if (t9.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= t9.getTopInset();
                        }
                    }
                    if ((i12 & 2) == 2) {
                        WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i12 & 5) == 5) {
                        WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iY < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i12 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) eVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) eVar2).bottomMargin;
                    }
                    if (iY < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    H(coordinatorLayout, t9, Bd.c.f(topInset + paddingTop, -t9.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // Ye.f, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.m(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            a aVar = this.f54248y;
            if (aVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z10) {
                            H(coordinatorLayout, appBarLayout, i11);
                        } else {
                            F(coordinatorLayout, appBarLayout, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            H(coordinatorLayout, appBarLayout, 0);
                        } else {
                            F(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (aVar.f54249c) {
                F(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (aVar.f54250d) {
                F(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(aVar.f54251e);
                int i12 = -childAt.getBottom();
                if (this.f54248y.f54253g) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i12;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f54248y.f54252f) + i12;
                }
                F(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f54238f = 0;
            this.f54248y = null;
            int iF = Bd.c.f(x(), -appBarLayout.getTotalScrollRange(), 0);
            Ye.g gVar = this.f26968a;
            if (gVar != null) {
                gVar.b(iF);
            } else {
                this.f26969b = iF;
            }
            N(coordinatorLayout, appBarLayout, x(), 0, true);
            appBarLayout.e(x());
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            if (E.i.a(coordinatorLayout) != null) {
                return true;
            }
            E.k(coordinatorLayout, new com.google.android.material.appbar.b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.r(i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ void p(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            J(coordinatorLayout, (AppBarLayout) view, view2, i11, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i12 < 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = baseBehavior.E(coordinatorLayout2, appBarLayout, y() - i12, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i12 == 0) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (E.i.a(coordinatorLayout2) != null) {
                    return;
                }
                E.k(coordinatorLayout2, new com.google.android.material.appbar.b(coordinatorLayout2, baseBehavior, appBarLayout));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void s(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            if (parcelable instanceof a) {
                this.f54248y = (a) parcelable;
            } else {
                this.f54248y = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final Parcelable t(CoordinatorLayout coordinatorLayout, View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            a aVarL = L(absSavedState, (AppBarLayout) view);
            return aVarL == null ? absSavedState : aVarL;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void v(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.l == 0 || i10 == 1) {
                M(coordinatorLayout, appBarLayout);
                if (appBarLayout.f54243x) {
                    appBarLayout.g(appBarLayout.h(view2));
                }
            }
            this.f54245H = new WeakReference<>(view2);
        }

        @Override // Ye.f
        public final int y() {
            return x() + this.f54246k;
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
    public static class ScrollingViewBehavior extends Ye.e {
        public ScrollingViewBehavior() {
        }

        @Override // Ye.e
        public final AppBarLayout A(List list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // Ye.e
        public final float B(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f30459a;
                int iY = cVar instanceof BaseBehavior ? ((BaseBehavior) cVar).y() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iY > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iY / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // Ye.e
        public final int C(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean g(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int iF;
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f30459a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f54246k + this.f26966e;
                if (this.f26967f == 0) {
                    iF = 0;
                } else {
                    float fB = B(view2);
                    int i10 = this.f26967f;
                    iF = Bd.c.f((int) (fB * i10), 0, i10);
                }
                int i11 = bottom - iF;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                view.offsetTopAndBottom(i11);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f54243x) {
                    appBarLayout.g(appBarLayout.h(view));
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void j(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                E.k(coordinatorLayout, null);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean r(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayout;
            List<View> listE = coordinatorLayout.e(view);
            int size = listE.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    appBarLayout = null;
                    break;
                }
                View view2 = listE.get(i10);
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
                Rect rect3 = this.f26964c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayout.f(false, !z10, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25019O);
            this.f26967f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC6773q {
        public a() {
        }

        @Override // p468x2.InterfaceC6773q
        public final V f(View view, V v9) {
            AppBarLayout appBarLayout = AppBarLayout.this;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            V v10 = appBarLayout.getFitsSystemWindows() ? v9 : null;
            if (!Objects.equals(appBarLayout.f54239g, v10)) {
                appBarLayout.f54239g = v10;
                appBarLayout.setWillNotDraw(!(appBarLayout.f54230a0 != null && appBarLayout.getTopInset() > 0));
                appBarLayout.requestLayout();
            }
            return v9;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends AppBarLayout> {
        void p(T t9, int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f54255a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f54256b = new Rect();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f54258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Interpolator f54259c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g extends b<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public static e c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            e eVar = new e((LinearLayout.LayoutParams) layoutParams);
            eVar.f54257a = 1;
            return eVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            e eVar2 = new e((ViewGroup.MarginLayoutParams) layoutParams);
            eVar2.f54257a = 1;
            return eVar2;
        }
        e eVar3 = new e(layoutParams);
        eVar3.f54257a = 1;
        return eVar3;
    }

    public final void a(g gVar) {
        if (this.f54240h == null) {
            this.f54240h = new ArrayList();
        }
        if (gVar == null || this.f54240h.contains(gVar)) {
            return;
        }
        this.f54240h.add(gVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        e eVar = new e(context, attributeSet);
        eVar.f54257a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25033b);
        eVar.f54257a = typedArrayObtainStyledAttributes.getInt(1, 0);
        eVar.f54258b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new d();
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            eVar.f54259c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return eVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public final void d() {
        Behavior behavior = this.f54236d0;
        BaseBehavior.a aVarL = (behavior == null || this.f54231b == -1 || this.f54238f != 0) ? null : behavior.L(G2.a.f4541b, this);
        this.f54231b = -1;
        this.f54233c = -1;
        this.f54235d = -1;
        if (aVarL != null) {
            Behavior behavior2 = this.f54236d0;
            if (behavior2.f54248y != null) {
                return;
            }
            behavior2.f54248y = aVarL;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f54230a0 == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f54229a);
        this.f54230a0.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f54230a0;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(int i10) {
        this.f54229a = i10;
        if (!willNotDraw()) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.f54240h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f54240h.get(i11);
                if (bVar != null) {
                    bVar.p(this, i10);
                }
            }
        }
    }

    public final void f(boolean z10, boolean z11, boolean z12) {
        this.f54238f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    public final boolean g(boolean z10) {
        if (this.f54241j || this.l == z10) {
            return false;
        }
        this.l = z10;
        refreshDrawableState();
        if (!(getBackground() instanceof Bf.g)) {
            return true;
        }
        if (this.f54222L) {
            i(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f54243x) {
            return true;
        }
        float f10 = this.f54234c0;
        i(z10 ? 0.0f : f10, z10 ? f10 : 0.0f);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        e eVar = new e(-1, -2);
        eVar.f54257a = 1;
        return eVar;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f54236d0 = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i10 = this.f54233c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = eVar.f54257a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    if ((i12 & 8) != 0) {
                        WeakHashMap<View, Q> weakHashMap = E.f82782a;
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i12 & 2) != 0) {
                            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
                            if (childAt.getFitsSystemWindows()) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i11 += iMin;
                    }
                    iMin = minimumHeight + i13;
                    if (childCount == 0) {
                        WeakHashMap<View, Q> weakHashMap4 = E.f82782a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f54233c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f54235d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin + childAt.getMeasuredHeight();
                int i12 = eVar.f54257a;
                if ((i12 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i12 & 2) != 0) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f54235d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f54244y;
    }

    public Bf.g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof Bf.g) {
            return (Bf.g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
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
        return this.f54238f;
    }

    public Drawable getStatusBarForeground() {
        return this.f54230a0;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        V v9 = this.f54239g;
        if (v9 != null) {
            return v9.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f54231b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = eVar.f54257a;
                if ((i12 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin + minimumHeight;
                if (i11 == 0) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i12 & 2) != 0) {
                    WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f54231b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final boolean h(View view) {
        int i10;
        if (this.f54221H == null && (i10 = this.f54244y) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f54244y);
            }
            if (viewFindViewById != null) {
                this.f54221H = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f54221H;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void i(float f10, float f11) {
        ValueAnimator valueAnimator = this.f54223M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f54223M = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f54226U);
        this.f54223M.setInterpolator(this.f54227V);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f54224Q;
        if (animatorUpdateListener != null) {
            this.f54223M.addUpdateListener(animatorUpdateListener);
        }
        this.f54223M.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        N5.b0.l(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        if (this.f54228W == null) {
            this.f54228W = new int[4];
        }
        int[] iArr = this.f54228W;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f54242k;
        iArr[0] = z10 ? R.attr.state_liftable : -2130969910;
        iArr[1] = (z10 && this.l) ? R.attr.state_lifted : -2130969911;
        iArr[2] = z10 ? R.attr.state_collapsible : -2130969905;
        iArr[3] = (z10 && this.l) ? R.attr.state_collapsed : -2130969904;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f54221H;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f54221H = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11 = true;
        super.onLayout(z10, i10, i11, i12, i13);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        d();
        this.f54237e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((e) getChildAt(i14).getLayoutParams()).f54259c != null) {
                this.f54237e = true;
                break;
            }
        }
        Drawable drawable = this.f54230a0;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f54241j) {
            return;
        }
        if (!this.f54243x) {
            int childCount3 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount3) {
                    z11 = false;
                    break;
                }
                int i16 = ((e) getChildAt(i15).getLayoutParams()).f54257a;
                if ((i16 & 1) == 1 && (i16 & 10) != 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        if (this.f54242k != z11) {
            this.f54242k = z11;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = Bd.c.f(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i11));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        d();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        N5.b0.j(this, f10);
    }

    public void setExpanded(boolean z10) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        f(z10, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f54243x = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f54244y = -1;
        if (view != null) {
            this.f54221H = new WeakReference<>(view);
            return;
        }
        WeakReference<View> weakReference = this.f54221H;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f54221H = null;
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f54244y = i10;
        WeakReference<View> weakReference = this.f54221H;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f54221H = null;
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f54241j = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f54230a0;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f54230a0 = drawableMutate;
            if (drawableMutate instanceof Bf.g) {
                numValueOf = Integer.valueOf(((Bf.g) drawableMutate).f1313W);
            } else {
                ColorStateList colorStateListA = p284nf.a.a(drawableMutate);
                if (colorStateListA != null) {
                    numValueOf = Integer.valueOf(colorStateListA.getDefaultColor());
                }
            }
            this.f54232b0 = numValueOf;
            Drawable drawable3 = this.f54230a0;
            boolean z10 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f54230a0.setState(getDrawableState());
                }
                Drawable drawable4 = this.f54230a0;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.f54230a0.setVisible(getVisibility() == 0, false);
                this.f54230a0.setCallback(this);
            }
            if (this.f54230a0 != null && getTopInset() > 0) {
                z10 = true;
            }
            setWillNotDraw(!z10);
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(Bj.a.f(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        h.a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f54230a0;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f54230a0;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i10) {
        final AppBarLayout appBarLayout;
        Integer numValueOf;
        int color;
        super(If.a.a(context, attributeSet, i10, R.style.Widget_Design_AppBarLayout), attributeSet, i10);
        this.f54231b = -1;
        this.f54233c = -1;
        this.f54235d = -1;
        this.f54238f = 0;
        this.f54225T = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayD = x.d(context3, attributeSet, h.f26974a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = x.d(context2, attributeSet, We.a.f25031a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(0);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setBackground(drawable);
            final ColorStateList colorStateListA = p480xf.c.a(context2, typedArrayD2, 6);
            this.f54222L = colorStateListA != null;
            final ColorStateList colorStateListA2 = p284nf.a.a(getBackground());
            if (colorStateListA2 != null) {
                final Bf.g gVar = new Bf.g();
                gVar.m(colorStateListA2);
                if (colorStateListA != null) {
                    Context context4 = getContext();
                    TypedValue typedValueA = p480xf.b.a(context4, R.attr.colorSurface);
                    if (typedValueA != null) {
                        int i11 = typedValueA.resourceId;
                        if (i11 != 0) {
                            color = context4.getColor(i11);
                        } else {
                            color = typedValueA.data;
                        }
                        numValueOf = Integer.valueOf(color);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    appBarLayout = this;
                    appBarLayout.f54224Q = new ValueAnimator.AnimatorUpdateListener() { // from class: Ye.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            int i12 = AppBarLayout.f54220e0;
                            AppBarLayout appBarLayout2 = this.f26946a;
                            int iJ = F2.a.j(((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListA2.getDefaultColor(), colorStateListA.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iJ);
                            Bf.g gVar2 = gVar;
                            gVar2.m(colorStateListValueOf);
                            if (appBarLayout2.f54230a0 != null && (num2 = appBarLayout2.f54232b0) != null && num2.equals(num)) {
                                appBarLayout2.f54230a0.setTint(iJ);
                            }
                            ArrayList<AppBarLayout.f> arrayList = appBarLayout2.f54225T;
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            for (AppBarLayout.f fVar : arrayList) {
                                if (gVar2.f1316a.f1331c != null) {
                                    fVar.a();
                                }
                            }
                        }
                    };
                    appBarLayout.setBackground(gVar);
                } else {
                    appBarLayout = this;
                    gVar.k(context2);
                    appBarLayout.f54224Q = new ValueAnimator.AnimatorUpdateListener() { // from class: Ye.b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i12 = AppBarLayout.f54220e0;
                            AppBarLayout appBarLayout2 = this.f26951a;
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            gVar.l(fFloatValue);
                            Drawable drawable2 = appBarLayout2.f54230a0;
                            if (drawable2 instanceof Bf.g) {
                                ((Bf.g) drawable2).l(fFloatValue);
                            }
                            Iterator it = appBarLayout2.f54225T.iterator();
                            while (it.hasNext()) {
                                ((AppBarLayout.f) it.next()).a();
                            }
                        }
                    };
                    appBarLayout.setBackground(gVar);
                }
            } else {
                appBarLayout = this;
            }
            appBarLayout.f54226U = k.c(context2, R.attr.motionDurationMedium2, appBarLayout.getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            appBarLayout.f54227V = k.d(context2, R.attr.motionEasingStandardInterpolator, Xe.b.f26355a);
            if (typedArrayD2.hasValue(4)) {
                appBarLayout.f(typedArrayD2.getBoolean(4, false), false, false);
            }
            if (typedArrayD2.hasValue(3)) {
                h.a(appBarLayout, typedArrayD2.getDimensionPixelSize(3, 0));
            }
            if (typedArrayD2.hasValue(2)) {
                appBarLayout.setKeyboardNavigationCluster(typedArrayD2.getBoolean(2, false));
            }
            if (typedArrayD2.hasValue(1)) {
                appBarLayout.setTouchscreenBlocksFocus(typedArrayD2.getBoolean(1, false));
            }
            appBarLayout.f54234c0 = appBarLayout.getResources().getDimension(R.dimen.design_appbar_elevation);
            appBarLayout.f54243x = typedArrayD2.getBoolean(5, false);
            appBarLayout.f54244y = typedArrayD2.getResourceId(7, -1);
            appBarLayout.setStatusBarForeground(typedArrayD2.getDrawable(8));
            typedArrayD2.recycle();
            E.d.m(appBarLayout, appBarLayout.new a());
        } catch (Throwable th2) {
            typedArrayD.recycle();
            throw th2;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        e eVar = new e(-1, -2);
        eVar.f54257a = 1;
        return eVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }
}
