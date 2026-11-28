package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(24)
@org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
public final class w extends Ak.InterfaceC0954h.a {

    /* JADX INFO: compiled from: MusicApp */
    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static final class a<T> implements Ak.InterfaceC0954h<jk.F, java.util.Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ak.InterfaceC0954h<jk.F, T> f708a;

        public a(Ak.InterfaceC0954h<jk.F, T> r1) {
                r0 = this;
                r0.<init>()
                r0.f708a = r1
                return
        }

        @Override // Ak.InterfaceC0954h
        public final java.lang.Object convert(jk.F r1) throws java.io.IOException {
                r0 = this;
                jk.F r1 = (jk.F) r1
                Ak.h<jk.F, T> r0 = r0.f708a
                java.lang.Object r0 = r0.convert(r1)
                java.util.Optional r0 = java.util.Optional.ofNullable(r0)
                return r0
        }
    }

    @Override // Ak.InterfaceC0954h.a
    public final Ak.InterfaceC0954h<jk.F, ?> b(java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3, Ak.G r4) {
            r1 = this;
            java.lang.Class r1 = Ak.K.e(r2)
            java.lang.Class<java.util.Optional> r0 = java.util.Optional.class
            if (r1 == r0) goto La
            r1 = 0
            return r1
        La:
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r1 = 0
            java.lang.reflect.Type r1 = Ak.K.d(r1, r2)
            Ak.h r1 = r4.c(r1, r3)
            Ak.w$a r2 = new Ak.w$a
            r2.<init>(r1)
            return r2
    }
}
