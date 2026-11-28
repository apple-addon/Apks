package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.r> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f36080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36087h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f36088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36089k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f36090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public org.json.JSONObject f36091y;

    static {
            be.g0 r0 = new be.g0
            r0.<init>()
            p038be.r.CREATOR = r0
            return
    }

    public r() {
            r13 = this;
            r11 = -1
            r12 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r3 = 0
            r4 = -1
            r5 = 0
            r6 = -1
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = -1
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public r(float r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, java.lang.String r9, int r10, int r11, java.lang.String r12) {
            r0 = this;
            r0.<init>()
            r0.f36080a = r1
            r0.f36081b = r2
            r0.f36082c = r3
            r0.f36083d = r4
            r0.f36084e = r5
            r0.f36085f = r6
            r0.f36086g = r7
            r0.f36087h = r8
            r0.f36088j = r9
            r0.f36089k = r10
            r0.l = r11
            r0.f36090x = r12
            r1 = 0
            if (r12 == 0) goto L2d
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L28
            java.lang.String r3 = r0.f36090x     // Catch: org.json.JSONException -> L28
            r2.<init>(r3)     // Catch: org.json.JSONException -> L28
            r0.f36091y = r2     // Catch: org.json.JSONException -> L28
            return
        L28:
            r0.f36091y = r1
            r0.f36090x = r1
            return
        L2d:
            r0.f36091y = r1
            return
    }

    public static final int b0(java.lang.String r7) {
            r0 = 0
            if (r7 == 0) goto L3e
            int r1 = r7.length()
            r2 = 9
            if (r1 != r2) goto L3e
            char r1 = r7.charAt(r0)
            r3 = 35
            if (r1 != r3) goto L3e
            r1 = 1
            r3 = 3
            java.lang.String r1 = r7.substring(r1, r3)     // Catch: java.lang.NumberFormatException -> L3e
            r4 = 16
            int r1 = java.lang.Integer.parseInt(r1, r4)     // Catch: java.lang.NumberFormatException -> L3e
            r5 = 5
            java.lang.String r3 = r7.substring(r3, r5)     // Catch: java.lang.NumberFormatException -> L3e
            int r3 = java.lang.Integer.parseInt(r3, r4)     // Catch: java.lang.NumberFormatException -> L3e
            r6 = 7
            java.lang.String r5 = r7.substring(r5, r6)     // Catch: java.lang.NumberFormatException -> L3e
            int r5 = java.lang.Integer.parseInt(r5, r4)     // Catch: java.lang.NumberFormatException -> L3e
            java.lang.String r7 = r7.substring(r6, r2)     // Catch: java.lang.NumberFormatException -> L3e
            int r7 = java.lang.Integer.parseInt(r7, r4)     // Catch: java.lang.NumberFormatException -> L3e
            int r7 = android.graphics.Color.argb(r7, r1, r3, r5)     // Catch: java.lang.NumberFormatException -> L3e
            return r7
        L3e:
            return r0
    }

    public static final java.lang.String d0(int r3) {
            int r0 = android.graphics.Color.red(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = android.graphics.Color.green(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = android.graphics.Color.blue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = android.graphics.Color.alpha(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            java.lang.String r0 = "#%02X%02X%02X%02X"
            java.lang.String r3 = java.lang.String.format(r0, r3)
            return r3
    }

    public final org.json.JSONObject a0() {
            r8 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "fontScale"
            float r2 = r8.f36080a     // Catch: org.json.JSONException -> Lfb
            double r2 = (double) r2     // Catch: org.json.JSONException -> Lfb
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lfb
            int r1 = r8.f36081b     // Catch: org.json.JSONException -> Lfb
            if (r1 == 0) goto L1a
            java.lang.String r2 = "foregroundColor"
            java.lang.String r1 = d0(r1)     // Catch: org.json.JSONException -> Lfb
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
        L1a:
            int r1 = r8.f36082c     // Catch: org.json.JSONException -> Lfb
            if (r1 == 0) goto L27
            java.lang.String r2 = "backgroundColor"
            java.lang.String r1 = d0(r1)     // Catch: org.json.JSONException -> Lfb
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
        L27:
            int r1 = r8.f36083d     // Catch: org.json.JSONException -> Lfb
            java.lang.String r2 = "NONE"
            r3 = 3
            r4 = 1
            r5 = 2
            java.lang.String r6 = "edgeType"
            if (r1 == 0) goto L54
            if (r1 == r4) goto L4e
            if (r1 == r5) goto L48
            if (r1 == r3) goto L42
            r7 = 4
            if (r1 == r7) goto L3c
            goto L57
        L3c:
            java.lang.String r1 = "DEPRESSED"
            r0.put(r6, r1)     // Catch: org.json.JSONException -> Lfb
            goto L57
        L42:
            java.lang.String r1 = "RAISED"
            r0.put(r6, r1)     // Catch: org.json.JSONException -> Lfb
            goto L57
        L48:
            java.lang.String r1 = "DROP_SHADOW"
            r0.put(r6, r1)     // Catch: org.json.JSONException -> Lfb
            goto L57
        L4e:
            java.lang.String r1 = "OUTLINE"
            r0.put(r6, r1)     // Catch: org.json.JSONException -> Lfb
            goto L57
        L54:
            r0.put(r6, r2)     // Catch: org.json.JSONException -> Lfb
        L57:
            int r1 = r8.f36084e     // Catch: org.json.JSONException -> Lfb
            if (r1 == 0) goto L64
            java.lang.String r6 = "edgeColor"
            java.lang.String r1 = d0(r1)     // Catch: org.json.JSONException -> Lfb
            r0.put(r6, r1)     // Catch: org.json.JSONException -> Lfb
        L64:
            int r1 = r8.f36085f     // Catch: org.json.JSONException -> Lfb
            java.lang.String r6 = "NORMAL"
            java.lang.String r7 = "windowType"
            if (r1 == 0) goto L7b
            if (r1 == r4) goto L77
            if (r1 == r5) goto L71
            goto L7e
        L71:
            java.lang.String r1 = "ROUNDED_CORNERS"
            r0.put(r7, r1)     // Catch: org.json.JSONException -> Lfb
            goto L7e
        L77:
            r0.put(r7, r6)     // Catch: org.json.JSONException -> Lfb
            goto L7e
        L7b:
            r0.put(r7, r2)     // Catch: org.json.JSONException -> Lfb
        L7e:
            int r1 = r8.f36086g     // Catch: org.json.JSONException -> Lfb
            if (r1 == 0) goto L8b
            java.lang.String r2 = "windowColor"
            java.lang.String r1 = d0(r1)     // Catch: org.json.JSONException -> Lfb
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
        L8b:
            int r1 = r8.f36085f     // Catch: org.json.JSONException -> Lfb
            if (r1 != r5) goto L96
            java.lang.String r1 = "windowRoundedCornerRadius"
            int r2 = r8.f36087h     // Catch: org.json.JSONException -> Lfb
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lfb
        L96:
            java.lang.String r1 = r8.f36088j     // Catch: org.json.JSONException -> Lfb
            if (r1 == 0) goto L9f
            java.lang.String r2 = "fontFamily"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
        L9f:
            int r1 = r8.f36089k     // Catch: org.json.JSONException -> Lfb
            java.lang.String r2 = "fontGenericFamily"
            switch(r1) {
                case 0: goto Lcb;
                case 1: goto Lc5;
                case 2: goto Lbf;
                case 3: goto Lb9;
                case 4: goto Lb3;
                case 5: goto Lad;
                case 6: goto La7;
                default: goto La6;
            }
        La6:
            goto Ld0
        La7:
            java.lang.String r1 = "SMALL_CAPITALS"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Ld0
        Lad:
            java.lang.String r1 = "CURSIVE"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Ld0
        Lb3:
            java.lang.String r1 = "CASUAL"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Ld0
        Lb9:
            java.lang.String r1 = "MONOSPACED_SERIF"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Ld0
        Lbf:
            java.lang.String r1 = "SERIF"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Ld0
        Lc5:
            java.lang.String r1 = "MONOSPACED_SANS_SERIF"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Ld0
        Lcb:
            java.lang.String r1 = "SANS_SERIF"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
        Ld0:
            int r1 = r8.l     // Catch: org.json.JSONException -> Lfb
            java.lang.String r2 = "fontStyle"
            if (r1 == 0) goto Lef
            if (r1 == r4) goto Le9
            if (r1 == r5) goto Le3
            if (r1 == r3) goto Ldd
            goto Lf2
        Ldd:
            java.lang.String r1 = "BOLD_ITALIC"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Lf2
        Le3:
            java.lang.String r1 = "ITALIC"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Lf2
        Le9:
            java.lang.String r1 = "BOLD"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lfb
            goto Lf2
        Lef:
            r0.put(r2, r6)     // Catch: org.json.JSONException -> Lfb
        Lf2:
            org.json.JSONObject r8 = r8.f36091y     // Catch: org.json.JSONException -> Lfb
            if (r8 == 0) goto Lfb
            java.lang.String r1 = "customData"
            r0.put(r1, r8)     // Catch: org.json.JSONException -> Lfb
        Lfb:
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof p038be.r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            be.r r7 = (p038be.r) r7
            org.json.JSONObject r1 = r6.f36091y
            if (r1 == 0) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r0
        L13:
            org.json.JSONObject r4 = r7.f36091y
            if (r4 == 0) goto L19
            r5 = r2
            goto L1a
        L19:
            r5 = r0
        L1a:
            if (r3 == r5) goto L1d
            return r2
        L1d:
            if (r1 == 0) goto L29
            if (r4 == 0) goto L29
            boolean r1 = p384se.d.a(r1, r4)
            if (r1 == 0) goto L28
            goto L29
        L28:
            return r2
        L29:
            float r1 = r6.f36080a
            float r3 = r7.f36080a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L72
            int r1 = r6.f36081b
            int r3 = r7.f36081b
            if (r1 != r3) goto L72
            int r1 = r6.f36082c
            int r3 = r7.f36082c
            if (r1 != r3) goto L72
            int r1 = r6.f36083d
            int r3 = r7.f36083d
            if (r1 != r3) goto L72
            int r1 = r6.f36084e
            int r3 = r7.f36084e
            if (r1 != r3) goto L72
            int r1 = r6.f36085f
            int r3 = r7.f36085f
            if (r1 != r3) goto L72
            int r1 = r6.f36086g
            int r3 = r7.f36086g
            if (r1 != r3) goto L72
            int r1 = r6.f36087h
            int r3 = r7.f36087h
            if (r1 != r3) goto L72
            java.lang.String r1 = r6.f36088j
            java.lang.String r3 = r7.f36088j
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L72
            int r1 = r6.f36089k
            int r3 = r7.f36089k
            if (r1 != r3) goto L72
            int r6 = r6.l
            int r7 = r7.l
            if (r6 != r7) goto L72
            return r0
        L72:
            return r2
    }

    public final int hashCode() {
            r13 = this;
            float r0 = r13.f36080a
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            int r0 = r13.f36081b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r0 = r13.f36082c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r13.f36083d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r0 = r13.f36084e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            int r0 = r13.f36085f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            int r0 = r13.f36086g
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            int r0 = r13.f36087h
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            java.lang.String r9 = r13.f36088j
            int r0 = r13.f36089k
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            int r0 = r13.l
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            org.json.JSONObject r13 = r13.f36091y
            java.lang.String r12 = java.lang.String.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            int r13 = java.util.Arrays.hashCode(r13)
            return r13
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            org.json.JSONObject r5 = r3.f36091y
            if (r5 != 0) goto L6
            r5 = 0
            goto La
        L6:
            java.lang.String r5 = r5.toString()
        La:
            r3.f36090x = r5
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            float r0 = r3.f36080a
            r1 = 2
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeFloat(r0)
            int r0 = r3.f36081b
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            int r0 = r3.f36082c
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r2, r2)
            r4.writeInt(r0)
            int r0 = r3.f36083d
            r1 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            int r0 = r3.f36084e
            r1 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            int r0 = r3.f36085f
            r1 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            int r0 = r3.f36086g
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            int r0 = r3.f36087h
            r1 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            java.lang.String r0 = r3.f36088j
            r1 = 10
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r0)
            int r0 = r3.f36089k
            r1 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            int r0 = r3.l
            r1 = 12
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            r0 = 13
            java.lang.String r3 = r3.f36090x
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
