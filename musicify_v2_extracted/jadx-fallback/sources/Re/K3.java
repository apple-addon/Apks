package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K3 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Uf.l0 f17453o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.m0 f17454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uf.m0 f17455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.w0 f17456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f17457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f17463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f17464k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f17465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f17466n;

    static {
            java.lang.String r8 = "AuthorizePurpose3"
            java.lang.String r9 = "AuthorizePurpose4"
            java.lang.String r0 = "Purpose7"
            java.lang.String r1 = "CmpSdkID"
            java.lang.String r2 = "PublisherCC"
            java.lang.String r3 = "PublisherRestrictions1"
            java.lang.String r4 = "PublisherRestrictions3"
            java.lang.String r5 = "PublisherRestrictions4"
            java.lang.String r6 = "PublisherRestrictions7"
            java.lang.String r7 = "AuthorizePurpose1"
            java.lang.String r10 = "AuthorizePurpose7"
            java.lang.String r11 = "PurposeDiagnostics"
            java.lang.String[] r24 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.lang.String r22 = "Purpose3"
            java.lang.String r23 = "Purpose4"
            java.lang.String r12 = "Version"
            java.lang.String r13 = "GoogleConsent"
            java.lang.String r14 = "VendorConsent"
            java.lang.String r15 = "VendorLegitimateInterest"
            java.lang.String r16 = "gdprApplies"
            java.lang.String r17 = "EnableAdvertiserConsentMode"
            java.lang.String r18 = "PolicyVersion"
            java.lang.String r19 = "PurposeConsents"
            java.lang.String r20 = "PurposeOneTreatment"
            java.lang.String r21 = "Purpose1"
            Uf.l0 r0 = Uf.E.H(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            Re.K3.f17453o = r0
            return
    }

    public K3(android.content.SharedPreferences r12) {
            r11 = this;
            com.google.android.gms.internal.measurement.P2 r0 = com.google.android.gms.internal.measurement.P2.zza
            Re.M3 r1 = Re.M3.zza
            java.util.AbstractMap$SimpleImmutableEntry r0 = Ei.k0.m(r0, r1)
            com.google.android.gms.internal.measurement.P2 r2 = com.google.android.gms.internal.measurement.P2.zzb
            Re.M3 r3 = Re.M3.zzb
            java.util.AbstractMap$SimpleImmutableEntry r2 = Ei.k0.m(r2, r3)
            com.google.android.gms.internal.measurement.P2 r4 = com.google.android.gms.internal.measurement.P2.zzc
            java.util.AbstractMap$SimpleImmutableEntry r4 = Ei.k0.m(r4, r1)
            com.google.android.gms.internal.measurement.P2 r5 = com.google.android.gms.internal.measurement.P2.zzd
            java.util.AbstractMap$SimpleImmutableEntry r1 = Ei.k0.m(r5, r1)
            com.google.android.gms.internal.measurement.P2 r5 = com.google.android.gms.internal.measurement.P2.zze
            java.util.AbstractMap$SimpleImmutableEntry r5 = Ei.k0.m(r5, r3)
            com.google.android.gms.internal.measurement.P2 r6 = com.google.android.gms.internal.measurement.P2.zzf
            java.util.AbstractMap$SimpleImmutableEntry r6 = Ei.k0.m(r6, r3)
            com.google.android.gms.internal.measurement.P2 r7 = com.google.android.gms.internal.measurement.P2.zzg
            java.util.AbstractMap$SimpleImmutableEntry r3 = Ei.k0.m(r7, r3)
            r7 = 7
            java.util.Map$Entry[] r7 = new java.util.Map.Entry[r7]
            r8 = 0
            r7[r8] = r0
            r0 = 1
            r7[r0] = r2
            r2 = 2
            r7[r2] = r4
            r4 = 3
            r7[r4] = r1
            r1 = 4
            r7[r1] = r5
            r4 = 5
            r7[r4] = r6
            r5 = 6
            r7[r5] = r3
            java.util.List r3 = java.util.Arrays.asList(r7)
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r5 = r3 instanceof java.util.Collection
            if (r5 == 0) goto L57
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
        L57:
            Uf.G$a r5 = new Uf.G$a
            r5.<init>(r1)
            r5.e(r3)
            Uf.m0 r1 = r5.a(r0)
            int r3 = Uf.L.f22705c
            Uf.w0 r3 = new Uf.w0
            java.lang.String r5 = "CH"
            r3.<init>(r5)
            r11.<init>()
            char[] r4 = new char[r4]
            r11.f17457d = r4
            r11.f17454a = r1
            r11.f17456c = r3
            java.lang.String r3 = "IABTCF_CmpSdkID"
            int r3 = a(r12, r3)
            r11.f17458e = r3
            java.lang.String r3 = "IABTCF_PolicyVersion"
            int r3 = a(r12, r3)
            r11.f17461h = r3
            java.lang.String r3 = "IABTCF_gdprApplies"
            int r3 = a(r12, r3)
            r11.f17460g = r3
            java.lang.String r3 = "IABTCF_PurposeOneTreatment"
            int r3 = a(r12, r3)
            r11.f17462i = r3
            java.lang.String r3 = "IABTCF_EnableAdvertiserConsentMode"
            int r3 = a(r12, r3)
            r11.f17459f = r3
            java.lang.String r3 = "IABTCF_PublisherCC"
            java.lang.String r3 = d(r12, r3)
            r11.f17463j = r3
            Uf.G$a r3 = Uf.G.a()
            Uf.L r1 = r1.h()
            Uf.z0 r1 = r1.r()
        Lb3:
            boolean r4 = r1.hasNext()
            r5 = 754(0x2f2, float:1.057E-42)
            r6 = 755(0x2f3, float:1.058E-42)
            if (r4 == 0) goto L115
            java.lang.Object r4 = r1.next()
            com.google.android.gms.internal.measurement.P2 r4 = (com.google.android.gms.internal.measurement.P2) r4
            int r7 = r4.a()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "IABTCF_PublisherRestrictions"
            r9.<init>(r10)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            java.lang.String r7 = d(r12, r7)
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L10f
            int r9 = r7.length()
            if (r9 >= r6) goto Le6
            goto L10f
        Le6:
            char r5 = r7.charAt(r5)
            r6 = 10
            int r5 = java.lang.Character.digit(r5, r6)
            if (r5 < 0) goto L10c
            com.google.android.gms.internal.measurement.O2[] r6 = com.google.android.gms.internal.measurement.O2.values()
            int r6 = r6.length
            if (r5 <= r6) goto Lfa
            goto L10c
        Lfa:
            if (r5 == 0) goto L109
            if (r5 == r0) goto L106
            if (r5 == r2) goto L103
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zzd
            goto L111
        L103:
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zzc
            goto L111
        L106:
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zzb
            goto L111
        L109:
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zza
            goto L111
        L10c:
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zza
            goto L111
        L10f:
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zzd
        L111:
            r3.d(r4, r5)
            goto Lb3
        L115:
            Uf.m0 r1 = r3.a(r0)
            r11.f17455b = r1
            java.lang.String r1 = "IABTCF_PurposeConsents"
            java.lang.String r1 = d(r12, r1)
            r11.f17464k = r1
            java.lang.String r1 = "IABTCF_VendorConsents"
            java.lang.String r1 = d(r12, r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 49
            if (r2 != 0) goto L143
            int r2 = r1.length()
            if (r2 < r6) goto L143
            char r1 = r1.charAt(r5)
            if (r1 != r3) goto L13f
            r1 = r0
            goto L140
        L13f:
            r1 = r8
        L140:
            r11.f17465m = r1
            goto L145
        L143:
            r11.f17465m = r8
        L145:
            java.lang.String r1 = "IABTCF_PurposeLegitimateInterests"
            java.lang.String r1 = d(r12, r1)
            r11.l = r1
            java.lang.String r1 = "IABTCF_VendorLegitimateInterests"
            java.lang.String r12 = d(r12, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            if (r1 != 0) goto L16b
            int r1 = r12.length()
            if (r1 < r6) goto L16b
            char r12 = r12.charAt(r5)
            if (r12 != r3) goto L167
            r12 = r0
            goto L168
        L167:
            r12 = r8
        L168:
            r11.f17466n = r12
            goto L16d
        L16b:
            r11.f17466n = r8
        L16d:
            char[] r12 = r11.f17457d
            r1 = 50
            r12[r8] = r1
            r12 = r0
        L174:
            char[] r1 = r11.f17457d
            int r2 = r1.length
            if (r12 <= r2) goto L17f
            r2 = 48
            r1[r12] = r2
            int r12 = r12 + r0
            goto L174
        L17f:
            return
    }

    public static int a(android.content.SharedPreferences r1, java.lang.String r2) {
            r0 = -1
            int r1 = r1.getInt(r2, r0)     // Catch: java.lang.ClassCastException -> L6
            return r1
        L6:
            return r0
    }

    public static int b(com.google.android.gms.internal.measurement.P2 r1) {
            com.google.android.gms.internal.measurement.P2 r0 = com.google.android.gms.internal.measurement.P2.zza
            if (r1 != r0) goto L6
            r1 = 1
            return r1
        L6:
            com.google.android.gms.internal.measurement.P2 r0 = com.google.android.gms.internal.measurement.P2.zzc
            if (r1 != r0) goto Lc
            r1 = 2
            return r1
        Lc:
            com.google.android.gms.internal.measurement.P2 r0 = com.google.android.gms.internal.measurement.P2.zzd
            if (r1 != r0) goto L12
            r1 = 3
            return r1
        L12:
            com.google.android.gms.internal.measurement.P2 r0 = com.google.android.gms.internal.measurement.P2.zze
            if (r1 != r0) goto L18
            r1 = 4
            return r1
        L18:
            r1 = -1
            return r1
    }

    public static java.lang.String d(android.content.SharedPreferences r1, java.lang.String r2) {
            java.lang.String r0 = ""
            java.lang.String r1 = r1.getString(r2, r0)     // Catch: java.lang.ClassCastException -> L7
            return r1
        L7:
            return r0
    }

    public final com.google.android.gms.internal.measurement.O2 c(com.google.android.gms.internal.measurement.P2 r2) {
            r1 = this;
            com.google.android.gms.internal.measurement.O2 r0 = com.google.android.gms.internal.measurement.O2.zzd
            Uf.m0 r1 = r1.f17455b
            java.lang.Object r1 = r1.get(r2)
            if (r1 == 0) goto Lb
            r0 = r1
        Lb:
            com.google.android.gms.internal.measurement.O2 r0 = (com.google.android.gms.internal.measurement.O2) r0
            return r0
    }

    public final java.lang.String e(com.google.android.gms.internal.measurement.P2 r5) {
            r4 = this;
            java.lang.String r0 = r4.f17464k
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = "0"
            if (r1 != 0) goto L23
            int r1 = r0.length()
            int r3 = r5.a()
            if (r1 < r3) goto L23
            int r1 = r5.a()
            int r1 = r1 + (-1)
            char r0 = r0.charAt(r1)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L24
        L23:
            r0 = r2
        L24:
            java.lang.String r4 = r4.l
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L44
            int r1 = r4.length()
            int r3 = r5.a()
            if (r1 < r3) goto L44
            int r5 = r5.a()
            int r5 = r5 + (-1)
            char r4 = r4.charAt(r5)
            java.lang.String r2 = java.lang.String.valueOf(r4)
        L44:
            java.lang.String r4 = A.c.d(r0, r2)
            return r4
    }

    public final boolean f(com.google.android.gms.internal.measurement.P2 r7) {
            r6 = this;
            int r0 = b(r7)
            boolean r1 = r6.f17465m
            r2 = 0
            r3 = 50
            char[] r4 = r6.f17457d
            if (r1 != 0) goto L18
            if (r0 <= 0) goto L17
            char r6 = r4[r0]
            if (r6 == r3) goto L17
            r6 = 52
            r4[r0] = r6
        L17:
            return r2
        L18:
            java.lang.String r6 = r6.f17464k
            int r1 = r6.length()
            int r5 = r7.a()
            if (r1 >= r5) goto L2f
            if (r0 <= 0) goto L2e
            char r6 = r4[r0]
            if (r6 == r3) goto L2e
            r6 = 48
            r4[r0] = r6
        L2e:
            return r2
        L2f:
            int r7 = r7.a()
            r1 = 1
            int r7 = r7 - r1
            char r6 = r6.charAt(r7)
            r7 = 49
            if (r6 != r7) goto L3e
            r2 = r1
        L3e:
            if (r0 <= 0) goto L4b
            char r6 = r4[r0]
            if (r6 == r3) goto L4b
            if (r2 == 0) goto L47
            goto L49
        L47:
            r7 = 54
        L49:
            r4[r0] = r7
        L4b:
            return r2
    }

    public final boolean g(com.google.android.gms.internal.measurement.P2 r7) {
            r6 = this;
            int r0 = b(r7)
            boolean r1 = r6.f17466n
            r2 = 0
            r3 = 50
            char[] r4 = r6.f17457d
            if (r1 != 0) goto L18
            if (r0 <= 0) goto L17
            char r6 = r4[r0]
            if (r6 == r3) goto L17
            r6 = 53
            r4[r0] = r6
        L17:
            return r2
        L18:
            java.lang.String r6 = r6.l
            int r1 = r6.length()
            int r5 = r7.a()
            if (r1 >= r5) goto L2f
            if (r0 <= 0) goto L2e
            char r6 = r4[r0]
            if (r6 == r3) goto L2e
            r6 = 48
            r4[r0] = r6
        L2e:
            return r2
        L2f:
            int r7 = r7.a()
            r1 = 1
            int r7 = r7 - r1
            char r6 = r6.charAt(r7)
            r7 = 49
            if (r6 != r7) goto L3e
            r2 = r1
        L3e:
            if (r0 <= 0) goto L4b
            char r6 = r4[r0]
            if (r6 == r3) goto L4b
            if (r2 == 0) goto L47
            goto L49
        L47:
            r7 = 55
        L49:
            r4[r0] = r7
        L4b:
            return r2
    }

    public final boolean h(com.google.android.gms.internal.measurement.P2 r9) {
            r8 = this;
            int r0 = b(r9)
            r1 = 1
            r2 = 50
            char[] r3 = r8.f17457d
            if (r0 <= 0) goto L15
            int r4 = r8.f17460g
            if (r4 != r1) goto L13
            int r4 = r8.f17459f
            if (r4 == r1) goto L15
        L13:
            r3[r0] = r2
        L15:
            com.google.android.gms.internal.measurement.O2 r4 = r8.c(r9)
            com.google.android.gms.internal.measurement.O2 r5 = com.google.android.gms.internal.measurement.O2.zza
            r6 = 0
            if (r4 != r5) goto L29
            if (r0 <= 0) goto Lcf
            char r8 = r3[r0]
            if (r8 == r2) goto Lcf
            r8 = 51
            r3[r0] = r8
            return r6
        L29:
            com.google.android.gms.internal.measurement.P2 r4 = com.google.android.gms.internal.measurement.P2.zza
            if (r9 != r4) goto L48
            int r4 = r8.f17462i
            if (r4 != r1) goto L48
            Uf.w0 r4 = r8.f17456c
            E r4 = r4.f22900d
            java.lang.String r5 = r8.f17463j
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L48
            if (r0 <= 0) goto L47
            char r8 = r3[r0]
            if (r8 == r2) goto L47
            r8 = 49
            r3[r0] = r8
        L47:
            return r1
        L48:
            Uf.m0 r4 = r8.f17454a
            boolean r5 = r4.containsKey(r9)
            r7 = 48
            if (r5 != 0) goto L5b
            if (r0 <= 0) goto Lcf
            char r8 = r3[r0]
            if (r8 == r2) goto Lcf
            r3[r0] = r7
            return r6
        L5b:
            java.lang.Object r4 = r4.get(r9)
            Re.M3 r4 = (Re.M3) r4
            if (r4 != 0) goto L6c
            if (r0 <= 0) goto Lcf
            char r8 = r3[r0]
            if (r8 == r2) goto Lcf
            r3[r0] = r7
            return r6
        L6c:
            int r4 = r4.ordinal()
            r5 = 56
            if (r4 == 0) goto Lbf
            if (r4 == r1) goto La9
            r1 = 2
            if (r4 == r1) goto L97
            r1 = 3
            if (r4 == r1) goto L85
            if (r0 <= 0) goto Lcf
            char r8 = r3[r0]
            if (r8 == r2) goto Lcf
            r3[r0] = r7
            return r6
        L85:
            com.google.android.gms.internal.measurement.O2 r0 = r8.c(r9)
            com.google.android.gms.internal.measurement.O2 r1 = com.google.android.gms.internal.measurement.O2.zzb
            if (r0 != r1) goto L92
            boolean r8 = r8.f(r9)
            return r8
        L92:
            boolean r8 = r8.g(r9)
            return r8
        L97:
            com.google.android.gms.internal.measurement.O2 r0 = r8.c(r9)
            com.google.android.gms.internal.measurement.O2 r1 = com.google.android.gms.internal.measurement.O2.zzc
            if (r0 != r1) goto La4
            boolean r8 = r8.g(r9)
            return r8
        La4:
            boolean r8 = r8.f(r9)
            return r8
        La9:
            com.google.android.gms.internal.measurement.O2 r1 = r8.c(r9)
            com.google.android.gms.internal.measurement.O2 r4 = com.google.android.gms.internal.measurement.O2.zzb
            if (r1 != r4) goto Lba
            if (r0 <= 0) goto Lcf
            char r8 = r3[r0]
            if (r8 == r2) goto Lcf
            r3[r0] = r5
            return r6
        Lba:
            boolean r8 = r8.g(r9)
            return r8
        Lbf:
            com.google.android.gms.internal.measurement.O2 r1 = r8.c(r9)
            com.google.android.gms.internal.measurement.O2 r4 = com.google.android.gms.internal.measurement.O2.zzc
            if (r1 != r4) goto Ld0
            if (r0 <= 0) goto Lcf
            char r8 = r3[r0]
            if (r8 == r2) goto Lcf
            r3[r0] = r5
        Lcf:
            return r6
        Ld0:
            boolean r8 = r8.f(r9)
            return r8
    }
}
