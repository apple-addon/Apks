package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.apple.android.music.R;
import p024B2.InterfaceC0228h;
import p041Bj.C0433a;
import p821q.C21690S;
import p821q.C21692U;
import p821q.C21704d;
import p821q.C21711i;
import p821q.C21714l;
import p821q.C21727y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements InterfaceC0228h {

    /* JADX INFO: renamed from: a */
    public final C21711i f30021a;

    /* JADX INFO: renamed from: b */
    public final C21704d f30022b;

    /* JADX INFO: renamed from: c */
    public final C21727y f30023c;

    /* JADX INFO: renamed from: d */
    public C21714l f30024d;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    private C21714l getEmojiTextViewHelper() {
        if (this.f30024d == null) {
            this.f30024d = new C21714l(this);
        }
        return this.f30024d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21727y c21727y = this.f30023c;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    @Override // p024B2.InterfaceC0228h
    public ColorStateList getSupportButtonTintList() {
        C21711i c21711i = this.f30021a;
        if (c21711i != null) {
            return c21711i.f70528b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C21711i c21711i = this.f30021a;
        if (c21711i != null) {
            return c21711i.f70529c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f30023c.m28447d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f30023c.m28448e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m28419c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C21711i c21711i = this.f30021a;
        if (c21711i != null) {
            if (c21711i.f70532f) {
                c21711i.f70532f = false;
            } else {
                c21711i.f70532f = true;
                c21711i.m28404a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f30023c;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f30023c;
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
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f30022b;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    @Override // p024B2.InterfaceC0228h
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C21711i c21711i = this.f30021a;
        if (c21711i != null) {
            c21711i.f70528b = colorStateList;
            c21711i.f70530d = true;
            c21711i.m28404a();
        }
    }

    @Override // p024B2.InterfaceC0228h
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C21711i c21711i = this.f30021a;
        if (c21711i != null) {
            c21711i.f70529c = mode;
            c21711i.f70531e = true;
            c21711i.m28404a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C21727y c21727y = this.f30023c;
        c21727y.m28451h(colorStateList);
        c21727y.m28446b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C21727y c21727y = this.f30023c;
        c21727y.m28452i(mode);
        c21727y.m28446b();
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21692U.m28378a(context);
        C21690S.m28373a(this, getContext());
        C21711i c21711i = new C21711i(this);
        this.f30021a = c21711i;
        c21711i.m28405b(attributeSet, i10);
        C21704d c21704d = new C21704d(this);
        this.f30022b = c21704d;
        c21704d.m28395d(attributeSet, i10);
        C21727y c21727y = new C21727y(this);
        this.f30023c = c21727y;
        c21727y.m28449f(attributeSet, i10);
        getEmojiTextViewHelper().m28418b(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(C0433a.m810f(getContext(), i10));
    }
}
