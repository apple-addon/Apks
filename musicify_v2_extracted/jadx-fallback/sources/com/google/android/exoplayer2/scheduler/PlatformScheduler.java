package com.google.android.exoplayer2.scheduler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(21)
public final class PlatformScheduler implements com.google.android.exoplayer2.scheduler.Scheduler {
    private static final boolean DEBUG = false;
    private static final java.lang.String KEY_REQUIREMENTS = "requirements";
    private static final java.lang.String KEY_SERVICE_ACTION = "service_action";
    private static final java.lang.String KEY_SERVICE_PACKAGE = "service_package";
    private static final java.lang.String TAG = "PlatformScheduler";
    private final int jobId;
    private final android.app.job.JobScheduler jobScheduler;
    private final android.content.ComponentName jobServiceComponentName;

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlatformSchedulerService extends android.app.job.JobService {
        public PlatformSchedulerService() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(android.app.job.JobParameters r5) {
                r4 = this;
                java.lang.String r0 = "PlatformSchedulerService started"
                com.google.android.exoplayer2.scheduler.PlatformScheduler.access$000(r0)
                android.os.PersistableBundle r0 = r5.getExtras()
                com.google.android.exoplayer2.scheduler.Requirements r1 = new com.google.android.exoplayer2.scheduler.Requirements
                java.lang.String r2 = "requirements"
                int r2 = r0.getInt(r2)
                r1.<init>(r2)
                boolean r1 = r1.checkRequirements(r4)
                if (r1 == 0) goto L57
                java.lang.String r5 = "Requirements are met"
                com.google.android.exoplayer2.scheduler.PlatformScheduler.access$000(r5)
                java.lang.String r5 = "service_action"
                java.lang.String r5 = r0.getString(r5)
                java.lang.String r1 = "service_package"
                java.lang.String r0 = r0.getString(r1)
                android.content.Intent r1 = new android.content.Intent
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
                java.lang.String r2 = (java.lang.String) r2
                r1.<init>(r2)
                android.content.Intent r1 = r1.setPackage(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Starting service action: "
                r2.<init>(r3)
                r2.append(r5)
                java.lang.String r5 = " package: "
                r2.append(r5)
                r2.append(r0)
                java.lang.String r5 = r2.toString()
                com.google.android.exoplayer2.scheduler.PlatformScheduler.access$000(r5)
                com.google.android.exoplayer2.util.Util.startForegroundService(r4, r1)
                goto L60
            L57:
                java.lang.String r0 = "Requirements are not met"
                com.google.android.exoplayer2.scheduler.PlatformScheduler.access$000(r0)
                r0 = 1
                r4.jobFinished(r5, r0)
            L60:
                r4 = 0
                return r4
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(android.app.job.JobParameters r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    public PlatformScheduler(android.content.Context r2, int r3) {
            r1 = this;
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.jobId = r3
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.Class<com.google.android.exoplayer2.scheduler.PlatformScheduler$PlatformSchedulerService> r0 = com.google.android.exoplayer2.scheduler.PlatformScheduler.PlatformSchedulerService.class
            r3.<init>(r2, r0)
            r1.jobServiceComponentName = r3
            java.lang.String r3 = "jobscheduler"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.app.job.JobScheduler r2 = (android.app.job.JobScheduler) r2
            r1.jobScheduler = r2
            return
    }

    public static /* synthetic */ void access$000(java.lang.String r0) {
            logd(r0)
            return
    }

    private static android.app.job.JobInfo buildJobInfo(int r1, android.content.ComponentName r2, com.google.android.exoplayer2.scheduler.Requirements r3, java.lang.String r4, java.lang.String r5) {
            android.app.job.JobInfo$Builder r0 = new android.app.job.JobInfo$Builder
            r0.<init>(r1, r2)
            boolean r1 = r3.isUnmeteredNetworkRequired()
            r2 = 1
            if (r1 == 0) goto L11
            r1 = 2
            r0.setRequiredNetworkType(r1)
            goto L1a
        L11:
            boolean r1 = r3.isNetworkRequired()
            if (r1 == 0) goto L1a
            r0.setRequiredNetworkType(r2)
        L1a:
            boolean r1 = r3.isIdleRequired()
            r0.setRequiresDeviceIdle(r1)
            boolean r1 = r3.isChargingRequired()
            r0.setRequiresCharging(r1)
            r0.setPersisted(r2)
            android.os.PersistableBundle r1 = new android.os.PersistableBundle
            r1.<init>()
            java.lang.String r2 = "service_action"
            r1.putString(r2, r4)
            java.lang.String r2 = "service_package"
            r1.putString(r2, r5)
            java.lang.String r2 = "requirements"
            int r3 = r3.getRequirements()
            r1.putInt(r2, r3)
            r0.setExtras(r1)
            android.app.job.JobInfo r1 = r0.build()
            return r1
    }

    private static void logd(java.lang.String r0) {
            return
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    public boolean cancel() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Canceling job: "
            r0.<init>(r1)
            int r1 = r2.jobId
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            logd(r0)
            android.app.job.JobScheduler r0 = r2.jobScheduler
            int r2 = r2.jobId
            r0.cancel(r2)
            r2 = 1
            return r2
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    public boolean schedule(com.google.android.exoplayer2.scheduler.Requirements r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            int r0 = r2.jobId
            android.content.ComponentName r1 = r2.jobServiceComponentName
            android.app.job.JobInfo r3 = buildJobInfo(r0, r1, r3, r5, r4)
            android.app.job.JobScheduler r4 = r2.jobScheduler
            int r3 = r4.schedule(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Scheduling job: "
            r4.<init>(r5)
            int r2 = r2.jobId
            r4.append(r2)
            java.lang.String r2 = " result: "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            logd(r2)
            r2 = 1
            if (r3 != r2) goto L2d
            return r2
        L2d:
            r2 = 0
            return r2
    }
}
