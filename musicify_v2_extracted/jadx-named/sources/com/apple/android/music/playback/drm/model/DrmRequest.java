package com.apple.android.music.playback.drm.model;

import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000 )2\u00020\u0001:\u0002()B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010#\u001a\u00020$H¦@¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/model/DrmRequest;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "TAG", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "requestStatus", "Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;", "getRequestStatus", "()Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;", "setRequestStatus", "(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V", "errorCause", "", "getErrorCause", "()Ljava/lang/Throwable;", "setErrorCause", "(Ljava/lang/Throwable;)V", "retryDelayMs", "", "getRetryDelayMs", "()J", "setRetryDelayMs", "(J)V", "errorCount", "", "getErrorCount", "()I", "setErrorCount", "(I)V", "run", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canRetry", "", "Status", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class DrmRequest {
    private final String TAG;
    private Throwable errorCause;
    private int errorCount;
    private final String id;
    private Status requestStatus;
    private long retryDelayMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long MAX_RETRY_DELAY_MS = 3000;
    private static final int MAX_RETRY_COUNT = 3;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;", "", "<init>", "()V", "MAX_RETRY_DELAY_MS", "", "getMAX_RETRY_DELAY_MS", "()J", "MAX_RETRY_COUNT", "", "getMAX_RETRY_COUNT", "()I", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final int getMAX_RETRY_COUNT() {
            return DrmRequest.MAX_RETRY_COUNT;
        }

        public final long getMAX_RETRY_DELAY_MS() {
            return DrmRequest.MAX_RETRY_DELAY_MS;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "RUNNING", "COMPLETE", "ERROR", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Status {
        NOT_STARTED,
        RUNNING,
        COMPLETE,
        ERROR;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public DrmRequest(String id2) {
        C19981l.m26525g(id2, "id");
        this.id = id2;
        this.TAG = getClass().getSimpleName();
        this.requestStatus = Status.NOT_STARTED;
    }

    public final boolean canRetry() {
        int i10 = this.errorCount;
        if (i10 >= MAX_RETRY_COUNT) {
            return false;
        }
        this.retryDelayMs = Math.min(((long) i10) * 1000, MAX_RETRY_DELAY_MS);
        Throwable th2 = this.errorCause;
        Objects.toString(th2);
        if (!(th2 instanceof DrmLicenseKeyException)) {
            boolean z10 = th2 instanceof DrmCertificateException;
            return false;
        }
        if (((DrmLicenseKeyException) th2).getErrorCode() == -84) {
            return false;
        }
        this.requestStatus = Status.NOT_STARTED;
        return true;
    }

    public final Throwable getErrorCause() {
        return this.errorCause;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final String getId() {
        return this.id;
    }

    public final Status getRequestStatus() {
        return this.requestStatus;
    }

    public final long getRetryDelayMs() {
        return this.retryDelayMs;
    }

    public abstract Object run(Continuation<? super Unit> continuation);

    public final void setErrorCause(Throwable th2) {
        this.errorCause = th2;
    }

    public final void setErrorCount(int i10) {
        this.errorCount = i10;
    }

    public final void setRequestStatus(Status status) {
        C19981l.m26525g(status, "<set-?>");
        this.requestStatus = status;
    }

    public final void setRetryDelayMs(long j10) {
        this.retryDelayMs = j10;
    }
}
