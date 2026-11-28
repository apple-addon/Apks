package p425ui;

import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g implements Iterable<Long>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f76984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f76985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f76986c;

    public g(long j10, long j11) {
        this.f76984a = j10;
        if (j10 < j11) {
            long j12 = j11 % 1;
            long j13 = j10 % 1;
            long j14 = ((j12 < 0 ? j12 + 1 : j12) - (j13 < 0 ? j13 + 1 : j13)) % 1;
            j11 -= j14 < 0 ? j14 + 1 : j14;
        }
        this.f76985b = j11;
        this.f76986c = 1L;
    }

    @Override // java.lang.Iterable
    public final Iterator<Long> iterator() {
        return new h(this.f76984a, this.f76985b, this.f76986c);
    }
}
