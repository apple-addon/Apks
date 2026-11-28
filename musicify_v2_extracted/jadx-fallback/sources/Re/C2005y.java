package Re;

/* JADX INFO: renamed from: Re.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2005y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Re.C2005y f18217f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f18219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Boolean f18220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f18221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.EnumMap<Re.C2007y1.a, Re.A1> f18222e;

    static {
            Re.y r0 = new Re.y
            r1 = 0
            r2 = 100
            r0.<init>(r1, r2, r1, r1)
            Re.C2005y.f18217f = r0
            return
    }

    public C2005y(java.lang.Boolean r3, int r4, java.lang.Boolean r5, java.lang.String r6) {
            r2 = this;
            r2.<init>()
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            r2.f18222e = r0
            Re.y1$a r1 = Re.C2007y1.a.zzc
            if (r3 != 0) goto L13
            Re.A1 r3 = Re.A1.zza
            goto L1e
        L13:
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1c
            Re.A1 r3 = Re.A1.zzd
            goto L1e
        L1c:
            Re.A1 r3 = Re.A1.zzc
        L1e:
            r0.put(r1, r3)
            r2.f18218a = r4
            java.lang.String r3 = r2.e()
            r2.f18219b = r3
            r2.f18220c = r5
            r2.f18221d = r6
            return
    }

    public C2005y(java.util.EnumMap<Re.C2007y1.a, Re.A1> r3, int r4, java.lang.Boolean r5, java.lang.String r6) {
            r2 = this;
            r2.<init>()
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            r2.f18222e = r0
            r0.putAll(r3)
            r2.f18218a = r4
            java.lang.String r3 = r2.e()
            r2.f18219b = r3
            r2.f18220c = r5
            r2.f18221d = r6
            return
    }

    public static Re.C2005y a(int r7, android.os.Bundle r8) {
            r0 = 0
            if (r8 != 0) goto L9
            Re.y r8 = new Re.y
            r8.<init>(r0, r7, r0, r0)
            return r8
        L9:
            java.util.EnumMap r1 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r2 = Re.C2007y1.a.class
            r1.<init>(r2)
            Re.z1 r2 = Re.EnumC2012z1.zzb
            Re.y1$a[] r2 = r2.a()
            int r3 = r2.length
            r4 = 0
        L18:
            if (r4 >= r3) goto L2c
            r5 = r2[r4]
            java.lang.String r6 = r5.zze
            java.lang.String r6 = r8.getString(r6)
            Re.A1 r6 = Re.C2007y1.f(r6)
            r1.put(r5, r6)
            int r4 = r4 + 1
            goto L18
        L2c:
            Re.y r2 = new Re.y
            java.lang.String r3 = "is_dma_region"
            boolean r4 = r8.containsKey(r3)
            if (r4 == 0) goto L3e
            java.lang.String r0 = r8.getString(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L3e:
            java.lang.String r3 = "cps_display_str"
            java.lang.String r8 = r8.getString(r3)
            r2.<init>(r1, r7, r0, r8)
            return r2
    }

    public static Re.C2005y b(java.lang.String r9) {
            if (r9 == 0) goto L44
            int r0 = r9.length()
            if (r0 > 0) goto L9
            goto L44
        L9:
            java.lang.String r0 = ":"
            java.lang.String[] r9 = r9.split(r0)
            r0 = 0
            r1 = r9[r0]
            int r1 = java.lang.Integer.parseInt(r1)
            java.util.EnumMap r2 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r3 = Re.C2007y1.a.class
            r2.<init>(r3)
            Re.z1 r3 = Re.EnumC2012z1.zzb
            Re.y1$a[] r3 = r3.a()
            int r4 = r3.length
            r5 = 1
            r6 = r0
        L26:
            if (r6 >= r4) goto L3d
            r7 = r3[r6]
            int r8 = r5 + 1
            r5 = r9[r5]
            char r5 = r5.charAt(r0)
            Re.A1 r5 = Re.C2007y1.e(r5)
            r2.put(r7, r5)
            int r6 = r6 + 1
            r5 = r8
            goto L26
        L3d:
            Re.y r9 = new Re.y
            r0 = 0
            r9.<init>(r2, r1, r0, r0)
            return r9
        L44:
            Re.y r9 = Re.C2005y.f18217f
            return r9
    }

    public static java.lang.Boolean c(android.os.Bundle r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "ad_personalization"
            java.lang.String r2 = r2.getString(r1)
            Re.A1 r2 = Re.C2007y1.f(r2)
            if (r2 != 0) goto L11
            return r0
        L11:
            int[] r1 = Re.B.f17179a
            int r2 = r2.ordinal()
            r2 = r1[r2]
            r1 = 3
            if (r2 == r1) goto L23
            r1 = 4
            if (r2 == r1) goto L20
            return r0
        L20:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L23:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
    }

    public final Re.A1 d() {
            r1 = this;
            java.util.EnumMap<Re.y1$a, Re.A1> r1 = r1.f18222e
            Re.y1$a r0 = Re.C2007y1.a.zzc
            java.lang.Object r1 = r1.get(r0)
            Re.A1 r1 = (Re.A1) r1
            if (r1 != 0) goto Le
            Re.A1 r1 = Re.A1.zza
        Le:
            return r1
    }

    public final java.lang.String e() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r6.f18218a
            r0.append(r1)
            Re.z1 r1 = Re.EnumC2012z1.zzb
            Re.y1$a[] r1 = r1.a()
            int r2 = r1.length
            r3 = 0
        L12:
            if (r3 >= r2) goto L2d
            r4 = r1[r3]
            java.lang.String r5 = ":"
            r0.append(r5)
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r6.f18222e
            java.lang.Object r4 = r5.get(r4)
            Re.A1 r4 = (Re.A1) r4
            char r4 = Re.C2007y1.a(r4)
            r0.append(r4)
            int r3 = r3 + 1
            goto L12
        L2d:
            java.lang.String r6 = r0.toString()
            return r6
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Re.C2005y
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Re.y r4 = (Re.C2005y) r4
            java.lang.String r0 = r3.f18219b
            java.lang.String r2 = r4.f18219b
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 != 0) goto L13
            return r1
        L13:
            java.lang.Boolean r0 = r3.f18220c
            java.lang.Boolean r2 = r4.f18220c
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 != 0) goto L1e
            return r1
        L1e:
            java.lang.String r3 = r3.f18221d
            java.lang.String r4 = r4.f18221d
            boolean r3 = java.util.Objects.equals(r3, r4)
            return r3
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Boolean r0 = r2.f18220c
            if (r0 != 0) goto L6
            r0 = 3
            goto L10
        L6:
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le
            r0 = 7
            goto L10
        Le:
            r0 = 13
        L10:
            java.lang.String r1 = r2.f18221d
            if (r1 != 0) goto L17
            r1 = 17
            goto L1b
        L17:
            int r1 = r1.hashCode()
        L1b:
            java.lang.String r2 = r2.f18219b
            int r2 = r2.hashCode()
            int r0 = r0 * 29
            int r0 = r0 + r2
            int r1 = r1 * 137
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "source="
            r0.<init>(r1)
            int r1 = r7.f18218a
            java.lang.String r1 = Re.C2007y1.g(r1)
            r0.append(r1)
            Re.z1 r1 = Re.EnumC2012z1.zzb
            Re.y1$a[] r1 = r1.a()
            int r2 = r1.length
            r3 = 0
        L18:
            if (r3 >= r2) goto L68
            r4 = r1[r3]
            java.lang.String r5 = ","
            r0.append(r5)
            java.lang.String r5 = r4.zze
            r0.append(r5)
            java.lang.String r5 = "="
            r0.append(r5)
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r7.f18222e
            java.lang.Object r4 = r5.get(r4)
            Re.A1 r4 = (Re.A1) r4
            java.lang.String r5 = "uninitialized"
            if (r4 != 0) goto L3b
            r0.append(r5)
            goto L65
        L3b:
            int[] r6 = Re.B.f17179a
            int r4 = r4.ordinal()
            r4 = r6[r4]
            r6 = 1
            if (r4 == r6) goto L62
            r5 = 2
            if (r4 == r5) goto L5c
            r5 = 3
            if (r4 == r5) goto L56
            r5 = 4
            if (r4 == r5) goto L50
            goto L65
        L50:
            java.lang.String r4 = "granted"
            r0.append(r4)
            goto L65
        L56:
            java.lang.String r4 = "denied"
            r0.append(r4)
            goto L65
        L5c:
            java.lang.String r4 = "eu_consent_policy"
            r0.append(r4)
            goto L65
        L62:
            r0.append(r5)
        L65:
            int r3 = r3 + 1
            goto L18
        L68:
            java.lang.Boolean r1 = r7.f18220c
            if (r1 == 0) goto L74
            java.lang.String r2 = ",isDmaRegion="
            r0.append(r2)
            r0.append(r1)
        L74:
            java.lang.String r7 = r7.f18221d
            if (r7 == 0) goto L80
            java.lang.String r1 = ",cpsDisplayStr="
            r0.append(r1)
            r0.append(r7)
        L80:
            java.lang.String r7 = r0.toString()
            return r7
    }
}
