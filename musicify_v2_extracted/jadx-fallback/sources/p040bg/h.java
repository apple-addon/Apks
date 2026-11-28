package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ig.C.b f36133a;

    public h(ig.C.b r1) {
            r0 = this;
            r0.<init>()
            r0.f36133a = r1
            return
    }

    public static int d() {
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            r1 = 4
            byte[] r1 = new byte[r1]
            r2 = 0
            r3 = r2
        La:
            if (r3 != 0) goto L2c
            r0.nextBytes(r1)
            r3 = r1[r2]
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r3 = r3 << 24
            r4 = 1
            r4 = r1[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 16
            r3 = r3 | r4
            r4 = 2
            r4 = r1[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r3 = r3 | r4
            r4 = 3
            r4 = r1[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r3 = r3 | r4
            goto La
        L2c:
            return r3
    }

    public final synchronized p040bg.g a() throws java.security.GeneralSecurityException {
            r2 = this;
            monitor-enter(r2)
            ig.C$b r0 = r2.f36133a     // Catch: java.lang.Throwable -> L1e
            com.google.crypto.tink.shaded.protobuf.w r0 = r0.f()     // Catch: java.lang.Throwable -> L1e
            ig.C r0 = (p187ig.C) r0     // Catch: java.lang.Throwable -> L1e
            int r1 = r0.t()     // Catch: java.lang.Throwable -> L1e
            if (r1 <= 0) goto L16
            bg.g r1 = new bg.g     // Catch: java.lang.Throwable -> L1e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r2)
            return r1
        L16:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L1e
            java.lang.String r1 = "empty keyset"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1e
            throw r0     // Catch: java.lang.Throwable -> L1e
        L1e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }

    public final synchronized boolean b(int r3) {
            r2 = this;
            monitor-enter(r2)
            ig.C$b r0 = r2.f36133a     // Catch: java.lang.Throwable -> L28
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r0.f55534b     // Catch: java.lang.Throwable -> L28
            ig.C r0 = (p187ig.C) r0     // Catch: java.lang.Throwable -> L28
            java.util.List r0 = r0.u()     // Catch: java.lang.Throwable -> L28
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L28
        L13:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L28
            ig.C$c r1 = (ig.C.c) r1     // Catch: java.lang.Throwable -> L28
            int r1 = r1.v()     // Catch: java.lang.Throwable -> L28
            if (r1 != r3) goto L13
            monitor-exit(r2)
            r2 = 1
            return r2
        L28:
            r3 = move-exception
            goto L2d
        L2a:
            monitor-exit(r2)
            r2 = 0
            return r2
        L2d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            throw r3
    }

    public final synchronized ig.C.c c(p187ig.A r5) throws java.security.GeneralSecurityException {
            r4 = this;
            monitor-enter(r4)
            ig.y r0 = p040bg.p.e(r5)     // Catch: java.lang.Throwable -> L23
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L23
            int r1 = d()     // Catch: java.lang.Throwable -> L15
        La:
            boolean r2 = r4.b(r1)     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L17
            int r1 = d()     // Catch: java.lang.Throwable -> L15
            goto La
        L15:
            r5 = move-exception
            goto L5b
        L17:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            ig.I r5 = r5.u()     // Catch: java.lang.Throwable -> L23
            ig.I r2 = p187ig.I.UNKNOWN_PREFIX     // Catch: java.lang.Throwable -> L23
            if (r5 != r2) goto L25
            ig.I r5 = p187ig.I.TINK     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r5 = move-exception
            goto L5d
        L25:
            ig.C$c$a r2 = ig.C.c.z()     // Catch: java.lang.Throwable -> L23
            r2.h()     // Catch: java.lang.Throwable -> L23
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r2.f55534b     // Catch: java.lang.Throwable -> L23
            ig.C$c r3 = (ig.C.c) r3     // Catch: java.lang.Throwable -> L23
            ig.C.c.q(r3, r0)     // Catch: java.lang.Throwable -> L23
            r2.h()     // Catch: java.lang.Throwable -> L23
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r2.f55534b     // Catch: java.lang.Throwable -> L23
            ig.C$c r0 = (ig.C.c) r0     // Catch: java.lang.Throwable -> L23
            ig.C.c.t(r0, r1)     // Catch: java.lang.Throwable -> L23
            ig.z r0 = p187ig.z.ENABLED     // Catch: java.lang.Throwable -> L23
            r2.h()     // Catch: java.lang.Throwable -> L23
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r2.f55534b     // Catch: java.lang.Throwable -> L23
            ig.C$c r1 = (ig.C.c) r1     // Catch: java.lang.Throwable -> L23
            ig.C.c.s(r1, r0)     // Catch: java.lang.Throwable -> L23
            r2.h()     // Catch: java.lang.Throwable -> L23
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r2.f55534b     // Catch: java.lang.Throwable -> L23
            ig.C$c r0 = (ig.C.c) r0     // Catch: java.lang.Throwable -> L23
            ig.C.c.r(r0, r5)     // Catch: java.lang.Throwable -> L23
            com.google.crypto.tink.shaded.protobuf.w r5 = r2.f()     // Catch: java.lang.Throwable -> L23
            ig.C$c r5 = (ig.C.c) r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)
            return r5
        L5b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L15
            throw r5     // Catch: java.lang.Throwable -> L23
        L5d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
    }
}
