package p047C3;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: C3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0552z {

    /* JADX INFO: renamed from: a */
    public int f1829a;

    /* JADX INFO: renamed from: b */
    public int f1830b;

    /* JADX INFO: renamed from: c */
    public int f1831c;

    /* JADX INFO: renamed from: d */
    public long[] f1832d;

    /* JADX INFO: renamed from: e */
    public int f1833e;

    /* JADX INFO: renamed from: a */
    public final long m1067a() {
        int i10 = this.f1831c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f1832d;
        int i11 = this.f1829a;
        long j10 = jArr[i11];
        this.f1829a = this.f1833e & (i11 + 1);
        this.f1831c = i10 - 1;
        return j10;
    }
}
