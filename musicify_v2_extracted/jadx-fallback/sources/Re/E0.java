package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 implements Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f17234a;

    public /* synthetic */ E0(java.lang.Object r1) {
            r0 = this;
            r0.f17234a = r1
            r0.<init>()
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r15) {
            r14 = this;
            java.lang.Object r14 = r14.f17234a
            ce.b r14 = (p060ce.C3202b) r14
            android.os.Bundle r15 = (android.os.Bundle) r15
            r14.getClass()
            boolean r0 = com.google.android.gms.internal.cast.C4521v1.f53335k
            if (r0 != 0) goto Lf
            goto L229
        Lf:
            android.content.Context r2 = r14.f37224a
            ge.B r3 = r14.f37229f
            ce.j r4 = r14.f37226c
            com.google.android.gms.internal.cast.d0 r5 = r14.f37234k
            com.google.android.gms.internal.cast.F r6 = r14.f37230g
            com.google.android.gms.internal.cast.v1 r1 = new com.google.android.gms.internal.cast.v1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r14 = "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"
            boolean r14 = r15.containsKey(r14)
            r0 = 1
            r4 = 0
            if (r14 == 0) goto L2f
            java.lang.String r14 = "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"
            int r14 = r15.getInt(r14, r4)
            goto L42
        L2f:
            java.lang.String r14 = "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"
            boolean r14 = r15.containsKey(r14)
            if (r14 == 0) goto L41
            java.lang.String r14 = "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"
            boolean r14 = r15.getBoolean(r14, r4)
            if (r14 == 0) goto L41
            r14 = r0
            goto L42
        L41:
            r14 = r4
        L42:
            java.lang.String r5 = "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"
            boolean r5 = r15.getBoolean(r5, r4)
            java.lang.String r6 = "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED"
            boolean r6 = r15.getBoolean(r6, r4)
            com.google.android.gms.internal.cast.C4521v1.f53335k = r6
            if (r14 != 0) goto L57
            if (r5 != 0) goto L56
            if (r6 == 0) goto L229
        L56:
            r14 = r4
        L57:
            java.lang.String r6 = "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"
            r7 = 5
            long r6 = r15.getLong(r6, r7)
            com.google.android.gms.internal.cast.i0 r8 = new com.google.android.gms.internal.cast.i0
            r8.<init>(r2, r6)
            r1.f53343h = r8
            java.lang.String r6 = r2.getPackageName()
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r7 = ".client_cast_analytics_data"
            java.lang.String r7 = A.c.d(r6, r7)
            java.lang.String r8 = "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE"
            long r8 = r15.getLong(r8)
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 != 0) goto L7f
            goto L80
        L7f:
            r0 = 2
        L80:
            r1.f53344i = r0
            Hd.y.b(r2)
            Hd.y r0 = Hd.y.a()
            Fd.a r8 = Fd.a.f4375e
            Hd.v r0 = r0.c(r8)
            java.lang.String r8 = "proto"
            java.lang.String r9 = "CAST_SENDER_SDK"
            Ed.c r12 = new Ed.c
            r12.<init>(r8)
            com.google.android.gms.internal.cast.r2 r8 = com.google.android.gms.internal.cast.C4490r2.f53274b
            Hd.x r0 = r0.a(r9, r12, r8)
            r1.f53342g = r0
            java.lang.String r0 = "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"
            boolean r0 = r15.containsKey(r0)
            if (r0 == 0) goto Lb4
            java.lang.String r0 = "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"
            long r8 = r15.getLong(r0)
            java.lang.Long r15 = java.lang.Long.valueOf(r8)
            r1.f53340e = r15
        Lb4:
            android.content.Context r15 = r2.getApplicationContext()
            android.content.SharedPreferences r15 = r15.getSharedPreferences(r7, r4)
            if (r14 == 0) goto Lef
            java.lang.String r0 = "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR"
            java.lang.String r2 = "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            le.p$a r2 = p245le.AbstractC5411p.a()
            Eg.a r7 = new Eg.a
            r7.<init>(r0, r3)
            r2.f64446a = r7
            je.d r0 = p038be.A.f35897c
            je.d[] r0 = new p206je.C5157d[]{r0}
            r2.f64448c = r0
            r2.f64447b = r4
            r0 = 8426(0x20ea, float:1.1807E-41)
            r2.f64449d = r0
            le.P r0 = r2.a()
            Ve.F r0 = r3.d(r4, r0)
            com.google.android.gms.internal.cast.j1 r2 = new com.google.android.gms.internal.cast.j1
            r2.<init>(r1, r6, r14, r15)
            r0.f(r2)
        Lef:
            if (r5 == 0) goto L209
            p283ne.C5538m.h(r15)
            ge.b r14 = com.google.android.gms.internal.cast.C4507t3.f53309i
            java.lang.Class<com.google.android.gms.internal.cast.t3> r14 = com.google.android.gms.internal.cast.C4507t3.class
            monitor-enter(r14)
            com.google.android.gms.internal.cast.t3 r0 = com.google.android.gms.internal.cast.C4507t3.f53311k     // Catch: java.lang.Throwable -> L105
            if (r0 != 0) goto L109
            com.google.android.gms.internal.cast.t3 r0 = new com.google.android.gms.internal.cast.t3     // Catch: java.lang.Throwable -> L105
            r0.<init>(r15, r1, r6)     // Catch: java.lang.Throwable -> L105
            com.google.android.gms.internal.cast.C4507t3.f53311k = r0     // Catch: java.lang.Throwable -> L105
            goto L109
        L105:
            r0 = move-exception
            r15 = r0
            goto L207
        L109:
            com.google.android.gms.internal.cast.t3 r15 = com.google.android.gms.internal.cast.C4507t3.f53311k     // Catch: java.lang.Throwable -> L105
            monitor-exit(r14)
            java.util.HashSet r14 = r15.f53317f
            android.content.SharedPreferences r0 = r15.f53313b
            java.lang.String r1 = "feature_usage_sdk_version"
            r2 = 0
            java.lang.String r3 = r0.getString(r1, r2)
            java.lang.String r4 = "feature_usage_package_name"
            java.lang.String r2 = r0.getString(r4, r2)
            r14.clear()
            java.util.HashSet r5 = r15.f53318g
            r5.clear()
            r15.f53319h = r10
            java.lang.String r6 = com.google.android.gms.internal.cast.C4507t3.f53310j
            boolean r3 = r6.equals(r3)
            java.lang.String r7 = "feature_usage_timestamp_"
            java.lang.String r8 = "feature_usage_last_report_time"
            java.lang.String r9 = r15.f53314c
            if (r3 == 0) goto L1c5
            boolean r2 = r9.equals(r2)
            if (r2 != 0) goto L13d
            goto L1c5
        L13d:
            long r1 = r0.getLong(r8, r10)
            r15.f53319h = r1
            long r1 = java.lang.System.currentTimeMillis()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.Map r4 = r0.getAll()
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        L158:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L1b0
            java.lang.Object r6 = r4.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r8 = r6.startsWith(r7)
            if (r8 == 0) goto L158
            long r8 = r0.getLong(r6, r10)
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 == 0) goto L17f
            long r8 = r1 - r8
            r12 = 1209600000(0x48190800, double:5.97621805E-315)
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 <= 0) goto L17f
            r3.add(r6)
            goto L158
        L17f:
            java.lang.String r8 = "feature_usage_timestamp_reported_feature_"
            boolean r8 = r6.startsWith(r8)
            r9 = 41
            if (r8 == 0) goto L19a
            java.lang.String r6 = r6.substring(r9)
            com.google.android.gms.internal.cast.N2 r6 = com.google.android.gms.internal.cast.C4507t3.c(r6)
            if (r6 == 0) goto L158
            r5.add(r6)
            r14.add(r6)
            goto L158
        L19a:
            java.lang.String r8 = "feature_usage_timestamp_detected_feature_"
            boolean r8 = r6.startsWith(r8)
            if (r8 == 0) goto L158
            java.lang.String r6 = r6.substring(r9)
            com.google.android.gms.internal.cast.N2 r6 = com.google.android.gms.internal.cast.C4507t3.c(r6)
            if (r6 == 0) goto L158
            r14.add(r6)
            goto L158
        L1b0:
            r15.b(r3)
            com.google.android.gms.internal.cast.s0 r14 = r15.f53316e
            p283ne.C5538m.h(r14)
            com.google.android.gms.internal.cast.W2 r14 = r15.f53315d
            p283ne.C5538m.h(r14)
            com.google.android.gms.internal.cast.s0 r14 = r15.f53316e
            com.google.android.gms.internal.cast.W2 r15 = r15.f53315d
            r14.post(r15)
            goto L201
        L1c5:
            java.util.HashSet r14 = new java.util.HashSet
            r14.<init>()
            java.util.Map r2 = r0.getAll()
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L1d6:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1ec
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r5 = r3.startsWith(r7)
            if (r5 == 0) goto L1d6
            r14.add(r3)
            goto L1d6
        L1ec:
            r14.add(r8)
            r15.b(r14)
            android.content.SharedPreferences$Editor r14 = r0.edit()
            android.content.SharedPreferences$Editor r14 = r14.putString(r1, r6)
            android.content.SharedPreferences$Editor r14 = r14.putString(r4, r9)
            r14.apply()
        L201:
            com.google.android.gms.internal.cast.N2 r14 = com.google.android.gms.internal.cast.N2.zzf
            com.google.android.gms.internal.cast.C4507t3.a(r14)
            goto L209
        L207:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L105
            throw r15
        L209:
            boolean r14 = com.google.android.gms.internal.cast.C4521v1.f53335k
            if (r14 == 0) goto L229
            java.lang.Class<com.google.android.gms.internal.cast.M4> r14 = com.google.android.gms.internal.cast.M4.class
            monitor-enter(r14)
            com.google.android.gms.internal.cast.M4 r15 = com.google.android.gms.internal.cast.M4.f52953a     // Catch: java.lang.Throwable -> L222
            if (r15 != 0) goto L225
            com.google.android.gms.internal.cast.M4 r15 = new com.google.android.gms.internal.cast.M4     // Catch: java.lang.Throwable -> L222
            r15.<init>()     // Catch: java.lang.Throwable -> L222
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L222
            r0.<init>()     // Catch: java.lang.Throwable -> L222
            com.google.android.gms.internal.cast.M4.f52953a = r15     // Catch: java.lang.Throwable -> L222
            monitor-exit(r14)
            return
        L222:
            r0 = move-exception
            r15 = r0
            goto L227
        L225:
            monitor-exit(r14)
            return
        L227:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L222
            throw r15
        L229:
            return
    }
}
