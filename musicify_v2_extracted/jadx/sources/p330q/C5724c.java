package p330q;

import B2.f;
import Id.l;
import Jc.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: renamed from: q.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5724c extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f68804d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5725d f68805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5745y f68806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f68807c;

    public C5724c(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            c5725d.a();
        }
        C5745y c5745y = this.f68806b;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return f.c(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            return c5725d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            return c5725d.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f68806b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f68806b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.c(inputConnectionOnCreateInputConnection, editorInfo, this);
        return this.f68807c.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            c5725d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            c5725d.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68806b;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68806b;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(Bj.a.f(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f68807c.d(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f68807c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            c5725d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5725d c5725d = this.f68805a;
        if (c5725d != null) {
            c5725d.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C5745y c5745y = this.f68806b;
        c5745y.h(colorStateList);
        c5745y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C5745y c5745y = this.f68806b;
        c5745y.i(mode);
        c5745y.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C5745y c5745y = this.f68806b;
        if (c5745y != null) {
            c5745y.g(context, i10);
        }
    }

    public C5724c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.autoCompleteTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5724c(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        U.a(context);
        S.a(this, getContext());
        X xF = X.f(getContext(), attributeSet, f68804d, i10);
        if (xF.f68786b.hasValue(0)) {
            setDropDownBackgroundDrawable(xF.b(0));
        }
        xF.g();
        C5725d c5725d = new C5725d(this);
        this.f68805a = c5725d;
        c5725d.d(attributeSet, i10);
        C5745y c5745y = new C5745y(this);
        this.f68806b = c5745y;
        c5745y.f(attributeSet, i10);
        c5745y.b();
        l lVar = new l(this);
        this.f68807c = lVar;
        lVar.b(attributeSet, i10);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerA = lVar.a(keyListener);
        if (keyListenerA == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerA);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }
}
