package Eh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<Eh.b> implements Ah.b {
    private static final /* synthetic */ Eh.b[] $VALUES = null;
    public static final Eh.b DISPOSED = null;

    static {
            Eh.b r0 = new Eh.b
            java.lang.String r1 = "DISPOSED"
            r2 = 0
            r0.<init>(r1, r2)
            Eh.b.DISPOSED = r0
            Eh.b[] r0 = new Eh.b[]{r0}
            Eh.b.$VALUES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static void a(java.util.concurrent.atomic.AtomicReference r2) {
            java.lang.Object r0 = r2.get()
            Ah.b r0 = (Ah.b) r0
            Eh.b r1 = Eh.b.DISPOSED
            if (r0 == r1) goto L17
            java.lang.Object r2 = r2.getAndSet(r1)
            Ah.b r2 = (Ah.b) r2
            if (r2 == r1) goto L17
            if (r2 == 0) goto L17
            r2.dispose()
        L17:
            return
    }

    public static boolean g(Ah.b r1) {
            Eh.b r0 = Eh.b.DISPOSED
            if (r1 != r0) goto L6
            r1 = 1
            return r1
        L6:
            r1 = 0
            return r1
    }

    public static boolean n(java.util.concurrent.atomic.AtomicReference<Ah.b> r2, Ah.b r3) {
        L0:
            java.lang.Object r0 = r2.get()
            Ah.b r0 = (Ah.b) r0
            Eh.b r1 = Eh.b.DISPOSED
            if (r0 != r1) goto L11
            if (r3 == 0) goto Lf
            r3.dispose()
        Lf:
            r2 = 0
            return r2
        L11:
            boolean r1 = r2.compareAndSet(r0, r3)
            if (r1 == 0) goto L19
            r2 = 1
            return r2
        L19:
            java.lang.Object r1 = r2.get()
            if (r1 == r0) goto L11
            goto L0
    }

    public static boolean o(java.util.concurrent.atomic.AtomicReference<Ah.b> r1, Ah.b r2) {
            java.lang.String r0 = "d is null"
            java.util.Objects.requireNonNull(r2, r0)
        L5:
            r0 = 0
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 == 0) goto Le
            r1 = 1
            return r1
        Le:
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L5
            r2.dispose()
            java.lang.Object r1 = r1.get()
            Eh.b r2 = Eh.b.DISPOSED
            if (r1 == r2) goto L29
            Bh.e r1 = new Bh.e
            java.lang.String r2 = "Disposable already set!"
            r1.<init>(r2)
            Vh.a.a(r1)
        L29:
            r1 = 0
            return r1
    }

    public static boolean p(Ah.b r1, Ah.b r2) {
            r0 = 0
            if (r2 != 0) goto Le
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "next is null"
            r1.<init>(r2)
            Vh.a.a(r1)
            return r0
        Le:
            if (r1 == 0) goto L1e
            r2.dispose()
            Bh.e r1 = new Bh.e
            java.lang.String r2 = "Disposable already set!"
            r1.<init>(r2)
            Vh.a.a(r1)
            return r0
        L1e:
            r1 = 1
            return r1
    }

    public static Eh.b valueOf(java.lang.String r1) {
            java.lang.Class<Eh.b> r0 = Eh.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Eh.b r1 = (Eh.b) r1
            return r1
    }

    public static Eh.b[] values() {
            Eh.b[] r0 = Eh.b.$VALUES
            java.lang.Object r0 = r0.clone()
            Eh.b[] r0 = (Eh.b[]) r0
            return r0
    }

    @Override // Ah.b
    public final void dispose() {
            r0 = this;
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }
}
