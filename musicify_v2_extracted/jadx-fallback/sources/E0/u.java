package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class u implements java.util.Iterator, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f3044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3046d;

    public u(int r2) {
            r1 = this;
            Kj.s r0 = Kj.s.f11299e
            r1.f3043a = r2
            switch(r2) {
                case 1: goto L11;
                default: goto L7;
            }
        L7:
            r1.<init>()
            E0.t r2 = E0.t.f3036e
            java.lang.Object[] r2 = r2.f3040d
            r1.f3044b = r2
            return
        L11:
            r1.<init>()
            java.lang.Object[] r2 = r0.f11303d
            r1.f3044b = r2
            return
    }

    public void a(java.lang.Object[] r1, int r2, int r3) {
            r0 = this;
            r0.f3044b = r1
            r0.f3045c = r2
            r0.f3046d = r3
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f3043a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            int r0 = r1.f3046d
            int r1 = r1.f3045c
            if (r0 >= r1) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
        Lf:
            int r0 = r1.f3046d
            int r1 = r1.f3045c
            if (r0 >= r1) goto L17
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            return r1
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            int r1 = r1.f3043a
            switch(r1) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
        Ld:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
