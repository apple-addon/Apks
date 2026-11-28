package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class u extends F3.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3810b;

    public u() {
            r1 = this;
            r0 = 2008(0x7d8, float:2.814E-42)
            r1.<init>(r0)
            r0 = 1
            r1.f3810b = r0
            return
    }

    public u(int r2, int r3, java.io.IOException r4) {
            r1 = this;
            r0 = 2000(0x7d0, float:2.803E-42)
            if (r2 != r0) goto L9
            r0 = 1
            if (r3 != r0) goto L9
            r2 = 2001(0x7d1, float:2.804E-42)
        L9:
            r1.<init>(r2, r4)
            r1.f3810b = r3
            return
    }

    public u(int r2, java.io.IOException r3, java.lang.String r4) {
            r1 = this;
            r0 = 2000(0x7d0, float:2.803E-42)
            if (r2 != r0) goto L6
            r2 = 2001(0x7d1, float:2.804E-42)
        L6:
            r1.<init>(r4, r3, r2)
            r2 = 1
            r1.f3810b = r2
            return
    }

    public static F3.u a(int r3, java.io.IOException r4) {
            java.lang.String r0 = r4.getMessage()
            boolean r1 = r4 instanceof java.net.SocketTimeoutException
            r2 = 2007(0x7d7, float:2.812E-42)
            if (r1 == 0) goto Ld
            r0 = 2002(0x7d2, float:2.805E-42)
            goto L26
        Ld:
            boolean r1 = r4 instanceof java.io.InterruptedIOException
            if (r1 == 0) goto L14
            r0 = 1004(0x3ec, float:1.407E-42)
            goto L26
        L14:
            if (r0 == 0) goto L24
            java.lang.String r0 = Fi.i.l(r0)
            java.lang.String r1 = "cleartext.*not permitted.*"
            boolean r0 = r0.matches(r1)
            if (r0 == 0) goto L24
            r0 = r2
            goto L26
        L24:
            r0 = 2001(0x7d1, float:2.804E-42)
        L26:
            if (r0 != r2) goto L30
            F3.t r3 = new F3.t
            java.lang.String r0 = "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted"
            r3.<init>(r2, r4, r0)
            return r3
        L30:
            F3.u r1 = new F3.u
            r1.<init>(r0, r3, r4)
            return r1
    }
}
