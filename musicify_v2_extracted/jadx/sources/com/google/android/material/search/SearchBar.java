package com.google.android.material.search;

import Bf.g;
import Bf.j;
import J4.C1420k0;
import N5.b0;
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
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p365rf.x;
import p365rf.y;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final /* synthetic */ int f54928O0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final boolean f54929A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final boolean f54930B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final p520zf.b f54931C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final Drawable f54932D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final boolean f54933E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final boolean f54934F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public View f54935G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final Integer f54936H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public Drawable f54937I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public int f54938J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f54939K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final g f54940L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final AccessibilityManager f54941M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final C1420k0 f54942N0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final TextView f54943z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G2.a {
        public static final Parcelable.Creator<a> CREATOR = new C0637a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f54945c;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0637a implements Parcelable.ClassLoaderCreator<a> {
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
            this.f54945c = parcel.readString();
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f54945c);
        }
    }

    public SearchBar(Context context) {
        this(context, null);
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonB = y.b(this);
        if (imageButtonB == null) {
            return;
        }
        imageButtonB.setClickable(!z10);
        imageButtonB.setFocusable(!z10);
        Drawable background = imageButtonB.getBackground();
        if (background != null) {
            this.f54937I0 = background;
        }
        imageButtonB.setBackgroundDrawable(z10 ? null : this.f54937I0);
        x();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f54929A0 && this.f54935G0 == null && !(view instanceof ActionMenuView)) {
            this.f54935G0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f54935G0;
    }

    public float getCompatElevation() {
        g gVar = this.f54940L0;
        if (gVar != null) {
            return gVar.f1316a.f1340m;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return E.d.d(this);
    }

    public float getCornerSize() {
        return this.f54940L0.i();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f54943z0.getHint();
    }

    public int getMenuResId() {
        return this.f54938J0;
    }

    public int getStrokeColor() {
        return this.f54940L0.f1316a.f1332d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f54940L0.f1316a.f1338j;
    }

    public CharSequence getText() {
        return this.f54943z0.getText();
    }

    public TextView getTextView() {
        return this.f54943z0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof f;
        if (z10) {
            ((f) menu).y();
        }
        super.m(i10);
        this.f54938J0 = i10;
        if (z10) {
            ((f) menu).x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.k(this, this.f54940L0);
        if (this.f54930B0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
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
        y();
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
        View view = this.f54935G0;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i14 = measuredWidth + measuredWidth2;
            int measuredHeight = this.f54935G0.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            int i15 = measuredHeight + measuredHeight2;
            View view2 = this.f54935G0;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (getLayoutDirection() == 1) {
                view2.layout(getMeasuredWidth() - i14, measuredHeight2, getMeasuredWidth() - measuredWidth2, i15);
            } else {
                view2.layout(measuredWidth2, measuredHeight2, i14, i15);
            }
        }
        x();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        View view = this.f54935G0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f4542a);
        setText(aVar.f54945c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        CharSequence text = getText();
        aVar.f54945c = text == null ? null : text.toString();
        return aVar;
    }

    public void setCenterView(View view) {
        View view2 = this.f54935G0;
        if (view2 != null) {
            removeView(view2);
            this.f54935G0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f54939K0 = z10;
        y();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g gVar = this.f54940L0;
        if (gVar != null) {
            gVar.l(f10);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f54943z0.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        int iG;
        if (this.f54933E0 && drawable != null) {
            Integer num = this.f54936H0;
            if (num != null) {
                iG = num.intValue();
            } else {
                iG = F2.a.g(this, drawable == this.f54932D0 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface);
            }
            drawable = drawable.mutate();
            drawable.setTint(iG);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f54934F0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        this.f54931C0.getClass();
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f54940L0.r(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            g gVar = this.f54940L0;
            gVar.f1316a.f1338j = f10;
            gVar.invalidateSelf();
        }
    }

    public void setText(CharSequence charSequence) {
        this.f54943z0.setText(charSequence);
    }

    public final void x() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonB = y.b(this);
        if (imageButtonB == null || !imageButtonB.isClickable()) {
            width = 0;
        } else {
            width = z10 ? getWidth() - imageButtonB.getLeft() : imageButtonB.getRight();
        }
        ActionMenuView actionMenuViewA = y.a(this);
        if (actionMenuViewA != null) {
            right = z10 ? actionMenuViewA.getRight() : getWidth() - actionMenuViewA.getLeft();
        }
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, 0.0f, -width, 0.0f);
    }

    public final void y() {
        if (getLayoutParams() instanceof AppBarLayout.e) {
            AppBarLayout.e eVar = (AppBarLayout.e) getLayoutParams();
            if (this.f54939K0) {
                if (eVar.f54257a == 0) {
                    eVar.f54257a = 53;
                }
            } else if (eVar.f54257a == 53) {
                eVar.f54257a = 0;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f54944g;

        public ScrollingViewBehavior() {
            this.f54944g = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.i(coordinatorLayout, view, view2);
            if (!this.f54944g && (view2 instanceof AppBarLayout)) {
                this.f54944g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f54944g = false;
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public void setHint(int i10) {
        this.f54943z0.setHint(i10);
    }

    public void setText(int i10) {
        this.f54943z0.setText(i10);
    }

    public SearchBar(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_Material3_SearchBar), attributeSet, i10);
        this.f54938J0 = -1;
        this.f54942N0 = new C1420k0(this, 5);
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
        Drawable drawableF = Bj.a.f(context2, getDefaultNavigationIconResource());
        this.f54932D0 = drawableF;
        p520zf.b bVar = new p520zf.b();
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.f54931C0 = bVar;
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25020P, i10, R.style.Widget_Material3_SearchBar, new int[0]);
        j jVarA = j.c(context2, attributeSet, i10, R.style.Widget_Material3_SearchBar).a();
        int color = typedArrayD.getColor(3, 0);
        float dimension = typedArrayD.getDimension(6, 0.0f);
        this.f54930B0 = typedArrayD.getBoolean(4, true);
        this.f54939K0 = typedArrayD.getBoolean(5, true);
        boolean z10 = typedArrayD.getBoolean(8, false);
        this.f54934F0 = typedArrayD.getBoolean(7, false);
        this.f54933E0 = typedArrayD.getBoolean(12, true);
        if (typedArrayD.hasValue(9)) {
            this.f54936H0 = Integer.valueOf(typedArrayD.getColor(9, -1));
        }
        int resourceId = typedArrayD.getResourceId(0, -1);
        String string = typedArrayD.getString(1);
        String string2 = typedArrayD.getString(2);
        float dimension2 = typedArrayD.getDimension(11, -1.0f);
        int color2 = typedArrayD.getColor(10, 0);
        typedArrayD.recycle();
        if (!z10) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableF);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.f54929A0 = true;
        TextView textView = (TextView) findViewById(R.id.open_search_bar_text_view);
        this.f54943z0 = textView;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.k(this, dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        if (getNavigationIcon() == null) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMarginStart(getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        g gVar = new g(jVarA);
        this.f54940L0 = gVar;
        gVar.k(getContext());
        this.f54940L0.l(dimension);
        if (dimension2 >= 0.0f) {
            g gVar2 = this.f54940L0;
            gVar2.f1316a.f1338j = dimension2;
            gVar2.invalidateSelf();
            gVar2.r(ColorStateList.valueOf(color2));
        }
        int iG = F2.a.g(this, R.attr.colorControlHighlight);
        this.f54940L0.m(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iG);
        g gVar3 = this.f54940L0;
        setBackground(new RippleDrawable(colorStateListValueOf, gVar3, gVar3));
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f54941M0 = accessibilityManager;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new p520zf.a(this));
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
