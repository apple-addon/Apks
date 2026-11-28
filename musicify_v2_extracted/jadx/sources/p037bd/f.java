package p037bd;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<Z> extends k<ImageView, Z> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Animatable f35881j;

    @Override // p037bd.a, Xc.f
    public final void a() {
        Animatable animatable = this.f35881j;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p037bd.i
    public void d(Object obj) {
        j(obj);
        if (!(obj instanceof Animatable)) {
            this.f35881j = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f35881j = animatable;
        animatable.start();
    }

    @Override // p037bd.a, p037bd.i
    public final void f(Drawable drawable) {
        c();
        j(null);
        this.f35881j = null;
        this.f35885b.setImageDrawable(drawable);
    }

    @Override // p037bd.k, p037bd.a, p037bd.i
    public void g(Drawable drawable) {
        super.g(drawable);
        Animatable animatable = this.f35881j;
        if (animatable != null) {
            animatable.stop();
        }
        j(null);
        this.f35881j = null;
        this.f35885b.setImageDrawable(drawable);
    }

    @Override // p037bd.a, p037bd.i
    public void i(Drawable drawable) {
        j(null);
        this.f35881j = null;
        this.f35885b.setImageDrawable(drawable);
    }

    public abstract void j(Z z10);

    @Override // p037bd.a, Xc.f
    public final void k() {
        Animatable animatable = this.f35881j;
        if (animatable != null) {
            animatable.start();
        }
    }
}
