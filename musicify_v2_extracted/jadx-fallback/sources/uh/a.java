package uh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements p406th.n<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p303od.p f76972b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.p f76973a;

    static {
            od.p r0 = new od.p
            r0.<init>()
            uh.a.f76972b = r0
            return
    }

    public a() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "ObjectMapper cannot be null."
            od.p r1 = uh.a.f76972b
            E1.M.n(r1, r0)
            r2.f76973a = r1
            return
    }

    public final byte[] a(T r5) throws com.fasterxml.jackson.core.i {
            r4 = this;
            od.p r4 = r4.f76973a
            r4.getClass()
            nd.c r0 = new nd.c
            od.o r1 = r4.f67383a
            nd.a r2 = r1.a()
            r0.<init>(r2)
            r2 = 0
            com.fasterxml.jackson.core.c r3 = com.fasterxml.jackson.core.c.UTF8     // Catch: java.io.IOException -> L31 com.fasterxml.jackson.core.i -> L4c
            kd.b r1 = r1.b(r0, r3)     // Catch: java.io.IOException -> L31 com.fasterxml.jackson.core.i -> L4c
            r4.a(r1, r5)     // Catch: java.io.IOException -> L31 com.fasterxml.jackson.core.i -> L4c
            byte[] r4 = r0.c()
            r0.reset()
            nd.a r5 = r0.f65864a
            if (r5 == 0) goto L30
            byte[] r1 = r0.f65867d
            if (r1 == 0) goto L30
            byte[][] r5 = r5.f65858a
            r3 = 2
            r5[r3] = r1
            r0.f65867d = r2
        L30:
            return r4
        L31:
            r4 = move-exception
            od.i r5 = new od.i
            java.lang.Class r0 = r4.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.String r4 = Bd.g.f(r4)
            java.lang.String r1 = "Unexpected IOException (of type "
            java.lang.String r3 = "): "
            java.lang.String r4 = J4.C1480w1.d(r1, r0, r3, r4)
            r5.<init>(r2, r4)
            throw r5
        L4c:
            r4 = move-exception
            throw r4
    }

    @Override // p406th.n
    public final byte[] serialize(T r2) throws p406th.m {
            r1 = this;
            java.lang.String r0 = "Object to serialize cannot be null."
            E1.M.n(r2, r0)
            byte[] r1 = r1.a(r2)     // Catch: com.fasterxml.jackson.core.i -> La
            return r1
        La:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to serialize object: "
            r2.<init>(r0)
            java.lang.String r0 = r1.getMessage()
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            th.m r0 = new th.m
            r0.<init>(r2, r1)
            throw r0
    }
}
