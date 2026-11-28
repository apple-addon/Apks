package p821q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: q.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21675C extends ToggleButton {

    /* JADX INFO: renamed from: a */
    public final C21704d f70360a;

    /* JADX INFO: renamed from: b */
    public final C21727y f70361b;

    /* JADX INFO: renamed from: c */
    public C21714l f70362c;

    public C21675C(Context context) {
        this(context, null);
    }

    private C21714l getEmojiTextViewHelper() {
        if (this.f70362c == null) {
            this.f70362c = new C21714l(this);
        }
        return this.f70362c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21727y c21727y = this.f70361b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f70361b.m28447d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f70361b.m28448e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m28419c(z10);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70361b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70361b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m28420d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m28417a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70360a;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C21727y c21727y = this.f70361b;
        c21727y.m28451h(colorStateList);
        c21727y.m28446b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C21727y c21727y = this.f70361b;
        c21727y.m28452i(mode);
        c21727y.m28446b();
    }

    public C21675C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public C21675C(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21690S.m28373a(this, getContext());
        C21704d c21704d = new C21704d(this);
        this.f70360a = c21704d;
        c21704d.m28395d(attributeSet, i10);
        C21727y c21727y = new C21727y(this);
        this.f70361b = c21727y;
        c21727y.m28449f(attributeSet, i10);
        getEmojiTextViewHelper().m28418b(attributeSet, i10);
    }
}
