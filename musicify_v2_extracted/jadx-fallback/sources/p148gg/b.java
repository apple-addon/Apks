package p148gg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p040bg.f<p187ig.C5066a> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.C5067b, p187ig.C5066a> {
        @Override // bg.f.a
        public final p187ig.C5066a a(com.google.crypto.tink.shaded.protobuf.P r4) throws java.security.GeneralSecurityException {
                r3 = this;
                ig.b r4 = (p187ig.C5067b) r4
                ig.a$b r3 = p187ig.C5066a.w()
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r3.f55534b
                ig.a r0 = (p187ig.C5066a) r0
                p187ig.C5066a.q(r0)
                int r0 = r4.p()
                byte[] r0 = p208jg.r.a(r0)
                int r1 = r0.length
                r2 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r0, r2, r1)
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r3.f55534b
                ig.a r1 = (p187ig.C5066a) r1
                p187ig.C5066a.r(r1, r0)
                ig.c r4 = r4.q()
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r3.f55534b
                ig.a r0 = (p187ig.C5066a) r0
                p187ig.C5066a.s(r0, r4)
                com.google.crypto.tink.shaded.protobuf.w r3 = r3.f()
                ig.a r3 = (p187ig.C5066a) r3
                return r3
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.b r0 = p187ig.C5067b.r(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
                r0 = this;
                ig.b r1 = (p187ig.C5067b) r1
                ig.c r0 = r1.q()
                p148gg.b.g(r0)
                int r0 = r1.p()
                r1 = 32
                if (r0 != r1) goto L12
                return
            L12:
                java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
                java.lang.String r1 = "AesCmacKey size wrong, must be 32 bytes"
                r0.<init>(r1)
                throw r0
        }
    }

    public static void g(p187ig.C5068c r2) throws java.security.GeneralSecurityException {
            int r0 = r2.q()
            r1 = 10
            if (r0 < r1) goto L19
            int r2 = r2.q()
            r0 = 16
            if (r2 > r0) goto L11
            return
        L11:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException
            java.lang.String r0 = "tag size too long"
            r2.<init>(r0)
            throw r2
        L19:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException
            java.lang.String r0 = "tag size too short"
            r2.<init>(r0)
            throw r2
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.AesCmacKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.C5067b, p187ig.C5066a> c() {
            r1 = this;
            gg.b$a r1 = new gg.b$a
            java.lang.Class<ig.b> r0 = p187ig.C5067b.class
            r1.<init>(r0)
            return r1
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
            ig.a r0 = p187ig.C5066a.x(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r2) throws java.security.GeneralSecurityException {
            r1 = this;
            ig.a r2 = (p187ig.C5066a) r2
            int r1 = r2.v()
            p208jg.s.c(r1)
            com.google.crypto.tink.shaded.protobuf.h r1 = r2.t()
            int r1 = r1.size()
            r0 = 32
            if (r1 != r0) goto L1d
            ig.c r1 = r2.u()
            g(r1)
            return
        L1d:
            java.security.GeneralSecurityException r1 = new java.security.GeneralSecurityException
            java.lang.String r2 = "AesCmacKey size wrong, must be 32 bytes"
            r1.<init>(r2)
            throw r1
    }
}
