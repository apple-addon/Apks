package p330q;

/* JADX INFO: renamed from: q.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5726e extends android.widget.Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5745y f68816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p330q.C5733l f68817c;

    public C5726e(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5726e(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968760(0x7f0400b8, float:1.7546183E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5726e(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            p330q.U.a(r1)
            r0.<init>(r1, r2, r3)
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.d r1 = new q.d
            r1.<init>(r0)
            r0.f68815a = r1
            r1.d(r2, r3)
            q.y r1 = new q.y
            r1.<init>(r0)
            r0.f68816b = r1
            r1.f(r2, r3)
            r1.b()
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.b(r2, r3)
            return
    }

    private p330q.C5733l getEmojiTextViewHelper() {
            r1 = this;
            q.l r0 = r1.f68817c
            if (r0 != 0) goto Lb
            q.l r0 = new q.l
            r0.<init>(r1)
            r1.f68817c = r0
        Lb:
            q.l r1 = r1.f68817c
            return r1
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68815a
            if (r0 == 0) goto La
            r0.a()
        La:
            q.y r1 = r1.f68816b
            if (r1 == 0) goto L11
            r1.b()
        L11:
            return
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
            r0 = this;
            int r0 = super.getAutoSizeMaxTextSize()
            return r0
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
            r0 = this;
            int r0 = super.getAutoSizeMinTextSize()
            return r0
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
            r0 = this;
            int r0 = super.getAutoSizeStepGranularity()
            return r0
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
            r0 = this;
            int[] r0 = super.getAutoSizeTextAvailableSizes()
            return r0
    }

    @Override // android.widget.TextView
    @android.annotation.SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
            r1 = this;
            int r1 = super.getAutoSizeTextType()
            r0 = 1
            if (r1 != r0) goto L8
            return r0
        L8:
            r1 = 0
            return r1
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
            q.d r0 = r0.f68815a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68815a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
            r0 = this;
            q.y r0 = r0.f68816b
            android.content.res.ColorStateList r0 = r0.d()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
            r0 = this;
            q.y r0 = r0.f68816b
            android.graphics.PorterDuff$Mode r0 = r0.e()
            return r0
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r1) {
            r0 = this;
            super.onInitializeAccessibilityEvent(r1)
            java.lang.Class<android.widget.Button> r0 = android.widget.Button.class
            java.lang.String r0 = r0.getName()
            r1.setClassName(r0)
            return
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r1) {
            r0 = this;
            super.onInitializeAccessibilityNodeInfo(r1)
            java.lang.Class<android.widget.Button> r0 = android.widget.Button.class
            java.lang.String r0 = r0.getName()
            r1.setClassName(r0)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            q.y r0 = r0.f68816b
            if (r0 == 0) goto La
            r0.getClass()
        La:
            return
    }

    @Override // android.widget.TextView
    public void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            super.onTextChanged(r1, r2, r3, r4)
            return
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r1) {
            r0 = this;
            super.setAllCaps(r1)
            q.l r0 = r0.getEmojiTextViewHelper()
            r0.c(r1)
            return
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int r1) {
            r0 = this;
            super.setAutoSizeTextTypeWithDefaults(r1)
            return
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68815a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68815a
            if (r0 == 0) goto La
            r0.f(r1)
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

    @Override // android.widget.TextView
    public void setFilters(android.text.InputFilter[] r2) {
            r1 = this;
            q.l r0 = r1.getEmojiTextViewHelper()
            android.text.InputFilter[] r2 = r0.a(r2)
            super.setFilters(r2)
            return
    }

    public void setSupportAllCaps(boolean r1) {
            r0 = this;
            q.y r0 = r0.f68816b
            if (r0 == 0) goto L9
            android.widget.TextView r0 = r0.f68906a
            r0.setAllCaps(r1)
        L9:
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68815a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68815a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.y r0 = r0.f68816b
            r0.h(r1)
            r0.b()
            return
    }

    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.y r0 = r0.f68816b
            r0.i(r1)
            r0.b()
            return
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(android.content.Context r1, int r2) {
            r0 = this;
            super.setTextAppearance(r1, r2)
            q.y r0 = r0.f68816b
            if (r0 == 0) goto La
            r0.g(r1, r2)
        La:
            return
    }
}
