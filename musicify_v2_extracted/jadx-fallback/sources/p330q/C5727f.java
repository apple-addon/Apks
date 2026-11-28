package p330q;

/* JADX INFO: renamed from: q.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5727f extends android.widget.CheckBox implements B2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5730i f68818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5725d f68819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p330q.C5745y f68820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p330q.C5733l f68821d;

    public C5727f(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5727f(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968839(0x7f040107, float:1.7546343E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5727f(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            p330q.U.a(r1)
            r0.<init>(r1, r2, r3)
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.i r1 = new q.i
            r1.<init>(r0)
            r0.f68818a = r1
            r1.b(r2, r3)
            q.d r1 = new q.d
            r1.<init>(r0)
            r0.f68819b = r1
            r1.d(r2, r3)
            q.y r1 = new q.y
            r1.<init>(r0)
            r0.f68820c = r1
            r1.f(r2, r3)
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.b(r2, r3)
            return
    }

    private p330q.C5733l getEmojiTextViewHelper() {
            r1 = this;
            q.l r0 = r1.f68821d
            if (r0 != 0) goto Lb
            q.l r0 = new q.l
            r0.<init>(r1)
            r1.f68821d = r0
        Lb:
            q.l r1 = r1.f68821d
            return r1
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68819b
            if (r0 == 0) goto La
            r0.a()
        La:
            q.y r1 = r1.f68820c
            if (r1 == 0) goto L11
            r1.b()
        L11:
            return
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            q.d r0 = r0.f68819b
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68819b
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // B2.h
    public android.content.res.ColorStateList getSupportButtonTintList() {
            r0 = this;
            q.i r0 = r0.f68818a
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f68833b
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportButtonTintMode() {
            r0 = this;
            q.i r0 = r0.f68818a
            if (r0 == 0) goto L7
            android.graphics.PorterDuff$Mode r0 = r0.f68834c
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68820c
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68820c
            android.graphics.PorterDuff$Mode r0 = r0.e()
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
            q.d r0 = r0.f68819b
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68819b
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setButtonDrawable(r2)
            return
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setButtonDrawable(r1)
            q.i r0 = r0.f68818a
            if (r0 == 0) goto L15
            boolean r1 = r0.f68837f
            if (r1 == 0) goto Lf
            r1 = 0
            r0.f68837f = r1
            return
        Lf:
            r1 = 1
            r0.f68837f = r1
            r0.a()
        L15:
            return
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawables(r1, r2, r3, r4)
            q.y r0 = r0.f68820c
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            q.y r0 = r0.f68820c
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    public void setEmojiCompatEnabled(boolean r1) {
            r0 = this;
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.d(r1)
            return
    }

    @Override // android.widget.TextView
    public void setFilters(android.text.InputFilter[] r2) {
            r1 = this;
            q.l r0 = r1.getEmojiTextViewHelper()
            android.text.InputFilter[] r2 = r0.a(r2)
            super.setFilters(r2)
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68819b
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68819b
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    @Override // B2.h
    public void setSupportButtonTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.i r0 = r0.f68818a
            if (r0 == 0) goto Lc
            r0.f68833b = r1
            r1 = 1
            r0.f68835d = r1
            r0.a()
        Lc:
            return
    }

    @Override // B2.h
    public void setSupportButtonTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.i r0 = r0.f68818a
            if (r0 == 0) goto Lc
            r0.f68834c = r1
            r1 = 1
            r0.f68836e = r1
            r0.a()
        Lc:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68820c
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68820c
            r0.i(r1)
            r0.b()
            return
    }
}
