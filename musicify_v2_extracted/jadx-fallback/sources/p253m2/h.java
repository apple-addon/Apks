package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2.g.c f65065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Typeface f65066b;

    public /* synthetic */ h(m2.g.c r1, android.graphics.Typeface r2) {
            r0 = this;
            r0.<init>()
            r0.f65065a = r1
            r0.f65066b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            android.graphics.Typeface r0 = r1.f65066b
            m2.g$c r1 = r1.f65065a
            r1.c(r0)
            return
    }
}
