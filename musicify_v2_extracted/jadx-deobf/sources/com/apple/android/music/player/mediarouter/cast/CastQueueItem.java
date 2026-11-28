package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastQueueItem {
    private String containerId;

    /* JADX INFO: renamed from: id */
    private String f48291id;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof CastQueueItem)) {
            return false;
        }
        String str = this.f48291id;
        if (str == null && ((CastQueueItem) obj).f48291id != null) {
            return false;
        }
        if (str != null && !str.equals(((CastQueueItem) obj).f48291id)) {
            return false;
        }
        String str2 = this.containerId;
        if (str2 != null || ((CastQueueItem) obj).containerId == null) {
            return str2 == null || str2.equals(((CastQueueItem) obj).containerId);
        }
        return false;
    }

    public String getContainerId() {
        return this.containerId;
    }

    public String getItemId() {
        return this.f48291id;
    }

    public int hashCode() {
        String str = this.f48291id;
        int iHashCode = str != null ? str.hashCode() + 527 : 17;
        String str2 = this.containerId;
        if (str2 != null) {
            return str2.hashCode() + (iHashCode * 31);
        }
        return iHashCode;
    }
}
