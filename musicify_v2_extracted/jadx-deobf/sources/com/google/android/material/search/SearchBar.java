package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p041Bj.C0433a;
import p111F2.C1236a;
import p132G2.AbstractC1485a;
import p186If.C2395a;
import p196J4.C2729k0;
import p279N5.C3874b0;
import p472We.C7477a;
import p855rf.C22984x;
import p855rf.C22985y;
import p943x2.C24861E;
import p943x2.C24873Q;
import p998zf.C25906b;
import p998zf.ViewOnAttachStateChangeListenerC25905a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: O0 */
    public static final /* synthetic */ int f56390O0 = 0;

    /* JADX INFO: renamed from: A0 */
    public final boolean f56391A0;

    /* JADX INFO: renamed from: B0 */
    public final boolean f56392B0;

    /* JADX INFO: renamed from: C0 */
    public final C25906b f56393C0;

    /* JADX INFO: renamed from: D0 */
    public final Drawable f56394D0;

    /* JADX INFO: renamed from: E0 */
    public final boolean f56395E0;

    /* JADX INFO: renamed from: F0 */
    public final boolean f56396F0;

    /* JADX INFO: renamed from: G0 */
    public View f56397G0;

    /* JADX INFO: renamed from: H0 */
    public final Integer f56398H0;

    /* JADX INFO: renamed from: I0 */
    public Drawable f56399I0;

    /* JADX INFO: renamed from: J0 */
    public int f56400J0;

    /* JADX INFO: renamed from: K0 */
    public boolean f56401K0;

    /* JADX INFO: renamed from: L0 */
    public final C0385g f56402L0;

    /* JADX INFO: renamed from: M0 */
    public final AccessibilityManager f56403M0;

    /* JADX INFO: renamed from: N0 */
    public final C2729k0 f56404N0;

    /* JADX INFO: renamed from: z0 */
    public final TextView f56405z0;

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17640a extends AbstractC1485a {
        public static final Parcelable.Creator<C17640a> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public String f56407c;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17640a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17640a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17640a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17640a[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17640a(parcel, null);
            }
        }

        public C17640a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f56407c = parcel.readString();
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f56407c);
        }
    }

    public SearchBar(Context context) {
        this(context, null);
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonM29321b = C22985y.m29321b(this);
        if (imageButtonM29321b == null) {
            return;
        }
        imageButtonM29321b.setClickable(!z10);
        imageButtonM29321b.setFocusable(!z10);
        Drawable background = imageButtonM29321b.getBackground();
        if (background != null) {
            this.f56399I0 = background;
        }
        imageButtonM29321b.setBackgroundDrawable(z10 ? null : this.f56399I0);
        m22451x();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f56391A0 && this.f56397G0 == null && !(view instanceof ActionMenuView)) {
            this.f56397G0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f56397G0;
    }

    public float getCompatElevation() {
        C0385g c0385g = this.f56402L0;
        if (c0385g != null) {
            return c0385g.f1299a.f1325m;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return C24861E.d.m30935d(this);
    }

    public float getCornerSize() {
        return this.f56402L0.m663i();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f56405z0.getHint();
    }

    public int getMenuResId() {
        return this.f56400J0;
    }

    public int getStrokeColor() {
        return this.f56402L0.f1299a.f1316d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f56402L0.f1299a.f1322j;
    }

    public CharSequence getText() {
        return this.f56405z0.getText();
    }

    public TextView getTextView() {
        return this.f56405z0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: m */
    public final void mo11334m(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof C8606f;
        if (z10) {
            ((C8606f) menu).m11257y();
        }
        super.mo11334m(i10);
        this.f56400J0 = i10;
        if (z10) {
            ((C8606f) menu).m11256x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5966k(this, this.f56402L0);
        if (this.f56392B0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i10 = marginLayoutParams.leftMargin;
            if (i10 == 0) {
                i10 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i10;
            int i11 = marginLayoutParams.topMargin;
            if (i11 == 0) {
                i11 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i11;
            int i12 = marginLayoutParams.rightMargin;
            if (i12 != 0) {
                dimensionPixelSize = i12;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i13 = marginLayoutParams.bottomMargin;
            if (i13 != 0) {
                dimensionPixelSize2 = i13;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        m22452y();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f56397G0;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i14 = measuredWidth + measuredWidth2;
            int measuredHeight = this.f56397G0.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            int i15 = measuredHeight + measuredHeight2;
            View view2 = this.f56397G0;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (getLayoutDirection() == 1) {
                view2.layout(getMeasuredWidth() - i14, measuredHeight2, getMeasuredWidth() - measuredWidth2, i15);
            } else {
                view2.layout(measuredWidth2, measuredHeight2, i14, i15);
            }
        }
        m22451x();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        View view = this.f56397G0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17640a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17640a c17640a = (C17640a) parcelable;
        super.onRestoreInstanceState(c17640a.f4562a);
        setText(c17640a.f56407c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        C17640a c17640a = new C17640a(super.onSaveInstanceState());
        CharSequence text = getText();
        c17640a.f56407c = text == null ? null : text.toString();
        return c17640a;
    }

    public void setCenterView(View view) {
        View view2 = this.f56397G0;
        if (view2 != null) {
            removeView(view2);
            this.f56397G0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f56401K0 = z10;
        m22452y();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0385g c0385g = this.f56402L0;
        if (c0385g != null) {
            c0385g.m666l(f10);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f56405z0.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        int iM2155g;
        if (this.f56395E0 && drawable != null) {
            Integer num = this.f56398H0;
            if (num != null) {
                iM2155g = num.intValue();
            } else {
                iM2155g = C1236a.m2155g(this, drawable == this.f56394D0 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface);
            }
            drawable = drawable.mutate();
            drawable.setTint(iM2155g);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f56396F0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        this.f56393C0.getClass();
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f56402L0.m672r(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            C0385g c0385g = this.f56402L0;
            c0385g.f1299a.f1322j = f10;
            c0385g.invalidateSelf();
        }
    }

    public void setText(CharSequence charSequence) {
        this.f56405z0.setText(charSequence);
    }

    /* JADX INFO: renamed from: x */
    public final void m22451x() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonM29321b = C22985y.m29321b(this);
        if (imageButtonM29321b == null || !imageButtonM29321b.isClickable()) {
            width = 0;
        } else {
            width = z10 ? getWidth() - imageButtonM29321b.getLeft() : imageButtonM29321b.getRight();
        }
        ActionMenuView actionMenuViewM29320a = C22985y.m29320a(this);
        if (actionMenuViewM29320a != null) {
            right = z10 ? actionMenuViewM29320a.getRight() : getWidth() - actionMenuViewM29320a.getLeft();
        }
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, 0.0f, -width, 0.0f);
    }

    /* JADX INFO: renamed from: y */
    public final void m22452y() {
        if (getLayoutParams() instanceof AppBarLayout.C17535e) {
            AppBarLayout.C17535e c17535e = (AppBarLayout.C17535e) getLayoutParams();
            if (this.f56401K0) {
                if (c17535e.f55704a == 0) {
                    c17535e.f55704a = 53;
                }
            } else if (c17535e.f55704a == 53) {
                c17535e.f55704a = 0;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: g */
        public boolean f56406g;

        public ScrollingViewBehavior() {
            this.f56406g = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: i */
        public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.mo11616i(coordinatorLayout, view, view2);
            if (!this.f56406g && (view2 instanceof AppBarLayout)) {
                this.f56406g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f56406g = false;
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public void setHint(int i10) {
        this.f56405z0.setHint(i10);
    }

    public void setText(int i10) {
        this.f56405z0.setText(i10);
    }

    public SearchBar(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_Material3_SearchBar), attributeSet, i10);
        this.f56400J0 = -1;
        this.f56404N0 = new C2729k0(this, 5);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                    throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
                }
            } else {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            }
        }
        Drawable drawableM810f = C0433a.m810f(context2, getDefaultNavigationIconResource());
        this.f56394D0 = drawableM810f;
        C25906b c25906b = new C25906b();
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.f56393C0 = c25906b;
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25355P, i10, R.style.Widget_Material3_SearchBar, new int[0]);
        C0388j c0388jM684a = C0388j.m678c(context2, attributeSet, i10, R.style.Widget_Material3_SearchBar).m684a();
        int color = typedArrayM29318d.getColor(3, 0);
        float dimension = typedArrayM29318d.getDimension(6, 0.0f);
        this.f56392B0 = typedArrayM29318d.getBoolean(4, true);
        this.f56401K0 = typedArrayM29318d.getBoolean(5, true);
        boolean z10 = typedArrayM29318d.getBoolean(8, false);
        this.f56396F0 = typedArrayM29318d.getBoolean(7, false);
        this.f56395E0 = typedArrayM29318d.getBoolean(12, true);
        if (typedArrayM29318d.hasValue(9)) {
            this.f56398H0 = Integer.valueOf(typedArrayM29318d.getColor(9, -1));
        }
        int resourceId = typedArrayM29318d.getResourceId(0, -1);
        String string = typedArrayM29318d.getString(1);
        String string2 = typedArrayM29318d.getString(2);
        float dimension2 = typedArrayM29318d.getDimension(11, -1.0f);
        int color2 = typedArrayM29318d.getColor(10, 0);
        typedArrayM29318d.recycle();
        if (!z10) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableM810f);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.f56391A0 = true;
        TextView textView = (TextView) findViewById(R.id.open_search_bar_text_view);
        this.f56405z0 = textView;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30942k(this, dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        if (getNavigationIcon() == null) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMarginStart(getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        C0385g c0385g = new C0385g(c0388jM684a);
        this.f56402L0 = c0385g;
        c0385g.m665k(getContext());
        this.f56402L0.m666l(dimension);
        if (dimension2 >= 0.0f) {
            C0385g c0385g2 = this.f56402L0;
            c0385g2.f1299a.f1322j = dimension2;
            c0385g2.invalidateSelf();
            c0385g2.m672r(ColorStateList.valueOf(color2));
        }
        int iM2155g = C1236a.m2155g(this, R.attr.colorControlHighlight);
        this.f56402L0.m667m(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM2155g);
        C0385g c0385g3 = this.f56402L0;
        setBackground(new RippleDrawable(colorStateListValueOf, c0385g3, c0385g3));
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f56403M0 = accessibilityManager;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC25905a(this));
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
