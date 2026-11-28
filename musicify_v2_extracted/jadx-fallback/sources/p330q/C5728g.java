package p330q;

/* JADX INFO: renamed from: q.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5728g extends android.widget.CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5729h f68822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5725d f68823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p330q.C5745y f68824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p330q.C5733l f68825d;

    public C5728g(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5728g(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968850(0x7f040112, float:1.7546365E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5728g(android.content.Context r9, android.util.AttributeSet r10, int r11) {
            r8 = this;
            p330q.U.a(r9)
            r8.<init>(r9, r10, r11)
            android.content.Context r9 = r8.getContext()
            p330q.S.a(r8, r9)
            q.y r9 = new q.y
            r9.<init>(r8)
            r8.f68824c = r9
            r9.f(r10, r11)
            r9.b()
            q.d r9 = new q.d
            r9.<init>(r8)
            r8.f68823b = r9
            r9.d(r10, r11)
            q.h r9 = new q.h
            r9.<init>(r8)
            r8.f68822a = r9
            android.content.Context r9 = r8.getContext()
            int[] r2 = p191j.a.l
            q.X r9 = p330q.X.f(r9, r10, r2, r11)
            android.content.res.TypedArray r7 = r9.f68786b
            android.content.Context r1 = r8.getContext()
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            android.content.res.TypedArray r4 = r9.f68786b
            r6 = 0
            r0 = r8
            r3 = r10
            r5 = r11
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            r8 = 1
            boolean r10 = r7.hasValue(r8)     // Catch: java.lang.Throwable -> L60
            r11 = 0
            if (r10 == 0) goto L63
            int r8 = r7.getResourceId(r8, r11)     // Catch: java.lang.Throwable -> L60
            if (r8 == 0) goto L63
            android.content.Context r10 = r0.getContext()     // Catch: java.lang.Throwable -> L60 android.content.res.Resources.NotFoundException -> L63
            android.graphics.drawable.Drawable r8 = Bj.a.f(r10, r8)     // Catch: java.lang.Throwable -> L60 android.content.res.Resources.NotFoundException -> L63
            r0.setCheckMarkDrawable(r8)     // Catch: java.lang.Throwable -> L60 android.content.res.Resources.NotFoundException -> L63
            goto L7a
        L60:
            r0 = move-exception
            r8 = r0
            goto La7
        L63:
            boolean r8 = r7.hasValue(r11)     // Catch: java.lang.Throwable -> L60
            if (r8 == 0) goto L7a
            int r8 = r7.getResourceId(r11, r11)     // Catch: java.lang.Throwable -> L60
            if (r8 == 0) goto L7a
            android.content.Context r10 = r0.getContext()     // Catch: java.lang.Throwable -> L60
            android.graphics.drawable.Drawable r8 = Bj.a.f(r10, r8)     // Catch: java.lang.Throwable -> L60
            r0.setCheckMarkDrawable(r8)     // Catch: java.lang.Throwable -> L60
        L7a:
            r8 = 2
            boolean r10 = r7.hasValue(r8)     // Catch: java.lang.Throwable -> L60
            if (r10 == 0) goto L88
            android.content.res.ColorStateList r8 = r9.a(r8)     // Catch: java.lang.Throwable -> L60
            r0.setCheckMarkTintList(r8)     // Catch: java.lang.Throwable -> L60
        L88:
            r8 = 3
            boolean r10 = r7.hasValue(r8)     // Catch: java.lang.Throwable -> L60
            if (r10 == 0) goto L9c
            r10 = -1
            int r8 = r7.getInt(r8, r10)     // Catch: java.lang.Throwable -> L60
            r10 = 0
            android.graphics.PorterDuff$Mode r8 = p330q.F.c(r8, r10)     // Catch: java.lang.Throwable -> L60
            r0.setCheckMarkTintMode(r8)     // Catch: java.lang.Throwable -> L60
        L9c:
            r9.g()
            q.l r8 = r0.getEmojiTextViewHelper()
            r8.b(r3, r5)
            return
        La7:
            r9.g()
            throw r8
    }

    private p330q.C5733l getEmojiTextViewHelper() {
            r1 = this;
            q.l r0 = r1.f68825d
            if (r0 != 0) goto Lb
            q.l r0 = new q.l
            r0.<init>(r1)
            r1.f68825d = r0
        Lb:
            q.l r1 = r1.f68825d
            return r1
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.y r0 = r1.f68824c
            if (r0 == 0) goto La
            r0.b()
        La:
            q.d r0 = r1.f68823b
            if (r0 == 0) goto L11
            r0.a()
        L11:
            q.h r1 = r1.f68822a
            if (r1 == 0) goto L18
            r1.a()
        L18:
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
            q.d r0 = r0.f68823b
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68823b
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCheckMarkTintList() {
            r0 = this;
            q.h r0 = r0.f68822a
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f68827b
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCheckMarkTintMode() {
            r0 = this;
            q.h r0 = r0.f68822a
            if (r0 == 0) goto L7
            android.graphics.PorterDuff$Mode r0 = r0.f68828c
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68824c
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68824c
            android.graphics.PorterDuff$Mode r0 = r0.e()
            return r0
    }

    @Override // android.widget.TextView, android.view.View
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r2)
            Jc.a.c(r0, r2, r1)
            return r0
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r1) {
            r0 = this;
            super.setAllCaps(r1)
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.c(r1)
            return
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68823b
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68823b
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setCheckMarkDrawable(r2)
            return
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setCheckMarkDrawable(r1)
            q.h r0 = r0.f68822a
            if (r0 == 0) goto L15
            boolean r1 = r0.f68831f
            if (r1 == 0) goto Lf
            r1 = 0
            r0.f68831f = r1
            return
        Lf:
            r1 = 1
            r0.f68831f = r1
            r0.a()
        L15:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawables(r1, r2, r3, r4)
            q.y r0 = r0.f68824c
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            q.y r0 = r0.f68824c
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
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.d(r1)
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68823b
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68823b
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportCheckMarkTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.h r0 = r0.f68822a
            if (r0 == 0) goto Lc
            r0.f68827b = r1
            r1 = 1
            r0.f68829d = r1
            r0.a()
        Lc:
            return
    }

    public void setSupportCheckMarkTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.h r0 = r0.f68822a
            if (r0 == 0) goto Lc
            r0.f68828c = r1
            r1 = 1
            r0.f68830e = r1
            r0.a()
        Lc:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68824c
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68824c
            r0.i(r1)
            r0.b()
            return
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(android.content.Context r1, int r2) {
            r0 = this;
            super.setTextAppearance(r1, r2)
            q.y r0 = r0.f68824c
            if (r0 == 0) goto La
            r0.g(r1, r2)
        La:
            return
    }
}
