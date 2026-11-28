package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f51189a;

    public U0(long r4) {
            r3 = this;
            r3.<init>()
            int r0 = Hj.a.f6551d
            Hj.c r0 = Hj.c.HOURS
            long r0 = Hj.a.t(r4, r0)
            int r2 = Hj.a.o(r4)
            Hj.a.q(r4)
            Hj.a.p(r4)
            r4 = 0
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1e
            java.lang.String r4 = "%01d%s%02d%s%02d"
            goto L27
        L1e:
            r4 = 9
            if (r2 <= r4) goto L25
            java.lang.String r4 = "%02d%s%02d"
            goto L27
        L25:
            java.lang.String r4 = "%01d%s%02d"
        L27:
            r3.f51189a = r4
            return
    }
}
