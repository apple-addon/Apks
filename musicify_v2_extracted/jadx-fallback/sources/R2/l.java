package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S2.b f16463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f16464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R2.l.a f16465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Typeface f16466d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.util.SparseArray<R2.l.a> f16467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public R2.n f16468b;

        public a() {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                return
        }

        public a(int r2) {
                r1 = this;
                r1.<init>()
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>(r2)
                r1.f16467a = r0
                return
        }

        public final void a(R2.n r3, int r4, int r5) {
                r2 = this;
                int r0 = r3.a(r4)
                android.util.SparseArray<R2.l$a> r2 = r2.f16467a
                if (r2 != 0) goto La
                r0 = 0
                goto L10
            La:
                java.lang.Object r0 = r2.get(r0)
                R2.l$a r0 = (R2.l.a) r0
            L10:
                if (r0 != 0) goto L1e
                R2.l$a r0 = new R2.l$a
                r0.<init>()
                int r1 = r3.a(r4)
                r2.put(r1, r0)
            L1e:
                if (r5 <= r4) goto L26
                int r4 = r4 + 1
                r0.a(r3, r4, r5)
                return
            L26:
                r0.f16468b = r3
                return
        }
    }

    public l(android.graphics.Typeface r7, S2.b r8) {
            r6 = this;
            r6.<init>()
            r6.f16466d = r7
            r6.f16463a = r8
            R2.l$a r7 = new R2.l$a
            r0 = 1024(0x400, float:1.435E-42)
            r7.<init>(r0)
            r6.f16465c = r7
            r7 = 6
            int r0 = r8.a(r7)
            r1 = 0
            if (r0 == 0) goto L29
            int r2 = r8.f19098a
            int r0 = r0 + r2
            java.nio.ByteBuffer r2 = r8.f19099b
            int r2 = r2.getInt(r0)
            int r2 = r2 + r0
            java.nio.ByteBuffer r0 = r8.f19099b
            int r0 = r0.getInt(r2)
            goto L2a
        L29:
            r0 = r1
        L2a:
            int r0 = r0 * 2
            char[] r0 = new char[r0]
            r6.f16464b = r0
            int r7 = r8.a(r7)
            if (r7 == 0) goto L47
            int r0 = r8.f19098a
            int r7 = r7 + r0
            java.nio.ByteBuffer r0 = r8.f19099b
            int r0 = r0.getInt(r7)
            int r0 = r0 + r7
            java.nio.ByteBuffer r7 = r8.f19099b
            int r7 = r7.getInt(r0)
            goto L48
        L47:
            r7 = r1
        L48:
            r8 = r1
        L49:
            if (r8 >= r7) goto Lbb
            R2.n r0 = new R2.n
            r0.<init>(r6, r8)
            S2.a r2 = r0.b()
            r3 = 4
            int r3 = r2.a(r3)
            if (r3 == 0) goto L65
            java.nio.ByteBuffer r4 = r2.f19099b
            int r2 = r2.f19098a
            int r3 = r3 + r2
            int r2 = r4.getInt(r3)
            goto L66
        L65:
            r2 = r1
        L66:
            int r3 = r8 * 2
            char[] r4 = r6.f16464b
            java.lang.Character.toChars(r2, r4, r3)
            S2.a r2 = r0.b()
            r3 = 16
            int r4 = r2.a(r3)
            if (r4 == 0) goto L8a
            int r5 = r2.f19098a
            int r4 = r4 + r5
            java.nio.ByteBuffer r5 = r2.f19099b
            int r5 = r5.getInt(r4)
            int r5 = r5 + r4
            java.nio.ByteBuffer r2 = r2.f19099b
            int r2 = r2.getInt(r5)
            goto L8b
        L8a:
            r2 = r1
        L8b:
            r4 = 1
            if (r2 <= 0) goto L90
            r2 = r4
            goto L91
        L90:
            r2 = r1
        L91:
            java.lang.String r5 = "invalid metadata codepoint length"
            p133g1.c.d(r5, r2)
            S2.a r2 = r0.b()
            int r3 = r2.a(r3)
            if (r3 == 0) goto Lb1
            int r5 = r2.f19098a
            int r3 = r3 + r5
            java.nio.ByteBuffer r5 = r2.f19099b
            int r5 = r5.getInt(r3)
            int r5 = r5 + r3
            java.nio.ByteBuffer r2 = r2.f19099b
            int r2 = r2.getInt(r5)
            goto Lb2
        Lb1:
            r2 = r1
        Lb2:
            int r2 = r2 - r4
            R2.l$a r3 = r6.f16465c
            r3.a(r0, r1, r2)
            int r8 = r8 + 1
            goto L49
        Lbb:
            return
    }
}
