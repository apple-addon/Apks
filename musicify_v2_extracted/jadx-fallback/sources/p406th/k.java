package p406th;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T, R> implements p406th.g<T, R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p406th.c f76296a;

    public k(p406th.c r1) {
            r0 = this;
            r0.<init>()
            r0.f76296a = r1
            return
    }

    @Override // p406th.g
    public final R a(T r2) throws p406th.i {
            r1 = this;
            java.lang.String r0 = "Encode argument cannot be null."
            E1.M.n(r2, r0)
            th.c r1 = r1.f76296a     // Catch: java.lang.Exception -> Lc p406th.i -> L25
            java.lang.Object r1 = r1.a(r2)     // Catch: java.lang.Exception -> Lc p406th.i -> L25
            return r1
        Lc:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to encode input: "
            r2.<init>(r0)
            java.lang.String r0 = r1.getMessage()
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            th.i r0 = new th.i
            r0.<init>(r2, r1)
            throw r0
        L25:
            r1 = move-exception
            throw r1
    }
}
