package p330q;

import B2.f;
import Jc.a;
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
import p468x2.E;
import p468x2.Q;

/* JADX INFO: renamed from: q.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5728g extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5729h f68822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5725d f68823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5745y f68824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C5733l f68825d;

    public C5728g(Context context) {
        this(context, null);
    }

    private C5733l getEmojiTextViewHelper() {
        if (this.f68825d == null) {
            this.f68825d = new C5733l(this);
        }
        return this.f68825d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5745y c5745y = this.f68824c;
        if (c5745y != null) {
            c5745y.b();
        }
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            c5725d.a();
        }
        C5729h c5729h = this.f68822a;
        if (c5729h != null) {
            c5729h.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return f.c(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            return c5725d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            return c5725d.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C5729h c5729h = this.f68822a;
        if (c5729h != null) {
            return c5729h.f68827b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C5729h c5729h = this.f68822a;
        if (c5729h != null) {
            return c5729h.f68828c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f68824c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f68824c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.c(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            c5725d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            c5725d.f(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C5729h c5729h = this.f68822a;
        if (c5729h != null) {
            if (c5729h.f68831f) {
                c5729h.f68831f = false;
            } else {
                c5729h.f68831f = true;
                c5729h.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68824c;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C5745y c5745y = this.f68824c;
        if (c5745y != null) {
            c5745y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            c5725d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5725d c5725d = this.f68823b;
        if (c5725d != null) {
            c5725d.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C5729h c5729h = this.f68822a;
        if (c5729h != null) {
            c5729h.f68827b = colorStateList;
            c5729h.f68829d = true;
            c5729h.a();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C5729h c5729h = this.f68822a;
        if (c5729h != null) {
            c5729h.f68828c = mode;
            c5729h.f68830e = true;
            c5729h.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C5745y c5745y = this.f68824c;
        c5745y.h(colorStateList);
        c5745y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C5745y c5745y = this.f68824c;
        c5745y.i(mode);
        c5745y.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C5745y c5745y = this.f68824c;
        if (c5745y != null) {
            c5745y.g(context, i10);
        }
    }

    public C5728g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5728g(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i10);
        U.a(context);
        S.a(this, getContext());
        C5745y c5745y = new C5745y(this);
        this.f68824c = c5745y;
        c5745y.f(attributeSet, i10);
        c5745y.b();
        C5725d c5725d = new C5725d(this);
        this.f68823b = c5725d;
        c5725d.d(attributeSet, i10);
        this.f68822a = new C5729h(this);
        Context context2 = getContext();
        int[] iArr = p191j.a.l;
        X xF = X.f(context2, attributeSet, iArr, i10);
        TypedArray typedArray = xF.f68786b;
        Context context3 = getContext();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(this, context3, iArr, attributeSet, xF.f68786b, i10, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(Bj.a.f(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(Bj.a.f(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(Bj.a.f(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(xF.a(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(F.c(typedArray.getInt(3, -1), null));
            }
            xF.g();
            getEmojiTextViewHelper().b(attributeSet, i10);
        } catch (Throwable th2) {
            xF.g();
            throw th2;
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(Bj.a.f(getContext(), i10));
    }
}
