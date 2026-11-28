package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements bg.p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p040bg.f f36143a;

    public n(p040bg.f r1) {
            r0 = this;
            r0.<init>()
            r0.f36143a = r1
            return
    }

    @Override // bg.p.a
    public final java.lang.Class<?> a() {
            r0 = this;
            bg.f r0 = r0.f36143a
            java.lang.Class r0 = r0.getClass()
            return r0
    }

    @Override // bg.p.a
    public final java.util.Set<java.lang.Class<?>> b() {
            r0 = this;
            bg.f r0 = r0.f36143a
            java.util.Map<java.lang.Class<?>, bg.f$b<?, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P>> r0 = r0.f36128b
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // bg.p.a
    public final p040bg.d c(java.lang.Class r2) throws java.security.GeneralSecurityException {
            r1 = this;
            bg.d r0 = new bg.d     // Catch: java.lang.IllegalArgumentException -> L8
            bg.f r1 = r1.f36143a     // Catch: java.lang.IllegalArgumentException -> L8
            r0.<init>(r1, r2)     // Catch: java.lang.IllegalArgumentException -> L8
            return r0
        L8:
            r1 = move-exception
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException
            java.lang.String r0 = "Primitive type not supported"
            r2.<init>(r0, r1)
            throw r2
    }

    @Override // bg.p.a
    public final p040bg.d d() {
            r2 = this;
            bg.d r0 = new bg.d
            bg.f r2 = r2.f36143a
            java.lang.Class<?> r1 = r2.f36129c
            r0.<init>(r2, r1)
            return r0
    }
}
