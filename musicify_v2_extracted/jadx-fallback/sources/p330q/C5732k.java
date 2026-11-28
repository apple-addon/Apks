package p330q;

/* JADX INFO: renamed from: q.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5732k extends android.widget.EditText implements p468x2.InterfaceC6774s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5745y f68848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B2.g f68849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Id.l f68850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p330q.C5732k.a f68851e;

    /* JADX INFO: renamed from: q.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.C5732k f68852a;

        public a(p330q.C5732k r1) {
                r0 = this;
                r0.<init>()
                r0.f68852a = r1
                return
        }
    }

    public C5732k(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5732k(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969108(0x7f040214, float:1.7546889E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5732k(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            p330q.U.a(r4)
            r3.<init>(r4, r5, r6)
            android.content.Context r4 = r3.getContext()
            p330q.S.a(r3, r4)
            q.d r4 = new q.d
            r4.<init>(r3)
            r3.f68847a = r4
            r4.d(r5, r6)
            q.y r4 = new q.y
            r4.<init>(r3)
            r3.f68848b = r4
            r4.f(r5, r6)
            r4.b()
            B2.g r4 = new B2.g
            r4.<init>()
            r3.f68849c = r4
            Id.l r4 = new Id.l
            r4.<init>(r3)
            r3.f68850d = r4
            r4.b(r5, r6)
            android.text.method.KeyListener r5 = r3.getKeyListener()
            boolean r6 = r5 instanceof android.text.method.NumberKeyListener
            if (r6 != 0) goto L63
            boolean r6 = super.isFocusable()
            boolean r0 = super.isClickable()
            boolean r1 = super.isLongClickable()
            int r2 = super.getInputType()
            android.text.method.KeyListener r4 = r4.a(r5)
            if (r4 != r5) goto L54
            goto L63
        L54:
            super.setKeyListener(r4)
            super.setRawInputType(r2)
            super.setFocusable(r6)
            super.setClickable(r0)
            super.setLongClickable(r1)
        L63:
            return
    }

    private p330q.C5732k.a getSuperCaller() {
            r1 = this;
            q.k$a r0 = r1.f68851e
            if (r0 != 0) goto Lb
            q.k$a r0 = new q.k$a
            r0.<init>(r1)
            r1.f68851e = r0
        Lb:
            q.k$a r1 = r1.f68851e
            return r1
    }

    @Override // p468x2.InterfaceC6774s
    public final p468x2.C6759c a(p468x2.C6759c r2) {
            r1 = this;
            B2.g r0 = r1.f68849c
            x2.c r1 = r0.a(r1, r2)
            return r1
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68847a
            if (r0 == 0) goto La
            r0.a()
        La:
            q.y r1 = r1.f68848b
            if (r1 == 0) goto L11
            r1.b()
        L11:
            return
    }

    @Override // android.widget.TextView
    public android.view.ActionMode.Callback getCustomSelectionActionModeCallback() {
            r0 = this;
            android.view.ActionMode$Callback r0 = super.getCustomSelectionActionModeCallback()
            android.view.ActionMode$Callback r0 = B2.f.c(r0)
            return r0
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            q.d r0 = r0.f68847a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68847a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68848b
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68848b
            android.graphics.PorterDuff$Mode r0 = r0.e()
            return r0
    }

    @Override // android.widget.EditText, android.widget.TextView
    public android.text.Editable getText() {
            r0 = this;
            android.text.Editable r0 = super.getText()
            return r0
    }

    @Override // android.widget.EditText, android.widget.TextView
    public /* bridge */ /* synthetic */ java.lang.CharSequence getText() {
            r0 = this;
            android.text.Editable r0 = r0.getText()
            return r0
    }

    @Override // android.widget.TextView
    public android.view.textclassifier.TextClassifier getTextClassifier() {
            r0 = this;
            q.k$a r0 = r0.getSuperCaller()
            q.k r0 = r0.f68852a
            android.view.textclassifier.TextClassifier r0 = super.getTextClassifier()
            return r0
    }

    @Override // android.widget.TextView, android.view.View
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r4) {
            r3 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r4)
            q.y r1 = r3.f68848b
            r1.getClass()
            Jc.a.c(r0, r4, r3)
            if (r0 == 0) goto L27
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 > r2) goto L27
            java.lang.String[] r1 = p468x2.E.e(r3)
            if (r1 == 0) goto L27
            r4.contentMimeTypes = r1
            C2.f r1 = new C2.f
            r1.<init>(r3)
            z2.b r2 = new z2.b
            r2.<init>(r0, r1)
            r0 = r2
        L27:
            Id.l r3 = r3.f68850d
            T2.c r3 = r3.c(r0, r4)
            return r3
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto L18
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r0.isActive(r2)
        L18:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(android.view.DragEvent r6) {
            r5 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 1
            r3 = 0
            if (r0 >= r1) goto L44
            java.lang.Object r0 = r6.getLocalState()
            if (r0 != 0) goto L44
            java.lang.String[] r0 = p468x2.E.e(r5)
            if (r0 != 0) goto L15
            goto L44
        L15:
            android.content.Context r0 = r5.getContext()
        L19:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L2b
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L24
            android.app.Activity r0 = (android.app.Activity) r0
            goto L2c
        L24:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto L19
        L2b:
            r0 = 0
        L2c:
            if (r0 != 0) goto L32
            r5.toString()
            goto L44
        L32:
            int r1 = r6.getAction()
            if (r1 != r2) goto L39
            goto L44
        L39:
            int r1 = r6.getAction()
            r4 = 3
            if (r1 != r4) goto L44
            boolean r3 = p330q.C5740t.a(r6, r5, r0)
        L44:
            if (r3 == 0) goto L47
            return r2
        L47:
            boolean r5 = super.onDragEvent(r6)
            return r5
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int r7) {
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L55
            java.lang.String[] r2 = p468x2.E.e(r6)
            if (r2 == 0) goto L55
            r2 = 16908322(0x1020022, float:2.3877324E-38)
            if (r7 == r2) goto L17
            r3 = 16908337(0x1020031, float:2.3877366E-38)
            if (r7 == r3) goto L17
            goto L55
        L17:
            android.content.Context r3 = r6.getContext()
            java.lang.String r4 = "clipboard"
            java.lang.Object r3 = r3.getSystemService(r4)
            android.content.ClipboardManager r3 = (android.content.ClipboardManager) r3
            if (r3 != 0) goto L27
            r3 = 0
            goto L2b
        L27:
            android.content.ClipData r3 = r3.getPrimaryClip()
        L2b:
            r4 = 1
            if (r3 == 0) goto L54
            int r5 = r3.getItemCount()
            if (r5 <= 0) goto L54
            if (r0 < r1) goto L3c
            x2.c$a r0 = new x2.c$a
            r0.<init>(r3, r4)
            goto L45
        L3c:
            x2.c$c r0 = new x2.c$c
            r0.<init>()
            r0.f82844a = r3
            r0.f82845b = r4
        L45:
            if (r7 != r2) goto L49
            r7 = 0
            goto L4a
        L49:
            r7 = r4
        L4a:
            r0.c(r7)
            x2.c r7 = r0.build()
            p468x2.E.h(r6, r7)
        L54:
            return r4
        L55:
            boolean r6 = super.onTextContextMenuItem(r7)
            return r6
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68847a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68847a
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawables(r1, r2, r3, r4)
            q.y r0 = r0.f68848b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            q.y r0 = r0.f68848b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(android.view.ActionMode.Callback r1) {
            r0 = this;
            super.setCustomSelectionActionModeCallback(r1)
            return
    }

    public void setEmojiCompatEnabled(boolean r1) {
            r0 = this;
            Id.l r0 = r0.f68850d
            r0.d(r1)
            return
    }

    @Override // android.widget.TextView
    public void setKeyListener(android.text.method.KeyListener r2) {
            r1 = this;
            Id.l r0 = r1.f68850d
            android.text.method.KeyListener r2 = r0.a(r2)
            super.setKeyListener(r2)
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68847a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68847a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68848b
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68848b
            r0.i(r1)
            r0.b()
            return
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(android.content.Context r1, int r2) {
            r0 = this;
            super.setTextAppearance(r1, r2)
            q.y r0 = r0.f68848b
            if (r0 == 0) goto La
            r0.g(r1, r2)
        La:
            return
    }

    @Override // android.widget.TextView
    public void setTextClassifier(android.view.textclassifier.TextClassifier r1) {
            r0 = this;
            q.k$a r0 = r0.getSuperCaller()
            q.k r0 = r0.f68852a
            super.setTextClassifier(r1)
            return
    }
}
