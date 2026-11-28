package p358r8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p358r8.a f74842a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Nj.InterfaceC1721r0 f74843b;

    /* JADX INFO: renamed from: r8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0819a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f74844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f74846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f74847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f74848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f74849f;

        public C0819a(long r1, long r3, long r5, long r7, long r9, java.lang.String r11) {
                r0 = this;
                r0.<init>()
                r0.f74844a = r1
                r0.f74845b = r3
                r0.f74846c = r5
                r0.f74847d = r7
                r0.f74848e = r9
                r0.f74849f = r11
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof p358r8.a.C0819a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r8.a$a r8 = (p358r8.a.C0819a) r8
                long r3 = r8.f74844a
                long r5 = r7.f74844a
                int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r1 == 0) goto L15
                return r2
            L15:
                long r3 = r7.f74845b
                long r5 = r8.f74845b
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L1e
                return r2
            L1e:
                long r3 = r7.f74846c
                long r5 = r8.f74846c
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L27
                return r2
            L27:
                long r3 = r7.f74847d
                long r5 = r8.f74847d
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L30
                return r2
            L30:
                long r3 = r7.f74848e
                long r5 = r8.f74848e
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L39
                return r2
            L39:
                java.lang.String r7 = r7.f74849f
                java.lang.String r8 = r8.f74849f
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 != 0) goto L44
                return r2
            L44:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                long r0 = r4.f74844a
                int r0 = java.lang.Long.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                long r2 = r4.f74845b
                int r0 = F9.h.b(r0, r1, r2)
                long r2 = r4.f74846c
                int r0 = F9.h.b(r0, r1, r2)
                long r2 = r4.f74847d
                int r0 = F9.h.b(r0, r1, r2)
                long r2 = r4.f74848e
                int r0 = F9.h.b(r0, r1, r2)
                java.lang.String r4 = r4.f74849f
                int r4 = r4.hashCode()
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r4 = this;
                long r0 = r4.f74848e
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto La
                r0 = 1
                goto Lb
            La:
                r0 = 0
            Lb:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "total="
                r1.<init>(r2)
                long r2 = r4.f74844a
                r1.append(r2)
                java.lang.String r2 = " ok="
                r1.append(r2)
                long r2 = r4.f74845b
                r1.append(r2)
                java.lang.String r2 = " fail="
                r1.append(r2)
                long r2 = r4.f74846c
                r1.append(r2)
                java.lang.String r2 = " consecFail="
                r1.append(r2)
                long r2 = r4.f74847d
                r1.append(r2)
                java.lang.String r2 = " everOk="
                r1.append(r2)
                r1.append(r0)
                java.lang.String r0 = " history="
                r1.append(r0)
                java.lang.String r4 = r4.f74849f
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                return r4
        }
    }

    static {
            r8.a r0 = new r8.a
            r0.<init>()
            p358r8.a.f74842a = r0
            return
    }

    public static final java.lang.Object a(p358r8.a r21, android.content.Context r22, java.lang.String r23, p150gi.c r24) {
            r0 = r21
            r1 = r24
            r0.getClass()
            boolean r2 = r1 instanceof p358r8.e
            if (r2 == 0) goto L1a
            r2 = r1
            r8.e r2 = (p358r8.e) r2
            int r3 = r2.f74863j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f74863j = r3
            goto L1f
        L1a:
            r8.e r2 = new r8.e
            r2.<init>(r0, r1)
        L1f:
            java.lang.Object r1 = r2.f74861g
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f74863j
            r5 = 0
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L62
            if (r4 == r7) goto L52
            if (r4 != r6) goto L4a
            long r3 = r2.f74860f
            java.lang.String r6 = r2.f74859e
            java.lang.String r8 = r2.f74858d
            java.lang.String r9 = r2.f74857c
            android.content.Context r10 = r2.f74856b
            r8.a r2 = r2.f74855a
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L41
            r14 = r8
            r15 = r10
            goto Lb9
        L41:
            r0 = move-exception
            r17 = r0
            r13 = r6
            r19 = r8
        L47:
            r14 = r9
            goto L12c
        L4a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L52:
            java.lang.String r0 = r2.f74857c
            android.content.Context r4 = r2.f74856b
            r8.a r8 = r2.f74855a
            p020ai.r.b(r1)
            r20 = r4
            r4 = r0
            r0 = r1
            r1 = r20
            goto L7d
        L62:
            p020ai.r.b(r1)
            r2.f74855a = r0
            r1 = r22
            r2.f74856b = r1
            r4 = r23
            r2.f74857c = r4
            r2.f74863j = r7
            java.lang.Object r8 = r0.c(r2)
            if (r8 != r3) goto L78
            goto Lb1
        L78:
            r20 = r8
            r8 = r0
            r0 = r20
        L7d:
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            long r10 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r12 = "establish_or_sign"
            lb.b r0 = D1.v.e()     // Catch: java.lang.Exception -> L12a
            lb.b$b r0 = r0.h()     // Catch: java.lang.Exception -> L12a
            ob.b r0 = r0.f64314e     // Catch: java.lang.Exception -> L12a
            java.lang.String r13 = "FPDI_HEALTH_PROBE"
            java.nio.charset.Charset r14 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L12a
            byte[] r13 = r13.getBytes(r14)     // Catch: java.lang.Exception -> L12a
            java.lang.String r14 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r13, r14)     // Catch: java.lang.Exception -> L12a
            r2.f74855a = r8     // Catch: java.lang.Exception -> L12a
            r2.f74856b = r1     // Catch: java.lang.Exception -> L12a
            r2.f74857c = r4     // Catch: java.lang.Exception -> L12a
            r2.f74858d = r9     // Catch: java.lang.Exception -> L12a
            r2.f74859e = r12     // Catch: java.lang.Exception -> L12a
            r2.f74860f = r10     // Catch: java.lang.Exception -> L12a
            r2.f74863j = r6     // Catch: java.lang.Exception -> L12a
            java.io.Serializable r0 = r0.b(r13, r2)     // Catch: java.lang.Exception -> L12a
            if (r0 != r3) goto Lb2
        Lb1:
            return r3
        Lb2:
            r15 = r1
            r2 = r8
            r14 = r9
            r6 = r12
            r1 = r0
            r9 = r4
            r3 = r10
        Lb9:
            byte[] r1 = (byte[]) r1     // Catch: java.lang.Exception -> L100
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L100
            long r10 = r10 - r3
            if (r1 != 0) goto L105
            java.lang.String r8 = "sign_returned_null"
            lb.b r0 = D1.v.e()     // Catch: java.lang.Exception -> Lf7
            lb.b$b r0 = r0.h()     // Catch: java.lang.Exception -> Lf7
            ob.b r0 = r0.f64314e     // Catch: java.lang.Exception -> Lf7
            java.lang.Exception r12 = r0.f67250f     // Catch: java.lang.Exception -> Lf7
            r8.a$a r13 = r2.d(r15, r5)     // Catch: java.lang.Exception -> Lf7
            rg.b$a r0 = b(r8, r9, r10, r12, r13, r14)     // Catch: java.lang.Exception -> Lf7
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Exception -> Lf7
            rg.b r6 = new rg.b     // Catch: java.lang.Exception -> Lf7
            r6.<init>(r0)     // Catch: java.lang.Exception -> Lf7
            r1.setCustomKeys(r6)     // Catch: java.lang.Exception -> Lf7
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r1 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion     // Catch: java.lang.Exception -> Lf7
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Lf7
            java.lang.String r7 = "FPDI full sign returned null"
            r6.<init>(r7, r12)     // Catch: java.lang.Exception -> Lf7
            r1.recordNonFatal(r15, r6, r0)     // Catch: java.lang.Exception -> Lf7
            r13.toString()     // Catch: java.lang.Exception -> Lf7
            java.util.Objects.toString(r12)     // Catch: java.lang.Exception -> Lf7
            goto L150
        Lf7:
            r0 = move-exception
            r17 = r0
            r13 = r8
        Lfb:
            r19 = r14
            r10 = r15
            goto L47
        L100:
            r0 = move-exception
            r17 = r0
            r13 = r6
            goto Lfb
        L105:
            r8.a$a r13 = r2.d(r15, r7)     // Catch: java.lang.Exception -> L100
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Exception -> L100
            java.lang.String r8 = "ok"
            r12 = 0
            rg.b$a r1 = b(r8, r9, r10, r12, r13, r14)     // Catch: java.lang.Exception -> L100
            rg.b r7 = new rg.b     // Catch: java.lang.Exception -> L100
            r7.<init>(r1)     // Catch: java.lang.Exception -> L100
            r0.setCustomKeys(r7)     // Catch: java.lang.Exception -> L100
            r13.toString()     // Catch: java.lang.Exception -> L100
            goto L150
        L120:
            r17 = r0
            r14 = r4
            r2 = r8
            r19 = r9
            r3 = r10
            r13 = r12
            r10 = r1
            goto L12c
        L12a:
            r0 = move-exception
            goto L120
        L12c:
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r15 = r0 - r3
            r8.a$a r18 = r2.d(r10, r5)
            rg.b$a r0 = b(r13, r14, r15, r17, r18, r19)
            r1 = r17
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            rg.b r3 = new rg.b
            r3.<init>(r0)
            r2.setCustomKeys(r3)
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r2 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion
            r2.recordNonFatal(r10, r1, r0)
            r18.toString()
        L150:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static rg.b.a b(java.lang.String r2, java.lang.String r3, long r4, java.lang.Exception r6, p358r8.a.C0819a r7, java.lang.String r8) {
            rg.b$a r0 = new rg.b$a
            r0.<init>()
            java.lang.String r1 = "probe_step"
            r0.c(r1, r2)
            java.lang.String r1 = "probe_key_attestation"
            r0.c(r1, r8)
            java.lang.String r8 = "probe_trigger"
            r0.c(r8, r3)
            java.lang.String r3 = "probe_time_to_fail_ms"
            r0.b(r3, r4)
            if (r6 == 0) goto L24
            java.lang.Class r2 = r6.getClass()
            java.lang.String r2 = r2.getSimpleName()
            goto L31
        L24:
            java.lang.String r3 = "ok"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L2f
            java.lang.String r2 = "none"
            goto L31
        L2f:
            java.lang.String r2 = "null_result"
        L31:
            java.lang.String r3 = "probe_failure_reason"
            r0.c(r3, r2)
            java.lang.String r2 = "probe_app_version"
            r3 = 1626(0x65a, double:8.034E-321)
            r0.b(r2, r3)
            java.lang.String r2 = "probe_total"
            long r3 = r7.f74844a
            r0.b(r2, r3)
            java.lang.String r2 = "probe_success"
            long r3 = r7.f74845b
            r0.b(r2, r3)
            java.lang.String r2 = "probe_failure"
            long r3 = r7.f74846c
            r0.b(r2, r3)
            java.lang.String r2 = "probe_consecutive_failures"
            long r3 = r7.f74847d
            r0.b(r2, r3)
            long r2 = r7.f74848e
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L63
            r2 = 1
            goto L64
        L63:
            r2 = 0
        L64:
            java.lang.String r3 = "probe_ever_succeeded"
            r0.a(r3, r2)
            java.lang.String r2 = r7.f74849f
            java.lang.String r3 = "probe_history"
            r0.c(r3, r2)
            return r0
    }

    public final java.lang.Object c(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p358r8.b
            if (r0 == 0) goto L13
            r0 = r6
            r8.b r0 = (p358r8.b) r0
            int r1 = r0.f74852c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74852c = r1
            goto L18
        L13:
            r8.b r0 = new r8.b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f74850a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f74852c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r5)
            goto L56
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r5)
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Uj.d r5 = Nj.H.a(r5)
            r8.d r1 = new r8.d
            r3 = 2
            r4 = 0
            r1.<init>(r3, r4)
            r3 = 3
            Nj.O r5 = Nj.C1699g.a(r5, r4, r4, r1, r3)
            r8.c r1 = new r8.c
            r1.<init>(r5, r4)
            r0.f74852c = r2
            r2 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r5 = Nj.S0.d(r2, r1, r0)
            if (r5 != r6) goto L56
            return r6
        L56:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L5c
            java.lang.String r5 = "timeout"
        L5c:
            return r5
    }

    public final synchronized p358r8.a.C0819a d(android.content.Context r20, boolean r21) {
            r19 = this;
            monitor-enter(r19)
            java.lang.String r0 = "fpdi_probe_stats"
            r1 = 0
            r2 = r20
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)     // Catch: java.lang.Throwable -> L41
            r8.a$a r1 = new r8.a$a     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "total"
            r3 = 0
            long r5 = r0.getLong(r2, r3)     // Catch: java.lang.Throwable -> L41
            r7 = 1
            long r5 = r5 + r7
            java.lang.String r2 = "success"
            long r9 = r0.getLong(r2, r3)     // Catch: java.lang.Throwable -> L41
            if (r21 == 0) goto L21
            r11 = r7
            goto L22
        L21:
            r11 = r3
        L22:
            long r9 = r9 + r11
            java.lang.String r2 = "failure"
            long r11 = r0.getLong(r2, r3)     // Catch: java.lang.Throwable -> L41
            if (r21 == 0) goto L2d
            r13 = r3
            goto L2e
        L2d:
            r13 = r7
        L2e:
            long r11 = r11 + r13
            if (r21 == 0) goto L33
            r13 = r3
            goto L3a
        L33:
            java.lang.String r2 = "consecutive_failures"
            long r13 = r0.getLong(r2, r3)     // Catch: java.lang.Throwable -> L41
            long r13 = r13 + r7
        L3a:
            if (r21 == 0) goto L43
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L41
            goto L49
        L41:
            r0 = move-exception
            goto La0
        L43:
            java.lang.String r2 = "last_success_at"
            long r2 = r0.getLong(r2, r3)     // Catch: java.lang.Throwable -> L41
        L49:
            java.lang.String r4 = "history"
            java.lang.String r7 = ""
            java.lang.String r4 = r0.getString(r4, r7)     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L55
            java.lang.String r4 = ""
        L55:
            if (r21 == 0) goto L5a
            java.lang.String r7 = "1"
            goto L5c
        L5a:
            java.lang.String r7 = "0"
        L5c:
            java.lang.String r4 = r4.concat(r7)     // Catch: java.lang.Throwable -> L41
            r7 = 50
            java.lang.String r4 = Gj.B.r0(r7, r4)     // Catch: java.lang.Throwable -> L41
            r15 = r11
            r12 = r4
            r17 = r9
            r10 = r2
            r2 = r5
            r4 = r17
            r6 = r15
            r8 = r13
            r1.<init>(r2, r4, r6, r8, r10, r12)     // Catch: java.lang.Throwable -> L41
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L41
            java.lang.String r13 = "total"
            android.content.SharedPreferences$Editor r0 = r0.putLong(r13, r2)     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "success"
            android.content.SharedPreferences$Editor r0 = r0.putLong(r2, r4)     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "failure"
            android.content.SharedPreferences$Editor r0 = r0.putLong(r2, r6)     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "consecutive_failures"
            android.content.SharedPreferences$Editor r0 = r0.putLong(r2, r8)     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "last_success_at"
            android.content.SharedPreferences$Editor r0 = r0.putLong(r2, r10)     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "history"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r12)     // Catch: java.lang.Throwable -> L41
            r0.apply()     // Catch: java.lang.Throwable -> L41
            monitor-exit(r19)
            return r1
        La0:
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L41
            throw r0
    }
}
