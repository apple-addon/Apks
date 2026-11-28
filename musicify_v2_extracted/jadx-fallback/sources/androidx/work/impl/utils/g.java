package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static androidx.work.impl.utils.h a(int[] r7, int[] r8) {
            androidx.work.impl.utils.h r0 = new androidx.work.impl.utils.h
            android.net.NetworkRequest$Builder r1 = new android.net.NetworkRequest$Builder
            r1.<init>()
            int r2 = r7.length
            r3 = 0
            r4 = r3
        La:
            if (r4 >= r2) goto L20
            r5 = r7[r4]
            r1.addCapability(r5)     // Catch: java.lang.IllegalArgumentException -> L12
            goto L1d
        L12:
            M5.r r5 = M5.r.a()
            int r6 = androidx.work.impl.utils.h.f34099b
            int r6 = androidx.work.impl.utils.h.f34099b
            r5.getClass()
        L1d:
            int r4 = r4 + 1
            goto La
        L20:
            int[] r2 = androidx.work.impl.utils.i.f34101a
            r4 = r3
        L23:
            r5 = 3
            if (r4 >= r5) goto L40
            r5 = r2[r4]
            boolean r6 = p042bi.n.M(r5, r7)
            if (r6 != 0) goto L3d
            r1.removeCapability(r5)     // Catch: java.lang.IllegalArgumentException -> L32
            goto L3d
        L32:
            M5.r r5 = M5.r.a()
            int r6 = androidx.work.impl.utils.h.f34099b
            int r6 = androidx.work.impl.utils.h.f34099b
            r5.getClass()
        L3d:
            int r4 = r4 + 1
            goto L23
        L40:
            int r7 = r8.length
        L41:
            if (r3 >= r7) goto L4b
            r2 = r8[r3]
            r1.addTransportType(r2)
            int r3 = r3 + 1
            goto L41
        L4b:
            android.net.NetworkRequest r7 = r1.build()
            java.lang.String r8 = "build(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r0.<init>(r7)
            return r0
    }
}
