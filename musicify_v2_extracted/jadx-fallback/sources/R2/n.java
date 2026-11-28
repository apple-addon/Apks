package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.ThreadLocal<S2.a> f16473d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R2.l f16475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f16476c;

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            R2.n.f16473d = r0
            return
    }

    public n(R2.l r2, int r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f16476c = r0
            r1.f16475b = r2
            r1.f16474a = r3
            return
    }

    public final int a(int r3) {
            r2 = this;
            S2.a r2 = r2.b()
            r0 = 16
            int r0 = r2.a(r0)
            if (r0 == 0) goto L20
            java.nio.ByteBuffer r1 = r2.f19099b
            int r2 = r2.f19098a
            int r0 = r0 + r2
            int r2 = r1.getInt(r0)
            int r2 = r2 + r0
            int r2 = r2 + 4
            int r3 = r3 * 4
            int r3 = r3 + r2
            int r2 = r1.getInt(r3)
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final S2.a b() {
            r4 = this;
            java.lang.ThreadLocal<S2.a> r0 = R2.n.f16473d
            java.lang.Object r1 = r0.get()
            S2.a r1 = (S2.a) r1
            if (r1 != 0) goto L12
            S2.a r1 = new S2.a
            r1.<init>()
            r0.set(r1)
        L12:
            R2.l r0 = r4.f16475b
            S2.b r0 = r0.f16463a
            r2 = 6
            int r2 = r0.a(r2)
            if (r2 == 0) goto L54
            int r3 = r0.f19098a
            int r2 = r2 + r3
            java.nio.ByteBuffer r3 = r0.f19099b
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            int r3 = r3 + 4
            int r4 = r4.f16474a
            int r4 = r4 * 4
            int r4 = r4 + r3
            java.nio.ByteBuffer r2 = r0.f19099b
            int r2 = r2.getInt(r4)
            int r2 = r2 + r4
            java.nio.ByteBuffer r4 = r0.f19099b
            r1.f19099b = r4
            if (r4 == 0) goto L4d
            r1.f19098a = r2
            int r4 = r4.getInt(r2)
            int r2 = r2 - r4
            r1.f19100c = r2
            java.nio.ByteBuffer r4 = r1.f19099b
            short r4 = r4.getShort(r2)
            r1.f19101d = r4
            return r1
        L4d:
            r4 = 0
            r1.f19098a = r4
            r1.f19100c = r4
            r1.f19101d = r4
        L54:
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = ", id:"
            r0.append(r1)
            S2.a r1 = r5.b()
            r2 = 4
            int r2 = r1.a(r2)
            r3 = 0
            if (r2 == 0) goto L27
            java.nio.ByteBuffer r4 = r1.f19099b
            int r1 = r1.f19098a
            int r2 = r2 + r1
            int r1 = r4.getInt(r2)
            goto L28
        L27:
            r1 = r3
        L28:
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = ", codepoints:"
            r0.append(r1)
            S2.a r1 = r5.b()
            r2 = 16
            int r2 = r1.a(r2)
            if (r2 == 0) goto L51
            int r4 = r1.f19098a
            int r2 = r2 + r4
            java.nio.ByteBuffer r4 = r1.f19099b
            int r4 = r4.getInt(r2)
            int r4 = r4 + r2
            java.nio.ByteBuffer r1 = r1.f19099b
            int r1 = r1.getInt(r4)
            goto L52
        L51:
            r1 = r3
        L52:
            if (r3 >= r1) goto L67
            int r2 = r5.a(r3)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            java.lang.String r2 = " "
            r0.append(r2)
            int r3 = r3 + 1
            goto L52
        L67:
            java.lang.String r5 = r0.toString()
            return r5
    }
}
