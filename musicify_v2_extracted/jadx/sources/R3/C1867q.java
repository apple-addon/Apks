package R3;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: R3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1867q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicLong f16792g = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.n f16793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f16794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, List<String>> f16795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16798f;

    public C1867q(F3.n nVar, long j10) {
        this(nVar, nVar.f3759a, Collections.EMPTY_MAP, j10, 0L, 0L);
    }

    public C1867q(F3.n nVar, Uri uri, Map map, long j10, long j11, long j12) {
        this.f16793a = nVar;
        this.f16794b = uri;
        this.f16795c = map;
        this.f16796d = j10;
        this.f16797e = j11;
        this.f16798f = j12;
    }
}
