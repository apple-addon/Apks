package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2899w implements androidx.glance.appwidget.protobuf.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.C2899w f31383a = null;

    static {
            androidx.glance.appwidget.protobuf.w r0 = new androidx.glance.appwidget.protobuf.w
            r0.<init>()
            androidx.glance.appwidget.protobuf.C2899w.f31383a = r0
            return
    }

    @Override // androidx.glance.appwidget.protobuf.Q
    public final androidx.glance.appwidget.protobuf.P a(java.lang.Class<?> r3) {
            r2 = this;
            java.lang.Class<androidx.glance.appwidget.protobuf.x> r2 = androidx.glance.appwidget.protobuf.AbstractC2900x.class
            boolean r0 = r2.isAssignableFrom(r3)
            if (r0 == 0) goto L2a
            java.lang.Class r2 = r3.asSubclass(r2)     // Catch: java.lang.Exception -> L19
            androidx.glance.appwidget.protobuf.x r2 = androidx.glance.appwidget.protobuf.AbstractC2900x.j(r2)     // Catch: java.lang.Exception -> L19
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.BUILD_MESSAGE_INFO     // Catch: java.lang.Exception -> L19
            java.lang.Object r2 = r2.i(r0)     // Catch: java.lang.Exception -> L19
            androidx.glance.appwidget.protobuf.P r2 = (androidx.glance.appwidget.protobuf.P) r2     // Catch: java.lang.Exception -> L19
            return r2
        L19:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = "Unable to get message info for "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r2)
            throw r0
        L2a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.getName()
            java.lang.String r0 = "Unsupported message type: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.glance.appwidget.protobuf.Q
    public final boolean b(java.lang.Class<?> r1) {
            r0 = this;
            java.lang.Class<androidx.glance.appwidget.protobuf.x> r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.class
            boolean r0 = r0.isAssignableFrom(r1)
            return r0
    }
}
