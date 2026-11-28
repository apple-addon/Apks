package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22086a;

    public /* synthetic */ D(int r1) {
            r0 = this;
            r0.f22086a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r84) {
            r83 = this;
            r0 = r83
            int r0 = r0.f22086a
            switch(r0) {
                case 0: goto L37;
                case 1: goto L2e;
                case 2: goto L17;
                default: goto L7;
            }
        L7:
            r0 = r84
            m7.d r0 = (p258m7.d) r0
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.f65125b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L17:
            r0 = r84
            V.x r0 = (V.InterfaceC2532x) r0
            int r1 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r1 = "$this$item"
            kotlin.jvm.internal.l.g(r0, r1)
            r0 = 12
            long r0 = Gj.C1149a.b(r0)
            V.c r2 = new V.c
            r2.<init>(r0)
            return r2
        L2e:
            r0 = r84
            gk.g r0 = (gk.g) r0
            kotlin.Unit r0 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.a(r0)
            return r0
        L37:
            r0 = r84
            o5.a r0 = (p295o5.a) r0
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1"
            o5.c r1 = r0.J0(r1)
            java.lang.String r0 = "id"
            int r0 = Bi.e.f(r1, r0)     // Catch: java.lang.Throwable -> L238
            java.lang.String r2 = "state"
            int r2 = Bi.e.f(r1, r2)     // Catch: java.lang.Throwable -> L238
            java.lang.String r3 = "worker_class_name"
            int r3 = Bi.e.f(r1, r3)     // Catch: java.lang.Throwable -> L238
            java.lang.String r4 = "input_merger_class_name"
            int r4 = Bi.e.f(r1, r4)     // Catch: java.lang.Throwable -> L238
            java.lang.String r5 = "input"
            int r5 = Bi.e.f(r1, r5)     // Catch: java.lang.Throwable -> L238
            java.lang.String r6 = "output"
            int r6 = Bi.e.f(r1, r6)     // Catch: java.lang.Throwable -> L238
            java.lang.String r7 = "initial_delay"
            int r7 = Bi.e.f(r1, r7)     // Catch: java.lang.Throwable -> L238
            java.lang.String r8 = "interval_duration"
            int r8 = Bi.e.f(r1, r8)     // Catch: java.lang.Throwable -> L238
            java.lang.String r9 = "flex_duration"
            int r9 = Bi.e.f(r1, r9)     // Catch: java.lang.Throwable -> L238
            java.lang.String r10 = "run_attempt_count"
            int r10 = Bi.e.f(r1, r10)     // Catch: java.lang.Throwable -> L238
            java.lang.String r11 = "backoff_policy"
            int r11 = Bi.e.f(r1, r11)     // Catch: java.lang.Throwable -> L238
            java.lang.String r12 = "backoff_delay_duration"
            int r12 = Bi.e.f(r1, r12)     // Catch: java.lang.Throwable -> L238
            java.lang.String r13 = "last_enqueue_time"
            int r13 = Bi.e.f(r1, r13)     // Catch: java.lang.Throwable -> L238
            java.lang.String r14 = "minimum_retention_duration"
            int r14 = Bi.e.f(r1, r14)     // Catch: java.lang.Throwable -> L238
            java.lang.String r15 = "schedule_requested_at"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r83 = r15
            java.lang.String r15 = "run_in_foreground"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r84 = r15
            java.lang.String r15 = "out_of_quota_policy"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r16 = r15
            java.lang.String r15 = "period_count"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r17 = r15
            java.lang.String r15 = "generation"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r18 = r15
            java.lang.String r15 = "next_schedule_time_override"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r19 = r15
            java.lang.String r15 = "next_schedule_time_override_generation"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r20 = r15
            java.lang.String r15 = "stop_reason"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r21 = r15
            java.lang.String r15 = "trace_tag"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r22 = r15
            java.lang.String r15 = "backoff_on_system_interruptions"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r23 = r15
            java.lang.String r15 = "required_network_type"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r24 = r15
            java.lang.String r15 = "required_network_request"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r25 = r15
            java.lang.String r15 = "requires_charging"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r26 = r15
            java.lang.String r15 = "requires_device_idle"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r27 = r15
            java.lang.String r15 = "requires_battery_not_low"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r28 = r15
            java.lang.String r15 = "requires_storage_not_low"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r29 = r15
            java.lang.String r15 = "trigger_content_update_delay"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r30 = r15
            java.lang.String r15 = "trigger_max_content_delay"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r31 = r15
            java.lang.String r15 = "content_uri_triggers"
            int r15 = Bi.e.f(r1, r15)     // Catch: java.lang.Throwable -> L238
            r32 = r15
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L238
            r15.<init>()     // Catch: java.lang.Throwable -> L238
        L137:
            boolean r33 = r1.H0()     // Catch: java.lang.Throwable -> L238
            if (r33 == 0) goto L2f2
            java.lang.String r35 = r1.y0(r0)     // Catch: java.lang.Throwable -> L238
            r33 = r14
            r68 = r15
            long r14 = r1.n0(r2)     // Catch: java.lang.Throwable -> L238
            int r14 = (int) r14     // Catch: java.lang.Throwable -> L238
            M5.C$b r36 = U5.X.f(r14)     // Catch: java.lang.Throwable -> L238
            java.lang.String r37 = r1.y0(r3)     // Catch: java.lang.Throwable -> L238
            java.lang.String r38 = r1.y0(r4)     // Catch: java.lang.Throwable -> L238
            byte[] r14 = r1.i0(r5)     // Catch: java.lang.Throwable -> L238
            androidx.work.b r15 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> L238
            androidx.work.b r39 = androidx.work.b.C0407b.a(r14)     // Catch: java.lang.Throwable -> L238
            byte[] r14 = r1.i0(r6)     // Catch: java.lang.Throwable -> L238
            androidx.work.b r40 = androidx.work.b.C0407b.a(r14)     // Catch: java.lang.Throwable -> L238
            long r41 = r1.n0(r7)     // Catch: java.lang.Throwable -> L238
            long r43 = r1.n0(r8)     // Catch: java.lang.Throwable -> L238
            long r45 = r1.n0(r9)     // Catch: java.lang.Throwable -> L238
            long r14 = r1.n0(r10)     // Catch: java.lang.Throwable -> L238
            int r14 = (int) r14     // Catch: java.lang.Throwable -> L238
            r15 = r2
            r69 = r3
            long r2 = r1.n0(r11)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            M5.a r49 = U5.X.c(r2)     // Catch: java.lang.Throwable -> L238
            long r50 = r1.n0(r12)     // Catch: java.lang.Throwable -> L238
            long r52 = r1.n0(r13)     // Catch: java.lang.Throwable -> L238
            r2 = r33
            long r54 = r1.n0(r2)     // Catch: java.lang.Throwable -> L238
            r3 = r83
            long r56 = r1.n0(r3)     // Catch: java.lang.Throwable -> L238
            r83 = r0
            r33 = r2
            r0 = r84
            r84 = r3
            long r2 = r1.n0(r0)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            r34 = 1
            if (r2 == 0) goto L1b1
            r58 = r34
        L1ac:
            r2 = r16
            r16 = r4
            goto L1b4
        L1b1:
            r58 = 0
            goto L1ac
        L1b4:
            long r3 = r1.n0(r2)     // Catch: java.lang.Throwable -> L238
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L238
            M5.A r59 = U5.X.e(r3)     // Catch: java.lang.Throwable -> L238
            r3 = r17
            r17 = r5
            long r4 = r1.n0(r3)     // Catch: java.lang.Throwable -> L238
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L238
            r70 = r3
            r5 = r18
            r18 = r2
            long r2 = r1.n0(r5)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            r3 = r19
            long r62 = r1.n0(r3)     // Catch: java.lang.Throwable -> L238
            r19 = r0
            r61 = r2
            r0 = r20
            r20 = r3
            long r2 = r1.n0(r0)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            r60 = r4
            r3 = r21
            r21 = r5
            long r4 = r1.n0(r3)     // Catch: java.lang.Throwable -> L238
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L238
            r5 = r22
            boolean r22 = r1.N(r5)     // Catch: java.lang.Throwable -> L238
            r48 = 0
            if (r22 == 0) goto L200
            r66 = r48
        L1fb:
            r22 = r0
            r0 = r23
            goto L207
        L200:
            java.lang.String r22 = r1.y0(r5)     // Catch: java.lang.Throwable -> L238
            r66 = r22
            goto L1fb
        L207:
            boolean r23 = r1.N(r0)     // Catch: java.lang.Throwable -> L238
            if (r23 == 0) goto L214
            r64 = r2
            r23 = r3
            r2 = r48
            goto L221
        L214:
            r64 = r2
            r23 = r3
            long r2 = r1.n0(r0)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L238
        L221:
            if (r2 == 0) goto L231
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L238
            if (r2 == 0) goto L22c
            r2 = r34
            goto L22d
        L22c:
            r2 = 0
        L22d:
            java.lang.Boolean r48 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L238
        L231:
            r65 = r4
            r2 = r24
            r67 = r48
            goto L23b
        L238:
            r0 = move-exception
            goto L2f7
        L23b:
            long r3 = r1.n0(r2)     // Catch: java.lang.Throwable -> L238
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L238
            M5.s r73 = U5.X.d(r3)     // Catch: java.lang.Throwable -> L238
            r3 = r25
            byte[] r4 = r1.i0(r3)     // Catch: java.lang.Throwable -> L238
            androidx.work.impl.utils.h r72 = U5.X.j(r4)     // Catch: java.lang.Throwable -> L238
            r24 = r2
            r25 = r3
            r4 = r26
            long r2 = r1.n0(r4)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            if (r2 == 0) goto L262
            r74 = r34
        L25d:
            r26 = r4
            r2 = r27
            goto L265
        L262:
            r74 = 0
            goto L25d
        L265:
            long r3 = r1.n0(r2)     // Catch: java.lang.Throwable -> L238
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L238
            if (r3 == 0) goto L273
            r75 = r34
        L26e:
            r27 = r5
            r3 = r28
            goto L276
        L273:
            r75 = 0
            goto L26e
        L276:
            long r4 = r1.n0(r3)     // Catch: java.lang.Throwable -> L238
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L238
            if (r4 == 0) goto L285
            r76 = r34
        L27f:
            r5 = r2
            r28 = r3
            r4 = r29
            goto L288
        L285:
            r76 = 0
            goto L27f
        L288:
            long r2 = r1.n0(r4)     // Catch: java.lang.Throwable -> L238
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L238
            if (r2 == 0) goto L294
            r77 = r34
        L291:
            r2 = r30
            goto L297
        L294:
            r77 = 0
            goto L291
        L297:
            long r78 = r1.n0(r2)     // Catch: java.lang.Throwable -> L238
            r3 = r31
            long r80 = r1.n0(r3)     // Catch: java.lang.Throwable -> L238
            r29 = r0
            r0 = r32
            byte[] r30 = r1.i0(r0)     // Catch: java.lang.Throwable -> L238
            java.util.LinkedHashSet r82 = U5.X.a(r30)     // Catch: java.lang.Throwable -> L238
            M5.e r47 = new M5.e     // Catch: java.lang.Throwable -> L238
            r71 = r47
            r71.<init>(r72, r73, r74, r75, r76, r77, r78, r80, r82)     // Catch: java.lang.Throwable -> L238
            r47 = r71
            U5.z r34 = new U5.z     // Catch: java.lang.Throwable -> L238
            r48 = r14
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r43, r45, r47, r48, r49, r50, r52, r54, r56, r58, r59, r60, r61, r62, r64, r65, r66, r67)     // Catch: java.lang.Throwable -> L238
            r14 = r34
            r32 = r0
            r0 = r68
            r0.add(r14)     // Catch: java.lang.Throwable -> L238
            r14 = r29
            r29 = r4
            r4 = r16
            r16 = r18
            r18 = r21
            r21 = r23
            r23 = r14
            r30 = r2
            r31 = r3
            r2 = r15
            r14 = r33
            r3 = r69
            r15 = r0
            r0 = r83
            r83 = r84
            r84 = r19
            r19 = r20
            r20 = r22
            r22 = r27
            r27 = r5
            r5 = r17
            r17 = r70
            goto L137
        L2f2:
            r0 = r15
            r1.close()
            return r0
        L2f7:
            r1.close()
            throw r0
    }
}
