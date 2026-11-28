package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C extends android.widget.ToggleButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5745y f68669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p330q.C5733l f68670c;

    public C(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 16842827(0x101004b, float:2.3693768E-38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.d r1 = new q.d
            r1.<init>(r0)
            r0.f68668a = r1
            r1.d(r2, r3)
            q.y r1 = new q.y
            r1.<init>(r0)
            r0.f68669b = r1
            r1.f(r2, r3)
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.b(r2, r3)
            return
    }

    private p330q.C5733l getEmojiTextViewHelper() {
            r1 = this;
            q.l r0 = r1.f68670c
            if (r0 != 0) goto Lb
            q.l r0 = new q.l
            r0.<init>(r1)
            r1.f68670c = r0
        Lb:
            q.l r1 = r1.f68670c
            return r1
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68668a
            if (r0 == 0) goto La
            r0.a()
        La:
            q.y r1 = r1.f68669b
            if (r1 == 0) goto L11
            r1.b()
        L11:
            return
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            q.d r0 = r0.f68668a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68668a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68669b
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68669b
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

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68668a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68668a
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawables(r1, r2, r3, r4)
            q.y r0 = r0.f68669b
            if (r0 == 0) goto La
            r0.b()
        La:
            return
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            q.y r0 = r0.f68669b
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
            q.d r0 = r0.f68668a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68668a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68669b
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68669b
            r0.i(r1)
            r0.b()
            return
    }
}
