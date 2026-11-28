package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2848v implements androidx.datastore.preferences.protobuf.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.C2848v f30763a = null;

    static {
            androidx.datastore.preferences.protobuf.v r0 = new androidx.datastore.preferences.protobuf.v
            r0.<init>()
            androidx.datastore.preferences.protobuf.C2848v.f30763a = r0
            return
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public final androidx.datastore.preferences.protobuf.O a(java.lang.Class<?> r3) {
            r2 = this;
            java.lang.Class<androidx.datastore.preferences.protobuf.w> r2 = androidx.datastore.preferences.protobuf.AbstractC2849w.class
            boolean r0 = r2.isAssignableFrom(r3)
            if (r0 == 0) goto L2a
            java.lang.Class r2 = r3.asSubclass(r2)     // Catch: java.lang.Exception -> L19
            androidx.datastore.preferences.protobuf.w r2 = androidx.datastore.preferences.protobuf.AbstractC2849w.g(r2)     // Catch: java.lang.Exception -> L19
            androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.Exception -> L19
            java.lang.Object r2 = r2.f(r0)     // Catch: java.lang.Exception -> L19
            androidx.datastore.preferences.protobuf.O r2 = (androidx.datastore.preferences.protobuf.O) r2     // Catch: java.lang.Exception -> L19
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

    @Override // androidx.datastore.preferences.protobuf.P
    public final boolean b(java.lang.Class<?> r1) {
            r0 = this;
            java.lang.Class<androidx.datastore.preferences.protobuf.w> r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.class
            boolean r0 = r0.isAssignableFrom(r1)
            return r0
    }
}
