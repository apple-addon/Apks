package Re;

/* JADX INFO: renamed from: Re.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2007y1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Re.C2007y1 f18228c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.EnumMap<Re.C2007y1.a, Re.A1> f18229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18230b;

    /* JADX INFO: renamed from: Re.y1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Re.C2007y1.a> {
        public static final Re.C2007y1.a zza = null;
        public static final Re.C2007y1.a zzb = null;
        public static final Re.C2007y1.a zzc = null;
        public static final Re.C2007y1.a zzd = null;
        private static final /* synthetic */ Re.C2007y1.a[] zzf = null;
        public final java.lang.String zze;

        static {
                Re.y1$a r0 = new Re.y1$a
                java.lang.String r1 = "ad_storage"
                java.lang.String r2 = "AD_STORAGE"
                r3 = 0
                r0.<init>(r2, r3, r1)
                Re.C2007y1.a.zza = r0
                Re.y1$a r1 = new Re.y1$a
                java.lang.String r2 = "analytics_storage"
                java.lang.String r3 = "ANALYTICS_STORAGE"
                r4 = 1
                r1.<init>(r3, r4, r2)
                Re.C2007y1.a.zzb = r1
                Re.y1$a r2 = new Re.y1$a
                java.lang.String r3 = "ad_user_data"
                java.lang.String r4 = "AD_USER_DATA"
                r5 = 2
                r2.<init>(r4, r5, r3)
                Re.C2007y1.a.zzc = r2
                Re.y1$a r3 = new Re.y1$a
                java.lang.String r4 = "ad_personalization"
                java.lang.String r5 = "AD_PERSONALIZATION"
                r6 = 3
                r3.<init>(r5, r6, r4)
                Re.C2007y1.a.zzd = r3
                Re.y1$a[] r0 = new Re.C2007y1.a[]{r0, r1, r2, r3}
                Re.C2007y1.a.zzf = r0
                return
        }

        public a(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zze = r3
                return
        }

        public static Re.C2007y1.a[] values() {
                Re.y1$a[] r0 = Re.C2007y1.a.zzf
                java.lang.Object r0 = r0.clone()
                Re.y1$a[] r0 = (Re.C2007y1.a[]) r0
                return r0
        }
    }

    static {
            Re.y1 r0 = new Re.y1
            r1 = 100
            r0.<init>(r1)
            Re.C2007y1.f18228c = r0
            return
    }

    public C2007y1(int r4) {
            r3 = this;
            r3.<init>()
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            r3.f18229a = r0
            Re.y1$a r1 = Re.C2007y1.a.zza
            Re.A1 r2 = Re.A1.zza
            r0.put(r1, r2)
            Re.y1$a r1 = Re.C2007y1.a.zzb
            r0.put(r1, r2)
            r3.f18230b = r4
            return
    }

    public C2007y1(java.util.EnumMap<Re.C2007y1.a, Re.A1> r3, int r4) {
            r2 = this;
            r2.<init>()
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            r2.f18229a = r0
            r0.putAll(r3)
            r2.f18230b = r4
            return
    }

    public static char a(Re.A1 r1) {
            if (r1 == 0) goto L19
            int r1 = r1.ordinal()
            r0 = 1
            if (r1 == r0) goto L16
            r0 = 2
            if (r1 == r0) goto L13
            r0 = 3
            if (r1 == r0) goto L10
            goto L19
        L10:
            r1 = 49
            return r1
        L13:
            r1 = 48
            return r1
        L16:
            r1 = 43
            return r1
        L19:
            r1 = 45
            return r1
    }

    public static Re.C2007y1 b(int r6, android.os.Bundle r7) {
            if (r7 != 0) goto L8
            Re.y1 r7 = new Re.y1
            r7.<init>(r6)
            return r7
        L8:
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = Re.EnumC2012z1.e(r1)
            int r2 = r1.length
            r3 = 0
        L17:
            if (r3 >= r2) goto L2b
            r4 = r1[r3]
            java.lang.String r5 = r4.zze
            java.lang.String r5 = r7.getString(r5)
            Re.A1 r5 = f(r5)
            r0.put(r4, r5)
            int r3 = r3 + 1
            goto L17
        L2b:
            Re.y1 r7 = new Re.y1
            r7.<init>(r0, r6)
            return r7
    }

    public static Re.C2007y1 c(int r6, java.lang.String r7) {
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            if (r7 != 0) goto Lb
            java.lang.String r7 = ""
        Lb:
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = r1.a()
            r2 = 0
        L12:
            int r3 = r1.length
            if (r2 >= r3) goto L33
            r3 = r1[r2]
            int r4 = r2 + 2
            int r5 = r7.length()
            if (r4 >= r5) goto L2b
            char r4 = r7.charAt(r4)
            Re.A1 r4 = e(r4)
            r0.put(r3, r4)
            goto L30
        L2b:
            Re.A1 r4 = Re.A1.zza
            r0.put(r3, r4)
        L30:
            int r2 = r2 + 1
            goto L12
        L33:
            Re.y1 r7 = new Re.y1
            r7.<init>(r0, r6)
            return r7
    }

    public static Re.A1 e(char r1) {
            r0 = 43
            if (r1 == r0) goto L15
            r0 = 48
            if (r1 == r0) goto L12
            r0 = 49
            if (r1 == r0) goto Lf
            Re.A1 r1 = Re.A1.zza
            return r1
        Lf:
            Re.A1 r1 = Re.A1.zzd
            return r1
        L12:
            Re.A1 r1 = Re.A1.zzc
            return r1
        L15:
            Re.A1 r1 = Re.A1.zzb
            return r1
    }

    public static Re.A1 f(java.lang.String r1) {
            if (r1 != 0) goto L5
            Re.A1 r1 = Re.A1.zza
            return r1
        L5:
            java.lang.String r0 = "granted"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            Re.A1 r1 = Re.A1.zzd
            return r1
        L10:
            java.lang.String r0 = "denied"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L1b
            Re.A1 r1 = Re.A1.zzc
            return r1
        L1b:
            Re.A1 r1 = Re.A1.zza
            return r1
    }

    public static java.lang.String g(int r1) {
            r0 = -30
            if (r1 == r0) goto L2f
            r0 = -20
            if (r1 == r0) goto L2c
            r0 = -10
            if (r1 == r0) goto L29
            if (r1 == 0) goto L26
            r0 = 30
            if (r1 == r0) goto L23
            r0 = 90
            if (r1 == r0) goto L20
            r0 = 100
            if (r1 == r0) goto L1d
            java.lang.String r1 = "OTHER"
            return r1
        L1d:
            java.lang.String r1 = "UNKNOWN"
            return r1
        L20:
            java.lang.String r1 = "REMOTE_CONFIG"
            return r1
        L23:
            java.lang.String r1 = "1P_INIT"
            return r1
        L26:
            java.lang.String r1 = "1P_API"
            return r1
        L29:
            java.lang.String r1 = "MANIFEST"
            return r1
        L2c:
            java.lang.String r1 = "API"
            return r1
        L2f:
            java.lang.String r1 = "TCF"
            return r1
    }

    public static boolean h(int r2, int r3) {
            r0 = -30
            r1 = -20
            if (r2 != r1) goto L8
            if (r3 == r0) goto L12
        L8:
            if (r2 != r0) goto Ld
            if (r3 != r1) goto Ld
            goto L12
        Ld:
            if (r2 != r3) goto L10
            goto L12
        L10:
            if (r2 >= r3) goto L14
        L12:
            r2 = 1
            return r2
        L14:
            r2 = 0
            return r2
    }

    public final Re.C2007y1 d(Re.C2007y1 r9) {
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = Re.EnumC2012z1.e(r1)
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4d
            r4 = r1[r3]
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r8.f18229a
            java.lang.Object r5 = r5.get(r4)
            Re.A1 r5 = (Re.A1) r5
            java.util.EnumMap<Re.y1$a, Re.A1> r6 = r9.f18229a
            java.lang.Object r6 = r6.get(r4)
            Re.A1 r6 = (Re.A1) r6
            if (r5 != 0) goto L26
            goto L35
        L26:
            if (r6 != 0) goto L29
            goto L45
        L29:
            Re.A1 r7 = Re.A1.zza
            if (r5 != r7) goto L2e
            goto L35
        L2e:
            if (r6 != r7) goto L31
            goto L45
        L31:
            Re.A1 r7 = Re.A1.zzb
            if (r5 != r7) goto L37
        L35:
            r5 = r6
            goto L45
        L37:
            if (r6 != r7) goto L3a
            goto L45
        L3a:
            Re.A1 r7 = Re.A1.zzc
            if (r5 == r7) goto L44
            if (r6 != r7) goto L41
            goto L44
        L41:
            Re.A1 r5 = Re.A1.zzd
            goto L45
        L44:
            r5 = r7
        L45:
            if (r5 == 0) goto L4a
            r0.put(r4, r5)
        L4a:
            int r3 = r3 + 1
            goto Lf
        L4d:
            Re.y1 r8 = new Re.y1
            r9 = 100
            r8.<init>(r0, r9)
            return r8
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r8 instanceof Re.C2007y1
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Re.y1 r8 = (Re.C2007y1) r8
            Re.z1 r0 = Re.EnumC2012z1.zza
            Re.y1$a[] r0 = Re.EnumC2012z1.e(r0)
            int r2 = r0.length
            r3 = r1
        L10:
            if (r3 >= r2) goto L26
            r4 = r0[r3]
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r7.f18229a
            java.lang.Object r5 = r5.get(r4)
            java.util.EnumMap<Re.y1$a, Re.A1> r6 = r8.f18229a
            java.lang.Object r4 = r6.get(r4)
            if (r5 == r4) goto L23
            return r1
        L23:
            int r3 = r3 + 1
            goto L10
        L26:
            int r7 = r7.f18230b
            int r8 = r8.f18230b
            if (r7 != r8) goto L2e
            r7 = 1
            return r7
        L2e:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f18230b
            int r0 = r0 * 17
            java.util.EnumMap<Re.y1$a, Re.A1> r2 = r2.f18229a
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r2.next()
            Re.A1 r1 = (Re.A1) r1
            int r0 = r0 * 31
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            goto Le
        L22:
            return r0
    }

    public final boolean i(Re.C2007y1.a r1) {
            r0 = this;
            java.util.EnumMap<Re.y1$a, Re.A1> r0 = r0.f18229a
            java.lang.Object r0 = r0.get(r1)
            Re.A1 r0 = (Re.A1) r0
            Re.A1 r1 = Re.A1.zzc
            if (r0 != r1) goto Le
            r0 = 0
            return r0
        Le:
            r0 = 1
            return r0
    }

    public final Re.C2007y1 j(Re.C2007y1 r8) {
            r7 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = Re.EnumC2012z1.e(r1)
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L2f
            r4 = r1[r3]
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r7.f18229a
            java.lang.Object r5 = r5.get(r4)
            Re.A1 r5 = (Re.A1) r5
            Re.A1 r6 = Re.A1.zza
            if (r5 != r6) goto L27
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r8.f18229a
            java.lang.Object r5 = r5.get(r4)
            Re.A1 r5 = (Re.A1) r5
        L27:
            if (r5 == 0) goto L2c
            r0.put(r4, r5)
        L2c:
            int r3 = r3 + 1
            goto Lf
        L2f:
            Re.y1 r8 = new Re.y1
            int r7 = r7.f18230b
            r8.<init>(r0, r7)
            return r8
    }

    public final java.lang.String k() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "G1"
            r0.<init>(r1)
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = r1.a()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L3a
            r4 = r1[r3]
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r7.f18229a
            java.lang.Object r4 = r5.get(r4)
            Re.A1 r4 = (Re.A1) r4
            r5 = 45
            if (r4 == 0) goto L34
            int r4 = r4.ordinal()
            if (r4 == 0) goto L34
            r6 = 1
            if (r4 == r6) goto L32
            r6 = 2
            if (r4 == r6) goto L2f
            r6 = 3
            if (r4 == r6) goto L32
            goto L34
        L2f:
            r5 = 48
            goto L34
        L32:
            r5 = 49
        L34:
            r0.append(r5)
            int r3 = r3 + 1
            goto Lf
        L3a:
            java.lang.String r7 = r0.toString()
            return r7
    }

    public final java.lang.String l() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "G1"
            r0.<init>(r1)
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = r1.a()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L25
            r4 = r1[r3]
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r6.f18229a
            java.lang.Object r4 = r5.get(r4)
            Re.A1 r4 = (Re.A1) r4
            char r4 = a(r4)
            r0.append(r4)
            int r3 = r3 + 1
            goto Lf
        L25:
            java.lang.String r6 = r0.toString()
            return r6
    }

    public final boolean m() {
            r1 = this;
            Re.y1$a r0 = Re.C2007y1.a.zzb
            boolean r1 = r1.i(r0)
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "source="
            r0.<init>(r1)
            int r1 = r6.f18230b
            java.lang.String r1 = g(r1)
            r0.append(r1)
            Re.z1 r1 = Re.EnumC2012z1.zza
            Re.y1$a[] r1 = Re.EnumC2012z1.e(r1)
            int r2 = r1.length
            r3 = 0
        L18:
            if (r3 >= r2) goto L3d
            r4 = r1[r3]
            java.lang.String r5 = ","
            r0.append(r5)
            java.lang.String r5 = r4.zze
            r0.append(r5)
            java.lang.String r5 = "="
            r0.append(r5)
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r6.f18229a
            java.lang.Object r4 = r5.get(r4)
            Re.A1 r4 = (Re.A1) r4
            if (r4 != 0) goto L37
            Re.A1 r4 = Re.A1.zza
        L37:
            r0.append(r4)
            int r3 = r3 + 1
            goto L18
        L3d:
            java.lang.String r6 = r0.toString()
            return r6
    }
}
