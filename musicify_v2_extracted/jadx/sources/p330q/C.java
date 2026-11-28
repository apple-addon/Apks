package p330q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C extends ToggleButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5725d f68668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5745y f68669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C5733l f68670c;

    public C(Context context) {
        this(context, null);
    }

    private C5733l getEmojiTextViewHelper() {
        if (this.f68670c == null) {
            this.f68670c = new C5733l(this);
        }
        return this.f68670c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            c5725d.a();
        }
        C5745y c5745y = this.f68669b;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            return c5725d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            return c5725d.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f68669b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f68669b.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            c5725d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            c5725d.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68669b;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68669b;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            c5725d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5725d c5725d = this.f68668a;
        if (c5725d != null) {
            c5725d.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C5745y c5745y = this.f68669b;
        c5745y.h(colorStateList);
        c5745y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C5745y c5745y = this.f68669b;
        c5745y.i(mode);
        c5745y.b();
    }

    public C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public C(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        S.a(this, getContext());
        C5725d c5725d = new C5725d(this);
        this.f68668a = c5725d;
        c5725d.d(attributeSet, i10);
        C5745y c5745y = new C5745y(this);
        this.f68669b = c5745y;
        c5745y.f(attributeSet, i10);
        getEmojiTextViewHelper().b(attributeSet, i10);
    }
}
