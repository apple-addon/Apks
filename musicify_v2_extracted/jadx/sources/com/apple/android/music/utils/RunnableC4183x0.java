package com.apple.android.music.utils;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import p202ja.C5143u0;

/* JADX INFO: renamed from: com.apple.android.music.utils.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC4183x0 implements Runnable {
    public static void a(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    a(file2);
                }
            }
            file.delete();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5143u0 c5143u0 = C5143u0.f60961a;
        c5143u0.getClass();
        p202ja.E0 e0J = C5143u0.j();
        Boolean bool = Boolean.TRUE;
        O2.e.a<Boolean> aVar = C5143u0.f60965e;
        if (((Boolean) e0J.d(aVar, bool)).booleanValue()) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            File file = new File(contextA.getCacheDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
            File file2 = new File(contextA.getCacheDir(), DownloadRequest.TYPE_HLS);
            File file3 = new File(contextA.getNoBackupFilesDir(), TtmlNode.TAG_METADATA);
            File file4 = !file3.exists() ? null : new File(file3, "q.bin");
            a(file);
            a(file2);
            a(file4);
            boolean z10 = file.exists() || file2.exists() || (file4 != null && file4.exists());
            c5143u0.getClass();
            C5143u0.j().h(aVar, Boolean.valueOf(z10));
        }
    }
}
