package p330q;

/* JADX INFO: renamed from: q.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5746z implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.widget.TextView f68922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Typeface f68923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f68924c;

    public RunnableC5746z(android.widget.TextView r1, android.graphics.Typeface r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f68922a = r1
            r0.f68923b = r2
            r0.f68924c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            android.graphics.Typeface r0 = r2.f68923b
            int r1 = r2.f68924c
            android.widget.TextView r2 = r2.f68922a
            r2.setTypeface(r0, r1)
            return
    }
}
