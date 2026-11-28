package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p040bg.f<p187ig.C5074i> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.C5075j, p187ig.C5074i> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p062cg.g f37291b;

        public a(p062cg.g r1) {
                r0 = this;
                r0.f37291b = r1
                java.lang.Class<ig.j> r1 = p187ig.C5075j.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.C5074i a(com.google.crypto.tink.shaded.protobuf.P r5) throws java.security.GeneralSecurityException {
                r4 = this;
                ig.j r5 = (p187ig.C5075j) r5
                ig.i$b r0 = p187ig.C5074i.w()
                int r1 = r5.p()
                byte[] r1 = p208jg.r.a(r1)
                int r2 = r1.length
                r3 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r1, r3, r2)
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r0.f55534b
                ig.i r2 = (p187ig.C5074i) r2
                p187ig.C5074i.s(r2, r1)
                ig.k r5 = r5.q()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.i r1 = (p187ig.C5074i) r1
                p187ig.C5074i.r(r1, r5)
                cg.g r4 = r4.f37291b
                r4.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r0.f55534b
                ig.i r4 = (p187ig.C5074i) r4
                p187ig.C5074i.q(r4)
                com.google.crypto.tink.shaded.protobuf.w r4 = r0.f()
                ig.i r4 = (p187ig.C5074i) r4
                return r4
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.j r0 = p187ig.C5075j.r(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r2) throws java.security.GeneralSecurityException {
                r1 = this;
                ig.j r2 = (p187ig.C5075j) r2
                int r1 = r2.p()
                p208jg.s.a(r1)
                ig.k r1 = r2.q()
                int r1 = r1.q()
                r0 = 12
                if (r1 == r0) goto L2a
                ig.k r1 = r2.q()
                int r1 = r1.q()
                r2 = 16
                if (r1 != r2) goto L22
                goto L2a
            L22:
                java.security.GeneralSecurityException r1 = new java.security.GeneralSecurityException
                java.lang.String r2 = "invalid IV size; acceptable values have 12 or 16 bytes"
                r1.<init>(r2)
                throw r1
            L2a:
                return
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.AesEaxKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.C5075j, p187ig.C5074i> c() {
            r1 = this;
            cg.g$a r0 = new cg.g$a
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
            ig.i r0 = p187ig.C5074i.x(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r2) throws java.security.GeneralSecurityException {
            r1 = this;
            ig.i r2 = (p187ig.C5074i) r2
            int r1 = r2.v()
            p208jg.s.c(r1)
            com.google.crypto.tink.shaded.protobuf.h r1 = r2.t()
            int r1 = r1.size()
            p208jg.s.a(r1)
            ig.k r1 = r2.u()
            int r1 = r1.q()
            r0 = 12
            if (r1 == r0) goto L35
            ig.k r1 = r2.u()
            int r1 = r1.q()
            r2 = 16
            if (r1 != r2) goto L2d
            goto L35
        L2d:
            java.security.GeneralSecurityException r1 = new java.security.GeneralSecurityException
            java.lang.String r2 = "invalid IV size; acceptable values have 12 or 16 bytes"
            r1.<init>(r2)
            throw r1
        L35:
            return
    }
}
