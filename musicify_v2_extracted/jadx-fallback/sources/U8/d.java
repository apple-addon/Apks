package U8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f22223a;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean h(android.view.View r1, android.view.MotionEvent r2);
    }

    public d(U8.d.a r1) {
            r0 = this;
            r0.<init>()
            androidx.databinding.ViewDataBinding r1 = (androidx.databinding.ViewDataBinding) r1
            r0.f22223a = r1
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
            r0 = this;
            androidx.databinding.ViewDataBinding r0 = r0.f22223a
            boolean r0 = r0.h(r1, r2)
            return r0
    }
}
