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
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.view.menu.InterfaceC8611k;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.Iterator;
import p722k.C19627v;
import p943x2.InterfaceC24889k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements C8606f.b, InterfaceC8611k {

    /* JADX INFO: renamed from: M */
    public C8606f f30001M;

    /* JADX INFO: renamed from: Q */
    public Context f30002Q;

    /* JADX INFO: renamed from: T */
    public int f30003T;

    /* JADX INFO: renamed from: U */
    public boolean f30004U;

    /* JADX INFO: renamed from: V */
    public C8657a f30005V;

    /* JADX INFO: renamed from: W */
    public C19627v.c f30006W;

    /* JADX INFO: renamed from: a0 */
    public C8606f.a f30007a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f30008b0;

    /* JADX INFO: renamed from: c0 */
    public int f30009c0;

    /* JADX INFO: renamed from: d0 */
    public final int f30010d0;

    /* JADX INFO: renamed from: e0 */
    public final int f30011e0;

    /* JADX INFO: renamed from: f0 */
    public InterfaceC8625e f30012f0;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8621a {
        /* JADX INFO: renamed from: a */
        boolean mo11196a();

        /* JADX INFO: renamed from: b */
        boolean mo11197b();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8623c extends LinearLayoutCompat.C8627a {

        /* JADX INFO: renamed from: a */
        @ViewDebug.ExportedProperty
        public boolean f30013a;

        /* JADX INFO: renamed from: b */
        @ViewDebug.ExportedProperty
        public int f30014b;

        /* JADX INFO: renamed from: c */
        @ViewDebug.ExportedProperty
        public int f30015c;

        /* JADX INFO: renamed from: d */
        @ViewDebug.ExportedProperty
        public boolean f30016d;

        /* JADX INFO: renamed from: e */
        @ViewDebug.ExportedProperty
        public boolean f30017e;

        /* JADX INFO: renamed from: f */
        public boolean f30018f;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C8624d implements C8606f.a {
        public C8624d() {
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: a */
        public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
            boolean z10;
            boolean zOnMenuItemSelected;
            InterfaceC8625e interfaceC8625e = ActionMenuView.this.f30012f0;
            if (interfaceC8625e != null) {
                Toolbar toolbar = Toolbar.this;
                Iterator<InterfaceC24889k> it = toolbar.f30193l0.f84717b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (it.next().mo12217c(menuItem)) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    zOnMenuItemSelected = true;
                } else {
                    Toolbar.InterfaceC8654h interfaceC8654h = toolbar.f30195n0;
                    zOnMenuItemSelected = interfaceC8654h != null ? C19627v.this.f63274b.onMenuItemSelected(0, menuItem) : false;
                }
                if (zOnMenuItemSelected) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: b */
        public final void mo11259b(C8606f c8606f) {
            C8606f.a aVar = ActionMenuView.this.f30007a0;
            if (aVar != null) {
                aVar.mo11259b(c8606f);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8625e {
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: l */
    public static C8623c m11290l() {
        C8623c c8623c = new C8623c(-2, -2);
        c8623c.f30013a = false;
        ((LinearLayout.LayoutParams) c8623c).gravity = 16;
        return c8623c;
    }

    /* JADX INFO: renamed from: m */
    public static C8623c m11291m(ViewGroup.LayoutParams layoutParams) {
        C8623c c8623c;
        if (layoutParams == null) {
            return m11290l();
        }
        if (layoutParams instanceof C8623c) {
            C8623c c8623c2 = (C8623c) layoutParams;
            c8623c = new C8623c(c8623c2);
            c8623c.f30013a = c8623c2.f30013a;
        } else {
            c8623c = new C8623c(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c8623c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c8623c).gravity = 16;
        }
        return c8623c;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k
    /* JADX INFO: renamed from: a */
    public final void mo11203a(C8606f c8606f) {
        this.f30001M = c8606f;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8623c;
    }

    @Override // androidx.appcompat.view.menu.C8606f.b
    /* JADX INFO: renamed from: d */
    public final boolean mo11204d(C8608h c8608h) {
        return this.f30001M.m11249q(c8608h, null, 0);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m11290l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m11291m(layoutParams);
    }

    public Menu getMenu() {
        if (this.f30001M == null) {
            Context context = getContext();
            C8606f c8606f = new C8606f(context);
            this.f30001M = c8606f;
            c8606f.f29856e = new C8624d();
            C8657a c8657a = new C8657a(context);
            this.f30005V = c8657a;
            c8657a.f30238y = true;
            c8657a.f30223H = true;
            InterfaceC8610j.a c8622b = this.f30006W;
            if (c8622b == null) {
                c8622b = new C8622b();
            }
            c8657a.f29797e = c8622b;
            this.f30001M.m11234b(c8657a, this.f30002Q);
            C8657a c8657a2 = this.f30005V;
            c8657a2.f29800h = this;
            this.f30001M = c8657a2.f29795c;
        }
        return this.f30001M;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C8657a c8657a = this.f30005V;
        C8657a.d dVar = c8657a.f30235k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (c8657a.f30237x) {
            return c8657a.f30236l;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f30003T;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ LinearLayoutCompat.C8627a generateDefaultLayoutParams() {
        return m11290l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: i */
    public final LinearLayoutCompat.C8627a generateLayoutParams(AttributeSet attributeSet) {
        return new C8623c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ LinearLayoutCompat.C8627a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m11291m(layoutParams);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11295n(int i10) {
        boolean zMo11196a = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof InterfaceC8621a)) {
            zMo11196a = ((InterfaceC8621a) childAt).mo11196a();
        }
        return (i10 <= 0 || !(childAt2 instanceof InterfaceC8621a)) ? zMo11196a : ((InterfaceC8621a) childAt2).mo11197b() | zMo11196a;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C8657a c8657a = this.f30005V;
        if (c8657a != null) {
            c8657a.mo11214j(false);
            if (this.f30005V.m11353m()) {
                this.f30005V.m11352b();
                this.f30005V.m11354n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8657a c8657a = this.f30005V;
        if (c8657a != null) {
            c8657a.m11352b();
            C8657a.a aVar = c8657a.f30230W;
            if (aVar == null || !aVar.m11270b()) {
                return;
            }
            aVar.f29917i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f30008b0) {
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
                C8623c c8623c = (C8623c) childAt.getLayoutParams();
                if (c8623c.f30013a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m11295n(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z11) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c8623c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c8623c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c8623c).leftMargin) + ((LinearLayout.LayoutParams) c8623c).rightMargin;
                    m11295n(i18);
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
                C8623c c8623c2 = (C8623c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c8623c2.f30013a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) c8623c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c8623c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            C8623c c8623c3 = (C8623c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c8623c3.f30013a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) c8623c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c8623c3).rightMargin + iMax + i27;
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
        C8606f c8606f;
        boolean z10 = this.f30008b0;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f30008b0 = z11;
        if (z10 != z11) {
            this.f30009c0 = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f30008b0 && (c8606f = this.f30001M) != null && size != this.f30009c0) {
            this.f30009c0 = size;
            c8606f.mo11248p(true);
        }
        int childCount = getChildCount();
        if (!this.f30008b0 || childCount <= 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                C8623c c8623c = (C8623c) getChildAt(i16).getLayoutParams();
                ((LinearLayout.LayoutParams) c8623c).rightMargin = 0;
                ((LinearLayout.LayoutParams) c8623c).leftMargin = 0;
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
        int i18 = this.f30010d0;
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
            i12 = this.f30011e0;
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
                C8623c c8623c2 = (C8623c) childAt.getLayoutParams();
                c8623c2.f30018f = false;
                c8623c2.f30015c = 0;
                c8623c2.f30014b = 0;
                c8623c2.f30016d = false;
                ((LinearLayout.LayoutParams) c8623c2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c8623c2).rightMargin = 0;
                c8623c2.f30017e = z13 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i27 = c8623c2.f30013a ? 1 : i19;
                C8623c c8623c3 = (C8623c) childAt.getLayoutParams();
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
                c8623c3.f30016d = !c8623c3.f30013a && z15;
                c8623c3.f30014b = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15 * i14, C16311C.BUFFER_FLAG_ENCRYPTED), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i15);
                if (c8623c2.f30016d) {
                    i24++;
                }
                if (c8623c2.f30013a) {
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
                C8623c c8623c4 = (C8623c) getChildAt(i35).getLayoutParams();
                int i36 = iMax;
                if (c8623c4.f30016d) {
                    int i37 = c8623c4.f30014b;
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
                C8623c c8623c5 = (C8623c) childAt2.getLayoutParams();
                boolean z20 = z12;
                long j12 = 1 << i39;
                if ((j11 & j12) != 0) {
                    if (z19 && c8623c5.f30017e) {
                        r11 = 1;
                        r11 = 1;
                        if (i32 == 1) {
                            childAt2.setPadding(i12 + i31, 0, i12, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c8623c5.f30014b += r11;
                    c8623c5.f30018f = r11;
                    i32--;
                } else if (c8623c5.f30014b == i38) {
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
                if ((j10 & 1) != 0 && !((C8623c) getChildAt(0).getLayoutParams()).f30017e) {
                    fBitCount -= 0.5f;
                }
                int i40 = childCount2 - 1;
                if ((j10 & ((long) (1 << i40))) != 0 && !((C8623c) getChildAt(i40).getLayoutParams()).f30017e) {
                    fBitCount -= 0.5f;
                }
            }
            int i41 = fBitCount > 0.0f ? (int) ((i32 * i31) / fBitCount) : 0;
            boolean z22 = z17;
            for (int i42 = 0; i42 < childCount2; i42++) {
                if ((j10 & ((long) (1 << i42))) != 0) {
                    View childAt3 = getChildAt(i42);
                    C8623c c8623c6 = (C8623c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c8623c6.f30015c = i41;
                        c8623c6.f30018f = true;
                        if (i42 == 0 && !c8623c6.f30017e) {
                            ((LinearLayout.LayoutParams) c8623c6).leftMargin = (-i41) / 2;
                        }
                        z22 = true;
                    } else if (c8623c6.f30013a) {
                        c8623c6.f30015c = i41;
                        c8623c6.f30018f = true;
                        ((LinearLayout.LayoutParams) c8623c6).rightMargin = (-i41) / 2;
                        z22 = true;
                    } else {
                        if (i42 != 0) {
                            ((LinearLayout.LayoutParams) c8623c6).leftMargin = i41 / 2;
                        }
                        if (i42 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c8623c6).rightMargin = i41 / 2;
                        }
                    }
                }
            }
            z17 = z22;
        }
        if (z17) {
            for (int i43 = 0; i43 < childCount2; i43++) {
                View childAt4 = getChildAt(i43);
                C8623c c8623c7 = (C8623c) childAt4.getLayoutParams();
                if (c8623c7.f30018f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c8623c7.f30014b * i31) + c8623c7.f30015c, C16311C.BUFFER_FLAG_ENCRYPTED), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i17, mode != 1073741824 ? i13 : i29);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f30005V.f30227T = z10;
    }

    public void setOnMenuItemClickListener(InterfaceC8625e interfaceC8625e) {
        this.f30012f0 = interfaceC8625e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C8657a c8657a = this.f30005V;
        C8657a.d dVar = c8657a.f30235k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            c8657a.f30237x = true;
            c8657a.f30236l = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.f30004U = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f30003T != i10) {
            this.f30003T = i10;
            if (i10 == 0) {
                this.f30002Q = getContext();
            } else {
                this.f30002Q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(C8657a c8657a) {
        this.f30005V = c8657a;
        c8657a.f29800h = this;
        this.f30001M = c8657a.f29795c;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f30010d0 = (int) (56.0f * f10);
        this.f30011e0 = (int) (f10 * 4.0f);
        this.f30002Q = context;
        this.f30003T = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8623c(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8622b implements InterfaceC8610j.a {
        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: d */
        public final boolean mo11261d(C8606f c8606f) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: c */
        public final void mo11260c(C8606f c8606f, boolean z10) {
        }
    }
}
