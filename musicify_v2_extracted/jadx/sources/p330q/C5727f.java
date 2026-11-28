package p330q;

import B2.h;
import Bj.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5727f extends CheckBox implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5730i f68818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5725d f68819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5745y f68820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C5733l f68821d;

    public C5727f(Context context) {
        this(context, null);
    }

    private C5733l getEmojiTextViewHelper() {
        if (this.f68821d == null) {
            this.f68821d = new C5733l(this);
        }
        return this.f68821d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            c5725d.a();
        }
        C5745y c5745y = this.f68820c;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            return c5725d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            return c5725d.c();
        }
        return null;
    }

    @Override // B2.h
    public ColorStateList getSupportButtonTintList() {
        C5730i c5730i = this.f68818a;
        if (c5730i != null) {
            return c5730i.f68833b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C5730i c5730i = this.f68818a;
        if (c5730i != null) {
            return c5730i.f68834c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f68820c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f68820c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            c5725d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            c5725d.f(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C5730i c5730i = this.f68818a;
        if (c5730i != null) {
            if (c5730i.f68837f) {
                c5730i.f68837f = false;
            } else {
                c5730i.f68837f = true;
                c5730i.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68820c;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68820c;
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
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            c5725d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5725d c5725d = this.f68819b;
        if (c5725d != null) {
            c5725d.i(mode);
        }
    }

    @Override // B2.h
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C5730i c5730i = this.f68818a;
        if (c5730i != null) {
            c5730i.f68833b = colorStateList;
            c5730i.f68835d = true;
            c5730i.a();
        }
    }

    @Override // B2.h
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C5730i c5730i = this.f68818a;
        if (c5730i != null) {
            c5730i.f68834c = mode;
            c5730i.f68836e = true;
            c5730i.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C5745y c5745y = this.f68820c;
        c5745y.h(colorStateList);
        c5745y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C5745y c5745y = this.f68820c;
        c5745y.i(mode);
        c5745y.b();
    }

    public C5727f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5727f(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        U.a(context);
        S.a(this, getContext());
        C5730i c5730i = new C5730i(this);
        this.f68818a = c5730i;
        c5730i.b(attributeSet, i10);
        C5725d c5725d = new C5725d(this);
        this.f68819b = c5725d;
        c5725d.d(attributeSet, i10);
        C5745y c5745y = new C5745y(this);
        this.f68820c = c5745y;
        c5745y.f(attributeSet, i10);
        getEmojiTextViewHelper().b(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(a.f(getContext(), i10));
    }
}
