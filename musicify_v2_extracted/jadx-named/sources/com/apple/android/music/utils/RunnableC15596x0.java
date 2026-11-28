package com.apple.android.music.utils;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import p296O2.AbstractC4310e;
import p712ja.C19374E0;
import p712ja.C19465u0;

/* JADX INFO: renamed from: com.apple.android.music.utils.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC15596x0 implements Runnable {
    /* JADX INFO: renamed from: a */
    public static void m19486a(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m19486a(file2);
                }
            }
            file.delete();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19465u0 c19465u0 = C19465u0.f62547a;
        c19465u0.getClass();
        C19374E0 c19374e0M25828j = C19465u0.m25828j();
        Boolean bool = Boolean.TRUE;
        AbstractC4310e.a<Boolean> aVar = C19465u0.f62551e;
        if (((Boolean) c19374e0M25828j.m25679d(aVar, bool)).booleanValue()) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            File file = new File(contextM15193a.getCacheDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
            File file2 = new File(contextM15193a.getCacheDir(), DownloadRequest.TYPE_HLS);
            File file3 = new File(contextM15193a.getNoBackupFilesDir(), TtmlNode.TAG_METADATA);
            File file4 = !file3.exists() ? null : new File(file3, "q.bin");
            m19486a(file);
            m19486a(file2);
            m19486a(file4);
            boolean z10 = file.exists() || file2.exists() || (file4 != null && file4.exists());
            c19465u0.getClass();
            C19465u0.m25828j().m25683h(aVar, Boolean.valueOf(z10));
        }
    }
}
