package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p040bg.f<p187ig.C5077l> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.m, p187ig.C5077l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p062cg.i f37292b;

        public a(p062cg.i r1) {
                r0 = this;
                r0.f37292b = r1
                java.lang.Class<ig.m> r1 = p187ig.m.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.C5077l a(com.google.crypto.tink.shaded.protobuf.P r4) throws java.security.GeneralSecurityException {
                r3 = this;
                ig.m r4 = (p187ig.m) r4
                ig.l$b r0 = p187ig.C5077l.u()
                int r4 = r4.r()
                byte[] r4 = p208jg.r.a(r4)
                int r1 = r4.length
                r2 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r4, r2, r1)
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.l r1 = (p187ig.C5077l) r1
                p187ig.C5077l.r(r1, r4)
                cg.i r3 = r3.f37292b
                r3.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r0.f55534b
                ig.l r3 = (p187ig.C5077l) r3
                p187ig.C5077l.q(r3)
                com.google.crypto.tink.shaded.protobuf.w r3 = r0.f()
                ig.l r3 = (p187ig.C5077l) r3
                return r3
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.m r0 = p187ig.m.t(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
                r0 = this;
                ig.m r1 = (p187ig.m) r1
                int r0 = r1.r()
                p208jg.s.a(r0)
                return
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.AesGcmKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.m, p187ig.C5077l> c() {
            r1 = this;
            cg.i$a r0 = new cg.i$a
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
            ig.l r0 = p187ig.C5077l.v(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r1) throws java.security.GeneralSecurityException {
            r0 = this;
            ig.l r1 = (p187ig.C5077l) r1
            int r0 = r1.t()
            p208jg.s.c(r0)
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.s()
            int r0 = r0.size()
            p208jg.s.a(r0)
            return
    }
}
