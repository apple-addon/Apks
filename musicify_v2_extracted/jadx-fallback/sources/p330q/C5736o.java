package p330q;

/* JADX INFO: renamed from: q.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5736o extends android.widget.ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5735n f68862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68863c;

    public C5736o(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5736o(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public C5736o(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            p330q.U.a(r1)
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f68863c = r1
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.d r1 = new q.d
            r1.<init>(r0)
            r0.f68861a = r1
            r1.d(r2, r3)
            q.n r1 = new q.n
            r1.<init>(r0)
            r0.f68862b = r1
            r1.b(r2, r3)
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            q.d r0 = r1.f68861a
            if (r0 == 0) goto La
            r0.a()
        La:
            q.n r1 = r1.f68862b
            if (r1 == 0) goto L11
            r1.a()
        L11:
            return
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            q.d r0 = r0.f68861a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68861a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getSupportImageTintList() {
            r1 = this;
            r0 = 0
            q.n r1 = r1.f68862b
            if (r1 == 0) goto Lc
            q.V r1 = r1.f68859b
            if (r1 == 0) goto Lc
            android.content.res.ColorStateList r1 = r1.f68781a
            return r1
        Lc:
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportImageTintMode() {
            r1 = this;
            r0 = 0
            q.n r1 = r1.f68862b
            if (r1 == 0) goto Lc
            q.V r1 = r1.f68859b
            if (r1 == 0) goto Lc
            android.graphics.PorterDuff$Mode r1 = r1.f68782b
            return r1
        Lc:
            return r0
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
            r1 = this;
            q.n r0 = r1.f68862b
            android.widget.ImageView r0 = r0.f68858a
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.RippleDrawable
            if (r0 != 0) goto L14
            boolean r1 = super.hasOverlappingRendering()
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68861a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68861a
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(android.graphics.Bitmap r1) {
            r0 = this;
            super.setImageBitmap(r1)
            q.n r0 = r0.f68862b
            if (r0 == 0) goto La
            r0.a()
        La:
            return
    }

    @Override // android.widget.ImageView, com.apple.android.music.common.InterfaceC3450b
    public void setImageDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            q.n r0 = r2.f68862b
            if (r0 == 0) goto L10
            if (r3 == 0) goto L10
            boolean r1 = r2.f68863c
            if (r1 != 0) goto L10
            int r1 = r3.getLevel()
            r0.f68860c = r1
        L10:
            super.setImageDrawable(r3)
            if (r0 == 0) goto L2d
            r0.a()
            boolean r2 = r2.f68863c
            if (r2 != 0) goto L2d
            android.widget.ImageView r2 = r0.f68858a
            android.graphics.drawable.Drawable r3 = r2.getDrawable()
            if (r3 == 0) goto L2d
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            int r3 = r0.f68860c
            r2.setLevel(r3)
        L2d:
            return
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int r1) {
            r0 = this;
            super.setImageLevel(r1)
            r1 = 1
            r0.f68863c = r1
            return
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r1) {
            r0 = this;
            q.n r0 = r0.f68862b
            if (r0 == 0) goto L7
            r0.c(r1)
        L7:
            return
    }

    @Override // android.widget.ImageView
    public void setImageURI(android.net.Uri r1) {
            r0 = this;
            super.setImageURI(r1)
            q.n r0 = r0.f68862b
            if (r0 == 0) goto La
            r0.a()
        La:
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68861a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68861a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }

    public void setSupportImageTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            q.n r1 = r1.f68862b
            if (r1 == 0) goto L19
            q.V r0 = r1.f68859b
            if (r0 != 0) goto Lf
            q.V r0 = new q.V
            r0.<init>()
            r1.f68859b = r0
        Lf:
            q.V r0 = r1.f68859b
            r0.f68781a = r2
            r2 = 1
            r0.f68784d = r2
            r1.a()
        L19:
            return
    }

    public void setSupportImageTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            q.n r1 = r1.f68862b
            if (r1 == 0) goto L19
            q.V r0 = r1.f68859b
            if (r0 != 0) goto Lf
            q.V r0 = new q.V
            r0.<init>()
            r1.f68859b = r0
        Lf:
            q.V r0 = r1.f68859b
            r0.f68782b = r2
            r2 = 1
            r0.f68783c = r2
            r1.a()
        L19:
            return
    }
}
