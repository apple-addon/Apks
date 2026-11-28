package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.logging.Logger f36144a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap f36145b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap f36146c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap f36147d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap f36148e = null;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        java.lang.Class<?> a();

        java.util.Set<java.lang.Class<?>> b();

        p040bg.d c(java.lang.Class r1) throws java.security.GeneralSecurityException;

        p040bg.d d();
    }

    static {
            java.lang.Class<bg.p> r0 = p040bg.p.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            p040bg.p.f36144a = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            p040bg.p.f36145b = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            p040bg.p.f36146c = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            p040bg.p.f36147d = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            p040bg.p.f36148e = r0
            return
    }

    public p() {
            r0 = this;
            r0.<init>()
            return
    }

    public static synchronized void a(java.lang.String r6, java.lang.Class<?> r7, boolean r8) throws java.security.GeneralSecurityException {
            java.lang.String r0 = "New keys are already disallowed for key type "
            java.lang.String r1 = "typeUrl ("
            java.lang.String r2 = "Attempted overwrite of a registered key manager for key type "
            java.lang.Class<bg.p> r3 = p040bg.p.class
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap r4 = p040bg.p.f36145b     // Catch: java.lang.Throwable -> L46
            boolean r5 = r4.containsKey(r6)     // Catch: java.lang.Throwable -> L46
            if (r5 != 0) goto L13
            monitor-exit(r3)
            return
        L13:
            java.lang.Object r4 = r4.get(r6)     // Catch: java.lang.Throwable -> L46
            bg.p$a r4 = (bg.p.a) r4     // Catch: java.lang.Throwable -> L46
            java.lang.Class r5 = r4.a()     // Catch: java.lang.Throwable -> L46
            boolean r5 = r5.equals(r7)     // Catch: java.lang.Throwable -> L46
            if (r5 == 0) goto L4a
            if (r8 == 0) goto L48
            java.util.concurrent.ConcurrentHashMap r7 = p040bg.p.f36147d     // Catch: java.lang.Throwable -> L46
            java.lang.Object r7 = r7.get(r6)     // Catch: java.lang.Throwable -> L46
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L46
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L46
            if (r7 == 0) goto L34
            goto L48
        L34:
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L46
            r8.append(r6)     // Catch: java.lang.Throwable -> L46
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L46
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L46
            throw r7     // Catch: java.lang.Throwable -> L46
        L46:
            r6 = move-exception
            goto L89
        L48:
            monitor-exit(r3)
            return
        L4a:
            java.util.logging.Logger r8 = p040bg.p.f36144a     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L46
            r0.append(r6)     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L46
            r8.warning(r0)     // Catch: java.lang.Throwable -> L46
            java.security.GeneralSecurityException r8 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L46
            java.lang.Class r0 = r4.a()     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L46
            java.lang.String r7 = r7.getName()     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L46
            r2.append(r6)     // Catch: java.lang.Throwable -> L46
            java.lang.String r6 = ") is already registered with "
            r2.append(r6)     // Catch: java.lang.Throwable -> L46
            r2.append(r0)     // Catch: java.lang.Throwable -> L46
            java.lang.String r6 = ", cannot be re-registered with "
            r2.append(r6)     // Catch: java.lang.Throwable -> L46
            r2.append(r7)     // Catch: java.lang.Throwable -> L46
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L46
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L46
            throw r8     // Catch: java.lang.Throwable -> L46
        L89:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            throw r6
    }

    public static synchronized bg.p.a b(java.lang.String r4) throws java.security.GeneralSecurityException {
            java.lang.String r0 = "No key manager found for key type "
            java.lang.Class<bg.p> r1 = p040bg.p.class
            monitor-enter(r1)
            java.util.concurrent.ConcurrentHashMap r2 = p040bg.p.f36145b     // Catch: java.lang.Throwable -> L15
            boolean r3 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L17
            java.lang.Object r4 = r2.get(r4)     // Catch: java.lang.Throwable -> L15
            bg.p$a r4 = (bg.p.a) r4     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)
            return r4
        L15:
            r4 = move-exception
            goto L29
        L17:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L15
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L15
            r3.append(r4)     // Catch: java.lang.Throwable -> L15
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Throwable -> L15
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L15
            throw r2     // Catch: java.lang.Throwable -> L15
        L29:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r4
    }

    public static java.lang.Object c(java.lang.String r2, byte[] r3) throws java.security.GeneralSecurityException {
            com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            int r0 = r3.length
            r1 = 0
            com.google.crypto.tink.shaded.protobuf.h$f r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r3, r1, r0)
            java.lang.Class<bg.a> r0 = p040bg.a.class
            java.lang.Object r2 = d(r2, r3, r0)
            return r2
    }

    public static <P> P d(java.lang.String r3, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r4, java.lang.Class<P> r5) throws java.security.GeneralSecurityException {
            bg.p$a r3 = b(r3)
            java.util.Set r0 = r3.b()
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L45
            bg.d r3 = r3.c(r5)
            bg.f<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> r5 = r3.f36122a
            com.google.crypto.tink.shaded.protobuf.P r4 = r5.e(r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            java.lang.Class<PrimitiveT> r3 = r3.f36123b     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            boolean r0 = r0.equals(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            if (r0 != 0) goto L2a
            r5.f(r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            java.lang.Object r3 = r5.b(r4, r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            return r3
        L2a:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            java.lang.String r4 = "Cannot create a primitive for Void"
            r3.<init>(r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
            throw r3     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L32
        L32:
            r3 = move-exception
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.Class<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> r5 = r5.f36127a
            java.lang.String r5 = r5.getName()
            java.lang.String r0 = "Failures parsing proto of type "
            java.lang.String r5 = r0.concat(r5)
            r4.<init>(r5, r3)
            throw r4
        L45:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Primitive type "
            r0.<init>(r1)
            java.lang.String r5 = r5.getName()
            r0.append(r5)
            java.lang.String r5 = " not supported by key manager of type "
            r0.append(r5)
            java.lang.Class r5 = r3.a()
            r0.append(r5)
            java.lang.String r5 = ", supported primitives: "
            r0.append(r5)
            java.util.Set r3 = r3.b()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.Iterator r3 = r3.iterator()
            r1 = 1
        L74:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L90
            java.lang.Object r2 = r3.next()
            java.lang.Class r2 = (java.lang.Class) r2
            if (r1 != 0) goto L87
            java.lang.String r1 = ", "
            r5.append(r1)
        L87:
            java.lang.String r1 = r2.getCanonicalName()
            r5.append(r1)
            r1 = 0
            goto L74
        L90:
            java.lang.String r3 = r5.toString()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
    }

    public static synchronized p187ig.y e(p187ig.A r5) throws java.security.GeneralSecurityException {
            java.lang.String r0 = "newKey-operation not permitted for key type "
            java.lang.Class<bg.p> r1 = p040bg.p.class
            monitor-enter(r1)
            java.lang.String r2 = r5.v()     // Catch: java.lang.Throwable -> L2d
            bg.p$a r2 = b(r2)     // Catch: java.lang.Throwable -> L2d
            bg.d r2 = r2.d()     // Catch: java.lang.Throwable -> L2d
            java.util.concurrent.ConcurrentHashMap r3 = p040bg.p.f36147d     // Catch: java.lang.Throwable -> L2d
            java.lang.String r4 = r5.v()     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L2d
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L2d
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2f
            com.google.crypto.tink.shaded.protobuf.h r5 = r5.w()     // Catch: java.lang.Throwable -> L2d
            ig.y r5 = r2.a(r5)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r1)
            return r5
        L2d:
            r5 = move-exception
            goto L45
        L2f:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L2d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r5 = r5.v()     // Catch: java.lang.Throwable -> L2d
            r3.append(r5)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L2d
            throw r2     // Catch: java.lang.Throwable -> L2d
        L45:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2d
            throw r5
    }

    public static synchronized <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> void f(p040bg.f<KeyProtoT> r4, boolean r5) throws java.security.GeneralSecurityException {
            java.lang.Class<bg.p> r0 = p040bg.p.class
            monitor-enter(r0)
            java.lang.String r1 = r4.a()     // Catch: java.lang.Throwable -> L29
            java.lang.Class r2 = r4.getClass()     // Catch: java.lang.Throwable -> L29
            a(r1, r2, r5)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.ConcurrentHashMap r2 = p040bg.p.f36145b     // Catch: java.lang.Throwable -> L29
            boolean r3 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> L29
            if (r3 != 0) goto L2b
            bg.n r3 = new bg.n     // Catch: java.lang.Throwable -> L29
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L29
            r2.put(r1, r3)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.ConcurrentHashMap r4 = p040bg.p.f36146c     // Catch: java.lang.Throwable -> L29
            bg.o r2 = new bg.o     // Catch: java.lang.Throwable -> L29
            r2.<init>()     // Catch: java.lang.Throwable -> L29
            r4.put(r1, r2)     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r4 = move-exception
            goto L36
        L2b:
            java.util.concurrent.ConcurrentHashMap r4 = p040bg.p.f36147d     // Catch: java.lang.Throwable -> L29
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L29
            r4.put(r1, r5)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            return
        L36:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            throw r4
    }

    public static synchronized <B, P> void g(p040bg.m<B, P> r8) throws java.security.GeneralSecurityException {
            java.lang.String r0 = "SetWrapper for primitive ("
            java.lang.String r1 = "Attempted overwrite of a registered SetWrapper for type "
            java.lang.Class<bg.p> r2 = p040bg.p.class
            monitor-enter(r2)
            java.lang.Class r3 = r8.c()     // Catch: java.lang.Throwable -> L6f
            java.util.concurrent.ConcurrentHashMap r4 = p040bg.p.f36148e     // Catch: java.lang.Throwable -> L6f
            boolean r5 = r4.containsKey(r3)     // Catch: java.lang.Throwable -> L6f
            if (r5 == 0) goto L71
            java.lang.Object r5 = r4.get(r3)     // Catch: java.lang.Throwable -> L6f
            bg.m r5 = (p040bg.m) r5     // Catch: java.lang.Throwable -> L6f
            java.lang.Class r6 = r8.getClass()     // Catch: java.lang.Throwable -> L6f
            java.lang.Class r7 = r5.getClass()     // Catch: java.lang.Throwable -> L6f
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L6f
            if (r6 == 0) goto L28
            goto L71
        L28:
            java.util.logging.Logger r4 = p040bg.p.f36144a     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L6f
            r6.append(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L6f
            r4.warning(r1)     // Catch: java.lang.Throwable -> L6f
            java.security.GeneralSecurityException r1 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L6f
            java.lang.Class r4 = r5.getClass()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L6f
            java.lang.Class r8 = r8.getClass()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r8 = r8.getName()     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            r5.append(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = ") is already registered to be "
            r5.append(r0)     // Catch: java.lang.Throwable -> L6f
            r5.append(r4)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = ", cannot be re-registered with "
            r5.append(r0)     // Catch: java.lang.Throwable -> L6f
            r5.append(r8)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r8 = r5.toString()     // Catch: java.lang.Throwable -> L6f
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L6f
            throw r1     // Catch: java.lang.Throwable -> L6f
        L6f:
            r8 = move-exception
            goto L76
        L71:
            r4.put(r3, r8)     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r2)
            return
        L76:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6f
            throw r8
    }
}
