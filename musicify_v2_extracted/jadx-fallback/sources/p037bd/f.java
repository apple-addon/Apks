package p037bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<Z> extends p037bd.k<android.widget.ImageView, Z> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.drawable.Animatable f35881j;

    @Override // p037bd.a, Xc.f
    public final void a() {
            r0 = this;
            android.graphics.drawable.Animatable r0 = r0.f35881j
            if (r0 == 0) goto L7
            r0.stop()
        L7:
            return
    }

    @Override // p037bd.i
    public void d(java.lang.Object r2) {
            r1 = this;
            r1.j(r2)
            boolean r0 = r2 instanceof android.graphics.drawable.Animatable
            if (r0 == 0) goto Lf
            android.graphics.drawable.Animatable r2 = (android.graphics.drawable.Animatable) r2
            r1.f35881j = r2
            r2.start()
            return
        Lf:
            r2 = 0
            r1.f35881j = r2
            return
    }

    @Override // p037bd.a, p037bd.i
    public final void f(android.graphics.drawable.Drawable r2) {
            r1 = this;
            r1.c()
            r0 = 0
            r1.j(r0)
            r1.f35881j = r0
            android.widget.ImageView r1 = r1.f35885b
            r1.setImageDrawable(r2)
            return
    }

    @Override // p037bd.k, p037bd.a, p037bd.i
    public void g(android.graphics.drawable.Drawable r2) {
            r1 = this;
            super.g(r2)
            android.graphics.drawable.Animatable r0 = r1.f35881j
            if (r0 == 0) goto La
            r0.stop()
        La:
            r0 = 0
            r1.j(r0)
            r1.f35881j = r0
            android.widget.ImageView r1 = r1.f35885b
            r1.setImageDrawable(r2)
            return
    }

    @Override // p037bd.a, p037bd.i
    public void i(android.graphics.drawable.Drawable r2) {
            r1 = this;
            r0 = 0
            r1.j(r0)
            r1.f35881j = r0
            android.widget.ImageView r1 = r1.f35885b
            r1.setImageDrawable(r2)
            return
    }

    public abstract void j(Z r1);

    @Override // p037bd.a, Xc.f
    public final void k() {
            r0 = this;
            android.graphics.drawable.Animatable r0 = r0.f35881j
            if (r0 == 0) goto L7
            r0.start()
        L7:
            return
    }
}
