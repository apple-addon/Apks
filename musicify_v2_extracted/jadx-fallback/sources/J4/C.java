package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.D f8013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J4.B f8014b;

    public /* synthetic */ C(J4.D r1, J4.B r2) {
            r0 = this;
            r0.<init>()
            r0.f8013a = r1
            r0.f8014b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            J4.D r0 = r1.f8013a
            J4.B r1 = r1.f8014b
            java.lang.Object r0 = r0.f28391a
            boolean r0 = r0 instanceof Zf.b.C0323b
            if (r0 == 0) goto Ld
            r1.release()
        Ld:
            return
    }
}
