package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.util.Iterator;
import p212k.v;
import p468x2.InterfaceC6767k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements f.b, k {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public f f29571M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Context f29572Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f29573T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f29574U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public androidx.appcompat.widget.a f29575V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public v.c f29576W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public f.a f29577a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f29578b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f29579c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f29580d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f29581e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public e f29582f0;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean a();

        boolean b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends LinearLayoutCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f29583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f29584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f29585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f29586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f29587e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29588f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            boolean z10;
            boolean zOnMenuItemSelected;
            e eVar = ActionMenuView.this.f29582f0;
            if (eVar != null) {
                Toolbar toolbar = Toolbar.this;
                Iterator<InterfaceC6767k> it = toolbar.f29760l0.f82868b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (it.next().c(menuItem)) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    zOnMenuItemSelected = true;
                } else {
                    Toolbar.h hVar = toolbar.f29762n0;
                    zOnMenuItemSelected = hVar != null ? v.this.f61674b.onMenuItemSelected(0, menuItem) : false;
                }
                if (zOnMenuItemSelected) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
            f.a aVar = ActionMenuView.this.f29577a0;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public static c l() {
        c cVar = new c(-2, -2);
        cVar.f29583a = false;
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    public static c m(ViewGroup.LayoutParams layoutParams) {
        c cVar;
        if (layoutParams == null) {
            return l();
        }
        if (layoutParams instanceof c) {
            c cVar2 = (c) layoutParams;
            cVar = new c(cVar2);
            cVar.f29583a = cVar2.f29583a;
        } else {
            cVar = new c(layoutParams);
        }
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void a(f fVar) {
        this.f29571M = fVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // androidx.appcompat.view.menu.f.b
    public final boolean d(h hVar) {
        return this.f29571M.q(hVar, null, 0);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public Menu getMenu() {
        if (this.f29571M == null) {
            Context context = getContext();
            f fVar = new f(context);
            this.f29571M = fVar;
            fVar.f29433e = new d();
            androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(context);
            this.f29575V = aVar;
            aVar.f29804y = true;
            aVar.f29790H = true;
            j.a bVar = this.f29576W;
            if (bVar == null) {
                bVar = new b();
            }
            aVar.f29375e = bVar;
            this.f29571M.b(aVar, this.f29572Q);
            androidx.appcompat.widget.a aVar2 = this.f29575V;
            aVar2.f29378h = this;
            this.f29571M = aVar2.f29373c;
        }
        return this.f29571M;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.a aVar = this.f29575V;
        androidx.appcompat.widget.a.d dVar = aVar.f29802k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (aVar.f29803x) {
            return aVar.l;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f29573T;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ LinearLayoutCompat.a generateDefaultLayoutParams() {
        return l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: i */
    public final LinearLayoutCompat.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ LinearLayoutCompat.a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i10) {
        boolean zA = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i10 <= 0 || !(childAt2 instanceof a)) ? zA : ((a) childAt2).b() | zA;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.a aVar = this.f29575V;
        if (aVar != null) {
            aVar.j(false);
            if (this.f29575V.m()) {
                this.f29575V.b();
                this.f29575V.n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.a aVar = this.f29575V;
        if (aVar != null) {
            aVar.b();
            androidx.appcompat.widget.a.C0343a c0343a = aVar.f29797W;
            if (c0343a == null || !c0343a.b()) {
                return;
            }
            c0343a.f29490i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f29578b0) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean z11 = getLayoutDirection() == 1;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f29583a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z11) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    n(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (z11) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f29583a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f29583a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax + i27;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v40 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        ?? r11;
        int i14;
        int i15;
        f fVar;
        boolean z10 = this.f29578b0;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f29578b0 = z11;
        if (z10 != z11) {
            this.f29579c0 = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f29578b0 && (fVar = this.f29571M) != null && size != this.f29579c0) {
            this.f29579c0 = size;
            fVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f29578b0 || childCount <= 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                c cVar = (c) getChildAt(i16).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        int size3 = View.MeasureSpec.getSize(i11);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int i17 = size2 - paddingRight;
        int i18 = this.f29580d0;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i22 = 0;
        int iMax2 = 0;
        int i23 = 0;
        boolean z12 = false;
        int i24 = 0;
        long j10 = 0;
        while (true) {
            i12 = this.f29581e0;
            if (i23 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i23);
            int i25 = size3;
            int i26 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i14 = i21;
            } else {
                boolean z13 = childAt instanceof ActionMenuItemView;
                i22++;
                if (z13) {
                    childAt.setPadding(i12, 0, i12, 0);
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f29588f = false;
                cVar2.f29585c = 0;
                cVar2.f29584b = 0;
                cVar2.f29586d = false;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = 0;
                cVar2.f29587e = z13 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i27 = cVar2.f29583a ? 1 : i19;
                c cVar3 = (c) childAt.getLayoutParams();
                int i28 = i19;
                i14 = i21;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i26, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z13 ? (ActionMenuItemView) childAt : null;
                boolean z14 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z15 = z14;
                if (i27 <= 0 || (z14 && i27 < 2)) {
                    i15 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i27, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i15 = measuredWidth / i14;
                    if (measuredWidth % i14 != 0) {
                        i15++;
                    }
                    if (z15 && i15 < 2) {
                        i15 = 2;
                    }
                }
                cVar3.f29586d = !cVar3.f29583a && z15;
                cVar3.f29584b = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15 * i14, C.BUFFER_FLAG_ENCRYPTED), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i15);
                if (cVar2.f29586d) {
                    i24++;
                }
                if (cVar2.f29583a) {
                    z12 = true;
                }
                i19 = i28 - i15;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i15 == 1) {
                    j10 |= (long) (1 << i23);
                }
            }
            i23++;
            size3 = i25;
            paddingBottom = i26;
            i21 = i14;
        }
        int i29 = size3;
        int i30 = i19;
        int i31 = i21;
        boolean z16 = z12 && i22 == 2;
        int i32 = i30;
        boolean z17 = false;
        while (true) {
            if (i24 <= 0 || i32 <= 0) {
                i13 = iMax;
                break;
            }
            int i33 = Log.LOG_LEVEL_OFF;
            long j11 = 0;
            int i34 = 0;
            int i35 = 0;
            while (i35 < childCount2) {
                boolean z18 = z16;
                c cVar4 = (c) getChildAt(i35).getLayoutParams();
                int i36 = iMax;
                if (cVar4.f29586d) {
                    int i37 = cVar4.f29584b;
                    if (i37 < i33) {
                        j11 = 1 << i35;
                        i33 = i37;
                        i34 = 1;
                    } else if (i37 == i33) {
                        j11 |= 1 << i35;
                        i34++;
                    }
                }
                i35++;
                iMax = i36;
                z16 = z18;
            }
            boolean z19 = z16;
            i13 = iMax;
            j10 |= j11;
            if (i34 > i32) {
                break;
            }
            int i38 = i33 + 1;
            int i39 = 0;
            while (i39 < childCount2) {
                View childAt2 = getChildAt(i39);
                c cVar5 = (c) childAt2.getLayoutParams();
                boolean z20 = z12;
                long j12 = 1 << i39;
                if ((j11 & j12) != 0) {
                    if (z19 && cVar5.f29587e) {
                        r11 = 1;
                        r11 = 1;
                        if (i32 == 1) {
                            childAt2.setPadding(i12 + i31, 0, i12, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    cVar5.f29584b += r11;
                    cVar5.f29588f = r11;
                    i32--;
                } else if (cVar5.f29584b == i38) {
                    j10 |= j12;
                }
                i39++;
                z12 = z20;
            }
            iMax = i13;
            z16 = z19;
            z17 = true;
        }
        boolean z21 = !z12 && i22 == 1;
        if (i32 > 0 && j10 != 0 && (i32 < i22 - 1 || z21 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j10);
            if (!z21) {
                if ((j10 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f29587e) {
                    fBitCount -= 0.5f;
                }
                int i40 = childCount2 - 1;
                if ((j10 & ((long) (1 << i40))) != 0 && !((c) getChildAt(i40).getLayoutParams()).f29587e) {
                    fBitCount -= 0.5f;
                }
            }
            int i41 = fBitCount > 0.0f ? (int) ((i32 * i31) / fBitCount) : 0;
            boolean z22 = z17;
            for (int i42 = 0; i42 < childCount2; i42++) {
                if ((j10 & ((long) (1 << i42))) != 0) {
                    View childAt3 = getChildAt(i42);
                    c cVar6 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar6.f29585c = i41;
                        cVar6.f29588f = true;
                        if (i42 == 0 && !cVar6.f29587e) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = (-i41) / 2;
                        }
                        z22 = true;
                    } else if (cVar6.f29583a) {
                        cVar6.f29585c = i41;
                        cVar6.f29588f = true;
                        ((LinearLayout.LayoutParams) cVar6).rightMargin = (-i41) / 2;
                        z22 = true;
                    } else {
                        if (i42 != 0) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = i41 / 2;
                        }
                        if (i42 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) cVar6).rightMargin = i41 / 2;
                        }
                    }
                }
            }
            z17 = z22;
        }
        if (z17) {
            for (int i43 = 0; i43 < childCount2; i43++) {
                View childAt4 = getChildAt(i43);
                c cVar7 = (c) childAt4.getLayoutParams();
                if (cVar7.f29588f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar7.f29584b * i31) + cVar7.f29585c, C.BUFFER_FLAG_ENCRYPTED), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i17, mode != 1073741824 ? i13 : i29);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f29575V.f29794T = z10;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f29582f0 = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.a aVar = this.f29575V;
        androidx.appcompat.widget.a.d dVar = aVar.f29802k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            aVar.f29803x = true;
            aVar.l = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.f29574U = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f29573T != i10) {
            this.f29573T = i10;
            if (i10 == 0) {
                this.f29572Q = getContext();
            } else {
                this.f29572Q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.a aVar) {
        this.f29575V = aVar;
        aVar.f29378h = this;
        this.f29571M = aVar.f29373c;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f29580d0 = (int) (56.0f * f10);
        this.f29581e0 = (int) (f10 * 4.0f);
        this.f29572Q = context;
        this.f29573T = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements j.a {
        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(f fVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(f fVar, boolean z10) {
        }
    }
}
