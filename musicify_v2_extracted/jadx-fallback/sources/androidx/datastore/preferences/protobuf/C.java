package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.Q f30605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.AbstractC2835h f30606b;

    public C() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.datastore.preferences.protobuf.Q a(androidx.datastore.preferences.protobuf.Q r2) {
            r1 = this;
            androidx.datastore.preferences.protobuf.Q r0 = r1.f30605a
            if (r0 == 0) goto L5
            goto L1c
        L5:
            monitor-enter(r1)
            androidx.datastore.preferences.protobuf.Q r0 = r1.f30605a     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            goto L1c
        Lc:
            r2 = move-exception
            goto L1f
        Le:
            r1.f30605a = r2     // Catch: java.lang.Throwable -> Lc androidx.datastore.preferences.protobuf.C2852z -> L15
            androidx.datastore.preferences.protobuf.h$f r0 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b     // Catch: java.lang.Throwable -> Lc androidx.datastore.preferences.protobuf.C2852z -> L15
            r1.f30606b = r0     // Catch: java.lang.Throwable -> Lc androidx.datastore.preferences.protobuf.C2852z -> L15
            goto L1b
        L15:
            r1.f30605a = r2     // Catch: java.lang.Throwable -> Lc
            androidx.datastore.preferences.protobuf.h$f r2 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b     // Catch: java.lang.Throwable -> Lc
            r1.f30606b = r2     // Catch: java.lang.Throwable -> Lc
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
        L1c:
            androidx.datastore.preferences.protobuf.Q r1 = r1.f30605a
            return r1
        L1f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    public final androidx.datastore.preferences.protobuf.AbstractC2835h b() {
            r1 = this;
            androidx.datastore.preferences.protobuf.h r0 = r1.f30606b
            if (r0 == 0) goto L7
            androidx.datastore.preferences.protobuf.h r1 = r1.f30606b
            return r1
        L7:
            monitor-enter(r1)
            androidx.datastore.preferences.protobuf.h r0 = r1.f30606b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            androidx.datastore.preferences.protobuf.h r0 = r1.f30606b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L10:
            r0 = move-exception
            goto L27
        L12:
            androidx.datastore.preferences.protobuf.Q r0 = r1.f30605a     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L1b
            androidx.datastore.preferences.protobuf.h$f r0 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b     // Catch: java.lang.Throwable -> L10
            r1.f30606b = r0     // Catch: java.lang.Throwable -> L10
            goto L23
        L1b:
            androidx.datastore.preferences.protobuf.Q r0 = r1.f30605a     // Catch: java.lang.Throwable -> L10
            androidx.datastore.preferences.protobuf.h$f r0 = r0.toByteString()     // Catch: java.lang.Throwable -> L10
            r1.f30606b = r0     // Catch: java.lang.Throwable -> L10
        L23:
            androidx.datastore.preferences.protobuf.h r0 = r1.f30606b     // Catch: java.lang.Throwable -> L10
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
            boolean r0 = r3 instanceof androidx.datastore.preferences.protobuf.C
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.datastore.preferences.protobuf.C r3 = (androidx.datastore.preferences.protobuf.C) r3
            androidx.datastore.preferences.protobuf.Q r0 = r2.f30605a
            androidx.datastore.preferences.protobuf.Q r1 = r3.f30605a
            if (r0 != 0) goto L21
            if (r1 != 0) goto L21
            androidx.datastore.preferences.protobuf.h r2 = r2.b()
            androidx.datastore.preferences.protobuf.h r3 = r3.b()
            boolean r2 = r2.equals(r3)
            return r2
        L21:
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L2a
            boolean r2 = r0.equals(r1)
            return r2
        L2a:
            if (r0 == 0) goto L39
            androidx.datastore.preferences.protobuf.w r2 = r0.a()
            androidx.datastore.preferences.protobuf.Q r2 = r3.a(r2)
            boolean r2 = r0.equals(r2)
            return r2
        L39:
            androidx.datastore.preferences.protobuf.w r3 = r1.a()
            androidx.datastore.preferences.protobuf.Q r2 = r2.a(r3)
            boolean r2 = r2.equals(r1)
            return r2
    }

    public int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }
}
