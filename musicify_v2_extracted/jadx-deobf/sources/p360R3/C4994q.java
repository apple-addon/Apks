package p360R3;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p112F3.C1256n;

/* JADX INFO: renamed from: R3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4994q {

    /* JADX INFO: renamed from: g */
    public static final AtomicLong f17004g = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final C1256n f17005a;

    /* JADX INFO: renamed from: b */
    public final Uri f17006b;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<String>> f17007c;

    /* JADX INFO: renamed from: d */
    public final long f17008d;

    /* JADX INFO: renamed from: e */
    public final long f17009e;

    /* JADX INFO: renamed from: f */
    public final long f17010f;

    public C4994q(C1256n c1256n, long j10) {
        this(c1256n, c1256n.f3770a, Collections.EMPTY_MAP, j10, 0L, 0L);
    }

    public C4994q(C1256n c1256n, Uri uri, Map map, long j10, long j11, long j12) {
        this.f17005a = c1256n;
        this.f17006b = uri;
        this.f17007c = map;
        this.f17008d = j10;
        this.f17009e = j11;
        this.f17010f = j12;
    }
}
