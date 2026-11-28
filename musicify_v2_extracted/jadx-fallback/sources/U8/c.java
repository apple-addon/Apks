package U8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U8.c.a f22222a;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean c(android.view.View r1);
    }

    public c(U8.c.a r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f22222a = r1
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r1) {
            r0 = this;
            U8.c$a r0 = r0.f22222a
            boolean r0 = r0.c(r1)
            return r0
    }
}
