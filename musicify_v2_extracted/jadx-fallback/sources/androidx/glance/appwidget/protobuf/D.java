package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile androidx.glance.appwidget.protobuf.S f31225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile androidx.glance.appwidget.protobuf.AbstractC2886i f31226b;

    public D() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.glance.appwidget.protobuf.S a(androidx.glance.appwidget.protobuf.S r2) {
            r1 = this;
            androidx.glance.appwidget.protobuf.S r0 = r1.f31225a
            if (r0 == 0) goto L5
            goto L1c
        L5:
            monitor-enter(r1)
            androidx.glance.appwidget.protobuf.S r0 = r1.f31225a     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            goto L1c
        Lc:
            r2 = move-exception
            goto L1f
        Le:
            r1.f31225a = r2     // Catch: java.lang.Throwable -> Lc androidx.glance.appwidget.protobuf.A -> L15
            androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b     // Catch: java.lang.Throwable -> Lc androidx.glance.appwidget.protobuf.A -> L15
            r1.f31226b = r0     // Catch: java.lang.Throwable -> Lc androidx.glance.appwidget.protobuf.A -> L15
            goto L1b
        L15:
            r1.f31225a = r2     // Catch: java.lang.Throwable -> Lc
            androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b     // Catch: java.lang.Throwable -> Lc
            r1.f31226b = r2     // Catch: java.lang.Throwable -> Lc
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
        L1c:
            androidx.glance.appwidget.protobuf.S r1 = r1.f31225a
            return r1
        L1f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    public final androidx.glance.appwidget.protobuf.AbstractC2886i b() {
            r1 = this;
            androidx.glance.appwidget.protobuf.i r0 = r1.f31226b
            if (r0 == 0) goto L7
            androidx.glance.appwidget.protobuf.i r1 = r1.f31226b
            return r1
        L7:
            monitor-enter(r1)
            androidx.glance.appwidget.protobuf.i r0 = r1.f31226b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            androidx.glance.appwidget.protobuf.i r0 = r1.f31226b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L10:
            r0 = move-exception
            goto L27
        L12:
            androidx.glance.appwidget.protobuf.S r0 = r1.f31225a     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L1b
            androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b     // Catch: java.lang.Throwable -> L10
            r1.f31226b = r0     // Catch: java.lang.Throwable -> L10
            goto L23
        L1b:
            androidx.glance.appwidget.protobuf.S r0 = r1.f31225a     // Catch: java.lang.Throwable -> L10
            androidx.glance.appwidget.protobuf.i$f r0 = r0.toByteString()     // Catch: java.lang.Throwable -> L10
            r1.f31226b = r0     // Catch: java.lang.Throwable -> L10
        L23:
            androidx.glance.appwidget.protobuf.i r0 = r1.f31226b     // Catch: java.lang.Throwable -> L10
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
            boolean r0 = r3 instanceof androidx.glance.appwidget.protobuf.D
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.glance.appwidget.protobuf.D r3 = (androidx.glance.appwidget.protobuf.D) r3
            androidx.glance.appwidget.protobuf.S r0 = r2.f31225a
            androidx.glance.appwidget.protobuf.S r1 = r3.f31225a
            if (r0 != 0) goto L21
            if (r1 != 0) goto L21
            androidx.glance.appwidget.protobuf.i r2 = r2.b()
            androidx.glance.appwidget.protobuf.i r3 = r3.b()
            boolean r2 = r2.equals(r3)
            return r2
        L21:
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L2a
            boolean r2 = r0.equals(r1)
            return r2
        L2a:
            if (r0 == 0) goto L39
            androidx.glance.appwidget.protobuf.x r2 = r0.a()
            androidx.glance.appwidget.protobuf.S r2 = r3.a(r2)
            boolean r2 = r0.equals(r2)
            return r2
        L39:
            androidx.glance.appwidget.protobuf.x r3 = r1.a()
            androidx.glance.appwidget.protobuf.S r2 = r2.a(r3)
            boolean r2 = r2.equals(r1)
            return r2
    }

    public int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }
}
