package Re;

/* JADX INFO: renamed from: Re.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2013z2 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.app.job.JobScheduler f18244c;

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 1
            return r0
    }

    @android.annotation.TargetApi(24)
    public final void p(long r7) {
            r6 = this;
            r6.n()
            r6.g()
            android.app.job.JobScheduler r0 = r6.f18244c
            java.lang.String r1 = "measurement-client"
            Re.R0 r2 = r6.f18141a
            if (r0 == 0) goto L36
            android.content.Context r3 = r2.f17583a
            java.lang.String r3 = r3.getPackageName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            int r3 = r3.hashCode()
            android.app.job.JobInfo r0 = r0.getPendingJob(r3)
            if (r0 == 0) goto L36
            Re.m0 r6 = r6.j()
            java.lang.String r7 = "[sgtm] There's an existing pending job, skip this schedule."
            Re.o0 r6 = r6.f17987H
            r6.b(r7)
            return
        L36:
            com.google.android.gms.internal.measurement.S1$b r0 = r6.q()
            com.google.android.gms.internal.measurement.S1$b r3 = com.google.android.gms.internal.measurement.S1.b.zzb
            if (r0 == r3) goto L4e
            Re.m0 r6 = r6.j()
            java.lang.String r7 = r0.name()
            Re.o0 r6 = r6.f17987H
            java.lang.String r8 = "[sgtm] Not eligible for Scion upload"
            r6.a(r7, r8)
            return
        L4e:
            Re.m0 r0 = r6.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            Re.o0 r0 = r0.f17987H
            java.lang.String r4 = "[sgtm] Scheduling Scion upload, millis"
            r0.a(r3, r4)
            android.os.PersistableBundle r0 = new android.os.PersistableBundle
            r0.<init>()
            java.lang.String r3 = "action"
            java.lang.String r4 = "com.google.android.gms.measurement.SCION_UPLOAD"
            r0.putString(r3, r4)
            android.app.job.JobInfo$Builder r3 = new android.app.job.JobInfo$Builder
            android.content.Context r4 = r2.f17583a
            java.lang.String r4 = r4.getPackageName()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            int r1 = r1.hashCode()
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.Context r2 = r2.f17583a
            java.lang.String r5 = "com.google.android.gms.measurement.AppMeasurementJobService"
            r4.<init>(r2, r5)
            r3.<init>(r1, r4)
            r1 = 1
            android.app.job.JobInfo$Builder r2 = r3.setRequiredNetworkType(r1)
            android.app.job.JobInfo$Builder r2 = r2.setMinimumLatency(r7)
            long r7 = r7 << r1
            android.app.job.JobInfo$Builder r7 = r2.setOverrideDeadline(r7)
            android.app.job.JobInfo$Builder r7 = r7.setExtras(r0)
            android.app.job.JobInfo r7 = r7.build()
            android.app.job.JobScheduler r8 = r6.f18244c
            p283ne.C5538m.h(r8)
            int r7 = r8.schedule(r7)
            Re.m0 r6 = r6.j()
            if (r7 != r1) goto Lb5
            java.lang.String r7 = "SUCCESS"
            goto Lb7
        Lb5:
            java.lang.String r7 = "FAILURE"
        Lb7:
            Re.o0 r6 = r6.f17987H
            java.lang.String r8 = "[sgtm] Scion upload job scheduled with result"
            r6.a(r7, r8)
            return
    }

    public final com.google.android.gms.internal.measurement.S1.b q() {
            r4 = this;
            r4.n()
            r4.g()
            Re.R0 r0 = r4.f18141a
            Re.j r1 = r0.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17329Q0
            r3 = 0
            boolean r1 = r1.r(r3, r2)
            if (r1 != 0) goto L16
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzi
            return r4
        L16:
            android.app.job.JobScheduler r4 = r4.f18244c
            if (r4 != 0) goto L1d
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzg
            return r4
        L1d:
            java.lang.String r4 = "google_analytics_sgtm_upload_enabled"
            Re.j r1 = r0.f17595g
            java.lang.Boolean r4 = r1.q(r4)
            if (r4 != 0) goto L29
            r4 = 0
            goto L2d
        L29:
            boolean r4 = r4.booleanValue()
        L2d:
            if (r4 != 0) goto L32
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzh
            return r4
        L32:
            Re.S<java.lang.Boolean> r4 = Re.I.f17333S0
            boolean r4 = r1.r(r3, r4)
            if (r4 != 0) goto L3d
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzf
            return r4
        L3d:
            android.content.Context r4 = r0.f17583a
            boolean r4 = Re.o4.e0(r4)
            if (r4 != 0) goto L48
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzc
            return r4
        L48:
            Re.K2 r4 = r0.s()
            boolean r4 = r4.y()
            if (r4 != 0) goto L55
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zze
            return r4
        L55:
            com.google.android.gms.internal.measurement.S1$b r4 = com.google.android.gms.internal.measurement.S1.b.zzb
            return r4
    }
}
