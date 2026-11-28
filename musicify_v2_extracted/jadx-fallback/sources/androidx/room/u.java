package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends androidx.room.AbstractC2967a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.room.C2969c f33804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.room.x f33805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<androidx.room.w.b> f33806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p116f5.b f33807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p316p5.b f33808g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.x {
        @Override // androidx.room.x
        public final void createAllTables(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.room.x
        public final void dropAllTables(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.room.x
        public final void onCreate(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.room.x
        public final void onOpen(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.room.x
        public final void onPostMigrate(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.room.x
        public final void onPreMigrate(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.room.x
        public final androidx.room.x.a onValidateSchema(p295o5.a r1) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "NOP delegate should never be called"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends p5.c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.u f33809b;

        public b(androidx.room.u r1, int r2) {
                r0 = this;
                r0.f33809b = r1
                r0.<init>(r2)
                return
        }

        @Override // p5.c.a
        public final void b(p335q5.d r2) {
                r1 = this;
                g5.a r0 = new g5.a
                r0.<init>(r2)
                androidx.room.u r1 = r1.f33809b
                r1.f(r0)
                return
        }

        @Override // p5.c.a
        public final void c(p335q5.d r1, int r2, int r3) {
                r0 = this;
                r0.e(r1, r2, r3)
                return
        }

        @Override // p5.c.a
        public final void d(p335q5.d r2) {
                r1 = this;
                g5.a r0 = new g5.a
                r0.<init>(r2)
                androidx.room.u r1 = r1.f33809b
                r1.h(r0)
                r1.f33808g = r2
                return
        }

        @Override // p5.c.a
        public final void e(p335q5.d r2, int r3, int r4) {
                r1 = this;
                g5.a r0 = new g5.a
                r0.<init>(r2)
                androidx.room.u r1 = r1.f33809b
                r1.g(r0, r3, r4)
                return
        }
    }

    public u(androidx.room.C2969c r28, Y9.i r29) {
            r27 = this;
            r0 = r27
            r1 = r28
            r0.<init>()
            r0.f33804c = r1
            androidx.room.u$a r2 = new androidx.room.u$a
            r3 = -1
            java.lang.String r4 = ""
            r2.<init>(r3, r4, r4)
            r0.f33805d = r2
            bi.x r2 = p042bi.x.f36258a
            java.util.List<androidx.room.w$b> r3 = r1.f33729e
            if (r3 != 0) goto L1b
            r4 = r2
            goto L1c
        L1b:
            r4 = r3
        L1c:
            r0.f33806e = r4
            M0.s r4 = new M0.s
            r5 = 2
            r4.<init>(r0, r5)
            if (r3 != 0) goto L27
            goto L28
        L27:
            r2 = r3
        L28:
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.room.v r3 = new androidx.room.v
            r3.<init>(r4)
            java.util.ArrayList r10 = p042bi.v.v0(r3, r2)
            java.lang.String r2 = "context"
            android.content.Context r6 = r1.f33725a
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "migrationContainer"
            androidx.room.w$e r9 = r1.f33728d
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "journalMode"
            androidx.room.w$d r12 = r1.f33731g
            kotlin.jvm.internal.l.g(r12, r2)
            java.lang.String r2 = "queryExecutor"
            java.util.concurrent.Executor r13 = r1.f33732h
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "transactionExecutor"
            java.util.concurrent.Executor r14 = r1.f33733i
            kotlin.jvm.internal.l.g(r14, r2)
            java.lang.String r2 = "typeConverters"
            java.util.List<java.lang.Object> r3 = r1.f33740q
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "autoMigrationSpecs"
            java.util.List<java.lang.Object> r4 = r1.f33741r
            kotlin.jvm.internal.l.g(r4, r2)
            androidx.room.c r5 = new androidx.room.c
            java.util.concurrent.Callable<java.io.InputStream> r2 = r1.f33739p
            boolean r7 = r1.f33742s
            r24 = r7
            java.lang.String r7 = r1.f33726b
            p5.c$c r8 = r1.f33727c
            boolean r11 = r1.f33730f
            android.content.Intent r15 = r1.f33734j
            r21 = r2
            boolean r2 = r1.f33735k
            r16 = r2
            boolean r2 = r1.l
            r17 = r2
            java.util.Set<java.lang.Integer> r2 = r1.f33736m
            r18 = r2
            java.lang.String r2 = r1.f33737n
            r19 = r2
            java.io.File r2 = r1.f33738o
            r20 = r2
            o5.b r2 = r1.f33743t
            ei.e r1 = r1.f33744u
            r26 = r1
            r25 = r2
            r22 = r3
            r23 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            g5.b r1 = new g5.b
            Dg.a r2 = new Dg.a
            r3 = r29
            java.lang.Object r3 = r3.f26887b
            androidx.room.w r3 = (androidx.room.w) r3
            p5.c r3 = androidx.room.w.a(r3, r5)
            r2.<init>(r3)
            r1.<init>(r2)
            r0.f33807f = r1
            androidx.room.w$d r1 = androidx.room.w.d.WRITE_AHEAD_LOGGING
            if (r12 != r1) goto Lb5
            r1 = 1
            goto Lb6
        Lb5:
            r1 = 0
        Lb6:
            p5.c r0 = r0.j()
            if (r0 == 0) goto Lbf
            r0.setWriteAheadLoggingEnabled(r1)
        Lbf:
            return
    }

    public u(androidx.room.C2969c r10, androidx.room.x r11) {
            r9 = this;
            r9.<init>()
            r9.f33804c = r10
            r9.f33805d = r11
            java.util.List<androidx.room.w$b> r0 = r10.f33729e
            if (r0 != 0) goto Ld
            bi.x r0 = p042bi.x.f36258a
        Ld:
            r9.f33806e = r0
            r0 = 1
            androidx.room.w$d r1 = r10.f33731g
            java.lang.String r4 = r10.f33726b
            o5.b r2 = r10.f33743t
            if (r2 != 0) goto L4d
            p5.c$c r8 = r10.f33727c
            if (r8 == 0) goto L45
            android.content.Context r3 = r10.f33725a
            java.lang.String r10 = "context"
            kotlin.jvm.internal.l.g(r3, r10)
            androidx.room.u$b r5 = new androidx.room.u$b
            int r10 = r11.getVersion()
            r5.<init>(r9, r10)
            p5.c$b r2 = new p5.c$b
            r7 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            g5.b r10 = new g5.b
            Dg.a r11 = new Dg.a
            p5.c r2 = r8.a(r2)
            r11.<init>(r2)
            r10.<init>(r11)
            r9.f33807f = r10
            goto Lbe
        L45:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "SQLiteManager was constructed with both null driver and open helper factory!"
            r9.<init>(r10)
            throw r9
        L4d:
            if (r4 != 0) goto L5a
            androidx.room.a$a r10 = new androidx.room.a$a
            r10.<init>(r9, r2)
            f5.d r11 = new f5.d
            r11.<init>(r10)
            goto Lbc
        L5a:
            androidx.room.a$a r10 = new androidx.room.a$a
            r10.<init>(r9, r2)
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.l.g(r1, r11)
            int[] r11 = androidx.room.AbstractC2967a.b.f33723a
            int r2 = r1.ordinal()
            r2 = r11[r2]
            r3 = 39
            r5 = 2
            if (r2 == r0) goto L90
            if (r2 != r5) goto L75
            r2 = 4
            goto L91
        L75:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Can't get max number of reader for journal mode '"
            r10.<init>(r11)
            r10.append(r1)
            r10.append(r3)
            java.lang.String r10 = r10.toString()
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L90:
            r2 = r0
        L91:
            int r6 = r1.ordinal()
            r11 = r11[r6]
            if (r11 == r0) goto Lb7
            if (r11 != r5) goto L9c
            goto Lb7
        L9c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Can't get max number of writers for journal mode '"
            r10.<init>(r11)
            r10.append(r1)
            r10.append(r3)
            java.lang.String r10 = r10.toString()
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        Lb7:
            f5.d r11 = new f5.d
            r11.<init>(r10, r4, r2)
        Lbc:
            r9.f33807f = r11
        Lbe:
            androidx.room.w$d r10 = androidx.room.w.d.WRITE_AHEAD_LOGGING
            if (r1 != r10) goto Lc3
            goto Lc4
        Lc3:
            r0 = 0
        Lc4:
            p5.c r9 = r9.j()
            if (r9 == 0) goto Lcd
            r9.setWriteAheadLoggingEnabled(r0)
        Lcd:
            return
    }

    @Override // androidx.room.AbstractC2967a
    public final java.util.List<androidx.room.w.b> c() {
            r0 = this;
            java.util.List<androidx.room.w$b> r0 = r0.f33806e
            return r0
    }

    @Override // androidx.room.AbstractC2967a
    public final androidx.room.C2969c d() {
            r0 = this;
            androidx.room.c r0 = r0.f33804c
            return r0
    }

    @Override // androidx.room.AbstractC2967a
    public final androidx.room.x e() {
            r0 = this;
            androidx.room.x r0 = r0.f33805d
            return r0
    }

    public final p316p5.c j() {
            r2 = this;
            f5.b r2 = r2.f33807f
            boolean r0 = r2 instanceof p137g5.b
            r1 = 0
            if (r0 == 0) goto La
            g5.b r2 = (p137g5.b) r2
            goto Lb
        La:
            r2 = r1
        Lb:
            if (r2 == 0) goto L16
            Dg.a r2 = r2.f58610a
            if (r2 == 0) goto L16
            java.lang.Object r2 = r2.f2865a
            p5.c r2 = (p316p5.c) r2
            return r2
        L16:
            return r1
    }
}
