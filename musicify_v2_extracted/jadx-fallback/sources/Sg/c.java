package Sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.io.File f20643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p229kg.f f20644b;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Sg.c.a> {
        private static final /* synthetic */ Sg.c.a[] $VALUES = null;
        public static final Sg.c.a ATTEMPT_MIGRATION = null;
        public static final Sg.c.a NOT_GENERATED = null;
        public static final Sg.c.a REGISTERED = null;
        public static final Sg.c.a REGISTER_ERROR = null;
        public static final Sg.c.a UNREGISTERED = null;

        static {
                Sg.c$a r0 = new Sg.c$a
                java.lang.String r1 = "ATTEMPT_MIGRATION"
                r2 = 0
                r0.<init>(r1, r2)
                Sg.c.a.ATTEMPT_MIGRATION = r0
                Sg.c$a r1 = new Sg.c$a
                java.lang.String r2 = "NOT_GENERATED"
                r3 = 1
                r1.<init>(r2, r3)
                Sg.c.a.NOT_GENERATED = r1
                Sg.c$a r2 = new Sg.c$a
                java.lang.String r3 = "UNREGISTERED"
                r4 = 2
                r2.<init>(r3, r4)
                Sg.c.a.UNREGISTERED = r2
                Sg.c$a r3 = new Sg.c$a
                java.lang.String r4 = "REGISTERED"
                r5 = 3
                r3.<init>(r4, r5)
                Sg.c.a.REGISTERED = r3
                Sg.c$a r4 = new Sg.c$a
                java.lang.String r5 = "REGISTER_ERROR"
                r6 = 4
                r4.<init>(r5, r6)
                Sg.c.a.REGISTER_ERROR = r4
                Sg.c$a[] r0 = new Sg.c.a[]{r0, r1, r2, r3, r4}
                Sg.c.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Sg.c.a valueOf(java.lang.String r1) {
                java.lang.Class<Sg.c$a> r0 = Sg.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Sg.c$a r1 = (Sg.c.a) r1
                return r1
        }

        public static Sg.c.a[] values() {
                Sg.c$a[] r0 = Sg.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Sg.c$a[] r0 = (Sg.c.a[]) r0
                return r0
        }
    }

    public c(p229kg.f r1) {
            r0 = this;
            r0.<init>()
            r0.f20644b = r1
            return
    }

    public final java.io.File a() {
            r4 = this;
            java.lang.String r0 = "PersistedInstallation."
            java.io.File r1 = r4.f20643a
            if (r1 != 0) goto L3b
            monitor-enter(r4)
            java.io.File r1 = r4.f20643a     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L37
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L35
            kg.f r2 = r4.f20644b     // Catch: java.lang.Throwable -> L35
            r2.a()     // Catch: java.lang.Throwable -> L35
            android.content.Context r2 = r2.f62893a     // Catch: java.lang.Throwable -> L35
            java.io.File r2 = r2.getFilesDir()     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L35
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L35
            kg.f r0 = r4.f20644b     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = r0.d()     // Catch: java.lang.Throwable -> L35
            r3.append(r0)     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = ".json"
            r3.append(r0)     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L35
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L35
            r4.f20643a = r1     // Catch: java.lang.Throwable -> L35
            goto L37
        L35:
            r0 = move-exception
            goto L39
        L37:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            goto L3b
        L39:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            throw r0
        L3b:
            java.io.File r4 = r4.f20643a
            return r4
    }

    public final void b(Sg.a r5) {
            r4 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L75
            r0.<init>()     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "Fid"
            java.lang.String r2 = r5.f20626b     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "Status"
            Sg.c$a r2 = r5.f20627c     // Catch: java.lang.Throwable -> L75
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "AuthToken"
            java.lang.String r2 = r5.f20628d     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "RefreshToken"
            java.lang.String r2 = r5.f20629e     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "TokenCreationEpochInSecs"
            long r2 = r5.f20631g     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "ExpiresInSecs"
            long r2 = r5.f20630f     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = "FisError"
            java.lang.String r5 = r5.f20632h     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r5)     // Catch: java.lang.Throwable -> L75
            java.lang.String r5 = "PersistedInstallation"
            java.lang.String r1 = "tmp"
            kg.f r2 = r4.f20644b     // Catch: java.lang.Throwable -> L75
            r2.a()     // Catch: java.lang.Throwable -> L75
            android.content.Context r2 = r2.f62893a     // Catch: java.lang.Throwable -> L75
            java.io.File r2 = r2.getFilesDir()     // Catch: java.lang.Throwable -> L75
            java.io.File r5 = java.io.File.createTempFile(r5, r1, r2)     // Catch: java.lang.Throwable -> L75
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L75
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L75
            java.lang.String r2 = "UTF-8"
            byte[] r0 = r0.getBytes(r2)     // Catch: java.lang.Throwable -> L75
            r1.write(r0)     // Catch: java.lang.Throwable -> L75
            r1.close()     // Catch: java.lang.Throwable -> L75
            java.io.File r4 = r4.a()     // Catch: java.lang.Throwable -> L75
            boolean r4 = r5.renameTo(r4)     // Catch: java.lang.Throwable -> L75
            if (r4 == 0) goto L6d
            goto L75
        L6d:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L75
            java.lang.String r5 = "unable to rename the tmpfile to PersistedInstallation"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L75
            throw r4     // Catch: java.lang.Throwable -> L75
        L75:
            return
    }

    public final Sg.a c() {
            r12 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r1]
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L36
            java.io.File r12 = r12.a()     // Catch: java.lang.Throwable -> L36
            r3.<init>(r12)     // Catch: java.lang.Throwable -> L36
        L12:
            r12 = 0
            int r4 = r3.read(r2, r12, r1)     // Catch: java.lang.Throwable -> L26
            if (r4 >= 0) goto L29
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L26
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L26
            r3.close()     // Catch: java.lang.Throwable -> L36 java.lang.Throwable -> L36
            goto L3b
        L26:
            r0 = move-exception
            r12 = r0
            goto L2d
        L29:
            r0.write(r2, r12, r4)     // Catch: java.lang.Throwable -> L26
            goto L12
        L2d:
            r3.close()     // Catch: java.lang.Throwable -> L31
            goto L35
        L31:
            r0 = move-exception
            r12.addSuppressed(r0)     // Catch: java.lang.Throwable -> L36 java.lang.Throwable -> L36
        L35:
            throw r12     // Catch: java.lang.Throwable -> L36 java.lang.Throwable -> L36
        L36:
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
        L3b:
            java.lang.String r0 = "Fid"
            r1 = 0
            java.lang.String r3 = r12.optString(r0, r1)
            Sg.c$a r0 = Sg.c.a.ATTEMPT_MIGRATION
            int r2 = r0.ordinal()
            java.lang.String r4 = "Status"
            int r2 = r12.optInt(r4, r2)
            java.lang.String r4 = "AuthToken"
            java.lang.String r5 = r12.optString(r4, r1)
            java.lang.String r4 = "RefreshToken"
            java.lang.String r6 = r12.optString(r4, r1)
            java.lang.String r4 = "TokenCreationEpochInSecs"
            r7 = 0
            long r9 = r12.optLong(r4, r7)
            java.lang.String r4 = "ExpiresInSecs"
            long r7 = r12.optLong(r4, r7)
            java.lang.String r4 = "FisError"
            java.lang.String r11 = r12.optString(r4, r1)
            int r12 = Sg.d.f20645a
            java.lang.String r12 = "Null registrationStatus"
            if (r0 == 0) goto L88
            Sg.c$a[] r0 = Sg.c.a.values()
            r4 = r0[r2]
            if (r4 == 0) goto L82
            Sg.a r2 = new Sg.a
            r2.<init>(r3, r4, r5, r6, r7, r9, r11)
            return r2
        L82:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r12)
            throw r0
        L88:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r12)
            throw r0
    }
}
