package com.apple.android.music.playback.drm.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000 )2\u00020\u0001:\u0002()B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010#\u001a\u00020$H¦@¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/apple/android/music/playback/drm/model/DrmRequest;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "TAG", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "requestStatus", "Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;", "getRequestStatus", "()Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;", "setRequestStatus", "(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V", "errorCause", "", "getErrorCause", "()Ljava/lang/Throwable;", "setErrorCause", "(Ljava/lang/Throwable;)V", "retryDelayMs", "", "getRetryDelayMs", "()J", "setRetryDelayMs", "(J)V", "errorCount", "", "getErrorCount", "()I", "setErrorCount", "(I)V", "run", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canRetry", "", "Status", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DrmRequest {
    public static final com.apple.android.music.playback.drm.model.DrmRequest.Companion Companion = null;
    private static final int MAX_RETRY_COUNT = 0;
    private static final long MAX_RETRY_DELAY_MS = 0;
    private final java.lang.String TAG;
    private java.lang.Throwable errorCause;
    private int errorCount;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f45701id;
    private com.apple.android.music.playback.drm.model.DrmRequest.Status requestStatus;
    private long retryDelayMs;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;", "", "<init>", "()V", "MAX_RETRY_DELAY_MS", "", "getMAX_RETRY_DELAY_MS", "()J", "MAX_RETRY_COUNT", "", "getMAX_RETRY_COUNT", "()I", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final int getMAX_RETRY_COUNT() {
                r0 = this;
                int r0 = com.apple.android.music.playback.drm.model.DrmRequest.access$getMAX_RETRY_COUNT$cp()
                return r0
        }

        public final long getMAX_RETRY_DELAY_MS() {
                r2 = this;
                long r0 = com.apple.android.music.playback.drm.model.DrmRequest.access$getMAX_RETRY_DELAY_MS$cp()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "RUNNING", "COMPLETE", "ERROR", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Status extends java.lang.Enum<com.apple.android.music.playback.drm.model.DrmRequest.Status> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.playback.drm.model.DrmRequest.Status[] $VALUES = null;
        public static final com.apple.android.music.playback.drm.model.DrmRequest.Status COMPLETE = null;
        public static final com.apple.android.music.playback.drm.model.DrmRequest.Status ERROR = null;
        public static final com.apple.android.music.playback.drm.model.DrmRequest.Status NOT_STARTED = null;
        public static final com.apple.android.music.playback.drm.model.DrmRequest.Status RUNNING = null;

        private static final /* synthetic */ com.apple.android.music.playback.drm.model.DrmRequest.Status[] $values() {
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.NOT_STARTED
                com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = com.apple.android.music.playback.drm.model.DrmRequest.Status.RUNNING
                com.apple.android.music.playback.drm.model.DrmRequest$Status r2 = com.apple.android.music.playback.drm.model.DrmRequest.Status.COMPLETE
                com.apple.android.music.playback.drm.model.DrmRequest$Status r3 = com.apple.android.music.playback.drm.model.DrmRequest.Status.ERROR
                com.apple.android.music.playback.drm.model.DrmRequest$Status[] r0 = new com.apple.android.music.playback.drm.model.DrmRequest.Status[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = new com.apple.android.music.playback.drm.model.DrmRequest$Status
                java.lang.String r1 = "NOT_STARTED"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.drm.model.DrmRequest.Status.NOT_STARTED = r0
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = new com.apple.android.music.playback.drm.model.DrmRequest$Status
                java.lang.String r1 = "RUNNING"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.drm.model.DrmRequest.Status.RUNNING = r0
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = new com.apple.android.music.playback.drm.model.DrmRequest$Status
                java.lang.String r1 = "COMPLETE"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.drm.model.DrmRequest.Status.COMPLETE = r0
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = new com.apple.android.music.playback.drm.model.DrmRequest$Status
                java.lang.String r1 = "ERROR"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.playback.drm.model.DrmRequest.Status.ERROR = r0
                com.apple.android.music.playback.drm.model.DrmRequest$Status[] r0 = $values()
                com.apple.android.music.playback.drm.model.DrmRequest.Status.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.playback.drm.model.DrmRequest.Status.$ENTRIES = r0
                return
        }

        private Status(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.playback.drm.model.DrmRequest.Status> getEntries() {
                hi.a r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.$ENTRIES
                return r0
        }

        public static com.apple.android.music.playback.drm.model.DrmRequest.Status valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.drm.model.DrmRequest$Status> r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = (com.apple.android.music.playback.drm.model.DrmRequest.Status) r1
                return r1
        }

        public static com.apple.android.music.playback.drm.model.DrmRequest.Status[] values() {
                com.apple.android.music.playback.drm.model.DrmRequest$Status[] r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.drm.model.DrmRequest$Status[] r0 = (com.apple.android.music.playback.drm.model.DrmRequest.Status[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.playback.drm.model.DrmRequest$Companion r0 = new com.apple.android.music.playback.drm.model.DrmRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.drm.model.DrmRequest.Companion = r0
            r0 = 3000(0xbb8, double:1.482E-320)
            com.apple.android.music.playback.drm.model.DrmRequest.MAX_RETRY_DELAY_MS = r0
            r0 = 3
            com.apple.android.music.playback.drm.model.DrmRequest.MAX_RETRY_COUNT = r0
            return
    }

    public DrmRequest(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f45701id = r2
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.TAG = r2
            com.apple.android.music.playback.drm.model.DrmRequest$Status r2 = com.apple.android.music.playback.drm.model.DrmRequest.Status.NOT_STARTED
            r1.requestStatus = r2
            return
    }

    public static final /* synthetic */ int access$getMAX_RETRY_COUNT$cp() {
            int r0 = com.apple.android.music.playback.drm.model.DrmRequest.MAX_RETRY_COUNT
            return r0
    }

    public static final /* synthetic */ long access$getMAX_RETRY_DELAY_MS$cp() {
            long r0 = com.apple.android.music.playback.drm.model.DrmRequest.MAX_RETRY_DELAY_MS
            return r0
    }

    public final boolean canRetry() {
            r5 = this;
            int r0 = r5.errorCount
            int r1 = com.apple.android.music.playback.drm.model.DrmRequest.MAX_RETRY_COUNT
            r2 = 0
            if (r0 < r1) goto L8
            return r2
        L8:
            long r0 = (long) r0
            r3 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r3
            long r3 = com.apple.android.music.playback.drm.model.DrmRequest.MAX_RETRY_DELAY_MS
            long r0 = java.lang.Math.min(r0, r3)
            r5.retryDelayMs = r0
            java.lang.Throwable r0 = r5.errorCause
            java.util.Objects.toString(r0)
            boolean r1 = r0 instanceof com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            if (r1 == 0) goto L2e
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = (com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException) r0
            int r0 = r0.getErrorCode()
            r1 = -84
            if (r0 == r1) goto L2d
            com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.NOT_STARTED
            r5.requestStatus = r0
            r5 = 1
            return r5
        L2d:
            return r2
        L2e:
            boolean r5 = r0 instanceof com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            return r2
    }

    public final java.lang.Throwable getErrorCause() {
            r0 = this;
            java.lang.Throwable r0 = r0.errorCause
            return r0
    }

    public final int getErrorCount() {
            r0 = this;
            int r0 = r0.errorCount
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45701id
            return r0
    }

    public final com.apple.android.music.playback.drm.model.DrmRequest.Status getRequestStatus() {
            r0 = this;
            com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = r0.requestStatus
            return r0
    }

    public final long getRetryDelayMs() {
            r2 = this;
            long r0 = r2.retryDelayMs
            return r0
    }

    public abstract java.lang.Object run(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    public final void setErrorCause(java.lang.Throwable r1) {
            r0 = this;
            r0.errorCause = r1
            return
    }

    public final void setErrorCount(int r1) {
            r0 = this;
            r0.errorCount = r1
            return
    }

    public final void setRequestStatus(com.apple.android.music.playback.drm.model.DrmRequest.Status r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.requestStatus = r2
            return
    }

    public final void setRetryDelayMs(long r1) {
            r0 = this;
            r0.retryDelayMs = r1
            return
    }
}
