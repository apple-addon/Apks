package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6764a;

    public /* synthetic */ f1(int r1) {
            r0 = this;
            r0.f6764a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r83) {
            r82 = this;
            r1 = 1
            r2 = r82
            int r2 = r2.f6764a
            switch(r2) {
                case 0: goto L2f2;
                case 1: goto L36;
                case 2: goto L2f;
                case 3: goto L28;
                case 4: goto L17;
                default: goto L8;
            }
        L8:
            r0 = r83
            V0.M r0 = (V0.M) r0
            java.lang.String r2 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r0, r2)
            r0.P(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L17:
            r0 = r83
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.d(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L28:
            r0 = r83
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2f:
            r0 = r83
            m1.y0$a r0 = (m1.y0.a) r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L36:
            r2 = r83
            o5.a r2 = (p295o5.a) r2
            java.lang.String r3 = "_connection"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?"
            o5.c r2 = r2.J0(r3)
            r3 = 200(0xc8, float:2.8E-43)
            long r3 = (long) r3
            r2.y(r1, r3)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r3 = "id"
            int r3 = Bi.e.f(r2, r3)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r4 = "state"
            int r4 = Bi.e.f(r2, r4)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r5 = "worker_class_name"
            int r5 = Bi.e.f(r2, r5)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r6 = "input_merger_class_name"
            int r6 = Bi.e.f(r2, r6)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r7 = "input"
            int r7 = Bi.e.f(r2, r7)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r8 = "output"
            int r8 = Bi.e.f(r2, r8)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r9 = "initial_delay"
            int r9 = Bi.e.f(r2, r9)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r10 = "interval_duration"
            int r10 = Bi.e.f(r2, r10)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r11 = "flex_duration"
            int r11 = Bi.e.f(r2, r11)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r12 = "run_attempt_count"
            int r12 = Bi.e.f(r2, r12)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r13 = "backoff_policy"
            int r13 = Bi.e.f(r2, r13)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r14 = "backoff_delay_duration"
            int r14 = Bi.e.f(r2, r14)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r15 = "last_enqueue_time"
            int r15 = Bi.e.f(r2, r15)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r0 = "minimum_retention_duration"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r1 = "schedule_requested_at"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r82 = r1
            java.lang.String r1 = "run_in_foreground"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r83 = r1
            java.lang.String r1 = "out_of_quota_policy"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r16 = r1
            java.lang.String r1 = "period_count"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r17 = r1
            java.lang.String r1 = "generation"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r18 = r1
            java.lang.String r1 = "next_schedule_time_override"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r19 = r1
            java.lang.String r1 = "next_schedule_time_override_generation"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r20 = r1
            java.lang.String r1 = "stop_reason"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r21 = r1
            java.lang.String r1 = "trace_tag"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r22 = r1
            java.lang.String r1 = "backoff_on_system_interruptions"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r23 = r1
            java.lang.String r1 = "required_network_type"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r24 = r1
            java.lang.String r1 = "required_network_request"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r25 = r1
            java.lang.String r1 = "requires_charging"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r26 = r1
            java.lang.String r1 = "requires_device_idle"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r27 = r1
            java.lang.String r1 = "requires_battery_not_low"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r28 = r1
            java.lang.String r1 = "requires_storage_not_low"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r29 = r1
            java.lang.String r1 = "trigger_content_update_delay"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r30 = r1
            java.lang.String r1 = "trigger_max_content_delay"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r31 = r1
            java.lang.String r1 = "content_uri_triggers"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L23c
            r32 = r1
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L23c
            r1.<init>()     // Catch: java.lang.Throwable -> L23c
        L13c:
            boolean r33 = r2.H0()     // Catch: java.lang.Throwable -> L23c
            if (r33 == 0) goto L2ea
            java.lang.String r35 = r2.y0(r3)     // Catch: java.lang.Throwable -> L23c
            r33 = r0
            r68 = r1
            long r0 = r2.n0(r4)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            M5.C$b r36 = U5.X.f(r0)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r37 = r2.y0(r5)     // Catch: java.lang.Throwable -> L23c
            java.lang.String r38 = r2.y0(r6)     // Catch: java.lang.Throwable -> L23c
            byte[] r0 = r2.i0(r7)     // Catch: java.lang.Throwable -> L23c
            androidx.work.b r1 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> L23c
            androidx.work.b r39 = androidx.work.b.C0407b.a(r0)     // Catch: java.lang.Throwable -> L23c
            byte[] r0 = r2.i0(r8)     // Catch: java.lang.Throwable -> L23c
            androidx.work.b r40 = androidx.work.b.C0407b.a(r0)     // Catch: java.lang.Throwable -> L23c
            long r41 = r2.n0(r9)     // Catch: java.lang.Throwable -> L23c
            long r43 = r2.n0(r10)     // Catch: java.lang.Throwable -> L23c
            long r45 = r2.n0(r11)     // Catch: java.lang.Throwable -> L23c
            long r0 = r2.n0(r12)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            r48 = r0
            long r0 = r2.n0(r13)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            M5.a r49 = U5.X.c(r0)     // Catch: java.lang.Throwable -> L23c
            long r50 = r2.n0(r14)     // Catch: java.lang.Throwable -> L23c
            long r52 = r2.n0(r15)     // Catch: java.lang.Throwable -> L23c
            r0 = r33
            long r54 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            r1 = r82
            long r56 = r2.n0(r1)     // Catch: java.lang.Throwable -> L23c
            r33 = r0
            r82 = r3
            r0 = r83
            r83 = r4
            long r3 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L23c
            if (r3 == 0) goto L1b4
            r58 = 1
        L1ae:
            r4 = r1
            r3 = r16
            r16 = r0
            goto L1b7
        L1b4:
            r58 = 0
            goto L1ae
        L1b7:
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            M5.A r59 = U5.X.e(r0)     // Catch: java.lang.Throwable -> L23c
            r1 = r3
            r0 = r17
            r17 = r4
            long r3 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L23c
            r69 = r1
            r4 = r18
            r18 = r0
            long r0 = r2.n0(r4)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            r1 = r19
            long r62 = r2.n0(r1)     // Catch: java.lang.Throwable -> L23c
            r61 = r0
            r60 = r3
            r19 = r4
            r0 = r20
            long r3 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L23c
            r20 = r1
            r4 = r21
            r21 = r0
            long r0 = r2.n0(r4)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            r1 = r22
            boolean r22 = r2.N(r1)     // Catch: java.lang.Throwable -> L23c
            r34 = 0
            if (r22 == 0) goto L204
            r66 = r34
        L1ff:
            r65 = r0
            r0 = r23
            goto L20b
        L204:
            java.lang.String r22 = r2.y0(r1)     // Catch: java.lang.Throwable -> L23c
            r66 = r22
            goto L1ff
        L20b:
            boolean r22 = r2.N(r0)     // Catch: java.lang.Throwable -> L23c
            if (r22 == 0) goto L218
            r64 = r3
            r22 = r4
            r3 = r34
            goto L225
        L218:
            r64 = r3
            r22 = r4
            long r3 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L23c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L23c
        L225:
            if (r3 == 0) goto L234
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L23c
            if (r3 == 0) goto L22f
            r3 = 1
            goto L230
        L22f:
            r3 = 0
        L230:
            java.lang.Boolean r34 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L23c
        L234:
            r23 = r0
            r4 = r1
            r3 = r24
            r67 = r34
            goto L23f
        L23c:
            r0 = move-exception
            goto L2ee
        L23f:
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            M5.s r72 = U5.X.d(r0)     // Catch: java.lang.Throwable -> L23c
            r0 = r25
            byte[] r1 = r2.i0(r0)     // Catch: java.lang.Throwable -> L23c
            androidx.work.impl.utils.h r71 = U5.X.j(r1)     // Catch: java.lang.Throwable -> L23c
            r24 = r3
            r25 = r4
            r1 = r26
            long r3 = r2.n0(r1)     // Catch: java.lang.Throwable -> L23c
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L23c
            if (r3 == 0) goto L267
            r73 = 1
        L261:
            r4 = r0
            r26 = r1
            r3 = r27
            goto L26a
        L267:
            r73 = 0
            goto L261
        L26a:
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            if (r0 == 0) goto L279
            r74 = 1
        L273:
            r27 = r3
            r1 = r4
            r0 = r28
            goto L27c
        L279:
            r74 = 0
            goto L273
        L27c:
            long r3 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L23c
            if (r3 == 0) goto L28b
            r75 = 1
        L285:
            r28 = r0
            r4 = r1
            r3 = r29
            goto L28e
        L28b:
            r75 = 0
            goto L285
        L28e:
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L23c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L23c
            if (r0 == 0) goto L29a
            r76 = 1
        L297:
            r0 = r30
            goto L29d
        L29a:
            r76 = 0
            goto L297
        L29d:
            long r77 = r2.n0(r0)     // Catch: java.lang.Throwable -> L23c
            r1 = r31
            long r79 = r2.n0(r1)     // Catch: java.lang.Throwable -> L23c
            r30 = r0
            r0 = r32
            byte[] r29 = r2.i0(r0)     // Catch: java.lang.Throwable -> L23c
            java.util.LinkedHashSet r81 = U5.X.a(r29)     // Catch: java.lang.Throwable -> L23c
            M5.e r47 = new M5.e     // Catch: java.lang.Throwable -> L23c
            r70 = r47
            r70.<init>(r71, r72, r73, r74, r75, r76, r77, r79, r81)     // Catch: java.lang.Throwable -> L23c
            r47 = r70
            U5.z r34 = new U5.z     // Catch: java.lang.Throwable -> L23c
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r43, r45, r47, r48, r49, r50, r52, r54, r56, r58, r59, r60, r61, r62, r64, r65, r66, r67)     // Catch: java.lang.Throwable -> L23c
            r32 = r0
            r0 = r34
            r31 = r1
            r1 = r68
            r1.add(r0)     // Catch: java.lang.Throwable -> L23c
            r29 = r3
            r0 = r33
            r3 = r82
            r82 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r25
            r25 = r4
            r4 = r83
            r83 = r16
            r16 = r69
            goto L13c
        L2ea:
            r2.close()
            return r1
        L2ee:
            r2.close()
            throw r0
        L2f2:
            r0 = r83
            I.p r0 = (I.C1257p) r0
            float r1 = r0.f6814a
            int r1 = java.lang.Math.round(r1)
            if (r1 >= 0) goto L2ff
            r1 = 0
        L2ff:
            float r0 = r0.f6815b
            int r0 = java.lang.Math.round(r0)
            if (r0 >= 0) goto L308
            r0 = 0
        L308:
            long r1 = (long) r1
            r3 = 32
            long r1 = r1 << r3
            long r3 = (long) r0
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            long r0 = r1 | r3
            O1.l r2 = new O1.l
            r2.<init>(r0)
            return r2
    }
}
