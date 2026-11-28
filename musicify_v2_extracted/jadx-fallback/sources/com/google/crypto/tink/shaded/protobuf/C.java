package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.google.crypto.tink.shaded.protobuf.P f55378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.crypto.tink.shaded.protobuf.AbstractC4857h f55379b;

    static {
            com.google.crypto.tink.shaded.protobuf.C4864o.a()
            return
    }

    public C() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.google.crypto.tink.shaded.protobuf.P a(com.google.crypto.tink.shaded.protobuf.P r2) {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.P r0 = r1.f55378a
            if (r0 == 0) goto L5
            goto L1c
        L5:
            monitor-enter(r1)
            com.google.crypto.tink.shaded.protobuf.P r0 = r1.f55378a     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            goto L1c
        Lc:
            r2 = move-exception
            goto L1f
        Le:
            r1.f55378a = r2     // Catch: java.lang.Throwable -> Lc com.google.crypto.tink.shaded.protobuf.C4874z -> L15
            com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b     // Catch: java.lang.Throwable -> Lc com.google.crypto.tink.shaded.protobuf.C4874z -> L15
            r1.f55379b = r0     // Catch: java.lang.Throwable -> Lc com.google.crypto.tink.shaded.protobuf.C4874z -> L15
            goto L1b
        L15:
            r1.f55378a = r2     // Catch: java.lang.Throwable -> Lc
            com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b     // Catch: java.lang.Throwable -> Lc
            r1.f55379b = r2     // Catch: java.lang.Throwable -> Lc
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
        L1c:
            com.google.crypto.tink.shaded.protobuf.P r1 = r1.f55378a
            return r1
        L1f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    public final com.google.crypto.tink.shaded.protobuf.AbstractC4857h b() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.f55379b
            if (r0 == 0) goto L7
            com.google.crypto.tink.shaded.protobuf.h r1 = r1.f55379b
            return r1
        L7:
            monitor-enter(r1)
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.f55379b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.f55379b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L10:
            r0 = move-exception
            goto L27
        L12:
            com.google.crypto.tink.shaded.protobuf.P r0 = r1.f55378a     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L1b
            com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b     // Catch: java.lang.Throwable -> L10
            r1.f55379b = r0     // Catch: java.lang.Throwable -> L10
            goto L23
        L1b:
            com.google.crypto.tink.shaded.protobuf.P r0 = r1.f55378a     // Catch: java.lang.Throwable -> L10
            com.google.crypto.tink.shaded.protobuf.h$f r0 = r0.toByteString()     // Catch: java.lang.Throwable -> L10
            r1.f55379b = r0     // Catch: java.lang.Throwable -> L10
        L23:
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.f55379b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof com.google.crypto.tink.shaded.protobuf.C
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            com.google.crypto.tink.shaded.protobuf.C r3 = (com.google.crypto.tink.shaded.protobuf.C) r3
            com.google.crypto.tink.shaded.protobuf.P r0 = r2.f55378a
            com.google.crypto.tink.shaded.protobuf.P r1 = r3.f55378a
            if (r0 != 0) goto L21
            if (r1 != 0) goto L21
            com.google.crypto.tink.shaded.protobuf.h r2 = r2.b()
            com.google.crypto.tink.shaded.protobuf.h r3 = r3.b()
            boolean r2 = r2.equals(r3)
            return r2
        L21:
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L2a
            boolean r2 = r0.equals(r1)
            return r2
        L2a:
            if (r0 == 0) goto L39
            com.google.crypto.tink.shaded.protobuf.w r2 = r0.a()
            com.google.crypto.tink.shaded.protobuf.P r2 = r3.a(r2)
            boolean r2 = r0.equals(r2)
            return r2
        L39:
            com.google.crypto.tink.shaded.protobuf.w r3 = r1.a()
            com.google.crypto.tink.shaded.protobuf.P r2 = r2.a(r3)
            boolean r2 = r2.equals(r1)
            return r2
    }

    public int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }
}
