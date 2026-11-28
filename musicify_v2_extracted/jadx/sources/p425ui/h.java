package p425ui;

import java.util.NoSuchElementException;
import p042bi.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f76987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f76988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f76990d;

    public h(long j10, long j11, long j12) {
        this.f76987a = j12;
        this.f76988b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f76989c = z10;
        this.f76990d = z10 ? j10 : j11;
    }

    @Override // p042bi.E
    public final long a() {
        long j10 = this.f76990d;
        if (j10 != this.f76988b) {
            this.f76990d = this.f76987a + j10;
            return j10;
        }
        if (!this.f76989c) {
            throw new NoSuchElementException();
        }
        this.f76989c = false;
        return j10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f76989c;
    }
}
