package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8611k;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import p758m2.C20565g;
import p821q.C21701b0;
import p855rf.C22968h;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NavigationMenuItemView extends C22968h implements InterfaceC8611k.a {

    /* JADX INFO: renamed from: l0 */
    public static final int[] f56355l0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: a0 */
    public int f56356a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f56357b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f56358c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f56359d0;

    /* JADX INFO: renamed from: e0 */
    public final CheckedTextView f56360e0;

    /* JADX INFO: renamed from: f0 */
    public FrameLayout f56361f0;

    /* JADX INFO: renamed from: g0 */
    public C8608h f56362g0;

    /* JADX INFO: renamed from: h0 */
    public ColorStateList f56363h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f56364i0;

    /* JADX INFO: renamed from: j0 */
    public Drawable f56365j0;

    /* JADX INFO: renamed from: k0 */
    public final C17635a f56366k0;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17635a extends C24879a {
        public C17635a() {
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCheckable(NavigationMenuItemView.this.f56358c0);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f56361f0 == null) {
                this.f56361f0 = (FrameLayout) ((ViewStub) findViewById(com.apple.android.music.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f56361f0.removeAllViews();
            this.f56361f0.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    /* JADX INFO: renamed from: c */
    public final void mo11198c(C8608h c8608h) {
        StateListDrawable stateListDrawable;
        this.f56362g0 = c8608h;
        int i10 = c8608h.f29882a;
        if (i10 > 0) {
            setId(i10);
        }
        setVisibility(c8608h.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.apple.android.music.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f56355l0, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setBackground(stateListDrawable);
        }
        setCheckable(c8608h.isCheckable());
        setChecked(c8608h.isChecked());
        setEnabled(c8608h.isEnabled());
        setTitle(c8608h.f29886e);
        setIcon(c8608h.getIcon());
        setActionView(c8608h.getActionView());
        setContentDescription(c8608h.f29898q);
        C21701b0.m28391a(this, c8608h.f29899r);
        C8608h c8608h2 = this.f56362g0;
        CharSequence charSequence = c8608h2.f29886e;
        CheckedTextView checkedTextView = this.f56360e0;
        if (charSequence == null && c8608h2.getIcon() == null && this.f56362g0.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f56361f0;
            if (frameLayout != null) {
                LinearLayoutCompat.C8627a c8627a = (LinearLayoutCompat.C8627a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c8627a).width = -1;
                this.f56361f0.setLayoutParams(c8627a);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f56361f0;
        if (frameLayout2 != null) {
            LinearLayoutCompat.C8627a c8627a2 = (LinearLayoutCompat.C8627a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c8627a2).width = -2;
            this.f56361f0.setLayoutParams(c8627a2);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    public C8608h getItemData() {
        return this.f56362g0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        C8608h c8608h = this.f56362g0;
        if (c8608h != null && c8608h.isCheckable() && this.f56362g0.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f56355l0);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f56358c0 != z10) {
            this.f56358c0 = z10;
            this.f56366k0.mo13304h(this.f56360e0, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f56360e0;
        checkedTextView.setChecked(z10);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f56359d0) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f56364i0) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.f56363h0);
            }
            int i10 = this.f56356a0;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f56357b0) {
            if (this.f56365j0 == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
                Drawable drawable2 = resources.getDrawable(com.apple.android.music.R.drawable.navigation_empty_icon, theme);
                this.f56365j0 = drawable2;
                if (drawable2 != null) {
                    int i11 = this.f56356a0;
                    drawable2.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f56365j0;
        }
        this.f56360e0.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f56360e0.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f56356a0 = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f56363h0 = colorStateList;
        this.f56364i0 = colorStateList != null;
        C8608h c8608h = this.f56362g0;
        if (c8608h != null) {
            setIcon(c8608h.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f56360e0.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f56357b0 = z10;
    }

    public void setTextAppearance(int i10) {
        this.f56360e0.setTextAppearance(i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f56360e0.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f56360e0.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f56359d0 = true;
        C17635a c17635a = new C17635a();
        this.f56366k0 = c17635a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.apple.android.music.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.apple.android.music.R.id.design_menu_item_text);
        this.f56360e0 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C24861E.m30926k(checkedTextView, c17635a);
    }
}
