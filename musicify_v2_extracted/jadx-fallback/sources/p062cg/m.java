package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends p040bg.f<p187ig.r> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.s, p187ig.r> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p062cg.m f37294b;

        public a(p062cg.m r1) {
                r0 = this;
                r0.f37294b = r1
                java.lang.Class<ig.s> r1 = p187ig.s.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.r a(com.google.crypto.tink.shaded.protobuf.P r3) throws java.security.GeneralSecurityException {
                r2 = this;
                ig.s r3 = (p187ig.s) r3
                ig.r$b r3 = p187ig.r.u()
                cg.m r2 = r2.f37294b
                r2.getClass()
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r3.f55534b
                ig.r r2 = (p187ig.r) r2
                p187ig.r.q(r2)
                r2 = 32
                byte[] r2 = p208jg.r.a(r2)
                int r0 = r2.length
                r1 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r2, r1, r0)
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r3.f55534b
                ig.r r0 = (p187ig.r) r0
                p187ig.r.r(r0, r2)
                com.google.crypto.tink.shaded.protobuf.w r2 = r3.f()
                ig.r r2 = (p187ig.r) r2
                return r2
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.s r0 = p187ig.s.p(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final /* bridge */ /* synthetic */ void c(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
                r0 = this;
                ig.s r1 = (p187ig.s) r1
                return
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.s, p187ig.r> c() {
            r1 = this;
            cg.m$a r0 = new cg.m$a
            r0.<init>(r1)
            return r0
    }

    @Override // p040bg.f
    public final ig.y.c d() {
            r0 = this;
            ig.y$c r0 = ig.y.c.SYMMETRIC
            return r0
    }

    @Override // p040bg.f
    public final com.google.crypto.tink.shaded.protobuf.P e(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
            ig.r r0 = p187ig.r.v(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
            r0 = this;
            ig.r r1 = (p187ig.r) r1
            int r0 = r1.t()
            p208jg.s.c(r0)
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.s()
            int r0 = r0.size()
            r1 = 32
            if (r0 != r1) goto L16
            return
        L16:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "invalid ChaCha20Poly1305Key: incorrect key length"
            r0.<init>(r1)
            throw r0
    }
}
