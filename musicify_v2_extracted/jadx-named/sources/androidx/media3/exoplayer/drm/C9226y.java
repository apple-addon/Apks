package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p112F3.C1256n;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9226y extends IOException {

    /* JADX INFO: renamed from: a */
    public final C1256n f32450a;

    /* JADX INFO: renamed from: b */
    public final Uri f32451b;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<String>> f32452c;

    /* JADX INFO: renamed from: d */
    public final long f32453d;

    public C9226y(C1256n c1256n, Uri uri, Map map, long j10, Exception exc) {
        super(exc);
        this.f32450a = c1256n;
        this.f32451b = uri;
        this.f32452c = map;
        this.f32453d = j10;
    }
}
