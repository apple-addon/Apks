package p450w4;

import B3.a;
import Uf.E;
import com.google.android.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E<a> f80210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f80211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f80212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f80213d;

    public c(List<a> list, long j10, long j11) {
        this.f80210a = E.y(list);
        this.f80211b = j10;
        this.f80212c = j11;
        long j12 = C.TIME_UNSET;
        if (j10 != C.TIME_UNSET && j11 != C.TIME_UNSET) {
            j12 = j10 + j11;
        }
        this.f80213d = j12;
    }
}
