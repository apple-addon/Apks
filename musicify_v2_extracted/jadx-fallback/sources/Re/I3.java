package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f17438a;

    public I3(java.util.Map<java.lang.String, java.lang.String> r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f17438a = r0
            r0.putAll(r2)
            return
    }

    public final android.os.Bundle a() {
            r8 = this;
            Re.S<java.lang.Boolean> r0 = Re.I.f17380k1
            r1 = 0
            java.lang.Object r2 = r0.a(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.util.HashMap r3 = r8.f17438a
            java.lang.String r4 = "EnableAdvertiserConsentMode"
            java.lang.String r5 = "gdprApplies"
            java.lang.String r6 = "1"
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r3.get(r5)
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto Lda
            java.lang.Object r2 = r3.get(r4)
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto Lda
            goto L4c
        L2c:
            java.lang.String r2 = "GoogleConsent"
            java.lang.Object r2 = r3.get(r2)
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto Lda
            java.lang.Object r2 = r3.get(r5)
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto Lda
            java.lang.Object r2 = r3.get(r4)
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto Lda
        L4c:
            java.lang.Object r0 = r0.a(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld5
            java.lang.String r0 = "Version"
            java.lang.Object r0 = r3.get(r0)
            if (r0 != 0) goto L65
            android.os.Bundle r8 = r8.e()
            return r8
        L65:
            int r0 = r8.d()
            if (r0 >= 0) goto L6e
            android.os.Bundle r8 = android.os.Bundle.EMPTY
            return r8
        L6e:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            Re.y1$a r1 = Re.C2007y1.a.zza
            java.lang.String r1 = r1.zze
            java.lang.String r2 = "AuthorizePurpose1"
            java.lang.Object r4 = r3.get(r2)
            boolean r4 = java.util.Objects.equals(r4, r6)
            java.lang.String r5 = "denied"
            java.lang.String r7 = "granted"
            if (r4 == 0) goto L89
            r4 = r7
            goto L8a
        L89:
            r4 = r5
        L8a:
            r0.putString(r1, r4)
            Re.y1$a r1 = Re.C2007y1.a.zzd
            java.lang.String r1 = r1.zze
            java.lang.String r4 = "AuthorizePurpose3"
            java.lang.Object r4 = r3.get(r4)
            boolean r4 = java.util.Objects.equals(r4, r6)
            if (r4 == 0) goto Lab
            java.lang.String r4 = "AuthorizePurpose4"
            java.lang.Object r4 = r3.get(r4)
            boolean r4 = java.util.Objects.equals(r4, r6)
            if (r4 == 0) goto Lab
            r4 = r7
            goto Lac
        Lab:
            r4 = r5
        Lac:
            r0.putString(r1, r4)
            int r8 = r8.d()
            r1 = 4
            if (r8 < r1) goto Ld4
            Re.y1$a r8 = Re.C2007y1.a.zzc
            java.lang.String r8 = r8.zze
            java.lang.Object r1 = r3.get(r2)
            boolean r1 = java.util.Objects.equals(r1, r6)
            if (r1 == 0) goto Ld1
            java.lang.String r1 = "AuthorizePurpose7"
            java.lang.Object r1 = r3.get(r1)
            boolean r1 = java.util.Objects.equals(r1, r6)
            if (r1 == 0) goto Ld1
            r5 = r7
        Ld1:
            r0.putString(r8, r5)
        Ld4:
            return r0
        Ld5:
            android.os.Bundle r8 = r8.e()
            return r8
        Lda:
            android.os.Bundle r8 = android.os.Bundle.EMPTY
            return r8
    }

    public final java.lang.String b() {
            r7 = this;
            java.util.HashMap r0 = r7.f17438a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "1"
            r1.<init>(r2)
            java.lang.String r3 = "CmpSdkID"
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.NumberFormatException -> L1c
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.NumberFormatException -> L1c
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.NumberFormatException -> L1c
            if (r4 != 0) goto L1c
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L1c
            goto L1d
        L1c:
            r3 = -1
        L1d:
            r4 = 63
            java.lang.String r5 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_"
            if (r3 < 0) goto L3a
            r6 = 4095(0xfff, float:5.738E-42)
            if (r3 > r6) goto L3a
            int r6 = r3 >> 6
            r6 = r6 & r4
            char r6 = r5.charAt(r6)
            r1.append(r6)
            r3 = r3 & r4
            char r3 = r5.charAt(r3)
            r1.append(r3)
            goto L3f
        L3a:
            java.lang.String r3 = "00"
            r1.append(r3)
        L3f:
            int r7 = r7.d()
            if (r7 < 0) goto L4f
            if (r7 > r4) goto L4f
            char r7 = r5.charAt(r7)
            r1.append(r7)
            goto L54
        L4f:
            java.lang.String r7 = "0"
            r1.append(r7)
        L54:
            java.lang.String r7 = "gdprApplies"
            java.lang.Object r7 = r0.get(r7)
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L62
            r7 = 2
            goto L63
        L62:
            r7 = 0
        L63:
            r3 = r7 | 4
            java.lang.String r4 = "EnableAdvertiserConsentMode"
            java.lang.Object r0 = r0.get(r4)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L73
            r3 = r7 | 12
        L73:
            char r7 = r5.charAt(r3)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            return r7
    }

    public final java.lang.String c() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Uf.l0 r1 = Re.K3.f17453o
            int r2 = r1.f22822d
            r3 = 0
        La:
            if (r3 >= r2) goto L39
            java.lang.Object r4 = r1.get(r3)
            int r3 = r3 + 1
            java.lang.String r4 = (java.lang.String) r4
            java.util.HashMap r5 = r7.f17438a
            boolean r6 = r5.containsKey(r4)
            if (r6 == 0) goto La
            int r6 = r0.length()
            if (r6 <= 0) goto L27
            java.lang.String r6 = ";"
            r0.append(r6)
        L27:
            r0.append(r4)
            java.lang.String r6 = "="
            r0.append(r6)
            java.lang.Object r4 = r5.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            goto La
        L39:
            java.lang.String r7 = r0.toString()
            return r7
    }

    public final int d() {
            r1 = this;
            java.util.HashMap r1 = r1.f17438a     // Catch: java.lang.NumberFormatException -> L15
            java.lang.String r0 = "PolicyVersion"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.NumberFormatException -> L15
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.NumberFormatException -> L15
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.NumberFormatException -> L15
            if (r0 != 0) goto L15
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L15
            return r1
        L15:
            r1 = -1
            return r1
    }

    public final android.os.Bundle e() {
            r9 = this;
            java.util.HashMap r0 = r9.f17438a
            java.lang.String r1 = "GoogleConsent"
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r2 = "1"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L13
            android.os.Bundle r9 = android.os.Bundle.EMPTY
            return r9
        L13:
            int r9 = r9.d()
            if (r9 >= 0) goto L1c
            android.os.Bundle r9 = android.os.Bundle.EMPTY
            return r9
        L1c:
            java.lang.String r1 = "PurposeConsents"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L2d
            android.os.Bundle r9 = android.os.Bundle.EMPTY
            return r9
        L2d:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            int r2 = r0.length()
            r3 = 0
            java.lang.String r4 = "denied"
            java.lang.String r5 = "granted"
            r6 = 49
            if (r2 <= 0) goto L4f
            Re.y1$a r2 = Re.C2007y1.a.zza
            java.lang.String r2 = r2.zze
            char r7 = r0.charAt(r3)
            if (r7 != r6) goto L4b
            r7 = r5
            goto L4c
        L4b:
            r7 = r4
        L4c:
            r1.putString(r2, r7)
        L4f:
            int r2 = r0.length()
            r7 = 3
            if (r2 <= r7) goto L6d
            Re.y1$a r2 = Re.C2007y1.a.zzd
            java.lang.String r2 = r2.zze
            r8 = 2
            char r8 = r0.charAt(r8)
            if (r8 != r6) goto L69
            char r7 = r0.charAt(r7)
            if (r7 != r6) goto L69
            r7 = r5
            goto L6a
        L69:
            r7 = r4
        L6a:
            r1.putString(r2, r7)
        L6d:
            int r2 = r0.length()
            r7 = 6
            if (r2 <= r7) goto L8b
            r2 = 4
            if (r9 < r2) goto L8b
            Re.y1$a r9 = Re.C2007y1.a.zzc
            java.lang.String r9 = r9.zze
            char r2 = r0.charAt(r3)
            if (r2 != r6) goto L88
            char r0 = r0.charAt(r7)
            if (r0 != r6) goto L88
            r4 = r5
        L88:
            r1.putString(r9, r4)
        L8b:
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Re.I3
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            Re.I3 r2 = (Re.I3) r2
            java.lang.String r1 = r1.c()
            java.lang.String r2 = r2.c()
            boolean r1 = r1.equalsIgnoreCase(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.c()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.c()
            return r0
    }
}
