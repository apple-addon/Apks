package com.apple.android.music.settings.services;

import android.app.IntentService;
import android.content.Intent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.library.model.LibraryQueryHelper;
import java.io.File;
import p046C2.C0477c;
import p126Fh.C1434a;
import p712ja.C19374E0;
import p712ja.C19383J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DownloadManagerMigrationStepService extends IntentService {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f50584c = 0;

    /* JADX INFO: renamed from: a */
    public boolean f50585a;

    /* JADX INFO: renamed from: b */
    public File f50586b;

    public DownloadManagerMigrationStepService() {
        super("DownloadManagerMigrationStepService");
        this.f50585a = false;
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        C19383J.f62054a.getClass();
        C19374E0 c19374e0M25691g = C19383J.m25691g();
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) c19374e0M25691g.m25679d(C19383J.f62059f, bool)).booleanValue() || ((Boolean) C19383J.m25691g().m25679d(C19383J.f62058e, bool)).booleanValue() || C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            return;
        }
        new LibraryQueryHelper(true).getAllDownloadedAssets().m32295j(new C0477c(this, 6), C1434a.f4452e);
    }
}
