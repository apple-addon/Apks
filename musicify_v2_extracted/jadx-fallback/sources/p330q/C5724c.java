package p330q;

/* JADX INFO: renamed from: q.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5724c extends android.widget.AutoCompleteTextView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f68804d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5745y f68806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Id.l f68807c;

    static {
            r0 = 16843126(0x1010176, float:2.3694606E-38)
            int[] r0 = new int[]{r0}
            p330q.C5724c.f68804d = r0
            return
    }

    public C5724c(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5724c(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968662(0x7f040056, float:1.7545984E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5724c(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            p330q.U.a(r4)
            r3.<init>(r4, r5, r6)
            android.content.Context r4 = r3.getContext()
            p330q.S.a(r3, r4)
            android.content.Context r4 = r3.getContext()
            int[] r0 = p330q.C5724c.f68804d
            q.X r4 = p330q.X.f(r4, r5, r0, r6)
            android.content.res.TypedArray r0 = r4.f68786b
            r1 = 0
            boolean r0 = r0.hasValue(r1)
            if (r0 == 0) goto L27
            android.graphics.drawable.Drawable r0 = r4.b(r1)
            r3.setDropDownBackgroundDrawable(r0)
        L27:
            r4.g()
            q.d r4 = new q.d
            r4.<init>(r3)
            r3.f68805a = r4
            r4.d(r5, r6)
            q.y r4 = new q.y
            r4.<init>(r3)
            r3.f68806b = r4
            r4.f(r5, r6)
            r4.b()
            Id.l r4 = new Id.l
            r4.<init>(r3)
            r3.f68807c = r4
            r4.b(r5, r6)
            android.text.method.KeyListener r5 = r3.getKeyListener()
            boolean r6 = r5 instanceof android.text.method.NumberKeyListener
            if (r6 != 0) goto L79
            boolean r6 = super.isFocusable()
            boolean r0 = super.isClickable()
            boolean r1 = super.isLongClickable()
            int r2 = super.getInputType()
            android.text.method.KeyListener r4 = r4.a(r5)
            if (r4 != r5) goto L6a
            goto L79
        L6a:
            super.setKeyListener(r4)
            super.setRawInputType(r2)
            super.setFocusable(r6)
            super.setClickable(r0)
            super.setLongClickable(r1)
        L79:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68805a
            if (r0 == 0) goto La
            r0.a()
        La:
            q.y r1 = r1.f68806b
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
            q.d r0 = r0.f68805a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68805a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68806b
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68806b
            android.graphics.PorterDuff$Mode r0 = r0.e()
            return r0
    }

    @Override // android.widget.TextView, android.view.View
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r2)
            Jc.a.c(r0, r2, r1)
            Id.l r1 = r1.f68807c
            T2.c r1 = r1.c(r0, r2)
            return r1
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68805a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68805a
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawables(r1, r2, r3, r4)
            q.y r0 = r0.f68806b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            q.y r0 = r0.f68806b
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

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setDropDownBackgroundDrawable(r2)
            return
    }

    public void setEmojiCompatEnabled(boolean r1) {
            r0 = this;
            Id.l r0 = r0.f68807c
            r0.d(r1)
            return
    }

    @Override // android.widget.TextView
    public void setKeyListener(android.text.method.KeyListener r2) {
            r1 = this;
            Id.l r0 = r1.f68807c
            android.text.method.KeyListener r2 = r0.a(r2)
            super.setKeyListener(r2)
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68805a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68805a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68806b
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68806b
            r0.i(r1)
            r0.b()
            return
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(android.content.Context r1, int r2) {
            r0 = this;
            super.setTextAppearance(r1, r2)
            q.y r0 = r0.f68806b
            if (r0 == 0) goto La
            r0.g(r1, r2)
        La:
            return
    }
}
