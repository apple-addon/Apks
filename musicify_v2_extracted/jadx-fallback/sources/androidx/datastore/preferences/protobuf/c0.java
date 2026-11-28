package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.c0 f30647c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.I f30648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f30649b;

    static {
            androidx.datastore.preferences.protobuf.c0 r0 = new androidx.datastore.preferences.protobuf.c0
            r0.<init>()
            androidx.datastore.preferences.protobuf.c0.f30647c = r0
            return
    }

    public c0() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f30649b = r0
            androidx.datastore.preferences.protobuf.I r0 = new androidx.datastore.preferences.protobuf.I
            r0.<init>()
            r1.f30648a = r0
            return
    }

    public final <T> androidx.datastore.preferences.protobuf.f0<T> a(java.lang.Class<T> r12) {
            r11 = this;
            java.lang.String r0 = "messageType"
            androidx.datastore.preferences.protobuf.C2851y.a(r12, r0)
            java.util.concurrent.ConcurrentHashMap r0 = r11.f30649b
            java.lang.Object r1 = r0.get(r12)
            androidx.datastore.preferences.protobuf.f0 r1 = (androidx.datastore.preferences.protobuf.f0) r1
            if (r1 != 0) goto Ldc
            androidx.datastore.preferences.protobuf.I r11 = r11.f30648a
            r11.getClass()
            java.lang.Class<?> r1 = androidx.datastore.preferences.protobuf.g0.f30664a
            java.lang.Class<androidx.datastore.preferences.protobuf.w> r1 = androidx.datastore.preferences.protobuf.AbstractC2849w.class
            boolean r2 = r1.isAssignableFrom(r12)
            if (r2 != 0) goto L31
            java.lang.Class<?> r2 = androidx.datastore.preferences.protobuf.g0.f30664a
            if (r2 == 0) goto L31
            boolean r2 = r2.isAssignableFrom(r12)
            if (r2 == 0) goto L29
            goto L31
        L29:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Message classes must extend GeneratedMessage or GeneratedMessageLite"
            r11.<init>(r12)
            throw r11
        L31:
            androidx.datastore.preferences.protobuf.I$c r11 = r11.f30612a
            androidx.datastore.preferences.protobuf.O r11 = r11.a(r12)
            boolean r2 = r11.a()
            java.lang.String r3 = "Protobuf runtime is not correctly loaded."
            if (r2 == 0) goto L6b
            boolean r1 = r1.isAssignableFrom(r12)
            if (r1 == 0) goto L54
            androidx.datastore.preferences.protobuf.n0 r1 = androidx.datastore.preferences.protobuf.g0.f30666c
            androidx.datastore.preferences.protobuf.q r2 = androidx.datastore.preferences.protobuf.r.f30750a
            androidx.datastore.preferences.protobuf.Q r11 = r11.b()
            androidx.datastore.preferences.protobuf.V r3 = new androidx.datastore.preferences.protobuf.V
            r3.<init>(r1, r2, r11)
            goto Lcf
        L54:
            androidx.datastore.preferences.protobuf.l0<?, ?> r1 = androidx.datastore.preferences.protobuf.g0.f30665b
            androidx.datastore.preferences.protobuf.p<?> r2 = androidx.datastore.preferences.protobuf.r.f30751b
            if (r2 == 0) goto L65
            androidx.datastore.preferences.protobuf.Q r11 = r11.b()
            androidx.datastore.preferences.protobuf.V r3 = new androidx.datastore.preferences.protobuf.V
            r3.<init>(r1, r2, r11)
            goto Lcf
        L65:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r3)
            throw r11
        L6b:
            boolean r1 = r1.isAssignableFrom(r12)
            r2 = 1
            r4 = 0
            if (r1 == 0) goto L9f
            androidx.datastore.preferences.protobuf.X r6 = androidx.datastore.preferences.protobuf.Y.f30645b
            androidx.datastore.preferences.protobuf.F r7 = androidx.datastore.preferences.protobuf.G.f30608b
            androidx.datastore.preferences.protobuf.n0 r8 = androidx.datastore.preferences.protobuf.g0.f30666c
            int[] r1 = androidx.datastore.preferences.protobuf.I.b.f30613a
            androidx.datastore.preferences.protobuf.b0 r3 = r11.c()
            int r3 = r3.ordinal()
            r1 = r1[r3]
            if (r1 == r2) goto L8b
            androidx.datastore.preferences.protobuf.q r1 = androidx.datastore.preferences.protobuf.r.f30750a
            r9 = r1
            goto L8c
        L8b:
            r9 = r4
        L8c:
            androidx.datastore.preferences.protobuf.M r10 = androidx.datastore.preferences.protobuf.N.f30622b
            int[] r1 = androidx.datastore.preferences.protobuf.U.f30624p
            boolean r1 = r11 instanceof androidx.datastore.preferences.protobuf.e0
            if (r1 == 0) goto L9c
            r5 = r11
            androidx.datastore.preferences.protobuf.e0 r5 = (androidx.datastore.preferences.protobuf.e0) r5
            androidx.datastore.preferences.protobuf.U r3 = androidx.datastore.preferences.protobuf.U.y(r5, r6, r7, r8, r9, r10)
            goto Lcf
        L9c:
            androidx.datastore.preferences.protobuf.j0 r11 = (androidx.datastore.preferences.protobuf.j0) r11
            throw r4
        L9f:
            androidx.datastore.preferences.protobuf.W r6 = androidx.datastore.preferences.protobuf.Y.f30644a
            androidx.datastore.preferences.protobuf.E r7 = androidx.datastore.preferences.protobuf.G.f30607a
            androidx.datastore.preferences.protobuf.l0<?, ?> r8 = androidx.datastore.preferences.protobuf.g0.f30665b
            int[] r1 = androidx.datastore.preferences.protobuf.I.b.f30613a
            androidx.datastore.preferences.protobuf.b0 r5 = r11.c()
            int r5 = r5.ordinal()
            r1 = r1[r5]
            if (r1 == r2) goto Lbf
            androidx.datastore.preferences.protobuf.p<?> r1 = androidx.datastore.preferences.protobuf.r.f30751b
            if (r1 == 0) goto Lb9
            r9 = r1
            goto Lc0
        Lb9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r3)
            throw r11
        Lbf:
            r9 = r4
        Lc0:
            androidx.datastore.preferences.protobuf.L r10 = androidx.datastore.preferences.protobuf.N.f30621a
            int[] r1 = androidx.datastore.preferences.protobuf.U.f30624p
            boolean r1 = r11 instanceof androidx.datastore.preferences.protobuf.e0
            if (r1 == 0) goto Ld9
            r5 = r11
            androidx.datastore.preferences.protobuf.e0 r5 = (androidx.datastore.preferences.protobuf.e0) r5
            androidx.datastore.preferences.protobuf.U r3 = androidx.datastore.preferences.protobuf.U.y(r5, r6, r7, r8, r9, r10)
        Lcf:
            java.lang.Object r11 = r0.putIfAbsent(r12, r3)
            androidx.datastore.preferences.protobuf.f0 r11 = (androidx.datastore.preferences.protobuf.f0) r11
            if (r11 == 0) goto Ld8
            return r11
        Ld8:
            return r3
        Ld9:
            androidx.datastore.preferences.protobuf.j0 r11 = (androidx.datastore.preferences.protobuf.j0) r11
            throw r4
        Ldc:
            return r1
    }
}
