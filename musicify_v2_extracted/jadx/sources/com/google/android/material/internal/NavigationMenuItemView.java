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
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import p253m2.g;
import p330q.b0;
import p365rf.h;
import p468x2.C6757a;
import p468x2.E;
import p468x2.Q;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NavigationMenuItemView extends h implements k.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f54894l0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f54895a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f54896b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f54897c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f54898d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CheckedTextView f54899e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public FrameLayout f54900f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public androidx.appcompat.view.menu.h f54901g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ColorStateList f54902h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f54903i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Drawable f54904j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final a f54905k0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends C6757a {
        public a() {
        }

        @Override // p468x2.C6757a
        public final void d(View view, j jVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCheckable(NavigationMenuItemView.this.f54897c0);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f54900f0 == null) {
                this.f54900f0 = (FrameLayout) ((ViewStub) findViewById(com.apple.android.music.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f54900f0.removeAllViews();
            this.f54900f0.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(androidx.appcompat.view.menu.h hVar) {
        StateListDrawable stateListDrawable;
        this.f54901g0 = hVar;
        int i10 = hVar.f29457a;
        if (i10 > 0) {
            setId(i10);
        }
        setVisibility(hVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.apple.android.music.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f54894l0, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setBackground(stateListDrawable);
        }
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setTitle(hVar.f29461e);
        setIcon(hVar.getIcon());
        setActionView(hVar.getActionView());
        setContentDescription(hVar.f29472q);
        b0.a(this, hVar.f29473r);
        androidx.appcompat.view.menu.h hVar2 = this.f54901g0;
        CharSequence charSequence = hVar2.f29461e;
        CheckedTextView checkedTextView = this.f54899e0;
        if (charSequence == null && hVar2.getIcon() == null && this.f54901g0.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f54900f0;
            if (frameLayout != null) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f54900f0.setLayoutParams(aVar);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f54900f0;
        if (frameLayout2 != null) {
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f54900f0.setLayoutParams(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.h getItemData() {
        return this.f54901g0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.h hVar = this.f54901g0;
        if (hVar != null && hVar.isCheckable() && this.f54901g0.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f54894l0);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f54897c0 != z10) {
            this.f54897c0 = z10;
            this.f54905k0.h(this.f54899e0, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f54899e0;
        checkedTextView.setChecked(z10);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f54898d0) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f54903i0) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.f54902h0);
            }
            int i10 = this.f54895a0;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f54896b0) {
            if (this.f54904j0 == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal<TypedValue> threadLocal = g.f65057a;
                Drawable drawable2 = resources.getDrawable(com.apple.android.music.R.drawable.navigation_empty_icon, theme);
                this.f54904j0 = drawable2;
                if (drawable2 != null) {
                    int i11 = this.f54895a0;
                    drawable2.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f54904j0;
        }
        this.f54899e0.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f54899e0.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f54895a0 = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f54902h0 = colorStateList;
        this.f54903i0 = colorStateList != null;
        androidx.appcompat.view.menu.h hVar = this.f54901g0;
        if (hVar != null) {
            setIcon(hVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f54899e0.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f54896b0 = z10;
    }

    public void setTextAppearance(int i10) {
        this.f54899e0.setTextAppearance(i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f54899e0.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f54899e0.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f54898d0 = true;
        a aVar = new a();
        this.f54905k0 = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.apple.android.music.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.apple.android.music.R.id.design_menu_item_text);
        this.f54899e0 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        E.k(checkedTextView, aVar);
    }
}
