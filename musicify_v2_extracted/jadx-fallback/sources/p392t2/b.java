package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n2.e.a f75826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75827b;

    public b(n2.e.a r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f75826a = r1
            r0.f75827b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            n2.e$a r0 = r1.f75826a
            m2.g$c r0 = r0.f65679a
            if (r0 == 0) goto Lb
            int r1 = r1.f75827b
            r0.b(r1)
        Lb:
            return
    }
}
