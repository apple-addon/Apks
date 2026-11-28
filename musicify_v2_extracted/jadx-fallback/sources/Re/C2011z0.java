package Re;

/* JADX INFO: renamed from: Re.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2011z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f18240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f18241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Bundle f18242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.C2001x0 f18243d;

    public C2011z0(Re.C2001x0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f18243d = r1
            p283ne.C5538m.e(r2)
            r0.f18240a = r2
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r0.f18241b = r1
            return
    }

    public final android.os.Bundle a() {
            r15 = this;
            android.os.Bundle r0 = r15.f18242c
            if (r0 != 0) goto L13d
            Re.x0 r0 = r15.f18243d
            android.content.SharedPreferences r1 = r0.q()
            java.lang.String r2 = r15.f18240a
            r3 = 0
            java.lang.String r1 = r1.getString(r2, r3)
            if (r1 == 0) goto L135
            android.os.Bundle r2 = new android.os.Bundle     // Catch: org.json.JSONException -> L12a
            r2.<init>()     // Catch: org.json.JSONException -> L12a
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: org.json.JSONException -> L12a
            r4.<init>(r1)     // Catch: org.json.JSONException -> L12a
            r1 = 0
            r5 = r1
        L1f:
            int r6 = r4.length()     // Catch: org.json.JSONException -> L12a
            if (r5 >= r6) goto L127
            org.json.JSONObject r6 = r4.getJSONObject(r5)     // Catch: java.lang.Throwable -> L118
            java.lang.String r7 = "n"
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.Throwable -> L118
            java.lang.String r8 = "t"
            java.lang.String r8 = r6.getString(r8)     // Catch: java.lang.Throwable -> L118
            int r9 = r8.hashCode()     // Catch: java.lang.Throwable -> L118
            r10 = 1
            r11 = 100
            r12 = 2
            r13 = 3
            r14 = 4
            if (r9 == r11) goto L7a
            r11 = 108(0x6c, float:1.51E-43)
            if (r9 == r11) goto L70
            r11 = 115(0x73, float:1.61E-43)
            if (r9 == r11) goto L66
            r11 = 3352(0xd18, float:4.697E-42)
            if (r9 == r11) goto L5c
            r11 = 3445(0xd75, float:4.827E-42)
            if (r9 == r11) goto L52
            goto L84
        L52:
            java.lang.String r9 = "la"
            boolean r9 = r8.equals(r9)     // Catch: java.lang.Throwable -> L118
            if (r9 == 0) goto L84
            r9 = r14
            goto L85
        L5c:
            java.lang.String r9 = "ia"
            boolean r9 = r8.equals(r9)     // Catch: java.lang.Throwable -> L118
            if (r9 == 0) goto L84
            r9 = r13
            goto L85
        L66:
            java.lang.String r9 = "s"
            boolean r9 = r8.equals(r9)     // Catch: java.lang.Throwable -> L118
            if (r9 == 0) goto L84
            r9 = r1
            goto L85
        L70:
            java.lang.String r9 = "l"
            boolean r9 = r8.equals(r9)     // Catch: java.lang.Throwable -> L118
            if (r9 == 0) goto L84
            r9 = r12
            goto L85
        L7a:
            java.lang.String r9 = "d"
            boolean r9 = r8.equals(r9)     // Catch: java.lang.Throwable -> L118
            if (r9 == 0) goto L84
            r9 = r10
            goto L85
        L84:
            r9 = -1
        L85:
            java.lang.String r11 = "v"
            if (r9 == 0) goto L110
            if (r9 == r10) goto L104
            if (r9 == r12) goto Lf8
            Re.R0 r10 = r0.f18141a
            if (r9 == r13) goto Lcc
            if (r9 == r14) goto La0
            Re.m0 r6 = r0.j()     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            Re.o0 r6 = r6.f17991f     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            java.lang.String r7 = "Unrecognized persisted bundle type. Type"
            r6.a(r8, r7)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            goto L123
        La0:
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            Re.j r8 = r10.f17595g     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            Re.S<java.lang.Boolean> r9 = Re.I.f17339V0     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            boolean r8 = r8.r(r3, r9)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            if (r8 == 0) goto L123
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            java.lang.String r6 = r6.getString(r11)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            int r6 = r8.length()     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            long[] r9 = new long[r6]     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r10 = r1
        Lbd:
            if (r10 >= r6) goto Lc8
            long r11 = r8.optLong(r10)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r9[r10] = r11     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            int r10 = r10 + 1
            goto Lbd
        Lc8:
            r2.putLongArray(r7, r9)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            goto L123
        Lcc:
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            Re.j r8 = r10.f17595g     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            Re.S<java.lang.Boolean> r9 = Re.I.f17339V0     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            boolean r8 = r8.r(r3, r9)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            if (r8 == 0) goto L123
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            java.lang.String r6 = r6.getString(r11)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            int r6 = r8.length()     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            int[] r9 = new int[r6]     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r10 = r1
        Le9:
            if (r10 >= r6) goto Lf4
            int r11 = r8.optInt(r10)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r9[r10] = r11     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            int r10 = r10 + 1
            goto Le9
        Lf4:
            r2.putIntArray(r7, r9)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            goto L123
        Lf8:
            java.lang.String r6 = r6.getString(r11)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            long r8 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r2.putLong(r7, r8)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            goto L123
        L104:
            java.lang.String r6 = r6.getString(r11)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            double r8 = java.lang.Double.parseDouble(r6)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r2.putDouble(r7, r8)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            goto L123
        L110:
            java.lang.String r6 = r6.getString(r11)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            r2.putString(r7, r6)     // Catch: java.lang.Throwable -> L118 java.lang.Throwable -> L118
            goto L123
        L118:
            Re.m0 r6 = r0.j()     // Catch: org.json.JSONException -> L12a
            Re.o0 r6 = r6.f17991f     // Catch: org.json.JSONException -> L12a
            java.lang.String r7 = "Error reading value from SharedPreferences. Value dropped"
            r6.b(r7)     // Catch: org.json.JSONException -> L12a
        L123:
            int r5 = r5 + 1
            goto L1f
        L127:
            r15.f18242c = r2     // Catch: org.json.JSONException -> L12a
            goto L135
        L12a:
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Error loading bundle from SharedPreferences. Values will be lost"
            Re.o0 r0 = r0.f17991f
            r0.b(r1)
        L135:
            android.os.Bundle r0 = r15.f18242c
            if (r0 != 0) goto L13d
            android.os.Bundle r0 = r15.f18241b
            r15.f18242c = r0
        L13d:
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r15 = r15.f18242c
            p283ne.C5538m.h(r15)
            r0.<init>(r15)
            return r0
    }

    public final void b(android.os.Bundle r15) {
            r14 = this;
            if (r15 != 0) goto L8
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
            goto Le
        L8:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r15)
            r15 = r0
        Le:
            Re.x0 r0 = r14.f18243d
            android.content.SharedPreferences r1 = r0.q()
            android.content.SharedPreferences$Editor r1 = r1.edit()
            int r2 = r15.size()
            java.lang.String r3 = r14.f18240a
            if (r2 != 0) goto L25
            r1.remove(r3)
            goto L116
        L25:
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Set r4 = r15.keySet()
            java.util.Iterator r4 = r4.iterator()
        L32:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L10f
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r15.get(r5)
            if (r6 == 0) goto L32
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7a
            r7.<init>()     // Catch: org.json.JSONException -> L7a
            java.lang.String r8 = "n"
            r7.put(r8, r5)     // Catch: org.json.JSONException -> L7a
            com.google.android.gms.internal.measurement.C4697t5.a()     // Catch: org.json.JSONException -> L7a
            Re.R0 r5 = r0.f18141a     // Catch: org.json.JSONException -> L7a
            Re.j r5 = r5.f17595g     // Catch: org.json.JSONException -> L7a
            Re.S<java.lang.Boolean> r8 = Re.I.f17339V0     // Catch: org.json.JSONException -> L7a
            r9 = 0
            boolean r5 = r5.r(r9, r8)     // Catch: org.json.JSONException -> L7a
            java.lang.String r8 = "Cannot serialize bundle value to SharedPreferences. Type"
            java.lang.String r9 = "d"
            java.lang.String r10 = "l"
            java.lang.String r11 = "s"
            java.lang.String r12 = "v"
            java.lang.String r13 = "t"
            if (r5 == 0) goto Ld0
            boolean r5 = r6 instanceof java.lang.String     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto L7d
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch: org.json.JSONException -> L7a
            r7.put(r12, r5)     // Catch: org.json.JSONException -> L7a
            r7.put(r13, r11)     // Catch: org.json.JSONException -> L7a
            goto Lee
        L7a:
            r5 = move-exception
            goto L102
        L7d:
            boolean r5 = r6 instanceof java.lang.Long     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto L8c
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch: org.json.JSONException -> L7a
            r7.put(r12, r5)     // Catch: org.json.JSONException -> L7a
            r7.put(r13, r10)     // Catch: org.json.JSONException -> L7a
            goto Lee
        L8c:
            boolean r5 = r6 instanceof int[]     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto L9f
            int[] r6 = (int[]) r6     // Catch: org.json.JSONException -> L7a
            java.lang.String r5 = java.util.Arrays.toString(r6)     // Catch: org.json.JSONException -> L7a
            r7.put(r12, r5)     // Catch: org.json.JSONException -> L7a
            java.lang.String r5 = "ia"
            r7.put(r13, r5)     // Catch: org.json.JSONException -> L7a
            goto Lee
        L9f:
            boolean r5 = r6 instanceof long[]     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto Lb2
            long[] r6 = (long[]) r6     // Catch: org.json.JSONException -> L7a
            java.lang.String r5 = java.util.Arrays.toString(r6)     // Catch: org.json.JSONException -> L7a
            r7.put(r12, r5)     // Catch: org.json.JSONException -> L7a
            java.lang.String r5 = "la"
            r7.put(r13, r5)     // Catch: org.json.JSONException -> L7a
            goto Lee
        Lb2:
            boolean r5 = r6 instanceof java.lang.Double     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto Lc1
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch: org.json.JSONException -> L7a
            r7.put(r12, r5)     // Catch: org.json.JSONException -> L7a
            r7.put(r13, r9)     // Catch: org.json.JSONException -> L7a
            goto Lee
        Lc1:
            Re.m0 r5 = r0.j()     // Catch: org.json.JSONException -> L7a
            Re.o0 r5 = r5.f17991f     // Catch: org.json.JSONException -> L7a
            java.lang.Class r6 = r6.getClass()     // Catch: org.json.JSONException -> L7a
            r5.a(r6, r8)     // Catch: org.json.JSONException -> L7a
            goto L32
        Ld0:
            java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch: org.json.JSONException -> L7a
            r7.put(r12, r5)     // Catch: org.json.JSONException -> L7a
            boolean r5 = r6 instanceof java.lang.String     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto Ldf
            r7.put(r13, r11)     // Catch: org.json.JSONException -> L7a
            goto Lee
        Ldf:
            boolean r5 = r6 instanceof java.lang.Long     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto Le7
            r7.put(r13, r10)     // Catch: org.json.JSONException -> L7a
            goto Lee
        Le7:
            boolean r5 = r6 instanceof java.lang.Double     // Catch: org.json.JSONException -> L7a
            if (r5 == 0) goto Lf3
            r7.put(r13, r9)     // Catch: org.json.JSONException -> L7a
        Lee:
            r2.put(r7)     // Catch: org.json.JSONException -> L7a
            goto L32
        Lf3:
            Re.m0 r5 = r0.j()     // Catch: org.json.JSONException -> L7a
            Re.o0 r5 = r5.f17991f     // Catch: org.json.JSONException -> L7a
            java.lang.Class r6 = r6.getClass()     // Catch: org.json.JSONException -> L7a
            r5.a(r6, r8)     // Catch: org.json.JSONException -> L7a
            goto L32
        L102:
            Re.m0 r6 = r0.j()
            java.lang.String r7 = "Cannot serialize bundle value to SharedPreferences"
            Re.o0 r6 = r6.f17991f
            r6.a(r5, r7)
            goto L32
        L10f:
            java.lang.String r0 = r2.toString()
            r1.putString(r3, r0)
        L116:
            r1.apply()
            r14.f18242c = r15
            return
    }
}
