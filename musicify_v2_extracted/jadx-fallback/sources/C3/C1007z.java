package C3;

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
            r5 = this;
            int r0 = r5.f1837c
            if (r0 == 0) goto L16
            long[] r1 = r5.f1838d
            int r2 = r5.f1835a
            r3 = r1[r2]
            int r2 = r2 + 1
            int r1 = r5.f1839e
            r1 = r1 & r2
            r5.f1835a = r1
            int r0 = r0 + (-1)
            r5.f1837c = r0
            return r3
        L16:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
    }
}
