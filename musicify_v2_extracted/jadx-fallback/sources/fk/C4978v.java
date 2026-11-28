package fk;

/* JADX INFO: renamed from: fk.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4978v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f58360e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.e f58361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.C5039v.a f58362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f58363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f58364d;

    static {
            r0 = 0
            long[] r0 = new long[r0]
            fk.C4978v.f58360e = r0
            return
    }

    public C4978v(p088dk.e r5, hk.C5039v.a r6) {
            r4 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r4.f58361a = r5
            r4.f58362b = r6
            int r5 = r5.d()
            r0 = -1
            r2 = 0
            r6 = 64
            if (r5 > r6) goto L24
            if (r5 != r6) goto L1b
            goto L1d
        L1b:
            long r2 = r0 << r5
        L1d:
            r4.f58363c = r2
            long[] r5 = fk.C4978v.f58360e
            r4.f58364d = r5
            return
        L24:
            r4.f58363c = r2
            int r6 = r5 + (-1)
            int r6 = r6 >>> 6
            r2 = r5 & 63
            long[] r3 = new long[r6]
            if (r2 == 0) goto L35
            int r6 = r6 + (-1)
            long r0 = r0 << r5
            r3[r6] = r0
        L35:
            r4.f58364d = r3
            return
    }
}
