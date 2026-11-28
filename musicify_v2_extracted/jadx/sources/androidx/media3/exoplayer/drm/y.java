package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.n f31974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f31975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, List<String>> f31976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31977d;

    public y(F3.n nVar, Uri uri, Map map, long j10, Exception exc) {
        super(exc);
        this.f31974a = nVar;
        this.f31975b = uri;
        this.f31976c = map;
        this.f31977d = j10;
    }
}
