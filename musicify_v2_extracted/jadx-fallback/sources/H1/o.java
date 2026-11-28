package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.D1<java.lang.Object> f6007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H1.o f6008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f6009c;

    public o(p506z0.D1<? extends java.lang.Object> r1, H1.o r2) {
            r0 = this;
            r0.<init>()
            r0.f6007a = r1
            r0.f6008b = r2
            java.lang.Object r1 = r1.getValue()
            r0.f6009c = r1
            return
    }

    public final boolean a() {
            r2 = this;
            z0.D1<java.lang.Object> r0 = r2.f6007a
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r1 = r2.f6009c
            if (r0 != r1) goto L17
            H1.o r2 = r2.f6008b
            if (r2 == 0) goto L15
            boolean r2 = r2.a()
            if (r2 == 0) goto L15
            goto L17
        L15:
            r2 = 0
            return r2
        L17:
            r2 = 1
            return r2
    }
}
