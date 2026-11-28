package p821q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p024B2.C0226f;
import p041Bj.C0433a;
import p204Jc.C2859a;
import p701j.C19253a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: q.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21709g extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    public final C21710h f70517a;

    /* JADX INFO: renamed from: b */
    public final C21704d f70518b;

    /* JADX INFO: renamed from: c */
    public final C21727y f70519c;

    /* JADX INFO: renamed from: d */
    public C21714l f70520d;

    public C21709g(Context context) {
        this(context, null);
    }

    private C21714l getEmojiTextViewHelper() {
        if (this.f70520d == null) {
            this.f70520d = new C21714l(this);
        }
        return this.f70520d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21727y c21727y = this.f70519c;
        if (c21727y != null) {
            c21727y.m28446b();
        }
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21710h c21710h = this.f70517a;
        if (c21710h != null) {
            c21710h.m28403a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0226f.m471c(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C21710h c21710h = this.f70517a;
        if (c21710h != null) {
            return c21710h.f70522b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C21710h c21710h = this.f70517a;
        if (c21710h != null) {
            return c21710h.f70523c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f70519c.m28447d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f70519c.m28448e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C2859a.m4705c(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m28419c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C21710h c21710h = this.f70517a;
        if (c21710h != null) {
            if (c21710h.f70526f) {
                c21710h.f70526f = false;
            } else {
                c21710h.f70526f = true;
                c21710h.m28403a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70519c;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70519c;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m28420d(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70518b;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C21710h c21710h = this.f70517a;
        if (c21710h != null) {
            c21710h.f70522b = colorStateList;
            c21710h.f70524d = true;
            c21710h.m28403a();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C21710h c21710h = this.f70517a;
        if (c21710h != null) {
            c21710h.f70523c = mode;
            c21710h.f70525e = true;
            c21710h.m28403a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C21727y c21727y = this.f70519c;
        c21727y.m28451h(colorStateList);
        c21727y.m28446b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C21727y c21727y = this.f70519c;
        c21727y.m28452i(mode);
        c21727y.m28446b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C21727y c21727y = this.f70519c;
        if (c21727y != null) {
            c21727y.m28450g(context, i10);
        }
    }

    public C21709g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21709g(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i10);
        C21692U.m28378a(context);
        C21690S.m28373a(this, getContext());
        C21727y c21727y = new C21727y(this);
        this.f70519c = c21727y;
        c21727y.m28449f(attributeSet, i10);
        c21727y.m28446b();
        C21704d c21704d = new C21704d(this);
        this.f70518b = c21704d;
        c21704d.m28395d(attributeSet, i10);
        this.f70517a = new C21710h(this);
        Context context2 = getContext();
        int[] iArr = C19253a.f61523l;
        C21695X c21695xM28380f = C21695X.m28380f(context2, attributeSet, iArr, i10);
        TypedArray typedArray = c21695xM28380f.f70481b;
        Context context3 = getContext();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(this, context3, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(C0433a.m810f(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(C0433a.m810f(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(C0433a.m810f(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(c21695xM28380f.m28381a(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(C21678F.m28338c(typedArray.getInt(3, -1), null));
            }
            c21695xM28380f.m28385g();
            getEmojiTextViewHelper().m28418b(attributeSet, i10);
        } catch (Throwable th2) {
            c21695xM28380f.m28385g();
            throw th2;
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(C0433a.m810f(getContext(), i10));
    }
}
