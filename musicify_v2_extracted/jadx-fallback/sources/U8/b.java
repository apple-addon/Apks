package U8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U8.b.a f22220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22221b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(android.view.View r1, int r2);
    }

    public b(U8.b.a r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f22220a = r1
            r0.f22221b = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            U8.b$a r0 = r1.f22220a
            int r1 = r1.f22221b
            r0.a(r2, r1)
            return
    }
}
