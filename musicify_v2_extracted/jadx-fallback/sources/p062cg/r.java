package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends p040bg.f<p187ig.G> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.H, p187ig.G> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p062cg.r f37299b;

        public a(p062cg.r r1) {
                r0 = this;
                r0.f37299b = r1
                java.lang.Class<ig.H> r1 = p187ig.H.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.G a(com.google.crypto.tink.shaded.protobuf.P r3) throws java.security.GeneralSecurityException {
                r2 = this;
                ig.H r3 = (p187ig.H) r3
                ig.G$b r0 = p187ig.G.u()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.G r1 = (p187ig.G) r1
                p187ig.G.r(r1, r3)
                cg.r r2 = r2.f37299b
                r2.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r0.f55534b
                ig.G r2 = (p187ig.G) r2
                p187ig.G.q(r2)
                com.google.crypto.tink.shaded.protobuf.w r2 = r0.f()
                ig.G r2 = (p187ig.G) r2
                return r2
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.H r0 = p187ig.H.s(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final /* bridge */ /* synthetic */ void c(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
                r0 = this;
                ig.H r1 = (p187ig.H) r1
                return
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.H, p187ig.G> c() {
            r1 = this;
            cg.r$a r0 = new cg.r$a
            r0.<init>(r1)
            return r0
    }

    @Override // p040bg.f
    public final ig.y.c d() {
            r0 = this;
            ig.y$c r0 = ig.y.c.REMOTE
            return r0
    }

    @Override // p040bg.f
    public final com.google.crypto.tink.shaded.protobuf.P e(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
            ig.G r0 = p187ig.G.v(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
            r0 = this;
            ig.G r1 = (p187ig.G) r1
            int r0 = r1.t()
            p208jg.s.c(r0)
            return
    }
}
