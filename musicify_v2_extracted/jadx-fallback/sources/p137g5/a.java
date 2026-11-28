package p137g5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p295o5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p316p5.b f58609a;

    public a(p316p5.b r2) {
            r1 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f58609a = r2
            return
    }

    @Override // p295o5.a
    public final /* bridge */ /* synthetic */ p295o5.c J0(java.lang.String r1) {
            r0 = this;
            g5.e r0 = r0.a(r1)
            return r0
    }

    public final p137g5.e a(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.l.g(r5, r0)
            p5.b r4 = r4.f58609a
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.CharSequence r0 = Gj.A.k0(r5)
            java.lang.String r0 = r0.toString()
            int r1 = r0.length()
            r2 = 3
            if (r1 >= r2) goto L1c
            goto L79
        L1c:
            r1 = 0
            java.lang.String r0 = r0.substring(r1, r2)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r2)
            java.lang.String r2 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            int r2 = r0.hashCode()
            r3 = 79487(0x1367f, float:1.11385E-40)
            if (r2 == r3) goto L57
            r3 = 81978(0x1403a, float:1.14876E-40)
            if (r2 == r3) goto L4e
            r3 = 85954(0x14fc2, float:1.20447E-40)
            if (r2 == r3) goto L45
            goto L79
        L45:
            java.lang.String r2 = "WIT"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5f
            goto L79
        L4e:
            java.lang.String r2 = "SEL"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5f
            goto L79
        L57:
            java.lang.String r2 = "PRA"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L79
        L5f:
            g5.e$a r0 = new g5.e$a
            r0.<init>(r4, r5)
            int[] r4 = new int[r1]
            r0.f58622d = r4
            long[] r4 = new long[r1]
            r0.f58623e = r4
            double[] r4 = new double[r1]
            r0.f58624f = r4
            java.lang.String[] r4 = new java.lang.String[r1]
            r0.f58625g = r4
            byte[][] r4 = new byte[r1][]
            r0.f58626h = r4
            return r0
        L79:
            g5.e$b r0 = new g5.e$b
            r0.<init>(r4, r5)
            return r0
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            p5.b r0 = r0.f58609a
            r0.close()
            return
    }
}
