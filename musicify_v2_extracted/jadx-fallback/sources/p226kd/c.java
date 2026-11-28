package p226kd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends com.fasterxml.jackson.core.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p226kd.c f62828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p226kd.a f62829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p226kd.c f62830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f62831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Object f62832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62833h;

    public c(int r1, p226kd.c r2, p226kd.a r3) {
            r0 = this;
            r0.<init>()
            r0.f52475a = r1
            r0.f62828c = r2
            r0.f62829d = r3
            r1 = -1
            r0.f52476b = r1
            return
    }

    @Override // com.fasterxml.jackson.core.j
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f62831f
            return r0
    }

    public final p226kd.c c() {
            r4 = this;
            kd.c r0 = r4.f62830e
            r1 = 0
            r2 = 2
            if (r0 != 0) goto L1a
            kd.c r0 = new kd.c
            kd.a r3 = r4.f62829d
            if (r3 != 0) goto Ld
            goto L14
        Ld:
            kd.a r1 = new kd.a
            kd.b r3 = r3.f62819a
            r1.<init>(r3)
        L14:
            r0.<init>(r2, r4, r1)
            r4.f62830e = r0
            return r0
        L1a:
            r0.f52475a = r2
            r4 = -1
            r0.f52476b = r4
            r0.f62831f = r1
            r4 = 0
            r0.f62833h = r4
            r0.f62832g = r1
            kd.a r4 = r0.f62829d
            if (r4 == 0) goto L30
            r4.f62820b = r1
            r4.f62821c = r1
            r4.f62822d = r1
        L30:
            return r0
    }

    public final int d(java.lang.String r6) throws com.fasterxml.jackson.core.i {
            r5 = this;
            int r0 = r5.f52475a
            r1 = 2
            if (r0 != r1) goto L6b
            boolean r0 = r5.f62833h
            if (r0 == 0) goto La
            goto L6b
        La:
            r0 = 1
            r5.f62833h = r0
            r5.f62831f = r6
            kd.a r1 = r5.f62829d
            r2 = 0
            if (r1 == 0) goto L65
            java.lang.String r3 = r1.f62820b
            if (r3 != 0) goto L1c
            r1.f62820b = r6
        L1a:
            r3 = r2
            goto L52
        L1c:
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L24
        L22:
            r3 = r0
            goto L52
        L24:
            java.lang.String r3 = r1.f62821c
            if (r3 != 0) goto L2b
            r1.f62821c = r6
            goto L1a
        L2b:
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L32
            goto L22
        L32:
            java.util.HashSet<java.lang.String> r3 = r1.f62822d
            if (r3 != 0) goto L4b
            java.util.HashSet r3 = new java.util.HashSet
            r4 = 16
            r3.<init>(r4)
            r1.f62822d = r3
            java.lang.String r4 = r1.f62820b
            r3.add(r4)
            java.util.HashSet<java.lang.String> r3 = r1.f62822d
            java.lang.String r4 = r1.f62821c
            r3.add(r4)
        L4b:
            java.util.HashSet<java.lang.String> r3 = r1.f62822d
            boolean r3 = r3.add(r6)
            r3 = r3 ^ r0
        L52:
            if (r3 != 0) goto L55
            goto L65
        L55:
            com.fasterxml.jackson.core.e r5 = new com.fasterxml.jackson.core.e
            java.lang.String r0 = "Duplicate field '"
            java.lang.String r2 = "'"
            java.lang.String r6 = F9.j.c(r0, r6, r2)
            kd.b r0 = r1.f62819a
            r5.<init>(r0, r6)
            throw r5
        L65:
            int r5 = r5.f52476b
            if (r5 >= 0) goto L6a
            return r2
        L6a:
            return r0
        L6b:
            r5 = 4
            return r5
    }

    public final int e() {
            r4 = this;
            int r0 = r4.f52475a
            r1 = 0
            r2 = 1
            r3 = 2
            if (r0 != r3) goto L15
            boolean r0 = r4.f62833h
            if (r0 != 0) goto Ld
            r4 = 5
            return r4
        Ld:
            r4.f62833h = r1
            int r0 = r4.f52476b
            int r0 = r0 + r2
            r4.f52476b = r0
            return r3
        L15:
            if (r0 != r2) goto L21
            int r0 = r4.f52476b
            int r3 = r0 + 1
            r4.f52476b = r3
            if (r0 >= 0) goto L20
            goto L28
        L20:
            return r2
        L21:
            int r0 = r4.f52476b
            int r0 = r0 + r2
            r4.f52476b = r0
            if (r0 != 0) goto L29
        L28:
            return r1
        L29:
            r4 = 3
            return r4
    }
}
