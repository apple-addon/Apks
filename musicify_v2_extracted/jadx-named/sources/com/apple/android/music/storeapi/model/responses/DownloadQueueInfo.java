package com.apple.android.music.storeapi.model.responses;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0004\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;", "", AccountProperties.DSID, "", "isAutoDownloadMachine", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getDsid", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;", "equals", "other", "hashCode", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class DownloadQueueInfo {
    private final Integer dsid;
    private final Boolean isAutoDownloadMachine;

    public DownloadQueueInfo(Integer num, Boolean bool) {
        this.dsid = num;
        this.isAutoDownloadMachine = bool;
    }

    public static /* synthetic */ DownloadQueueInfo copy$default(DownloadQueueInfo downloadQueueInfo, Integer num, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = downloadQueueInfo.dsid;
        }
        if ((i10 & 2) != 0) {
            bool = downloadQueueInfo.isAutoDownloadMachine;
        }
        return downloadQueueInfo.copy(num, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDsid() {
        return this.dsid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsAutoDownloadMachine() {
        return this.isAutoDownloadMachine;
    }

    public final DownloadQueueInfo copy(Integer dsid, Boolean isAutoDownloadMachine) {
        return new DownloadQueueInfo(dsid, isAutoDownloadMachine);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadQueueInfo)) {
            return false;
        }
        DownloadQueueInfo downloadQueueInfo = (DownloadQueueInfo) other;
        return C19981l.m26521c(this.dsid, downloadQueueInfo.dsid) && C19981l.m26521c(this.isAutoDownloadMachine, downloadQueueInfo.isAutoDownloadMachine);
    }

    public final Integer getDsid() {
        return this.dsid;
    }

    public int hashCode() {
        Integer num = this.dsid;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.isAutoDownloadMachine;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isAutoDownloadMachine() {
        return this.isAutoDownloadMachine;
    }

    public String toString() {
        return "DownloadQueueInfo(dsid=" + this.dsid + ", isAutoDownloadMachine=" + this.isAutoDownloadMachine + ")";
    }
}
