package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22084b;

    public /* synthetic */ B(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22083a = r2
            r0.f22084b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r70) {
            r69 = this;
            r0 = r69
            java.lang.String r1 = r0.f22084b
            int r0 = r0.f22083a
            switch(r0) {
                case 0: goto L27;
                case 1: goto L18;
                default: goto L9;
            }
        L9:
            r0 = r70
            w1.L r0 = (p447w1.L) r0
            java.lang.String r2 = "$this$semantics"
            kotlin.jvm.internal.l.g(r0, r2)
            p447w1.H.h(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L18:
            r0 = r70
            db.d r0 = (p079db.d) r0
            java.lang.String r0 = r0.f56706a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L27:
            r0 = r70
            o5.a r0 = (p295o5.a) r0
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "SELECT * FROM workspec WHERE id=?"
            o5.c r2 = r0.J0(r2)
            r0 = 1
            r2.J(r0, r1)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r1 = "id"
            int r1 = Bi.e.f(r2, r1)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r3 = "state"
            int r3 = Bi.e.f(r2, r3)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r4 = "worker_class_name"
            int r4 = Bi.e.f(r2, r4)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r5 = "input_merger_class_name"
            int r5 = Bi.e.f(r2, r5)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r6 = "input"
            int r6 = Bi.e.f(r2, r6)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r7 = "output"
            int r7 = Bi.e.f(r2, r7)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r8 = "initial_delay"
            int r8 = Bi.e.f(r2, r8)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r9 = "interval_duration"
            int r9 = Bi.e.f(r2, r9)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r10 = "flex_duration"
            int r10 = Bi.e.f(r2, r10)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r11 = "run_attempt_count"
            int r11 = Bi.e.f(r2, r11)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r12 = "backoff_policy"
            int r12 = Bi.e.f(r2, r12)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r13 = "backoff_delay_duration"
            int r13 = Bi.e.f(r2, r13)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r14 = "last_enqueue_time"
            int r14 = Bi.e.f(r2, r14)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r15 = "minimum_retention_duration"
            int r15 = Bi.e.f(r2, r15)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r0 = "schedule_requested_at"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r70 = r0
            java.lang.String r0 = "run_in_foreground"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r16 = r0
            java.lang.String r0 = "out_of_quota_policy"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r17 = r0
            java.lang.String r0 = "period_count"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r18 = r0
            java.lang.String r0 = "generation"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r19 = r0
            java.lang.String r0 = "next_schedule_time_override"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r20 = r0
            java.lang.String r0 = "next_schedule_time_override_generation"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r21 = r0
            java.lang.String r0 = "stop_reason"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r22 = r0
            java.lang.String r0 = "trace_tag"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r23 = r0
            java.lang.String r0 = "backoff_on_system_interruptions"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r24 = r0
            java.lang.String r0 = "required_network_type"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r25 = r0
            java.lang.String r0 = "required_network_request"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r26 = r0
            java.lang.String r0 = "requires_charging"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r27 = r0
            java.lang.String r0 = "requires_device_idle"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r28 = r0
            java.lang.String r0 = "requires_battery_not_low"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r29 = r0
            java.lang.String r0 = "requires_storage_not_low"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r30 = r0
            java.lang.String r0 = "trigger_content_update_delay"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r31 = r0
            java.lang.String r0 = "trigger_max_content_delay"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            r32 = r0
            java.lang.String r0 = "content_uri_triggers"
            int r0 = Bi.e.f(r2, r0)     // Catch: java.lang.Throwable -> L1f8
            boolean r33 = r2.H0()     // Catch: java.lang.Throwable -> L1f8
            r34 = 0
            if (r33 == 0) goto L272
            java.lang.String r36 = r2.y0(r1)     // Catch: java.lang.Throwable -> L1f8
            r33 = r0
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L1f8
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L1f8
            M5.C$b r37 = U5.X.f(r0)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r38 = r2.y0(r4)     // Catch: java.lang.Throwable -> L1f8
            java.lang.String r39 = r2.y0(r5)     // Catch: java.lang.Throwable -> L1f8
            byte[] r0 = r2.i0(r6)     // Catch: java.lang.Throwable -> L1f8
            androidx.work.b r1 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> L1f8
            androidx.work.b r40 = androidx.work.b.C0407b.a(r0)     // Catch: java.lang.Throwable -> L1f8
            byte[] r0 = r2.i0(r7)     // Catch: java.lang.Throwable -> L1f8
            androidx.work.b r41 = androidx.work.b.C0407b.a(r0)     // Catch: java.lang.Throwable -> L1f8
            long r42 = r2.n0(r8)     // Catch: java.lang.Throwable -> L1f8
            long r44 = r2.n0(r9)     // Catch: java.lang.Throwable -> L1f8
            long r46 = r2.n0(r10)     // Catch: java.lang.Throwable -> L1f8
            long r0 = r2.n0(r11)     // Catch: java.lang.Throwable -> L1f8
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L1f8
            long r3 = r2.n0(r12)     // Catch: java.lang.Throwable -> L1f8
            int r1 = (int) r3     // Catch: java.lang.Throwable -> L1f8
            M5.a r50 = U5.X.c(r1)     // Catch: java.lang.Throwable -> L1f8
            long r51 = r2.n0(r13)     // Catch: java.lang.Throwable -> L1f8
            long r53 = r2.n0(r14)     // Catch: java.lang.Throwable -> L1f8
            long r55 = r2.n0(r15)     // Catch: java.lang.Throwable -> L1f8
            r1 = r70
            long r57 = r2.n0(r1)     // Catch: java.lang.Throwable -> L1f8
            r1 = r16
            long r3 = r2.n0(r1)     // Catch: java.lang.Throwable -> L1f8
            int r1 = (int) r3     // Catch: java.lang.Throwable -> L1f8
            r3 = 0
            if (r1 == 0) goto L190
            r59 = 1
        L18d:
            r1 = r17
            goto L193
        L190:
            r59 = r3
            goto L18d
        L193:
            long r4 = r2.n0(r1)     // Catch: java.lang.Throwable -> L1f8
            int r1 = (int) r4     // Catch: java.lang.Throwable -> L1f8
            M5.A r60 = U5.X.e(r1)     // Catch: java.lang.Throwable -> L1f8
            r1 = r18
            long r4 = r2.n0(r1)     // Catch: java.lang.Throwable -> L1f8
            int r1 = (int) r4     // Catch: java.lang.Throwable -> L1f8
            r4 = r19
            long r4 = r2.n0(r4)     // Catch: java.lang.Throwable -> L1f8
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L1f8
            r5 = r20
            long r63 = r2.n0(r5)     // Catch: java.lang.Throwable -> L1f8
            r5 = r21
            long r5 = r2.n0(r5)     // Catch: java.lang.Throwable -> L1f8
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L1f8
            r6 = r22
            long r6 = r2.n0(r6)     // Catch: java.lang.Throwable -> L1f8
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L1f8
            r7 = r23
            boolean r8 = r2.N(r7)     // Catch: java.lang.Throwable -> L1f8
            if (r8 == 0) goto L1cb
            r67 = r34
        L1c8:
            r7 = r24
            goto L1d2
        L1cb:
            java.lang.String r7 = r2.y0(r7)     // Catch: java.lang.Throwable -> L1f8
            r67 = r7
            goto L1c8
        L1d2:
            boolean r8 = r2.N(r7)     // Catch: java.lang.Throwable -> L1f8
            if (r8 == 0) goto L1db
            r7 = r34
            goto L1e4
        L1db:
            long r7 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1f8
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L1f8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L1f8
        L1e4:
            if (r7 == 0) goto L1f3
            int r7 = r7.intValue()     // Catch: java.lang.Throwable -> L1f8
            if (r7 == 0) goto L1ee
            r7 = 1
            goto L1ef
        L1ee:
            r7 = r3
        L1ef:
            java.lang.Boolean r34 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> L1f8
        L1f3:
            r7 = r25
            r68 = r34
            goto L1fb
        L1f8:
            r0 = move-exception
            goto L276
        L1fb:
            long r7 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1f8
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L1f8
            M5.s r10 = U5.X.d(r7)     // Catch: java.lang.Throwable -> L1f8
            r7 = r26
            byte[] r7 = r2.i0(r7)     // Catch: java.lang.Throwable -> L1f8
            androidx.work.impl.utils.h r9 = U5.X.j(r7)     // Catch: java.lang.Throwable -> L1f8
            r7 = r27
            long r7 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1f8
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L1f8
            if (r7 == 0) goto L21b
            r11 = 1
        L218:
            r7 = r28
            goto L21d
        L21b:
            r11 = r3
            goto L218
        L21d:
            long r7 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1f8
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L1f8
            if (r7 == 0) goto L228
            r12 = 1
        L225:
            r7 = r29
            goto L22a
        L228:
            r12 = r3
            goto L225
        L22a:
            long r7 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1f8
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L1f8
            if (r7 == 0) goto L235
            r13 = 1
        L232:
            r7 = r30
            goto L237
        L235:
            r13 = r3
            goto L232
        L237:
            long r7 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1f8
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L1f8
            if (r7 == 0) goto L242
            r14 = 1
        L23f:
            r3 = r31
            goto L244
        L242:
            r14 = r3
            goto L23f
        L244:
            long r15 = r2.n0(r3)     // Catch: java.lang.Throwable -> L1f8
            r3 = r32
            long r17 = r2.n0(r3)     // Catch: java.lang.Throwable -> L1f8
            r3 = r33
            byte[] r3 = r2.i0(r3)     // Catch: java.lang.Throwable -> L1f8
            java.util.LinkedHashSet r19 = U5.X.a(r3)     // Catch: java.lang.Throwable -> L1f8
            M5.e r48 = new M5.e     // Catch: java.lang.Throwable -> L1f8
            r8 = r48
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r17, r19)     // Catch: java.lang.Throwable -> L1f8
            r48 = r8
            U5.z r35 = new U5.z     // Catch: java.lang.Throwable -> L1f8
            r49 = r0
            r61 = r1
            r62 = r4
            r65 = r5
            r66 = r6
            r35.<init>(r36, r37, r38, r39, r40, r41, r42, r44, r46, r48, r49, r50, r51, r53, r55, r57, r59, r60, r61, r62, r63, r65, r66, r67, r68)     // Catch: java.lang.Throwable -> L1f8
            r34 = r35
        L272:
            r2.close()
            return r34
        L276:
            r2.close()
            throw r0
    }
}
