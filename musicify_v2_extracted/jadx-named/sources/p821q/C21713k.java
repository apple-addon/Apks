package p821q;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.apple.android.music.R;
import p024B2.C0226f;
import p024B2.C0227g;
import p046C2.C0480f;
import p184Id.C2380l;
import p204Jc.C2859a;
import p943x2.C24861E;
import p943x2.C24881c;
import p943x2.InterfaceC24897s;
import p986z2.C25697b;

/* JADX INFO: renamed from: q.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21713k extends EditText implements InterfaceC24897s {

    /* JADX INFO: renamed from: a */
    public final C21704d f70542a;

    /* JADX INFO: renamed from: b */
    public final C21727y f70543b;

    /* JADX INFO: renamed from: c */
    public final C0227g f70544c;

    /* JADX INFO: renamed from: d */
    public final C2380l f70545d;

    /* JADX INFO: renamed from: e */
    public a f70546e;

    /* JADX INFO: renamed from: q.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    public C21713k(Context context) {
        this(context, null);
    }

    private a getSuperCaller() {
        if (this.f70546e == null) {
            this.f70546e = new a();
        }
        return this.f70546e;
    }

    @Override // p943x2.InterfaceC24897s
    /* JADX INFO: renamed from: a */
    public final C24881c mo28416a(C24881c c24881c) {
        return this.f70544c.mo473a(this, c24881c);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21727y c21727y = this.f70543b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0226f.m471c(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f70543b.m28447d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f70543b.m28448e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrM30920e;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f70543b.getClass();
        C2859a.m4705c(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionOnCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (strArrM30920e = C24861E.m30920e(this)) != null) {
            editorInfo.contentMimeTypes = strArrM30920e;
            inputConnectionOnCreateInputConnection = new C25697b(inputConnectionOnCreateInputConnection, new C0480f(this));
        }
        return this.f70545d.m3748c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zM28426a = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && C24861E.m30920e(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zM28426a = C21722t.m28426a(dragEvent, this, activity);
            }
        }
        if (zM28426a) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i10) {
        C24881c.b aVar;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31 || C24861E.m30920e(this) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return super.onTextContextMenuItem(i10);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i11 >= 31) {
                aVar = new C24881c.a(primaryClip, 1);
            } else {
                C24881c.c cVar = new C24881c.c();
                cVar.f84693a = primaryClip;
                cVar.f84694b = 1;
                aVar = cVar;
            }
            aVar.mo31031c(i10 == 16908322 ? 0 : 1);
            C24861E.m30923h(this, aVar.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70543b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C21727y c21727y = this.f70543b;
        if (c21727y != null) {
            c21727y.m28446b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f70545d.m3749d(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f70545d.m3746a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70542a;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C21727y c21727y = this.f70543b;
        c21727y.m28451h(colorStateList);
        c21727y.m28446b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C21727y c21727y = this.f70543b;
        c21727y.m28452i(mode);
        c21727y.m28446b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C21727y c21727y = this.f70543b;
        if (c21727y != null) {
            c21727y.m28450g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    public C21713k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21713k(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21692U.m28378a(context);
        C21690S.m28373a(this, getContext());
        C21704d c21704d = new C21704d(this);
        this.f70542a = c21704d;
        c21704d.m28395d(attributeSet, i10);
        C21727y c21727y = new C21727y(this);
        this.f70543b = c21727y;
        c21727y.m28449f(attributeSet, i10);
        c21727y.m28446b();
        this.f70544c = new C0227g();
        C2380l c2380l = new C2380l(this);
        this.f70545d = c2380l;
        c2380l.m3747b(attributeSet, i10);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerM3746a = c2380l.m3746a(keyListener);
        if (keyListenerM3746a == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM3746a);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }
}
