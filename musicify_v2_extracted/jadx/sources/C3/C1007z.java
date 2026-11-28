package C3;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: C3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1007z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f1838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1839e;

    public final long a() {
        int i10 = this.f1837c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f1838d;
        int i11 = this.f1835a;
        long j10 = jArr[i11];
        this.f1835a = this.f1839e & (i11 + 1);
        this.f1837c = i10 - 1;
        return j10;
    }
}
