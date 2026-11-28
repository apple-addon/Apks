package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f f74571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qk.r f74572f;

    public h(java.lang.String r1, qk.f r2, qk.r r3) {
            r0 = this;
            r0.f74571e = r2
            r0.f74572f = r3
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r4 = this;
            qk.f r0 = r4.f74571e     // Catch: java.io.IOException -> La
            qk.f$b r0 = r0.f74540a     // Catch: java.io.IOException -> La
            qk.r r1 = r4.f74572f     // Catch: java.io.IOException -> La
            r0.b(r1)     // Catch: java.io.IOException -> La
            goto L2f
        La:
            r0 = move-exception
            sk.h r1 = sk.h.f75819a
            sk.h r1 = sk.h.f75819a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Http2Connection.Listener failure for "
            r2.<init>(r3)
            qk.f r3 = r4.f74571e
            java.lang.String r3 = r3.f74543c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.getClass()
            r1 = 4
            sk.h.g(r1, r2, r0)
            qk.r r4 = r4.f74572f     // Catch: java.io.IOException -> L2f
            qk.b r1 = qk.b.PROTOCOL_ERROR     // Catch: java.io.IOException -> L2f
            r4.c(r1, r0)     // Catch: java.io.IOException -> L2f
        L2f:
            r0 = -1
            return r0
    }
}
