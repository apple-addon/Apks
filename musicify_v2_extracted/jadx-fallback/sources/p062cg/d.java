package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p040bg.f<p187ig.C5069d> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends bg.f.a<p187ig.C5070e, p187ig.C5069d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p062cg.d f37290b;

        public a(p062cg.d r1) {
                r0 = this;
                r0.f37290b = r1
                java.lang.Class<ig.e> r1 = p187ig.C5070e.class
                r0.<init>(r1)
                return
        }

        @Override // bg.f.a
        public final p187ig.C5069d a(com.google.crypto.tink.shaded.protobuf.P r12) throws java.security.GeneralSecurityException {
                r11 = this;
                r0 = 0
                r1 = 1
                ig.e r12 = (p187ig.C5070e) r12
                cg.e r2 = new cg.e
                java.lang.Class<jg.n> r3 = p208jg.n.class
                r2.<init>(r3)
                bg.f$b[] r3 = new bg.f.b[r1]
                r3[r0] = r2
                java.util.HashMap r2 = new java.util.HashMap
                r2.<init>()
                int r4 = r3.length
                r5 = r0
            L16:
                java.lang.String r6 = "KeyTypeManager constructed with duplicate factories for primitive "
                if (r5 >= r4) goto L3a
                r7 = r3[r5]
                java.lang.Class<PrimitiveT> r8 = r7.f36131a
                boolean r8 = r2.containsKey(r8)
                java.lang.Class<PrimitiveT> r9 = r7.f36131a
                if (r8 != 0) goto L2b
                r2.put(r9, r7)
                int r5 = r5 + r1
                goto L16
            L2b:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>(r6)
                java.lang.String r12 = H.C1151a.d(r9, r12)
                r11.<init>(r12)
                throw r11
            L3a:
                int r4 = r3.length
                if (r4 <= 0) goto L41
                r3 = r3[r0]
                java.lang.Class<PrimitiveT> r3 = r3.f36131a
            L41:
                java.util.Collections.unmodifiableMap(r2)
                ig.g r2 = r12.p()
                ig.f$b r3 = p187ig.C5071f.x()
                ig.h r4 = r2.r()
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r5 = r3.f55534b
                ig.f r5 = (p187ig.C5071f) r5
                p187ig.C5071f.r(r5, r4)
                int r2 = r2.q()
                byte[] r2 = p208jg.r.a(r2)
                int r4 = r2.length
                com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r2, r0, r4)
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r3.f55534b
                ig.f r4 = (p187ig.C5071f) r4
                p187ig.C5071f.s(r4, r2)
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r3.f55534b
                ig.f r2 = (p187ig.C5071f) r2
                p187ig.C5071f.q(r2)
                com.google.crypto.tink.shaded.protobuf.w r2 = r3.f()
                ig.f r2 = (p187ig.C5071f) r2
                gg.c$a r3 = new gg.c$a
                java.lang.Class<bg.k> r4 = p040bg.k.class
                r3.<init>(r4)
                bg.f$b[] r4 = new bg.f.b[r1]
                r4[r0] = r3
                java.util.HashMap r3 = new java.util.HashMap
                r3.<init>()
                int r5 = r4.length
                r7 = r0
            L93:
                if (r7 >= r5) goto Lb5
                r8 = r4[r7]
                java.lang.Class<PrimitiveT> r9 = r8.f36131a
                boolean r9 = r3.containsKey(r9)
                java.lang.Class<PrimitiveT> r10 = r8.f36131a
                if (r9 != 0) goto La6
                r3.put(r10, r8)
                int r7 = r7 + r1
                goto L93
            La6:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>(r6)
                java.lang.String r12 = H.C1151a.d(r10, r12)
                r11.<init>(r12)
                throw r11
            Lb5:
                int r1 = r4.length
                if (r1 <= 0) goto Lbc
                r1 = r4[r0]
                java.lang.Class<PrimitiveT> r1 = r1.f36131a
            Lbc:
                java.util.Collections.unmodifiableMap(r3)
                ig.w r12 = r12.q()
                ig.v$b r1 = p187ig.v.x()
                r1.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r1.f55534b
                ig.v r3 = (p187ig.v) r3
                p187ig.v.q(r3)
                ig.x r3 = r12.r()
                r1.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r1.f55534b
                ig.v r4 = (p187ig.v) r4
                p187ig.v.r(r4, r3)
                int r12 = r12.q()
                byte[] r12 = p208jg.r.a(r12)
                int r3 = r12.length
                com.google.crypto.tink.shaded.protobuf.h$f r12 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r12, r0, r3)
                r1.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r1.f55534b
                ig.v r0 = (p187ig.v) r0
                p187ig.v.s(r0, r12)
                com.google.crypto.tink.shaded.protobuf.w r12 = r1.f()
                ig.v r12 = (p187ig.v) r12
                ig.d$b r0 = p187ig.C5069d.w()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.d r1 = (p187ig.C5069d) r1
                p187ig.C5069d.r(r1, r2)
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                ig.d r1 = (p187ig.C5069d) r1
                p187ig.C5069d.s(r1, r12)
                cg.d r11 = r11.f37290b
                r11.getClass()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r11 = r0.f55534b
                ig.d r11 = (p187ig.C5069d) r11
                p187ig.C5069d.q(r11)
                com.google.crypto.tink.shaded.protobuf.w r11 = r0.f()
                ig.d r11 = (p187ig.C5069d) r11
                return r11
        }

        @Override // bg.f.a
        public final com.google.crypto.tink.shaded.protobuf.P b(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
                ig.e r0 = p187ig.C5070e.r(r1, r0)
                return r0
        }

        @Override // bg.f.a
        public final void c(com.google.crypto.tink.shaded.protobuf.P r11) throws java.security.GeneralSecurityException {
                r10 = this;
                r10 = 0
                r0 = 1
                ig.e r11 = (p187ig.C5070e) r11
                cg.e r1 = new cg.e
                java.lang.Class<jg.n> r2 = p208jg.n.class
                r1.<init>(r2)
                bg.f$b[] r2 = new bg.f.b[r0]
                r2[r10] = r1
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                int r3 = r2.length
                r4 = r10
            L16:
                java.lang.String r5 = "KeyTypeManager constructed with duplicate factories for primitive "
                if (r4 >= r3) goto L3a
                r6 = r2[r4]
                java.lang.Class<PrimitiveT> r7 = r6.f36131a
                boolean r7 = r1.containsKey(r7)
                java.lang.Class<PrimitiveT> r8 = r6.f36131a
                if (r7 != 0) goto L2b
                r1.put(r8, r6)
                int r4 = r4 + r0
                goto L16
            L2b:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>(r5)
                java.lang.String r11 = H.C1151a.d(r8, r11)
                r10.<init>(r11)
                throw r10
            L3a:
                int r3 = r2.length
                if (r3 <= 0) goto L41
                r2 = r2[r10]
                java.lang.Class<PrimitiveT> r2 = r2.f36131a
            L41:
                java.util.Collections.unmodifiableMap(r1)
                ig.g r1 = r11.p()
                int r2 = r1.q()
                p208jg.s.a(r2)
                ig.h r1 = r1.r()
                int r2 = r1.q()
                r3 = 12
                if (r2 < r3) goto Lc6
                int r1 = r1.q()
                r2 = 16
                if (r1 > r2) goto Lc6
                gg.c$a r1 = new gg.c$a
                java.lang.Class<bg.k> r3 = p040bg.k.class
                r1.<init>(r3)
                bg.f$b[] r3 = new bg.f.b[r0]
                r3[r10] = r1
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                int r4 = r3.length
                r6 = r10
            L75:
                if (r6 >= r4) goto L97
                r7 = r3[r6]
                java.lang.Class<PrimitiveT> r8 = r7.f36131a
                boolean r8 = r1.containsKey(r8)
                java.lang.Class<PrimitiveT> r9 = r7.f36131a
                if (r8 != 0) goto L88
                r1.put(r9, r7)
                int r6 = r6 + r0
                goto L75
            L88:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>(r5)
                java.lang.String r11 = H.C1151a.d(r9, r11)
                r10.<init>(r11)
                throw r10
            L97:
                int r0 = r3.length
                if (r0 <= 0) goto L9e
                r10 = r3[r10]
                java.lang.Class<PrimitiveT> r10 = r10.f36131a
            L9e:
                java.util.Collections.unmodifiableMap(r1)
                ig.w r10 = r11.q()
                int r0 = r10.q()
                if (r0 < r2) goto Lbe
                ig.x r10 = r10.r()
                p148gg.c.g(r10)
                ig.g r10 = r11.p()
                int r10 = r10.q()
                p208jg.s.a(r10)
                return
            Lbe:
                java.security.GeneralSecurityException r10 = new java.security.GeneralSecurityException
                java.lang.String r11 = "key too short"
                r10.<init>(r11)
                throw r10
            Lc6:
                java.security.GeneralSecurityException r10 = new java.security.GeneralSecurityException
                java.lang.String r11 = "invalid IV size"
                r10.<init>(r11)
                throw r10
        }
    }

    @Override // p040bg.f
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"
            return r0
    }

    @Override // p040bg.f
    public final bg.f.a<p187ig.C5070e, p187ig.C5069d> c() {
            r1 = this;
            cg.d$a r0 = new cg.d$a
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
            ig.d r0 = p187ig.C5069d.x(r1, r0)
            return r0
    }

    @Override // p040bg.f
    public final void f(com.google.crypto.tink.shaded.protobuf.P r9) throws java.security.GeneralSecurityException {
            r8 = this;
            r8 = 0
            r0 = 1
            ig.d r9 = (p187ig.C5069d) r9
            int r1 = r9.v()
            p208jg.s.c(r1)
            cg.e r1 = new cg.e
            java.lang.Class<jg.n> r2 = p208jg.n.class
            r1.<init>(r2)
            bg.f$b[] r2 = new bg.f.b[r0]
            r2[r8] = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r3 = r8
        L1c:
            java.lang.String r4 = "KeyTypeManager constructed with duplicate factories for primitive "
            if (r3 >= r0) goto L40
            r5 = r2[r3]
            java.lang.Class<PrimitiveT> r6 = r5.f36131a
            boolean r6 = r1.containsKey(r6)
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            if (r6 != 0) goto L31
            r1.put(r7, r5)
            int r3 = r3 + r0
            goto L1c
        L31:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            java.lang.String r9 = H.C1151a.d(r7, r9)
            r8.<init>(r9)
            throw r8
        L40:
            r2 = r2[r8]
            java.lang.Class<PrimitiveT> r2 = r2.f36131a
            java.util.Collections.unmodifiableMap(r1)
            ig.f r1 = r9.t()
            int r2 = r1.w()
            p208jg.s.c(r2)
            com.google.crypto.tink.shaded.protobuf.h r2 = r1.u()
            int r2 = r2.size()
            p208jg.s.a(r2)
            ig.h r1 = r1.v()
            int r2 = r1.q()
            r3 = 12
            if (r2 < r3) goto Lcb
            int r1 = r1.q()
            r2 = 16
            if (r1 > r2) goto Lcb
            gg.c$a r1 = new gg.c$a
            java.lang.Class<bg.k> r3 = p040bg.k.class
            r1.<init>(r3)
            bg.f$b[] r0 = new bg.f.b[r0]
            r0[r8] = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r3 = r0[r8]
            java.lang.Class<PrimitiveT> r5 = r3.f36131a
            boolean r5 = r1.containsKey(r5)
            java.lang.Class<PrimitiveT> r6 = r3.f36131a
            if (r5 != 0) goto Lbc
            r1.put(r6, r3)
            r8 = r0[r8]
            java.lang.Class<PrimitiveT> r8 = r8.f36131a
            java.util.Collections.unmodifiableMap(r1)
            ig.v r8 = r9.u()
            int r9 = r8.w()
            p208jg.s.c(r9)
            com.google.crypto.tink.shaded.protobuf.h r9 = r8.u()
            int r9 = r9.size()
            if (r9 < r2) goto Lb4
            ig.x r8 = r8.v()
            p148gg.c.g(r8)
            return
        Lb4:
            java.security.GeneralSecurityException r8 = new java.security.GeneralSecurityException
            java.lang.String r9 = "key too short"
            r8.<init>(r9)
            throw r8
        Lbc:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            java.lang.String r9 = H.C1151a.d(r6, r9)
            r8.<init>(r9)
            throw r8
        Lcb:
            java.security.GeneralSecurityException r8 = new java.security.GeneralSecurityException
            java.lang.String r9 = "invalid IV size"
            r8.<init>(r9)
            throw r8
    }
}
