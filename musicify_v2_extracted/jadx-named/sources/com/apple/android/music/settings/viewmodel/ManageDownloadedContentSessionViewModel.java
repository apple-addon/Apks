package com.apple.android.music.settings.viewmodel;

import android.app.Application;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.common.activity.ManageDownloadedContentViewModel;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ManageDownloadedContentSessionViewModel extends AndroidViewModel {
    private HashSet<Long> idsToRequery;
    private AbstractC9159b0 viewModelStartedContentSession;

    public ManageDownloadedContentSessionViewModel(Application application) {
        super(application);
        this.idsToRequery = new HashSet<>();
    }

    private boolean isStartedManageDownloadContentSession() {
        return this.viewModelStartedContentSession == null;
    }

    private void onSessionEnd() {
        this.idsToRequery.clear();
        this.viewModelStartedContentSession = null;
    }

    public void addItemNeedRequery(long j10) {
        this.idsToRequery.add(Long.valueOf(j10));
    }

    public boolean isViewModelStartedDownladedContentSession(ManageDownloadedContentViewModel manageDownloadedContentViewModel) {
        return this.viewModelStartedContentSession == manageDownloadedContentViewModel;
    }

    public boolean itemNeedRequery(long j10) {
        return this.idsToRequery.contains(Long.valueOf(j10));
    }

    public void removeItemNeedRequery(long j10) {
        this.idsToRequery.remove(Long.valueOf(j10));
    }

    public void tryEndSession(ManageDownloadedContentViewModel manageDownloadedContentViewModel) {
        if (this.viewModelStartedContentSession == manageDownloadedContentViewModel) {
            onSessionEnd();
        }
    }

    public void tryStartSession(ManageDownloadedContentViewModel manageDownloadedContentViewModel) {
        if (this.viewModelStartedContentSession == null) {
            this.viewModelStartedContentSession = manageDownloadedContentViewModel;
        }
    }
}
