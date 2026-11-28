package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class I extends p164hd.G<java.lang.Object> {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f59193a;

    public I() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public I(java.lang.Class<?> r1) {
            r0 = this;
            r0.<init>()
            r0.f59193a = r1
            return
    }

    @Override // p164hd.G
    public boolean a(p164hd.G<?> r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.Class r1 = r2.getClass()
            if (r0 != r1) goto L14
            java.lang.Class r3 = r3.d()
            java.lang.Class<?> r2 = r2.f59193a
            if (r3 != r2) goto L14
            r2 = 1
            return r2
        L14:
            r2 = 0
            return r2
    }

    @Override // p164hd.G
    public final java.lang.Class<?> d() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f59193a
            return r0
    }
}
