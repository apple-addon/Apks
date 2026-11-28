package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g implements java.lang.Iterable<java.lang.Long>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f76984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f76985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f76986c;

    public g(long r8, long r10) {
            r7 = this;
            r7.<init>()
            r7.f76984a = r8
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r1 = 1
            if (r0 < 0) goto Lc
            goto L26
        Lc:
            long r3 = r10 % r1
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto L15
            goto L16
        L15:
            long r3 = r3 + r1
        L16:
            long r8 = r8 % r1
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 < 0) goto L1c
            goto L1d
        L1c:
            long r8 = r8 + r1
        L1d:
            long r3 = r3 - r8
            long r3 = r3 % r1
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 < 0) goto L24
            goto L25
        L24:
            long r3 = r3 + r1
        L25:
            long r10 = r10 - r3
        L26:
            r7.f76985b = r10
            r7.f76986c = r1
            return
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.Long> iterator() {
            r7 = this;
            ui.h r0 = new ui.h
            long r1 = r7.f76984a
            long r3 = r7.f76985b
            long r5 = r7.f76986c
            r0.<init>(r1, r3, r5)
            return r0
    }
}
