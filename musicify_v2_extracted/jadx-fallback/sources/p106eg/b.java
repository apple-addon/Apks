package p106eg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p040bg.f<p187ig.p> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.q, p187ig.p> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p106eg.b f57331b;

        public a(p106eg.b r1) {
                r0 = this;
                r0.f57331b = r1
                java.lang.Class<ig.q> r1 = p187ig.q.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.p a(com.google.crypto.tink.shaded.protobuf.P r4) throws java.security.GeneralSecurityException {
                r3 = this;
                ig.q r4 = (p187ig.q) r4
                ig.p$b r0 = p187ig.p.u()
                int r4 = r4.r()
                byte[] r4 = p208jg.r.a(r4)
                int r1 = r4.length
                r2 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r4, r2, r1)
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.p r1 = (p187ig.p) r1
                p187ig.p.r(r1, r4)
                eg.b r3 = r3.f57331b
                r3.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r0.f55534b
                ig.p r3 = (p187ig.p) r3
                p187ig.p.q(r3)
                com.google.crypto.tink.shaded.protobuf.w r3 = r0.f()
                ig.p r3 = (p187ig.p) r3
                return r3
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.q r0 = p187ig.q.t(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r3) throws java.security.GeneralSecurityException {
                r2 = this;
                ig.q r3 = (p187ig.q) r3
                int r2 = r3.r()
                r0 = 64
                if (r2 != r0) goto Lb
                return
            Lb:
                java.security.InvalidAlgorithmParameterException r2 = new java.security.InvalidAlgorithmParameterException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "invalid key size: "
                r0.<init>(r1)
                int r3 = r3.r()
                r0.append(r3)
                java.lang.String r3 = ". Valid keys must have 64 bytes."
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                throw r2
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.AesSivKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.q, p187ig.p> c() {
            r1 = this;
            eg.b$a r0 = new eg.b$a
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
            ig.p r0 = p187ig.p.v(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r3) throws java.security.GeneralSecurityException {
            r2 = this;
            ig.p r3 = (p187ig.p) r3
            int r2 = r3.t()
            p208jg.s.c(r2)
            com.google.crypto.tink.shaded.protobuf.h r2 = r3.s()
            int r2 = r2.size()
            r0 = 64
            if (r2 != r0) goto L16
            return
        L16:
            java.security.InvalidKeyException r2 = new java.security.InvalidKeyException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid key size: "
            r0.<init>(r1)
            com.google.crypto.tink.shaded.protobuf.h r3 = r3.s()
            int r3 = r3.size()
            r0.append(r3)
            java.lang.String r3 = ". Valid keys must have 64 bytes."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }
}
