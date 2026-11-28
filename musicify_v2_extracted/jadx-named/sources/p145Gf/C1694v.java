package p145Gf;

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
import p037Bf.C0385g;
import p186If.C2395a;
import p472We.C7477a;
import p771n2.C20727a;
import p821q.C21683K;
import p821q.C21702c;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;

/* JADX INFO: renamed from: Gf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1694v extends C21702c {

    /* JADX INFO: renamed from: e */
    public final C21683K f5526e;

    /* JADX INFO: renamed from: f */
    public final AccessibilityManager f5527f;

    /* JADX INFO: renamed from: g */
    public final Rect f5528g;

    /* JADX INFO: renamed from: h */
    public final int f5529h;

    /* JADX INFO: renamed from: j */
    public final float f5530j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f5531k;

    /* JADX INFO: renamed from: l */
    public int f5532l;

    /* JADX INFO: renamed from: x */
    public ColorStateList f5533x;

    /* JADX INFO: renamed from: Gf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            Object item;
            C1694v c1694v = C1694v.this;
            C21683K c21683k = c1694v.f5526e;
            if (i10 < 0) {
                item = !c21683k.f70411b0.isShowing() ? null : c21683k.f70412c.getSelectedItem();
            } else {
                item = c1694v.getAdapter().getItem(i10);
            }
            C1694v.m2837a(c1694v, item);
            AdapterView.OnItemClickListener onItemClickListener = c1694v.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = !c21683k.f70411b0.isShowing() ? null : c21683k.f70412c.getSelectedView();
                    i10 = !c21683k.f70411b0.isShowing() ? -1 : c21683k.f70412c.getSelectedItemPosition();
                    j10 = !c21683k.f70411b0.isShowing() ? Long.MIN_VALUE : c21683k.f70412c.getSelectedItemId();
                }
                onItemClickListener.onItemClick(c21683k.f70412c, view, i10, j10);
            }
            c21683k.dismiss();
        }
    }

    /* JADX INFO: renamed from: Gf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a */
        public ColorStateList f5535a;

        /* JADX INFO: renamed from: b */
        public ColorStateList f5536b;

        public b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            m2840b();
        }

        /* JADX INFO: renamed from: b */
        public final void m2840b() {
            ColorStateList colorStateList;
            C1694v c1694v = C1694v.this;
            ColorStateList colorStateList2 = c1694v.f5533x;
            ColorStateList colorStateList3 = null;
            if (colorStateList2 != null) {
                int[] iArr = {R.attr.state_pressed};
                colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
            } else {
                colorStateList = null;
            }
            this.f5536b = colorStateList;
            if (c1694v.f5532l != 0 && c1694v.f5533x != null) {
                int[] iArr2 = {R.attr.state_hovered, -16842919};
                int[] iArr3 = {R.attr.state_selected, -16842919};
                colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{C20727a.m27291g(c1694v.f5533x.getColorForState(iArr3, 0), c1694v.f5532l), C20727a.m27291g(c1694v.f5533x.getColorForState(iArr2, 0), c1694v.f5532l), c1694v.f5532l});
            }
            this.f5535a = colorStateList3;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C1694v c1694v = C1694v.this;
                Drawable rippleDrawable = null;
                if (c1694v.getText().toString().contentEquals(textView.getText()) && c1694v.f5532l != 0) {
                    ColorDrawable colorDrawable = new ColorDrawable(c1694v.f5532l);
                    if (this.f5536b != null) {
                        colorDrawable.setTintList(this.f5535a);
                        rippleDrawable = new RippleDrawable(this.f5536b, colorDrawable, null);
                    } else {
                        rippleDrawable = colorDrawable;
                    }
                }
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                textView.setBackground(rippleDrawable);
            }
            return view2;
        }
    }

    public C1694v(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m2837a(C1694v c1694v, Object obj) {
        c1694v.setText(c1694v.convertSelectionToString(obj), false);
    }

    /* JADX INFO: renamed from: b */
    public final TextInputLayout m2838b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2839c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f5527f;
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
        if (m2839c()) {
            this.f5526e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f5531k;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM2838b = m2838b();
        return (textInputLayoutM2838b == null || !textInputLayoutM2838b.f56719j0) ? super.getHint() : textInputLayoutM2838b.getHint();
    }

    public float getPopupElevation() {
        return this.f5530j;
    }

    public int getSimpleItemSelectedColor() {
        return this.f5532l;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f5533x;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM2838b = m2838b();
        if (textInputLayoutM2838b != null && textInputLayoutM2838b.f56719j0 && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5526e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutM2838b = m2838b();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutM2838b != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C21683K c21683k = this.f5526e;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !c21683k.f70411b0.isShowing() ? -1 : c21683k.f70412c.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutM2838b);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = c21683k.f70411b0.getBackground();
                if (background != null) {
                    Rect rect = this.f5528g;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutM2838b.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        if (m2839c()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t9) {
        super.setAdapter(t9);
        this.f5526e.mo28351n(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C21683K c21683k = this.f5526e;
        if (c21683k != null) {
            c21683k.m28352p(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f5531k = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C0385g) {
            ((C0385g) dropDownBackground).m667m(this.f5531k);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f5526e.f70400Q = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        TextInputLayout textInputLayoutM2838b = m2838b();
        if (textInputLayoutM2838b != null) {
            textInputLayoutM2838b.m22555s();
        }
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f5532l = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).m2840b();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f5533x = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).m2840b();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (m2839c()) {
            this.f5526e.mo11207a();
        } else {
            super.showDropDown();
        }
    }

    public C1694v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.autoCompleteTextViewStyle);
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f5529h, strArr));
    }

    public C1694v(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, 0), attributeSet, i10);
        this.f5528g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25390x, i10, com.apple.android.music.R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayM29318d.hasValue(0) && typedArrayM29318d.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f5529h = typedArrayM29318d.getResourceId(3, com.apple.android.music.R.layout.mtrl_auto_complete_simple_item);
        this.f5530j = typedArrayM29318d.getDimensionPixelOffset(1, com.apple.android.music.R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayM29318d.hasValue(2)) {
            this.f5531k = ColorStateList.valueOf(typedArrayM29318d.getColor(2, 0));
        }
        this.f5532l = typedArrayM29318d.getColor(4, 0);
        this.f5533x = C25116c.m31232a(context2, typedArrayM29318d, 5);
        this.f5527f = (AccessibilityManager) context2.getSystemService("accessibility");
        C21683K c21683k = new C21683K(context2, null, com.apple.android.music.R.attr.listPopupWindowStyle);
        this.f5526e = c21683k;
        c21683k.f70409a0 = true;
        c21683k.f70411b0.setFocusable(true);
        c21683k.f70398L = this;
        c21683k.f70411b0.setInputMethodMode(2);
        c21683k.mo28351n(getAdapter());
        c21683k.f70399M = new a();
        if (typedArrayM29318d.hasValue(6)) {
            setSimpleItems(typedArrayM29318d.getResourceId(6, 0));
        }
        typedArrayM29318d.recycle();
    }
}
