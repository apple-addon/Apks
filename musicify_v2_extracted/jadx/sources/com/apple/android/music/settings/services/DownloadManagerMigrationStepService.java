package com.apple.android.music.settings.services;

import C2.c;
import android.app.IntentService;
import android.content.Intent;
import com.apple.android.medialibrary.library.a;
import com.apple.android.music.library.model.LibraryQueryHelper;
import java.io.File;
import p202ja.E0;
import p202ja.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DownloadManagerMigrationStepService extends IntentService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f49216c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f49217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f49218b;

    public DownloadManagerMigrationStepService() {
        super("DownloadManagerMigrationStepService");
        this.f49217a = false;
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        J.f60481a.getClass();
        E0 e0G = J.g();
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) e0G.d(J.f60486f, bool)).booleanValue() || ((Boolean) J.g().d(J.f60485e, bool)).booleanValue() || a.d0() == null || !((a) a.d0()).isReady()) {
            return;
        }
        new LibraryQueryHelper(true).getAllDownloadedAssets().j(new c(this, 6), Fh.a.f4432e);
    }
}
