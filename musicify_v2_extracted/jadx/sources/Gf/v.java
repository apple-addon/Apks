package Gf;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import p330q.C5724c;
import p330q.K;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class v extends C5724c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f5481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f5482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f5483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5484h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f5486k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f5487x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            Object item;
            v vVar = v.this;
            K k10 = vVar.f5481e;
            if (i10 < 0) {
                item = !k10.f68718b0.isShowing() ? null : k10.f68719c.getSelectedItem();
            } else {
                item = vVar.getAdapter().getItem(i10);
            }
            v.a(vVar, item);
            AdapterView.OnItemClickListener onItemClickListener = vVar.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = !k10.f68718b0.isShowing() ? null : k10.f68719c.getSelectedView();
                    i10 = !k10.f68718b0.isShowing() ? -1 : k10.f68719c.getSelectedItemPosition();
                    j10 = !k10.f68718b0.isShowing() ? Long.MIN_VALUE : k10.f68719c.getSelectedItemId();
                }
                onItemClickListener.onItemClick(k10.f68719c, view, i10, j10);
            }
            k10.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ColorStateList f5489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ColorStateList f5490b;

        public b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            b();
        }

        public final void b() {
            ColorStateList colorStateList;
            v vVar = v.this;
            ColorStateList colorStateList2 = vVar.f5487x;
            ColorStateList colorStateList3 = null;
            if (colorStateList2 != null) {
                int[] iArr = {R.attr.state_pressed};
                colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
            } else {
                colorStateList = null;
            }
            this.f5490b = colorStateList;
            if (vVar.l != 0 && vVar.f5487x != null) {
                int[] iArr2 = {R.attr.state_hovered, -16842919};
                int[] iArr3 = {R.attr.state_selected, -16842919};
                colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{p272n2.a.g(vVar.f5487x.getColorForState(iArr3, 0), vVar.l), p272n2.a.g(vVar.f5487x.getColorForState(iArr2, 0), vVar.l), vVar.l});
            }
            this.f5489a = colorStateList3;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                v vVar = v.this;
                Drawable rippleDrawable = null;
                if (vVar.getText().toString().contentEquals(textView.getText()) && vVar.l != 0) {
                    ColorDrawable colorDrawable = new ColorDrawable(vVar.l);
                    if (this.f5490b != null) {
                        colorDrawable.setTintList(this.f5489a);
                        rippleDrawable = new RippleDrawable(this.f5490b, colorDrawable, null);
                    } else {
                        rippleDrawable = colorDrawable;
                    }
                }
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                textView.setBackground(rippleDrawable);
            }
            return view2;
        }
    }

    public v(Context context) {
        this(context, null);
    }

    public static void a(v vVar, Object obj) {
        vVar.setText(vVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f5482f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) == null) {
            return false;
        }
        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
            if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        if (c()) {
            this.f5481e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f5486k;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutB = b();
        return (textInputLayoutB == null || !textInputLayoutB.f55249j0) ? super.getHint() : textInputLayoutB.getHint();
    }

    public float getPopupElevation() {
        return this.f5485j;
    }

    public int getSimpleItemSelectedColor() {
        return this.l;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f5487x;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null && textInputLayoutB.f55249j0 && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5481e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutB = b();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutB != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                K k10 = this.f5481e;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !k10.f68718b0.isShowing() ? -1 : k10.f68719c.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutB);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = k10.f68718b0.getBackground();
                if (background != null) {
                    Rect rect = this.f5483g;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutB.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        if (c()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t9) {
        super.setAdapter(t9);
        this.f5481e.n(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        K k10 = this.f5481e;
        if (k10 != null) {
            k10.p(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f5486k = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof Bf.g) {
            ((Bf.g) dropDownBackground).m(this.f5486k);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f5481e.f68707Q = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null) {
            textInputLayoutB.s();
        }
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.l = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).b();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f5487x = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).b();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (c()) {
            this.f5481e.a();
        } else {
            super.showDropDown();
        }
    }

    public v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.autoCompleteTextViewStyle);
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f5484h, strArr));
    }

    public v(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, 0), attributeSet, i10);
        this.f5483g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = p365rf.x.d(context2, attributeSet, We.a.f25053x, i10, com.apple.android.music.R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayD.hasValue(0) && typedArrayD.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f5484h = typedArrayD.getResourceId(3, com.apple.android.music.R.layout.mtrl_auto_complete_simple_item);
        this.f5485j = typedArrayD.getDimensionPixelOffset(1, com.apple.android.music.R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayD.hasValue(2)) {
            this.f5486k = ColorStateList.valueOf(typedArrayD.getColor(2, 0));
        }
        this.l = typedArrayD.getColor(4, 0);
        this.f5487x = p480xf.c.a(context2, typedArrayD, 5);
        this.f5482f = (AccessibilityManager) context2.getSystemService("accessibility");
        K k10 = new K(context2, null, com.apple.android.music.R.attr.listPopupWindowStyle);
        this.f5481e = k10;
        k10.f68716a0 = true;
        k10.f68718b0.setFocusable(true);
        k10.f68705L = this;
        k10.f68718b0.setInputMethodMode(2);
        k10.n(getAdapter());
        k10.f68706M = new a();
        if (typedArrayD.hasValue(6)) {
            setSimpleItems(typedArrayD.getResourceId(6, 0));
        }
        typedArrayD.recycle();
    }
}
