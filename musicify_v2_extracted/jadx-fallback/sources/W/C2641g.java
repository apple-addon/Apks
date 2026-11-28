package W;

/* JADX INFO: renamed from: W.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2641g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.r.a f24505c;

    public C2641g(int r1, int r2, W.r.a r3) {
            r0 = this;
            r0.<init>()
            r0.f24503a = r1
            r0.f24504b = r2
            r0.f24505c = r3
            if (r1 < 0) goto Lc
            goto L11
        Lc:
            java.lang.String r0 = "startIndex should be >= 0"
            R.d.a(r0)
        L11:
            if (r2 <= 0) goto L14
            return
        L14:
            java.lang.String r0 = "size should be > 0"
            R.d.a(r0)
            return
    }
}
