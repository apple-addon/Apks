package J4;

/* JADX INFO: renamed from: J4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1389e implements C3.InterfaceC0989g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.InterfaceC0989g f8482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J4.C1389e.a f8483b;

    /* JADX INFO: renamed from: J4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f8484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.net.Uri f8485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Zf.q<android.graphics.Bitmap> f8486c;

        public a(android.net.Uri r2, Zf.q r3) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f8484a = r0
                r1.f8485b = r2
                r1.f8486c = r3
                return
        }

        public a(p509z3.y r2, Zf.q r3) {
                r1 = this;
                r1.<init>()
                byte[] r0 = r2.f87179k
                r1.f8484a = r0
                android.net.Uri r2 = r2.f87181n
                r1.f8485b = r2
                r1.f8486c = r3
                return
        }

        public a(byte[] r1, Zf.q r2) {
                r0 = this;
                r0.<init>()
                r0.f8484a = r1
                r1 = 0
                r0.f8485b = r1
                r0.f8486c = r2
                return
        }
    }

    public C1389e(C3.InterfaceC0989g r1) {
            r0 = this;
            r0.<init>()
            r0.f8482a = r1
            return
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> a(p509z3.y r4) {
            r3 = this;
            J4.e$a r0 = r3.f8483b
            if (r0 == 0) goto L24
            android.net.Uri r1 = r0.f8485b
            if (r1 == 0) goto L10
            android.net.Uri r2 = r4.f87181n
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1c
        L10:
            byte[] r0 = r0.f8484a
            if (r0 == 0) goto L24
            byte[] r1 = r4.f87179k
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 == 0) goto L24
        L1c:
            J4.e$a r3 = r3.f8483b
            Zf.q<android.graphics.Bitmap> r3 = r3.f8486c
            r3.getClass()
            return r3
        L24:
            C3.g r0 = r3.f8482a
            Zf.q r0 = r0.a(r4)
            if (r0 != 0) goto L2e
            r3 = 0
            return r3
        L2e:
            J4.e$a r1 = new J4.e$a
            r1.<init>(r4, r0)
            r3.f8483b = r1
            return r0
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> b(android.net.Uri r3) {
            r2 = this;
            J4.e$a r0 = r2.f8483b
            if (r0 == 0) goto L16
            android.net.Uri r0 = r0.f8485b
            if (r0 == 0) goto L16
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L16
            J4.e$a r2 = r2.f8483b
            Zf.q<android.graphics.Bitmap> r2 = r2.f8486c
            r2.getClass()
            return r2
        L16:
            C3.g r0 = r2.f8482a
            Zf.q r0 = r0.b(r3)
            J4.e$a r1 = new J4.e$a
            r1.<init>(r3, r0)
            r2.f8483b = r1
            return r0
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> c(byte[] r3) {
            r2 = this;
            J4.e$a r0 = r2.f8483b
            if (r0 == 0) goto L16
            byte[] r0 = r0.f8484a
            if (r0 == 0) goto L16
            boolean r0 = java.util.Arrays.equals(r0, r3)
            if (r0 == 0) goto L16
            J4.e$a r2 = r2.f8483b
            Zf.q<android.graphics.Bitmap> r2 = r2.f8486c
            r2.getClass()
            return r2
        L16:
            C3.g r0 = r2.f8482a
            Zf.q r0 = r0.c(r3)
            J4.e$a r1 = new J4.e$a
            r1.<init>(r3, r0)
            r2.f8483b = r1
            return r0
    }
}
