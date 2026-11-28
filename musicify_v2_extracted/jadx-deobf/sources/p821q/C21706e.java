package p821q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.apple.android.music.R;
import p024B2.C0226f;

/* JADX INFO: renamed from: q.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21706e extends Button {

    /* JADX INFO: renamed from: a */
    public final C21704d f70510a;

    /* JADX INFO: renamed from: b */
    public final C21727y f70511b;

    /* JADX INFO: renamed from: c */
    public C21714l f70512c;

    public C21706e(Context context) {
        this(context, null);
    }

    private C21714l getEmojiTextViewHelper() {
        if (this.f70512c == null) {
            this.f70512c = new C21714l(this);
        }
        return this.f70512c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21727y c21727y = this.f70511b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0226f.m471c(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f70511b.m28447d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f70511b.m28448e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C21727y c21727y = this.f70511b;
        if (c21727y != null) {
            c21727y.getClass();
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m28419c(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        super.setAutoSizeTextTypeWithDefaults(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m28420d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m28417a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z10) {
        C21727y c21727y = this.f70511b;
        if (c21727y != null) {
            c21727y.f70602a.setAllCaps(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70510a;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C21727y c21727y = this.f70511b;
        c21727y.m28451h(colorStateList);
        c21727y.m28446b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C21727y c21727y = this.f70511b;
        c21727y.m28452i(mode);
        c21727y.m28446b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C21727y c21727y = this.f70511b;
        if (c21727y != null) {
            c21727y.m28450g(context, i10);
        }
    }

    public C21706e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21706e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21692U.m28378a(context);
        C21690S.m28373a(this, getContext());
        C21704d c21704d = new C21704d(this);
        this.f70510a = c21704d;
        c21704d.m28395d(attributeSet, i10);
        C21727y c21727y = new C21727y(this);
        this.f70511b = c21727y;
        c21727y.m28449f(attributeSet, i10);
        c21727y.m28446b();
        getEmojiTextViewHelper().m28418b(attributeSet, i10);
    }
}
