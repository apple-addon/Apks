package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K implements java.lang.Iterable<java.lang.Byte>, java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Je.J f9339b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9340a;

    static {
            Je.J r0 = new Je.J
            byte[] r1 = Je.M.f9343a
            r0.<init>(r1)
            Je.K.f9339b = r0
            int r0 = Je.F.f9332a
            return
    }

    public K() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f9340a = r0
            return
    }

    public static int r(int r3, int r4, int r5) {
            r0 = r3 | r4
            int r1 = r4 - r3
            r0 = r0 | r1
            int r2 = r5 - r4
            r0 = r0 | r2
            if (r0 >= 0) goto L38
            if (r3 < 0) goto L2a
            if (r4 >= r3) goto L1c
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Beginning index larger than ending index: "
            java.lang.String r1 = ", "
            java.lang.String r3 = J3.r.d(r3, r4, r0, r1)
            r5.<init>(r3)
            throw r5
        L1c:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "End index: "
            java.lang.String r1 = " >= "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r3.<init>(r4)
            throw r3
        L2a:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "Beginning index: "
            java.lang.String r0 = " < 0"
            java.lang.String r3 = J3.C1358q.d(r3, r5, r0)
            r4.<init>(r3)
            throw r4
        L38:
            return r1
    }

    public static Je.J s(int r3, byte[] r4) {
            int r0 = r4.length
            r1 = 0
            r(r1, r3, r0)
            Je.J r0 = new Je.J
            byte[] r2 = new byte[r3]
            java.lang.System.arraycopy(r4, r1, r2, r1, r3)
            r0.<init>(r2)
            return r0
    }

    public abstract byte d(int r1);

    public abstract byte e(int r1);

    public abstract int f();

    public abstract void g(int r1, byte[] r2);

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f9340a
            if (r0 != 0) goto L11
            int r0 = r1.f()
            int r0 = r1.n(r0, r0)
            if (r0 != 0) goto Lf
            r0 = 1
        Lf:
            r1.f9340a = r0
        L11:
            return r0
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Iterator<java.lang.Byte> iterator() {
            r1 = this;
            Je.G r0 = new Je.G
            r0.<init>(r1)
            return r0
    }

    public abstract int n(int r1, int r2);

    public abstract Je.J q();

    public final java.lang.String toString() {
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            int r0 = java.lang.System.identityHashCode(r5)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            int r1 = r5.f()
            int r2 = r5.f()
            r3 = 50
            if (r2 > r3) goto L1b
            java.lang.String r5 = Ei.k0.l(r5)
            goto L29
        L1b:
            Je.J r5 = r5.q()
            java.lang.String r5 = Ei.k0.l(r5)
            java.lang.String r2 = "..."
            java.lang.String r5 = r5.concat(r2)
        L29:
            java.lang.String r2 = "<ByteString@"
            java.lang.String r3 = " size="
            java.lang.String r4 = " contents=\""
            java.lang.StringBuilder r0 = J3.G.c(r2, r1, r0, r3, r4)
            java.lang.String r1 = "\">"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }

    public final byte[] u() {
            r2 = this;
            int r0 = r2.f()
            if (r0 != 0) goto L9
            byte[] r2 = Je.M.f9343a
            return r2
        L9:
            byte[] r1 = new byte[r0]
            r2.g(r0, r1)
            return r1
    }
}
