package bd;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: bd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9947f<Z> extends AbstractC9952k<ImageView, Z> {

    /* JADX INFO: renamed from: j */
    public Animatable f36436j;

    @Override // bd.AbstractC9942a, p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final void mo10253a() {
        Animatable animatable = this.f36436j;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: d */
    public void mo9651d(Object obj) {
        mo14198j(obj);
        if (!(obj instanceof Animatable)) {
            this.f36436j = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f36436j = animatable;
        animatable.start();
    }

    @Override // bd.AbstractC9942a, bd.InterfaceC9950i
    /* JADX INFO: renamed from: f */
    public final void mo10999f(Drawable drawable) {
        m14201c();
        mo14198j(null);
        this.f36436j = null;
        this.f36440b.setImageDrawable(drawable);
    }

    @Override // bd.AbstractC9952k, bd.AbstractC9942a, bd.InterfaceC9950i
    /* JADX INFO: renamed from: g */
    public void mo9652g(Drawable drawable) {
        super.mo9652g(drawable);
        Animatable animatable = this.f36436j;
        if (animatable != null) {
            animatable.stop();
        }
        mo14198j(null);
        this.f36436j = null;
        this.f36440b.setImageDrawable(drawable);
    }

    @Override // bd.AbstractC9942a, bd.InterfaceC9950i
    /* JADX INFO: renamed from: i */
    public void mo11001i(Drawable drawable) {
        mo14198j(null);
        this.f36436j = null;
        this.f36440b.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo14198j(Z z10);

    @Override // bd.AbstractC9942a, p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final void mo10254k() {
        Animatable animatable = this.f36436j;
        if (animatable != null) {
            animatable.start();
        }
    }
}
