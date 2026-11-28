package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p042bi.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76982d;

    public e(int r3, int r4, int r5) {
            r2 = this;
            r2.<init>()
            r2.f76979a = r5
            r2.f76980b = r4
            r0 = 0
            r1 = 1
            if (r5 <= 0) goto Lf
            if (r3 > r4) goto L12
        Ld:
            r0 = r1
            goto L12
        Lf:
            if (r3 < r4) goto L12
            goto Ld
        L12:
            r2.f76981c = r0
            if (r0 == 0) goto L17
            goto L18
        L17:
            r3 = r4
        L18:
            r2.f76982d = r3
            return
    }

    @Override // p042bi.D
    public final int a() {
            r2 = this;
            int r0 = r2.f76982d
            int r1 = r2.f76980b
            if (r0 != r1) goto L14
            boolean r1 = r2.f76981c
            if (r1 == 0) goto Le
            r1 = 0
            r2.f76981c = r1
            return r0
        Le:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
        L14:
            int r1 = r2.f76979a
            int r1 = r1 + r0
            r2.f76982d = r1
            return r0
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            boolean r0 = r0.f76981c
            return r0
    }
}
