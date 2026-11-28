package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6703a;

    public /* synthetic */ a1(int r1) {
            r0 = this;
            r0.f6703a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r83) {
            r82 = this;
            r0 = r83
            r1 = 1
            r2 = 0
            r4 = r82
            int r4 = r4.f6703a
            switch(r4) {
                case 0: goto L33a;
                case 1: goto L322;
                case 2: goto L309;
                case 3: goto L2fe;
                case 4: goto L4a;
                case 5: goto L45;
                case 6: goto L3e;
                case 7: goto L39;
                case 8: goto L2c;
                default: goto Lb;
            }
        Lb:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>"
            kotlin.jvm.internal.l.e(r0, r3)
            java.util.List r0 = (java.util.List) r0
            K1.l r3 = new K1.l
            java.lang.Object r2 = r0.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r3.<init>(r2, r0)
            return r3
        L2c:
            w1.L r0 = (p447w1.L) r0
            java.lang.String r1 = "$this$semantics"
            kotlin.jvm.internal.l.g(r0, r1)
            p447w1.H.r(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L39:
            kotlin.Unit r0 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.b(r0)
            return r0
        L3e:
            com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r0 = (com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent) r0
            kotlin.Unit r0 = com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent.b(r0)
            return r0
        L45:
            m1.y0$a r0 = (m1.y0.a) r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L4a:
            o5.a r0 = (p295o5.a) r0
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time"
            o5.c r4 = r0.J0(r4)
            java.lang.String r0 = "id"
            int r0 = Bi.e.f(r4, r0)     // Catch: java.lang.Throwable -> L243
            java.lang.String r5 = "state"
            int r5 = Bi.e.f(r4, r5)     // Catch: java.lang.Throwable -> L243
            java.lang.String r6 = "worker_class_name"
            int r6 = Bi.e.f(r4, r6)     // Catch: java.lang.Throwable -> L243
            java.lang.String r7 = "input_merger_class_name"
            int r7 = Bi.e.f(r4, r7)     // Catch: java.lang.Throwable -> L243
            java.lang.String r8 = "input"
            int r8 = Bi.e.f(r4, r8)     // Catch: java.lang.Throwable -> L243
            java.lang.String r9 = "output"
            int r9 = Bi.e.f(r4, r9)     // Catch: java.lang.Throwable -> L243
            java.lang.String r10 = "initial_delay"
            int r10 = Bi.e.f(r4, r10)     // Catch: java.lang.Throwable -> L243
            java.lang.String r11 = "interval_duration"
            int r11 = Bi.e.f(r4, r11)     // Catch: java.lang.Throwable -> L243
            java.lang.String r12 = "flex_duration"
            int r12 = Bi.e.f(r4, r12)     // Catch: java.lang.Throwable -> L243
            java.lang.String r13 = "run_attempt_count"
            int r13 = Bi.e.f(r4, r13)     // Catch: java.lang.Throwable -> L243
            java.lang.String r14 = "backoff_policy"
            int r14 = Bi.e.f(r4, r14)     // Catch: java.lang.Throwable -> L243
            java.lang.String r15 = "backoff_delay_duration"
            int r15 = Bi.e.f(r4, r15)     // Catch: java.lang.Throwable -> L243
            java.lang.String r1 = "last_enqueue_time"
            int r1 = Bi.e.f(r4, r1)     // Catch: java.lang.Throwable -> L243
            java.lang.String r2 = "minimum_retention_duration"
            int r2 = Bi.e.f(r4, r2)     // Catch: java.lang.Throwable -> L243
            java.lang.String r3 = "schedule_requested_at"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r82 = r3
            java.lang.String r3 = "run_in_foreground"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r83 = r3
            java.lang.String r3 = "out_of_quota_policy"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r16 = r3
            java.lang.String r3 = "period_count"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r17 = r3
            java.lang.String r3 = "generation"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r18 = r3
            java.lang.String r3 = "next_schedule_time_override"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r19 = r3
            java.lang.String r3 = "next_schedule_time_override_generation"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r20 = r3
            java.lang.String r3 = "stop_reason"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r21 = r3
            java.lang.String r3 = "trace_tag"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r22 = r3
            java.lang.String r3 = "backoff_on_system_interruptions"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r23 = r3
            java.lang.String r3 = "required_network_type"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r24 = r3
            java.lang.String r3 = "required_network_request"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r25 = r3
            java.lang.String r3 = "requires_charging"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r26 = r3
            java.lang.String r3 = "requires_device_idle"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r27 = r3
            java.lang.String r3 = "requires_battery_not_low"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r28 = r3
            java.lang.String r3 = "requires_storage_not_low"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r29 = r3
            java.lang.String r3 = "trigger_content_update_delay"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r30 = r3
            java.lang.String r3 = "trigger_max_content_delay"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r31 = r3
            java.lang.String r3 = "content_uri_triggers"
            int r3 = Bi.e.f(r4, r3)     // Catch: java.lang.Throwable -> L243
            r32 = r3
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L243
            r3.<init>()     // Catch: java.lang.Throwable -> L243
        L148:
            boolean r33 = r4.H0()     // Catch: java.lang.Throwable -> L243
            if (r33 == 0) goto L2f5
            java.lang.String r35 = r4.y0(r0)     // Catch: java.lang.Throwable -> L243
            r33 = r2
            r68 = r3
            long r2 = r4.n0(r5)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            M5.C$b r36 = U5.X.f(r2)     // Catch: java.lang.Throwable -> L243
            java.lang.String r37 = r4.y0(r6)     // Catch: java.lang.Throwable -> L243
            java.lang.String r38 = r4.y0(r7)     // Catch: java.lang.Throwable -> L243
            byte[] r2 = r4.i0(r8)     // Catch: java.lang.Throwable -> L243
            androidx.work.b r3 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> L243
            androidx.work.b r39 = androidx.work.b.C0407b.a(r2)     // Catch: java.lang.Throwable -> L243
            byte[] r2 = r4.i0(r9)     // Catch: java.lang.Throwable -> L243
            androidx.work.b r40 = androidx.work.b.C0407b.a(r2)     // Catch: java.lang.Throwable -> L243
            long r41 = r4.n0(r10)     // Catch: java.lang.Throwable -> L243
            long r43 = r4.n0(r11)     // Catch: java.lang.Throwable -> L243
            long r45 = r4.n0(r12)     // Catch: java.lang.Throwable -> L243
            long r2 = r4.n0(r13)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            r48 = r2
            long r2 = r4.n0(r14)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            M5.a r49 = U5.X.c(r2)     // Catch: java.lang.Throwable -> L243
            long r50 = r4.n0(r15)     // Catch: java.lang.Throwable -> L243
            long r52 = r4.n0(r1)     // Catch: java.lang.Throwable -> L243
            r2 = r33
            long r54 = r4.n0(r2)     // Catch: java.lang.Throwable -> L243
            r3 = r82
            long r56 = r4.n0(r3)     // Catch: java.lang.Throwable -> L243
            r82 = r0
            r33 = r2
            r0 = r83
            r83 = r1
            long r1 = r4.n0(r0)     // Catch: java.lang.Throwable -> L243
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L243
            if (r1 == 0) goto L1bf
            r58 = 1
        L1ba:
            r1 = r16
            r16 = r3
            goto L1c2
        L1bf:
            r58 = 0
            goto L1ba
        L1c2:
            long r2 = r4.n0(r1)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            M5.A r59 = U5.X.e(r2)     // Catch: java.lang.Throwable -> L243
            r3 = r0
            r2 = r17
            r17 = r1
            long r0 = r4.n0(r2)     // Catch: java.lang.Throwable -> L243
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L243
            r69 = r3
            r1 = r18
            r18 = r2
            long r2 = r4.n0(r1)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            r3 = r19
            long r62 = r4.n0(r3)     // Catch: java.lang.Throwable -> L243
            r60 = r0
            r19 = r1
            r61 = r2
            r0 = r20
            long r1 = r4.n0(r0)     // Catch: java.lang.Throwable -> L243
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L243
            r20 = r0
            r64 = r1
            r2 = r21
            long r0 = r4.n0(r2)     // Catch: java.lang.Throwable -> L243
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L243
            r1 = r22
            boolean r21 = r4.N(r1)     // Catch: java.lang.Throwable -> L243
            if (r21 == 0) goto L20d
            r66 = 0
        L208:
            r65 = r0
            r0 = r23
            goto L214
        L20d:
            java.lang.String r21 = r4.y0(r1)     // Catch: java.lang.Throwable -> L243
            r66 = r21
            goto L208
        L214:
            boolean r21 = r4.N(r0)     // Catch: java.lang.Throwable -> L243
            if (r21 == 0) goto L220
            r22 = r1
            r21 = r2
            r1 = 0
            goto L22d
        L220:
            r22 = r1
            r21 = r2
            long r1 = r4.n0(r0)     // Catch: java.lang.Throwable -> L243
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L243
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L243
        L22d:
            if (r1 == 0) goto L246
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L243
            if (r1 == 0) goto L237
            r1 = 1
            goto L238
        L237:
            r1 = 0
        L238:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L243
            r67 = r1
        L23e:
            r23 = r3
            r1 = r24
            goto L249
        L243:
            r0 = move-exception
            goto L2fa
        L246:
            r67 = 0
            goto L23e
        L249:
            long r2 = r4.n0(r1)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            M5.s r72 = U5.X.d(r2)     // Catch: java.lang.Throwable -> L243
            r2 = r25
            byte[] r3 = r4.i0(r2)     // Catch: java.lang.Throwable -> L243
            androidx.work.impl.utils.h r71 = U5.X.j(r3)     // Catch: java.lang.Throwable -> L243
            r24 = r0
            r25 = r1
            r3 = r26
            long r0 = r4.n0(r3)     // Catch: java.lang.Throwable -> L243
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L243
            if (r0 == 0) goto L270
            r73 = 1
        L26b:
            r26 = r2
            r0 = r27
            goto L273
        L270:
            r73 = 0
            goto L26b
        L273:
            long r1 = r4.n0(r0)     // Catch: java.lang.Throwable -> L243
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L243
            if (r1 == 0) goto L281
            r74 = 1
        L27c:
            r27 = r3
            r1 = r28
            goto L284
        L281:
            r74 = 0
            goto L27c
        L284:
            long r2 = r4.n0(r1)     // Catch: java.lang.Throwable -> L243
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L243
            if (r2 == 0) goto L293
            r75 = 1
        L28d:
            r3 = r0
            r28 = r1
            r2 = r29
            goto L296
        L293:
            r75 = 0
            goto L28d
        L296:
            long r0 = r4.n0(r2)     // Catch: java.lang.Throwable -> L243
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L243
            if (r0 == 0) goto L2a2
            r76 = 1
        L29f:
            r0 = r30
            goto L2a5
        L2a2:
            r76 = 0
            goto L29f
        L2a5:
            long r77 = r4.n0(r0)     // Catch: java.lang.Throwable -> L243
            r1 = r31
            long r79 = r4.n0(r1)     // Catch: java.lang.Throwable -> L243
            r30 = r0
            r0 = r32
            byte[] r29 = r4.i0(r0)     // Catch: java.lang.Throwable -> L243
            java.util.LinkedHashSet r81 = U5.X.a(r29)     // Catch: java.lang.Throwable -> L243
            M5.e r47 = new M5.e     // Catch: java.lang.Throwable -> L243
            r70 = r47
            r70.<init>(r71, r72, r73, r74, r75, r76, r77, r79, r81)     // Catch: java.lang.Throwable -> L243
            r47 = r70
            U5.z r34 = new U5.z     // Catch: java.lang.Throwable -> L243
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r43, r45, r47, r48, r49, r50, r52, r54, r56, r58, r59, r60, r61, r62, r64, r65, r66, r67)     // Catch: java.lang.Throwable -> L243
            r32 = r0
            r0 = r34
            r31 = r1
            r1 = r68
            r1.add(r0)     // Catch: java.lang.Throwable -> L243
            r0 = r82
            r29 = r2
            r82 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r2 = r33
            r27 = r3
            r3 = r1
            r1 = r83
            r83 = r69
            goto L148
        L2f5:
            r1 = r3
            r4.close()
            return r1
        L2fa:
            r4.close()
            throw r0
        L2fe:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            kotlin.Unit r0 = com.apple.android.music.settings2.model.RestrictionsSettingsViewModel.c(r0)
            return r0
        L309:
            O4.G r0 = (O4.G) r0
            java.lang.String r1 = "destination"
            kotlin.jvm.internal.l.g(r0, r1)
            O4.H r1 = r0.f14634c
            if (r1 == 0) goto L320
            R4.q r2 = r1.f14644g
            int r2 = r2.f16926c
            R4.o r0 = r0.f14633b
            int r0 = r0.f16919e
            if (r2 != r0) goto L320
            r3 = r1
            goto L321
        L320:
            r3 = 0
        L321:
            return r3
        L322:
            O4.G r0 = (O4.G) r0
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            boolean r1 = r0 instanceof O4.H
            if (r1 == 0) goto L338
            O4.H r0 = (O4.H) r0
            R4.q r1 = r0.f14644g
            int r1 = r1.f16926c
            O4.G r3 = r0.y(r1)
            goto L339
        L338:
            r3 = 0
        L339:
            return r3
        L33a:
            I.p r0 = (I.C1257p) r0
            float r1 = r0.f6814a
            float r0 = r0.f6815b
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r0
            r0 = 32
            long r0 = r1 << r0
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r3 & r5
            long r0 = r0 | r2
            U0.f r2 = new U0.f
            r2.<init>(r0)
            return r2
    }
}
