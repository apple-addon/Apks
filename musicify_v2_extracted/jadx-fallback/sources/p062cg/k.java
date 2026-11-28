package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p040bg.f<p187ig.n> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.o, p187ig.n> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p062cg.k f37293b;

        public a(p062cg.k r1) {
                r0 = this;
                r0.f37293b = r1
                java.lang.Class<ig.o> r1 = p187ig.o.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.n a(com.google.crypto.tink.shaded.protobuf.P r4) throws java.security.GeneralSecurityException {
                r3 = this;
                ig.o r4 = (p187ig.o) r4
                ig.n$b r0 = p187ig.n.u()
                int r4 = r4.p()
                byte[] r4 = p208jg.r.a(r4)
                int r1 = r4.length
                r2 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r4, r2, r1)
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.n r1 = (p187ig.n) r1
                p187ig.n.r(r1, r4)
                cg.k r3 = r3.f37293b
                r3.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r0.f55534b
                ig.n r3 = (p187ig.n) r3
                p187ig.n.q(r3)
                com.google.crypto.tink.shaded.protobuf.w r3 = r0.f()
                ig.n r3 = (p187ig.n) r3
                return r3
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.o r0 = p187ig.o.q(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
                r0 = this;
                ig.o r1 = (p187ig.o) r1
                int r0 = r1.p()
                p208jg.s.a(r0)
                return
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.AesGcmSivKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.o, p187ig.n> c() {
            r1 = this;
            cg.k$a r0 = new cg.k$a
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
            ig.n r0 = p187ig.n.v(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
            r0 = this;
            ig.n r1 = (p187ig.n) r1
            int r0 = r1.t()
            p208jg.s.c(r0)
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.s()
            int r0 = r0.size()
            p208jg.s.a(r0)
            return
    }
}
