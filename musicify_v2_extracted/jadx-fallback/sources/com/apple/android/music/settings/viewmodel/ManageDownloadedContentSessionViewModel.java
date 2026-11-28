package com.apple.android.music.settings.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public class ManageDownloadedContentSessionViewModel extends androidx.lifecycle.AndroidViewModel {
    private java.util.HashSet<java.lang.Long> idsToRequery;
    private androidx.lifecycle.b0 viewModelStartedContentSession;

    public ManageDownloadedContentSessionViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.idsToRequery = r1
            return
    }

    private boolean isStartedManageDownloadContentSession() {
            r0 = this;
            androidx.lifecycle.b0 r0 = r0.viewModelStartedContentSession
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private void onSessionEnd() {
            r1 = this;
            java.util.HashSet<java.lang.Long> r0 = r1.idsToRequery
            r0.clear()
            r0 = 0
            r1.viewModelStartedContentSession = r0
            return
    }

    public void addItemNeedRequery(long r1) {
            r0 = this;
            java.util.HashSet<java.lang.Long> r0 = r0.idsToRequery
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.add(r1)
            return
    }

    public boolean isViewModelStartedDownladedContentSession(com.apple.android.music.common.activity.ManageDownloadedContentViewModel r1) {
            r0 = this;
            androidx.lifecycle.b0 r0 = r0.viewModelStartedContentSession
            if (r0 != r1) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean itemNeedRequery(long r1) {
            r0 = this;
            java.util.HashSet<java.lang.Long> r0 = r0.idsToRequery
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r0 = r0.contains(r1)
            return r0
    }

    public void removeItemNeedRequery(long r1) {
            r0 = this;
            java.util.HashSet<java.lang.Long> r0 = r0.idsToRequery
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.remove(r1)
            return
    }

    public void tryEndSession(com.apple.android.music.common.activity.ManageDownloadedContentViewModel r2) {
            r1 = this;
            androidx.lifecycle.b0 r0 = r1.viewModelStartedContentSession
            if (r0 != r2) goto L7
            r1.onSessionEnd()
        L7:
            return
    }

    public void tryStartSession(com.apple.android.music.common.activity.ManageDownloadedContentViewModel r2) {
            r1 = this;
            androidx.lifecycle.b0 r0 = r1.viewModelStartedContentSession
            if (r0 != 0) goto L6
            r1.viewModelStartedContentSession = r2
        L6:
            return
    }
}
