package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends p042bi.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f76987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f76988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f76990d;

    public h(long r3, long r5, long r7) {
            r2 = this;
            r2.<init>()
            r2.f76987a = r7
            r2.f76988b = r5
            r0 = 0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r8 = 0
            r0 = 1
            if (r7 <= 0) goto L15
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 > 0) goto L1a
        L13:
            r8 = r0
            goto L1a
        L15:
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L1a
            goto L13
        L1a:
            r2.f76989c = r8
            if (r8 == 0) goto L1f
            goto L20
        L1f:
            r3 = r5
        L20:
            r2.f76990d = r3
            return
    }

    @Override // p042bi.E
    public final long a() {
            r4 = this;
            long r0 = r4.f76990d
            long r2 = r4.f76988b
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L16
            boolean r2 = r4.f76989c
            if (r2 == 0) goto L10
            r2 = 0
            r4.f76989c = r2
            return r0
        L10:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
        L16:
            long r2 = r4.f76987a
            long r2 = r2 + r0
            r4.f76990d = r2
            return r0
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            boolean r0 = r0.f76989c
            return r0
    }
}
