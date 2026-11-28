package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oj.e f59564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.C f59565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f59566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.C f59567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m6.b.a f59568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p198j6.c f59569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Bitmap.Config f59570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p178i6.b f59572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p178i6.b f59573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p178i6.b f59574k;

    public c() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public c(int r6) {
            r5 = this;
            Xj.c r6 = Nj.Y.f13596a
            Oj.e r6 = Uj.q.f22955a
            Oj.e r6 = r6.z0()
            Xj.b r0 = Xj.b.f26480b
            m6.b$a r1 = m6.c.a.f65111a
            j6.c r2 = p198j6.c.AUTOMATIC
            android.graphics.Bitmap$Config r3 = p276n6.g.f65742b
            i6.b r4 = p178i6.b.ENABLED
            r5.<init>()
            r5.f59564a = r6
            r5.f59565b = r0
            r5.f59566c = r0
            r5.f59567d = r0
            r5.f59568e = r1
            r5.f59569f = r2
            r5.f59570g = r3
            r6 = 1
            r5.f59571h = r6
            r5.f59572i = r4
            r5.f59573j = r4
            r5.f59574k = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L5f
        L3:
            boolean r0 = r3 instanceof p178i6.c
            if (r0 == 0) goto L61
            i6.c r3 = (p178i6.c) r3
            Oj.e r0 = r3.f59564a
            Oj.e r1 = r2.f59564a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L61
            Nj.C r0 = r2.f59565b
            Nj.C r1 = r3.f59565b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L61
            Nj.C r0 = r2.f59566c
            Nj.C r1 = r3.f59566c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L61
            Nj.C r0 = r2.f59567d
            Nj.C r1 = r3.f59567d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L61
            m6.b$a r0 = r2.f59568e
            m6.b$a r1 = r3.f59568e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L61
            j6.c r0 = r2.f59569f
            j6.c r1 = r3.f59569f
            if (r0 != r1) goto L61
            android.graphics.Bitmap$Config r0 = r2.f59570g
            android.graphics.Bitmap$Config r1 = r3.f59570g
            if (r0 != r1) goto L61
            boolean r0 = r2.f59571h
            boolean r1 = r3.f59571h
            if (r0 != r1) goto L61
            i6.b r0 = r2.f59572i
            i6.b r1 = r3.f59572i
            if (r0 != r1) goto L61
            i6.b r0 = r2.f59573j
            i6.b r1 = r3.f59573j
            if (r0 != r1) goto L61
            i6.b r2 = r2.f59574k
            i6.b r3 = r3.f59574k
            if (r2 != r3) goto L61
        L5f:
            r2 = 1
            return r2
        L61:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            Oj.e r0 = r4.f59564a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            Nj.C r2 = r4.f59565b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            Nj.C r0 = r4.f59566c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            Nj.C r2 = r4.f59567d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            m6.b$a r0 = r4.f59568e
            r0.getClass()
            java.lang.Class<m6.b$a> r0 = m6.b.a.class
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            j6.c r2 = r4.f59569f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            android.graphics.Bitmap$Config r0 = r4.f59570g
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.f59571h
            int r0 = F9.j.b(r0, r1, r2)
            r2 = 0
            r3 = 923521(0xe1781, float:1.294129E-39)
            int r0 = F9.j.b(r0, r3, r2)
            i6.b r2 = r4.f59572i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            i6.b r0 = r4.f59573j
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            i6.b r4 = r4.f59574k
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }
}
