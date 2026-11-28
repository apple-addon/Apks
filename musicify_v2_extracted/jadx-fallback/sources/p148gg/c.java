package p148gg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p040bg.f<p187ig.v> {

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends bg.f.b<p040bg.k, p187ig.v> {
        @Override // bg.f.b
        public final java.lang.Object a(com.google.crypto.tink.shaded.protobuf.P r4) throws java.security.GeneralSecurityException {
                r3 = this;
                ig.v r4 = (p187ig.v) r4
                ig.x r3 = r4.v()
                ig.u r3 = r3.q()
                com.google.crypto.tink.shaded.protobuf.h r0 = r4.u()
                byte[] r0 = r0.y()
                javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec
                java.lang.String r2 = "HMAC"
                r1.<init>(r0, r2)
                ig.x r4 = r4.v()
                int r4 = r4.r()
                int[] r0 = p148gg.c.C0696c.f58849a
                int r3 = r3.ordinal()
                r3 = r0[r3]
                r0 = 1
                if (r3 == r0) goto L54
                r0 = 2
                if (r3 == r0) goto L47
                r0 = 3
                if (r3 != r0) goto L3f
                jg.q r3 = new jg.q
                jg.p r0 = new jg.p
                java.lang.String r2 = "HMACSHA512"
                r0.<init>(r2, r1)
                r3.<init>(r0, r4)
                return r3
            L3f:
                java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
                java.lang.String r4 = "unknown hash"
                r3.<init>(r4)
                throw r3
            L47:
                jg.q r3 = new jg.q
                jg.p r0 = new jg.p
                java.lang.String r2 = "HMACSHA256"
                r0.<init>(r2, r1)
                r3.<init>(r0, r4)
                return r3
            L54:
                jg.q r3 = new jg.q
                jg.p r0 = new jg.p
                java.lang.String r2 = "HMACSHA1"
                r0.<init>(r2, r1)
                r3.<init>(r0, r4)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends bg.f.a<p187ig.w, p187ig.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p148gg.c f58848b;

        public b(p148gg.c r1) {
                r0 = this;
                r0.f58848b = r1
                java.lang.Class<ig.w> r1 = p187ig.w.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.v a(com.google.crypto.tink.shaded.protobuf.P r3) throws java.security.GeneralSecurityException {
                r2 = this;
                ig.w r3 = (p187ig.w) r3
                ig.v$b r0 = p187ig.v.x()
                gg.c r2 = r2.f58848b
                r2.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r0.f55534b
                ig.v r2 = (p187ig.v) r2
                p187ig.v.q(r2)
                ig.x r2 = r3.r()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.v r1 = (p187ig.v) r1
                p187ig.v.r(r1, r2)
                int r2 = r3.q()
                byte[] r2 = p208jg.r.a(r2)
                int r3 = r2.length
                r1 = 0
                com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r2, r1, r3)
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r0.f55534b
                ig.v r3 = (p187ig.v) r3
                p187ig.v.s(r3, r2)
                com.google.crypto.tink.shaded.protobuf.w r2 = r0.f()
                ig.v r2 = (p187ig.v) r2
                return r2
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.w r0 = p187ig.w.s(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r2) throws java.security.GeneralSecurityException {
                r1 = this;
                ig.w r2 = (p187ig.w) r2
                int r1 = r2.q()
                r0 = 16
                if (r1 < r0) goto L12
                ig.x r1 = r2.r()
                p148gg.c.g(r1)
                return
            L12:
                java.security.GeneralSecurityException r1 = new java.security.GeneralSecurityException
                java.lang.String r2 = "key too short"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: gg.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0696c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58849a = null;

        static {
                ig.u[] r0 = p187ig.u.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p148gg.c.C0696c.f58849a = r0
                ig.u r1 = p187ig.u.SHA1     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p148gg.c.C0696c.f58849a     // Catch: java.lang.NoSuchFieldError -> L1d
                ig.u r1 = p187ig.u.SHA256     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p148gg.c.C0696c.f58849a     // Catch: java.lang.NoSuchFieldError -> L28
                ig.u r1 = p187ig.u.SHA512     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    public static void g(p187ig.x r3) throws java.security.GeneralSecurityException {
            int r0 = r3.r()
            r1 = 10
            if (r0 < r1) goto L54
            int[] r0 = p148gg.c.C0696c.f58849a
            ig.u r1 = r3.q()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            java.lang.String r2 = "tag size too big"
            if (r0 == r1) goto L45
            r1 = 2
            if (r0 == r1) goto L36
            r1 = 3
            if (r0 != r1) goto L2e
            int r3 = r3.r()
            r0 = 64
            if (r3 > r0) goto L28
            goto L4d
        L28:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            r3.<init>(r2)
            throw r3
        L2e:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            java.lang.String r0 = "unknown hash type"
            r3.<init>(r0)
            throw r3
        L36:
            int r3 = r3.r()
            r0 = 32
            if (r3 > r0) goto L3f
            goto L4d
        L3f:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            r3.<init>(r2)
            throw r3
        L45:
            int r3 = r3.r()
            r0 = 20
            if (r3 > r0) goto L4e
        L4d:
            return
        L4e:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            r3.<init>(r2)
            throw r3
        L54:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            java.lang.String r0 = "tag size too small"
            r3.<init>(r0)
            throw r3
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.HmacKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.w, p187ig.v> c() {
            r1 = this;
            gg.c$b r0 = new gg.c$b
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
            ig.v r0 = p187ig.v.y(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r2) throws java.security.GeneralSecurityException {
            r1 = this;
            ig.v r2 = (p187ig.v) r2
            int r1 = r2.w()
            p208jg.s.c(r1)
            com.google.crypto.tink.shaded.protobuf.h r1 = r2.u()
            int r1 = r1.size()
            r0 = 16
            if (r1 < r0) goto L1d
            ig.x r1 = r2.v()
            g(r1)
            return
        L1d:
            java.security.GeneralSecurityException r1 = new java.security.GeneralSecurityException
            java.lang.String r2 = "key too short"
            r1.<init>(r2)
            throw r1
    }
}
