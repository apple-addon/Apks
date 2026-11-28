package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58725a;

    public D(int r1) {
            r0 = this;
            r0.<init>()
            r0.f58725a = r1
            return
    }

    public final boolean a(int r1) {
            r0 = this;
            int r0 = r0.f58725a
            r0 = r0 & r1
            if (r0 != r1) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final boolean b() {
            r2 = this;
            r0 = 32
            boolean r0 = r2.a(r0)
            r1 = 64
            if (r0 == 0) goto L18
            boolean r0 = r2.a(r1)
            if (r0 != 0) goto L18
            r0 = 128(0x80, float:1.8E-43)
            boolean r0 = r2.a(r0)
            if (r0 == 0) goto L1e
        L18:
            boolean r2 = r2.a(r1)
            if (r2 == 0) goto L20
        L1e:
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final boolean c() {
            r1 = this;
            boolean r0 = r1.b()
            if (r0 != 0) goto L11
            r0 = 128(0x80, float:1.8E-43)
            boolean r1 = r1.a(r0)
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }
}
