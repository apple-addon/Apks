package p127fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f58143b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p040bg.h f58144a;

    /* JADX INFO: renamed from: fg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0685a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p127fg.d f58145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p127fg.e f58146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f58147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p127fg.b f58148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p040bg.e f58149e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p040bg.h f58150f;

        public C0685a() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f58145a = r0
                r1.f58146b = r0
                r1.f58147c = r0
                r1.f58148d = r0
                r1.f58149e = r0
                return
        }

        public final synchronized p127fg.a a() throws java.security.GeneralSecurityException, java.io.IOException {
                r1 = this;
                monitor-enter(r1)
                java.lang.String r0 = r1.f58147c     // Catch: java.lang.Throwable -> Lc
                if (r0 == 0) goto Le
                fg.b r0 = r1.c()     // Catch: java.lang.Throwable -> Lc
                r1.f58148d = r0     // Catch: java.lang.Throwable -> Lc
                goto Le
            Lc:
                r0 = move-exception
                goto L1b
            Le:
                bg.h r0 = r1.b()     // Catch: java.lang.Throwable -> Lc
                r1.f58150f = r0     // Catch: java.lang.Throwable -> Lc
                fg.a r0 = new fg.a     // Catch: java.lang.Throwable -> Lc
                r0.<init>(r1)     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r1)
                return r0
            L1b:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
                throw r0
        }

        public final p040bg.h b() throws java.security.GeneralSecurityException, java.io.IOException {
                r6 = this;
                fg.b r0 = r6.f58148d     // Catch: java.io.FileNotFoundException -> L4e
                if (r0 == 0) goto L1f
                fg.d r1 = r6.f58145a     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                bg.g r0 = p040bg.g.b(r1, r0)     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                bg.h r1 = new bg.h     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                ig.C r0 = r0.f36132a     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                com.google.crypto.tink.shaded.protobuf.w$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                java.lang.Object r2 = r0.i(r2)     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                com.google.crypto.tink.shaded.protobuf.w$a r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a) r2     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                r2.i(r0)     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                ig.C$b r2 = (ig.C.b) r2     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L1f java.io.FileNotFoundException -> L4e
                return r1
            L1f:
                fg.d r0 = r6.f58145a     // Catch: java.io.FileNotFoundException -> L4e
                byte[] r0 = r0.a()     // Catch: java.io.FileNotFoundException -> L4e
                com.google.crypto.tink.shaded.protobuf.o r1 = com.google.crypto.tink.shaded.protobuf.C4864o.a()     // Catch: java.io.FileNotFoundException -> L4e
                ig.C r0 = p187ig.C.x(r0, r1)     // Catch: java.io.FileNotFoundException -> L4e
                int r1 = r0.t()     // Catch: java.io.FileNotFoundException -> L4e
                if (r1 <= 0) goto L46
                bg.h r1 = new bg.h     // Catch: java.io.FileNotFoundException -> L4e
                com.google.crypto.tink.shaded.protobuf.w$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.io.FileNotFoundException -> L4e
                java.lang.Object r2 = r0.i(r2)     // Catch: java.io.FileNotFoundException -> L4e
                com.google.crypto.tink.shaded.protobuf.w$a r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a) r2     // Catch: java.io.FileNotFoundException -> L4e
                r2.i(r0)     // Catch: java.io.FileNotFoundException -> L4e
                ig.C$b r2 = (ig.C.b) r2     // Catch: java.io.FileNotFoundException -> L4e
                r1.<init>(r2)     // Catch: java.io.FileNotFoundException -> L4e
                return r1
            L46:
                java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException     // Catch: java.io.FileNotFoundException -> L4e
                java.lang.String r1 = "empty keyset"
                r0.<init>(r1)     // Catch: java.io.FileNotFoundException -> L4e
                throw r0     // Catch: java.io.FileNotFoundException -> L4e
            L4e:
                bg.e r0 = r6.f58149e
                if (r0 == 0) goto L1a7
                bg.h r0 = new bg.h
                ig.C$b r1 = p187ig.C.w()
                r0.<init>(r1)
                bg.e r2 = r6.f58149e
                monitor-enter(r0)
                ig.A r2 = r2.f36124a     // Catch: java.lang.Throwable -> L1a5
                monitor-enter(r0)     // Catch: java.lang.Throwable -> L1a5
                ig.C$c r2 = r0.c(r2)     // Catch: java.lang.Throwable -> L1a0
                r1.h()     // Catch: java.lang.Throwable -> L1a0
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r1.f55534b     // Catch: java.lang.Throwable -> L1a0
                ig.C r1 = (p187ig.C) r1     // Catch: java.lang.Throwable -> L1a0
                p187ig.C.r(r1, r2)     // Catch: java.lang.Throwable -> L1a0
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a5
                monitor-exit(r0)
                bg.g r1 = r0.a()
                ig.C r1 = r1.f36132a
                ig.D r1 = p040bg.q.a(r1)
                ig.D$c r1 = r1.s()
                int r1 = r1.u()
                monitor-enter(r0)
                r2 = 0
                r3 = r2
            L86:
                ig.C$b r4 = r0.f36133a     // Catch: java.lang.Throwable -> L16a
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r4.f55534b     // Catch: java.lang.Throwable -> L16a
                ig.C r4 = (p187ig.C) r4     // Catch: java.lang.Throwable -> L16a
                int r4 = r4.t()     // Catch: java.lang.Throwable -> L16a
                if (r3 >= r4) goto L187
                ig.C$b r4 = r0.f36133a     // Catch: java.lang.Throwable -> L16a
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r4.f55534b     // Catch: java.lang.Throwable -> L16a
                ig.C r4 = (p187ig.C) r4     // Catch: java.lang.Throwable -> L16a
                ig.C$c r4 = r4.s(r3)     // Catch: java.lang.Throwable -> L16a
                int r5 = r4.v()     // Catch: java.lang.Throwable -> L16a
                if (r5 != r1) goto L183
                ig.z r3 = r4.x()     // Catch: java.lang.Throwable -> L16a
                ig.z r4 = p187ig.z.ENABLED     // Catch: java.lang.Throwable -> L16a
                boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L16a
                if (r3 == 0) goto L16c
                ig.C$b r3 = r0.f36133a     // Catch: java.lang.Throwable -> L16a
                r3.h()     // Catch: java.lang.Throwable -> L16a
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r3.f55534b     // Catch: java.lang.Throwable -> L16a
                ig.C r3 = (p187ig.C) r3     // Catch: java.lang.Throwable -> L16a
                p187ig.C.q(r3, r1)     // Catch: java.lang.Throwable -> L16a
                monitor-exit(r0)
                fg.b r1 = r6.f58148d
                if (r1 == 0) goto L140
                bg.g r1 = r0.a()
                fg.e r3 = r6.f58146b
                fg.b r6 = r6.f58148d
                ig.C r1 = r1.f36132a
                byte[] r4 = r1.toByteArray()
                byte[] r5 = new byte[r2]
                byte[] r4 = r6.a(r4, r5)
                byte[] r5 = new byte[r2]     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                byte[] r6 = r6.b(r4, r5)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                com.google.crypto.tink.shaded.protobuf.o r5 = com.google.crypto.tink.shaded.protobuf.C4864o.a()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                ig.C r6 = p187ig.C.x(r6, r5)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                boolean r6 = r6.equals(r1)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                if (r6 == 0) goto L130
                ig.t$b r6 = p187ig.t.t()
                int r5 = r4.length
                com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r4, r2, r5)
                r6.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r6.f55534b
                ig.t r4 = (p187ig.t) r4
                p187ig.t.q(r4, r2)
                ig.D r1 = p040bg.q.a(r1)
                r6.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r6.f55534b
                ig.t r2 = (p187ig.t) r2
                p187ig.t.r(r2, r1)
                com.google.crypto.tink.shaded.protobuf.w r6 = r6.f()
                ig.t r6 = (p187ig.t) r6
                r3.getClass()
                byte[] r6 = r6.toByteArray()
                java.lang.String r6 = J2.a.f(r6)
                android.content.SharedPreferences$Editor r1 = r3.f58155a
                java.lang.String r2 = r3.f58156b
                android.content.SharedPreferences$Editor r6 = r1.putString(r2, r6)
                boolean r6 = r6.commit()
                if (r6 == 0) goto L128
                goto L161
            L128:
                java.io.IOException r6 = new java.io.IOException
                java.lang.String r0 = "Failed to write to SharedPreferences"
                r6.<init>(r0)
                throw r6
            L130:
                java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                java.lang.String r0 = "cannot encrypt keyset"
                r6.<init>(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
                throw r6     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L138
            L138:
                java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
                java.lang.String r0 = "invalid keyset, corrupted key material"
                r6.<init>(r0)
                throw r6
            L140:
                bg.g r1 = r0.a()
                fg.e r6 = r6.f58146b
                ig.C r1 = r1.f36132a
                r6.getClass()
                byte[] r1 = r1.toByteArray()
                java.lang.String r1 = J2.a.f(r1)
                android.content.SharedPreferences$Editor r2 = r6.f58155a
                java.lang.String r6 = r6.f58156b
                android.content.SharedPreferences$Editor r6 = r2.putString(r6, r1)
                boolean r6 = r6.commit()
                if (r6 == 0) goto L162
            L161:
                return r0
            L162:
                java.io.IOException r6 = new java.io.IOException
                java.lang.String r0 = "Failed to write to SharedPreferences"
                r6.<init>(r0)
                throw r6
            L16a:
                r6 = move-exception
                goto L19e
            L16c:
                java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L16a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L16a
                r2.<init>()     // Catch: java.lang.Throwable -> L16a
                java.lang.String r3 = "cannot set key as primary because it's not enabled: "
                r2.append(r3)     // Catch: java.lang.Throwable -> L16a
                r2.append(r1)     // Catch: java.lang.Throwable -> L16a
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L16a
                r6.<init>(r1)     // Catch: java.lang.Throwable -> L16a
                throw r6     // Catch: java.lang.Throwable -> L16a
            L183:
                int r3 = r3 + 1
                goto L86
            L187:
                java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L16a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L16a
                r2.<init>()     // Catch: java.lang.Throwable -> L16a
                java.lang.String r3 = "key not found: "
                r2.append(r3)     // Catch: java.lang.Throwable -> L16a
                r2.append(r1)     // Catch: java.lang.Throwable -> L16a
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L16a
                r6.<init>(r1)     // Catch: java.lang.Throwable -> L16a
                throw r6     // Catch: java.lang.Throwable -> L16a
            L19e:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L16a
                throw r6
            L1a0:
                r6 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a0
                throw r6     // Catch: java.lang.Throwable -> L1a5
            L1a3:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a5
                throw r6
            L1a5:
                r6 = move-exception
                goto L1a3
            L1a7:
                java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
                java.lang.String r0 = "cannot read or generate keyset"
                r6.<init>(r0)
                throw r6
        }

        public final p127fg.b c() throws java.security.GeneralSecurityException {
                r4 = this;
                fg.c r0 = new fg.c
                r0.<init>()
                java.lang.String r1 = r4.f58147c
                boolean r1 = r0.d(r1)
                r2 = 0
                if (r1 != 0) goto L15
                java.lang.String r3 = r4.f58147c     // Catch: java.lang.Throwable -> L14
                p127fg.c.c(r3)     // Catch: java.lang.Throwable -> L14
                goto L15
            L14:
                return r2
            L15:
                java.lang.String r3 = r4.f58147c     // Catch: java.lang.Throwable -> L1c
                fg.b r4 = r0.b(r3)     // Catch: java.lang.Throwable -> L1c
                return r4
            L1c:
                r0 = move-exception
                if (r1 != 0) goto L20
                return r2
            L20:
                java.security.KeyStoreException r1 = new java.security.KeyStoreException
                java.lang.String r4 = r4.f58147c
                java.lang.String r2 = "the master key "
                java.lang.String r3 = " exists but is unusable"
                java.lang.String r4 = F9.j.c(r2, r4, r3)
                r1.<init>(r4, r0)
                throw r1
        }

        public final void d(android.content.Context r2, java.lang.String r3) throws java.io.IOException {
                r1 = this;
                if (r2 == 0) goto L11
                fg.d r0 = new fg.d
                r0.<init>(r2, r3)
                r1.f58145a = r0
                fg.e r0 = new fg.e
                r0.<init>(r2, r3)
                r1.f58146b = r0
                return
            L11:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "need an Android context"
                r1.<init>(r2)
                throw r1
        }
    }

    public a(p127fg.a.C0685a r2) throws java.security.GeneralSecurityException, java.io.IOException {
            r1 = this;
            r1.<init>()
            fg.e r0 = r2.f58146b
            bg.h r2 = r2.f58150f
            r1.f58144a = r2
            return
    }
}
