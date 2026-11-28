package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class ManageDownloadedContentViewModel extends androidx.lifecycle.AndroidViewModel {
    boolean isEditMode;
    boolean isSelectAll;
    public long parentContentId;
    int selectedItemCount;
    boolean startedManageDownloadedSession;

    public ManageDownloadedContentViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.isEditMode = r1
            r0.isSelectAll = r1
            r0.startedManageDownloadedSession = r1
            return
    }

    public int getSelectedItemCount() {
            r0 = this;
            int r0 = r0.selectedItemCount
            return r0
    }

    public boolean isEditMode() {
            r0 = this;
            boolean r0 = r0.isEditMode
            return r0
    }

    public boolean isSelectAll() {
            r0 = this;
            boolean r0 = r0.isSelectAll
            return r0
    }

    public boolean isStartedManageDownloadedSession() {
            r0 = this;
            boolean r0 = r0.startedManageDownloadedSession
            return r0
    }

    public void setEditMode(boolean r1) {
            r0 = this;
            r0.isEditMode = r1
            return
    }

    public void setSelectAll(boolean r1) {
            r0 = this;
            r0.isSelectAll = r1
            return
    }

    public void setSelectedItemCount(int r1) {
            r0 = this;
            r0.selectedItemCount = r1
            return
    }

    public void setStartedManageDownloadedSession(boolean r1) {
            r0 = this;
            r0.startedManageDownloadedSession = r1
            return
    }
}
