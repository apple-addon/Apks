package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.protobuf.AbstractC4890h f55797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.protobuf.C4919x f55798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.protobuf.InterfaceC4889g0 f55799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile com.google.protobuf.AbstractC4890h f55800d;

    static {
            com.google.protobuf.C4919x.a()
            return
    }

    public O() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.google.protobuf.InterfaceC4889g0 a(com.google.protobuf.InterfaceC4889g0 r4) {
            r3 = this;
            com.google.protobuf.g0 r0 = r3.f55799c
            if (r0 == 0) goto L5
            goto L35
        L5:
            monitor-enter(r3)
            com.google.protobuf.g0 r0 = r3.f55799c     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            goto L35
        Lc:
            r4 = move-exception
            goto L38
        Le:
            com.google.protobuf.h r0 = r3.f55797a     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            if (r0 == 0) goto L27
            com.google.protobuf.s0 r0 = r4.getParserForType()     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            com.google.protobuf.h r1 = r3.f55797a     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            com.google.protobuf.x r2 = r3.f55798b     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            java.lang.Object r0 = r0.parseFrom(r1, r2)     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            r3.f55799c = r0     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            com.google.protobuf.h r0 = r3.f55797a     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            r3.f55800d = r0     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            goto L34
        L27:
            r3.f55799c = r4     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            r3.f55800d = r0     // Catch: java.lang.Throwable -> Lc com.google.protobuf.L -> L2e
            goto L34
        L2e:
            r3.f55799c = r4     // Catch: java.lang.Throwable -> Lc
            com.google.protobuf.h$h r4 = com.google.protobuf.AbstractC4890h.f55854b     // Catch: java.lang.Throwable -> Lc
            r3.f55800d = r4     // Catch: java.lang.Throwable -> Lc
        L34:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
        L35:
            com.google.protobuf.g0 r3 = r3.f55799c
            return r3
        L38:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            throw r4
    }

    public final com.google.protobuf.AbstractC4890h b() {
            r1 = this;
            com.google.protobuf.h r0 = r1.f55800d
            if (r0 == 0) goto L7
            com.google.protobuf.h r1 = r1.f55800d
            return r1
        L7:
            com.google.protobuf.h r0 = r1.f55797a
            if (r0 == 0) goto Lc
            return r0
        Lc:
            monitor-enter(r1)
            com.google.protobuf.h r0 = r1.f55800d     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            com.google.protobuf.h r0 = r1.f55800d     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            return r0
        L15:
            r0 = move-exception
            goto L2c
        L17:
            com.google.protobuf.g0 r0 = r1.f55799c     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L20
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b     // Catch: java.lang.Throwable -> L15
            r1.f55800d = r0     // Catch: java.lang.Throwable -> L15
            goto L28
        L20:
            com.google.protobuf.g0 r0 = r1.f55799c     // Catch: java.lang.Throwable -> L15
            com.google.protobuf.h r0 = r0.toByteString()     // Catch: java.lang.Throwable -> L15
            r1.f55800d = r0     // Catch: java.lang.Throwable -> L15
        L28:
            com.google.protobuf.h r0 = r1.f55800d     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            return r0
        L2c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof com.google.protobuf.O
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            com.google.protobuf.O r3 = (com.google.protobuf.O) r3
            com.google.protobuf.g0 r0 = r2.f55799c
            com.google.protobuf.g0 r1 = r3.f55799c
            if (r0 != 0) goto L21
            if (r1 != 0) goto L21
            com.google.protobuf.h r2 = r2.b()
            com.google.protobuf.h r3 = r3.b()
            boolean r2 = r2.equals(r3)
            return r2
        L21:
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L2a
            boolean r2 = r0.equals(r1)
            return r2
        L2a:
            if (r0 == 0) goto L39
            com.google.protobuf.g0 r2 = r0.getDefaultInstanceForType()
            com.google.protobuf.g0 r2 = r3.a(r2)
            boolean r2 = r0.equals(r2)
            return r2
        L39:
            com.google.protobuf.g0 r3 = r1.getDefaultInstanceForType()
            com.google.protobuf.g0 r2 = r2.a(r3)
            boolean r2 = r2.equals(r1)
            return r2
    }

    public int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }
}
