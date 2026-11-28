package p275n5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.content.SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences f65724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f65725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p040bg.a f65726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p040bg.c f65727d;

    /* JADX INFO: renamed from: n5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0775a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65728a = null;

        static {
                n5.a$c[] r0 = n5.a.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p275n5.a.C0775a.f65728a = r0
                n5.a$c r1 = n5.a.c.STRING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p275n5.a.C0775a.f65728a     // Catch: java.lang.NoSuchFieldError -> L1d
                n5.a$c r1 = n5.a.c.INT     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p275n5.a.C0775a.f65728a     // Catch: java.lang.NoSuchFieldError -> L28
                n5.a$c r1 = n5.a.c.LONG     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = p275n5.a.C0775a.f65728a     // Catch: java.lang.NoSuchFieldError -> L33
                n5.a$c r1 = n5.a.c.FLOAT     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = p275n5.a.C0775a.f65728a     // Catch: java.lang.NoSuchFieldError -> L3e
                n5.a$c r1 = n5.a.c.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = p275n5.a.C0775a.f65728a     // Catch: java.lang.NoSuchFieldError -> L49
                n5.a$c r1 = n5.a.c.STRING_SET     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.content.SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p275n5.a f65729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.SharedPreferences.Editor f65730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.CopyOnWriteArrayList f65731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicBoolean f65732d;

        public b(p275n5.a r3, android.content.SharedPreferences.Editor r4) {
                r2 = this;
                r2.<init>()
                java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
                r1 = 0
                r0.<init>(r1)
                r2.f65732d = r0
                r2.f65729a = r3
                r2.f65730b = r4
                java.util.concurrent.CopyOnWriteArrayList r3 = new java.util.concurrent.CopyOnWriteArrayList
                r3.<init>()
                r2.f65731c = r3
                return
        }

        public final void a() {
                r4 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r4.f65732d
                r1 = 0
                boolean r0 = r0.getAndSet(r1)
                if (r0 == 0) goto L3d
                n5.a r0 = r4.f65729a
                java.util.Map r1 = r0.getAll()
                java.util.HashMap r1 = (java.util.HashMap) r1
                java.util.Set r1 = r1.keySet()
                java.util.Iterator r1 = r1.iterator()
            L19:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L3d
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                java.util.concurrent.CopyOnWriteArrayList r3 = r4.f65731c
                boolean r3 = r3.contains(r2)
                if (r3 != 0) goto L19
                boolean r3 = p275n5.a.c(r2)
                if (r3 != 0) goto L19
                java.lang.String r2 = r0.a(r2)
                android.content.SharedPreferences$Editor r3 = r4.f65730b
                r3.remove(r2)
                goto L19
            L3d:
                return
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
                r1 = this;
                r1.a()
                android.content.SharedPreferences$Editor r0 = r1.f65730b
                r0.apply()
                r1.b()
                java.util.concurrent.CopyOnWriteArrayList r1 = r1.f65731c
                r1.clear()
                return
        }

        public final void b() {
                r5 = this;
                n5.a r0 = r5.f65729a
                java.util.ArrayList r1 = r0.f65725b
                java.util.Iterator r1 = r1.iterator()
            L8:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L2a
                java.lang.Object r2 = r1.next()
                android.content.SharedPreferences$OnSharedPreferenceChangeListener r2 = (android.content.SharedPreferences.OnSharedPreferenceChangeListener) r2
                java.util.concurrent.CopyOnWriteArrayList r3 = r5.f65731c
                java.util.Iterator r3 = r3.iterator()
            L1a:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L8
                java.lang.Object r4 = r3.next()
                java.lang.String r4 = (java.lang.String) r4
                r2.onSharedPreferenceChanged(r0, r4)
                goto L1a
            L2a:
                return
        }

        public final void c(java.lang.String r4, byte[] r5) {
                r3 = this;
                n5.a r0 = r3.f65729a
                r0.getClass()
                boolean r1 = p275n5.a.c(r4)
                if (r1 != 0) goto L63
                java.util.concurrent.CopyOnWriteArrayList r1 = r3.f65731c
                r1.add(r4)
                if (r4 != 0) goto L14
                java.lang.String r4 = "__NULL__"
            L14:
                java.lang.String r4 = r0.a(r4)     // Catch: java.security.GeneralSecurityException -> L42
                java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.security.GeneralSecurityException -> L42
                byte[] r1 = r4.getBytes(r1)     // Catch: java.security.GeneralSecurityException -> L42
                bg.a r0 = r0.f65726c     // Catch: java.security.GeneralSecurityException -> L42
                byte[] r5 = r0.a(r5, r1)     // Catch: java.security.GeneralSecurityException -> L42
                android.util.Pair r0 = new android.util.Pair     // Catch: java.security.GeneralSecurityException -> L42
                java.lang.String r1 = new java.lang.String     // Catch: java.security.GeneralSecurityException -> L42 java.io.UnsupportedEncodingException -> L44
                byte[] r5 = p208jg.e.b(r5)     // Catch: java.security.GeneralSecurityException -> L42 java.io.UnsupportedEncodingException -> L44
                java.lang.String r2 = "US-ASCII"
                r1.<init>(r5, r2)     // Catch: java.security.GeneralSecurityException -> L42 java.io.UnsupportedEncodingException -> L44
                r0.<init>(r4, r1)     // Catch: java.security.GeneralSecurityException -> L42
                android.content.SharedPreferences$Editor r3 = r3.f65730b     // Catch: java.security.GeneralSecurityException -> L42
                java.lang.Object r4 = r0.first     // Catch: java.security.GeneralSecurityException -> L42
                java.lang.String r4 = (java.lang.String) r4     // Catch: java.security.GeneralSecurityException -> L42
                java.lang.Object r5 = r0.second     // Catch: java.security.GeneralSecurityException -> L42
                java.lang.String r5 = (java.lang.String) r5     // Catch: java.security.GeneralSecurityException -> L42
                r3.putString(r4, r5)     // Catch: java.security.GeneralSecurityException -> L42
                return
            L42:
                r3 = move-exception
                goto L4b
            L44:
                r3 = move-exception
                java.lang.AssertionError r4 = new java.lang.AssertionError     // Catch: java.security.GeneralSecurityException -> L42
                r4.<init>(r3)     // Catch: java.security.GeneralSecurityException -> L42
                throw r4     // Catch: java.security.GeneralSecurityException -> L42
            L4b:
                java.lang.SecurityException r4 = new java.lang.SecurityException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "Could not encrypt data: "
                r5.<init>(r0)
                java.lang.String r0 = r3.getMessage()
                r5.append(r0)
                java.lang.String r5 = r5.toString()
                r4.<init>(r5, r3)
                throw r4
            L63:
                java.lang.SecurityException r3 = new java.lang.SecurityException
                java.lang.String r5 = " is a reserved key for the encryption keyset."
                java.lang.String r4 = A.c.d(r4, r5)
                r3.<init>(r4)
                throw r3
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor clear() {
                r2 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r2.f65732d
                r1 = 1
                r0.set(r1)
                return r2
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
                r2 = this;
                java.util.concurrent.CopyOnWriteArrayList r0 = r2.f65731c
                r2.a()
                android.content.SharedPreferences$Editor r1 = r2.f65730b     // Catch: java.lang.Throwable -> L12
                boolean r1 = r1.commit()     // Catch: java.lang.Throwable -> L12
                r2.b()
                r0.clear()
                return r1
            L12:
                r1 = move-exception
                r2.b()
                r0.clear()
                throw r1
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor putBoolean(java.lang.String r3, boolean r4) {
                r2 = this;
                r0 = 5
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                n5.a$c r1 = n5.a.c.BOOLEAN
                int r1 = r1.getId()
                r0.putInt(r1)
                r0.put(r4)
                byte[] r4 = r0.array()
                r2.c(r3, r4)
                return r2
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor putFloat(java.lang.String r3, float r4) {
                r2 = this;
                r0 = 8
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                n5.a$c r1 = n5.a.c.FLOAT
                int r1 = r1.getId()
                r0.putInt(r1)
                r0.putFloat(r4)
                byte[] r4 = r0.array()
                r2.c(r3, r4)
                return r2
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor putInt(java.lang.String r3, int r4) {
                r2 = this;
                r0 = 8
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                n5.a$c r1 = n5.a.c.INT
                int r1 = r1.getId()
                r0.putInt(r1)
                r0.putInt(r4)
                byte[] r4 = r0.array()
                r2.c(r3, r4)
                return r2
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor putLong(java.lang.String r3, long r4) {
                r2 = this;
                r0 = 12
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                n5.a$c r1 = n5.a.c.LONG
                int r1 = r1.getId()
                r0.putInt(r1)
                r0.putLong(r4)
                byte[] r4 = r0.array()
                r2.c(r3, r4)
                return r2
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor putString(java.lang.String r4, java.lang.String r5) {
                r3 = this;
                if (r5 != 0) goto L4
                java.lang.String r5 = "__NULL__"
            L4:
                java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
                byte[] r5 = r5.getBytes(r0)
                int r0 = r5.length
                int r1 = r0 + 8
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
                n5.a$c r2 = n5.a.c.STRING
                int r2 = r2.getId()
                r1.putInt(r2)
                r1.putInt(r0)
                r1.put(r5)
                byte[] r5 = r1.array()
                r3.c(r4, r5)
                return r3
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor putStringSet(java.lang.String r5, java.util.Set<java.lang.String> r6) {
                r4 = this;
                if (r6 != 0) goto Lc
                android.util.ArraySet r6 = new android.util.ArraySet
                r6.<init>()
                java.lang.String r0 = "__NULL__"
                r6.add(r0)
            Lc:
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r6.size()
                r0.<init>(r1)
                int r1 = r6.size()
                int r1 = r1 * 4
                java.util.Iterator r6 = r6.iterator()
            L1f:
                boolean r2 = r6.hasNext()
                if (r2 == 0) goto L37
                java.lang.Object r2 = r6.next()
                java.lang.String r2 = (java.lang.String) r2
                java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
                byte[] r2 = r2.getBytes(r3)
                r0.add(r2)
                int r2 = r2.length
                int r1 = r1 + r2
                goto L1f
            L37:
                int r1 = r1 + 4
                java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r1)
                n5.a$c r1 = n5.a.c.STRING_SET
                int r1 = r1.getId()
                r6.putInt(r1)
                java.util.Iterator r0 = r0.iterator()
            L4a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L5e
                java.lang.Object r1 = r0.next()
                byte[] r1 = (byte[]) r1
                int r2 = r1.length
                r6.putInt(r2)
                r6.put(r1)
                goto L4a
            L5e:
                byte[] r6 = r6.array()
                r4.c(r5, r6)
                return r4
        }

        @Override // android.content.SharedPreferences.Editor
        public final android.content.SharedPreferences.Editor remove(java.lang.String r3) {
                r2 = this;
                n5.a r0 = r2.f65729a
                r0.getClass()
                boolean r1 = p275n5.a.c(r3)
                if (r1 != 0) goto L1a
                java.lang.String r0 = r0.a(r3)
                android.content.SharedPreferences$Editor r1 = r2.f65730b
                r1.remove(r0)
                java.util.concurrent.CopyOnWriteArrayList r0 = r2.f65731c
                r0.remove(r3)
                return r2
            L1a:
                java.lang.SecurityException r2 = new java.lang.SecurityException
                java.lang.String r0 = " is a reserved key for the encryption keyset."
                java.lang.String r3 = A.c.d(r3, r0)
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<n5.a.c> {
        private static final /* synthetic */ n5.a.c[] $VALUES = null;
        public static final n5.a.c BOOLEAN = null;
        public static final n5.a.c FLOAT = null;
        public static final n5.a.c INT = null;
        public static final n5.a.c LONG = null;
        public static final n5.a.c STRING = null;
        public static final n5.a.c STRING_SET = null;
        private final int mId;

        static {
                n5.a$c r0 = new n5.a$c
                java.lang.String r1 = "STRING"
                r2 = 0
                r0.<init>(r1, r2, r2)
                n5.a.c.STRING = r0
                n5.a$c r1 = new n5.a$c
                java.lang.String r2 = "STRING_SET"
                r3 = 1
                r1.<init>(r2, r3, r3)
                n5.a.c.STRING_SET = r1
                n5.a$c r2 = new n5.a$c
                java.lang.String r3 = "INT"
                r4 = 2
                r2.<init>(r3, r4, r4)
                n5.a.c.INT = r2
                n5.a$c r3 = new n5.a$c
                java.lang.String r4 = "LONG"
                r5 = 3
                r3.<init>(r4, r5, r5)
                n5.a.c.LONG = r3
                n5.a$c r4 = new n5.a$c
                java.lang.String r5 = "FLOAT"
                r6 = 4
                r4.<init>(r5, r6, r6)
                n5.a.c.FLOAT = r4
                n5.a$c r5 = new n5.a$c
                java.lang.String r6 = "BOOLEAN"
                r7 = 5
                r5.<init>(r6, r7, r7)
                n5.a.c.BOOLEAN = r5
                n5.a$c[] r0 = new n5.a.c[]{r0, r1, r2, r3, r4, r5}
                n5.a.c.$VALUES = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.mId = r3
                return
        }

        public static n5.a.c valueOf(java.lang.String r1) {
                java.lang.Class<n5.a$c> r0 = n5.a.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                n5.a$c r1 = (n5.a.c) r1
                return r1
        }

        public static n5.a.c[] values() {
                n5.a$c[] r0 = n5.a.c.$VALUES
                java.lang.Object r0 = r0.clone()
                n5.a$c[] r0 = (n5.a.c[]) r0
                return r0
        }

        public final int getId() {
                r0 = this;
                int r0 = r0.mId
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<n5.a.d> {
        private static final /* synthetic */ n5.a.d[] $VALUES = null;
        public static final n5.a.d AES256_SIV = null;
        private final p040bg.e mDeterministicAeadKeyTemplate;

        static {
                r0 = 0
                n5.a$d r1 = new n5.a$d
                bg.e$b r2 = bg.e.b.TINK
                ig.q$b r3 = p187ig.q.s()
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r3.f55534b
                ig.q r4 = (p187ig.q) r4
                p187ig.q.q(r4)
                com.google.crypto.tink.shaded.protobuf.w r3 = r3.f()
                ig.q r3 = (p187ig.q) r3
                eg.a r4 = new eg.a
                java.lang.Class<bg.c> r5 = p040bg.c.class
                r4.<init>(r5)
                r5 = 1
                bg.f$b[] r5 = new bg.f.b[r5]
                r5[r0] = r4
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                r6 = r5[r0]
                java.lang.Class<PrimitiveT> r7 = r6.f36131a
                boolean r7 = r4.containsKey(r7)
                java.lang.Class<PrimitiveT> r8 = r6.f36131a
                if (r7 != 0) goto L56
                r4.put(r8, r6)
                r0 = r5[r0]
                java.lang.Class<PrimitiveT> r0 = r0.f36131a
                java.util.Collections.unmodifiableMap(r4)
                byte[] r0 = r3.toByteArray()
                java.lang.String r3 = "type.googleapis.com/google.crypto.tink.AesSivKey"
                bg.e r0 = p040bg.e.a(r3, r0, r2)
                r1.<init>(r0)
                n5.a.d.AES256_SIV = r1
                n5.a$d[] r0 = new n5.a.d[]{r1}
                n5.a.d.$VALUES = r0
                return
            L56:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "KeyTypeManager constructed with duplicate factories for primitive "
                r1.<init>(r2)
                java.lang.String r1 = H.C1151a.d(r8, r1)
                r0.<init>(r1)
                throw r0
        }

        public d(p040bg.e r3) {
                r2 = this;
                java.lang.String r0 = "AES256_SIV"
                r1 = 0
                r2.<init>(r0, r1)
                r2.mDeterministicAeadKeyTemplate = r3
                return
        }

        public static n5.a.d valueOf(java.lang.String r1) {
                java.lang.Class<n5.a$d> r0 = n5.a.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                n5.a$d r1 = (n5.a.d) r1
                return r1
        }

        public static n5.a.d[] values() {
                n5.a$d[] r0 = n5.a.d.$VALUES
                java.lang.Object r0 = r0.clone()
                n5.a$d[] r0 = (n5.a.d[]) r0
                return r0
        }

        public final p040bg.e a() {
                r0 = this;
                bg.e r0 = r0.mDeterministicAeadKeyTemplate
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<n5.a.e> {
        private static final /* synthetic */ n5.a.e[] $VALUES = null;
        public static final n5.a.e AES256_GCM = null;
        private final p040bg.e mAeadKeyTemplate;

        static {
                r0 = 0
                n5.a$e r1 = new n5.a$e
                bg.e$b r2 = bg.e.b.TINK
                ig.m$b r3 = p187ig.m.s()
                r3.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r3.f55534b
                ig.m r4 = (p187ig.m) r4
                p187ig.m.q(r4)
                com.google.crypto.tink.shaded.protobuf.w r3 = r3.f()
                ig.m r3 = (p187ig.m) r3
                cg.h r4 = new cg.h
                java.lang.Class<bg.a> r5 = p040bg.a.class
                r4.<init>(r5)
                r5 = 1
                bg.f$b[] r5 = new bg.f.b[r5]
                r5[r0] = r4
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                r6 = r5[r0]
                java.lang.Class<PrimitiveT> r7 = r6.f36131a
                boolean r7 = r4.containsKey(r7)
                java.lang.Class<PrimitiveT> r8 = r6.f36131a
                if (r7 != 0) goto L56
                r4.put(r8, r6)
                r0 = r5[r0]
                java.lang.Class<PrimitiveT> r0 = r0.f36131a
                java.util.Collections.unmodifiableMap(r4)
                byte[] r0 = r3.toByteArray()
                java.lang.String r3 = "type.googleapis.com/google.crypto.tink.AesGcmKey"
                bg.e r0 = p040bg.e.a(r3, r0, r2)
                r1.<init>(r0)
                n5.a.e.AES256_GCM = r1
                n5.a$e[] r0 = new n5.a.e[]{r1}
                n5.a.e.$VALUES = r0
                return
            L56:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "KeyTypeManager constructed with duplicate factories for primitive "
                r1.<init>(r2)
                java.lang.String r1 = H.C1151a.d(r8, r1)
                r0.<init>(r1)
                throw r0
        }

        public e(p040bg.e r3) {
                r2 = this;
                java.lang.String r0 = "AES256_GCM"
                r1 = 0
                r2.<init>(r0, r1)
                r2.mAeadKeyTemplate = r3
                return
        }

        public static n5.a.e valueOf(java.lang.String r1) {
                java.lang.Class<n5.a$e> r0 = n5.a.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                n5.a$e r1 = (n5.a.e) r1
                return r1
        }

        public static n5.a.e[] values() {
                n5.a$e[] r0 = n5.a.e.$VALUES
                java.lang.Object r0 = r0.clone()
                n5.a$e[] r0 = (n5.a.e[]) r0
                return r0
        }

        public final p040bg.e a() {
                r0 = this;
                bg.e r0 = r0.mAeadKeyTemplate
                return r0
        }
    }

    public a(android.content.SharedPreferences r1, p040bg.a r2, p040bg.c r3) {
            r0 = this;
            r0.<init>()
            r0.f65724a = r1
            r0.f65726c = r2
            r0.f65727d = r3
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f65725b = r1
            return
    }

    public static boolean c(java.lang.String r1) {
            java.lang.String r0 = "__androidx_security_crypto_encrypted_prefs_key_keyset__"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L13
            java.lang.String r0 = "__androidx_security_crypto_encrypted_prefs_value_keyset__"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final java.lang.String a(java.lang.String r3) {
            r2 = this;
            if (r3 != 0) goto L4
            java.lang.String r3 = "__NULL__"
        L4:
            bg.c r2 = r2.f65727d     // Catch: java.security.GeneralSecurityException -> L29
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.security.GeneralSecurityException -> L29
            byte[] r3 = r3.getBytes(r0)     // Catch: java.security.GeneralSecurityException -> L29
            java.lang.String r0 = "storeapi_encrypted_keystore"
            byte[] r0 = r0.getBytes()     // Catch: java.security.GeneralSecurityException -> L29
            byte[] r2 = r2.a(r3, r0)     // Catch: java.security.GeneralSecurityException -> L29
            java.lang.String r3 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L22 java.security.GeneralSecurityException -> L29
            byte[] r2 = p208jg.e.b(r2)     // Catch: java.io.UnsupportedEncodingException -> L22 java.security.GeneralSecurityException -> L29
            java.lang.String r0 = "US-ASCII"
            r3.<init>(r2, r0)     // Catch: java.io.UnsupportedEncodingException -> L22 java.security.GeneralSecurityException -> L29
            return r3
        L22:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError     // Catch: java.security.GeneralSecurityException -> L29
            r3.<init>(r2)     // Catch: java.security.GeneralSecurityException -> L29
            throw r3     // Catch: java.security.GeneralSecurityException -> L29
        L29:
            r2 = move-exception
            java.lang.SecurityException r3 = new java.lang.SecurityException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not encrypt key. "
            r0.<init>(r1)
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
    }

    public final java.lang.Object b(java.lang.String r8) {
            r7 = this;
            boolean r0 = c(r8)
            if (r0 != 0) goto Lff
            java.lang.String r0 = "__NULL__"
            if (r8 != 0) goto Lb
            r8 = r0
        Lb:
            java.lang.String r8 = r7.a(r8)     // Catch: java.security.GeneralSecurityException -> Le6
            android.content.SharedPreferences r1 = r7.f65724a     // Catch: java.security.GeneralSecurityException -> Le6
            r2 = 0
            java.lang.String r1 = r1.getString(r8, r2)     // Catch: java.security.GeneralSecurityException -> Le6
            if (r1 == 0) goto Le5
            byte[] r1 = p208jg.e.a(r1)     // Catch: java.security.GeneralSecurityException -> Le6
            bg.a r7 = r7.f65726c     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.security.GeneralSecurityException -> Le6
            byte[] r8 = r8.getBytes(r3)     // Catch: java.security.GeneralSecurityException -> Le6
            byte[] r7 = r7.b(r1, r8)     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.wrap(r7)     // Catch: java.security.GeneralSecurityException -> Le6
            r8 = 0
            r7.position(r8)     // Catch: java.security.GeneralSecurityException -> Le6
            int r1 = r7.getInt()     // Catch: java.security.GeneralSecurityException -> Le6
            r4 = 1
            if (r1 == 0) goto L56
            if (r1 == r4) goto L53
            r5 = 2
            if (r1 == r5) goto L50
            r5 = 3
            if (r1 == r5) goto L4d
            r5 = 4
            if (r1 == r5) goto L4a
            r5 = 5
            if (r1 == r5) goto L47
            r1 = r2
            goto L58
        L47:
            n5.a$c r1 = n5.a.c.BOOLEAN     // Catch: java.security.GeneralSecurityException -> Le6
            goto L58
        L4a:
            n5.a$c r1 = n5.a.c.FLOAT     // Catch: java.security.GeneralSecurityException -> Le6
            goto L58
        L4d:
            n5.a$c r1 = n5.a.c.LONG     // Catch: java.security.GeneralSecurityException -> Le6
            goto L58
        L50:
            n5.a$c r1 = n5.a.c.INT     // Catch: java.security.GeneralSecurityException -> Le6
            goto L58
        L53:
            n5.a$c r1 = n5.a.c.STRING_SET     // Catch: java.security.GeneralSecurityException -> Le6
            goto L58
        L56:
            n5.a$c r1 = n5.a.c.STRING     // Catch: java.security.GeneralSecurityException -> Le6
        L58:
            int[] r5 = p275n5.a.C0775a.f65728a     // Catch: java.security.GeneralSecurityException -> Le6
            int r1 = r1.ordinal()     // Catch: java.security.GeneralSecurityException -> Le6
            r1 = r5[r1]     // Catch: java.security.GeneralSecurityException -> Le6
            switch(r1) {
                case 1: goto Lca;
                case 2: goto Lc1;
                case 3: goto Lb8;
                case 4: goto Laf;
                case 5: goto La3;
                case 6: goto L65;
                default: goto L63;
            }     // Catch: java.security.GeneralSecurityException -> Le6
        L63:
            goto Le5
        L65:
            android.util.ArraySet r1 = new android.util.ArraySet     // Catch: java.security.GeneralSecurityException -> Le6
            r1.<init>()     // Catch: java.security.GeneralSecurityException -> Le6
        L6a:
            boolean r3 = r7.hasRemaining()     // Catch: java.security.GeneralSecurityException -> Le6
            if (r3 == 0) goto L91
            int r3 = r7.getInt()     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.ByteBuffer r5 = r7.slice()     // Catch: java.security.GeneralSecurityException -> Le6
            r5.limit(r3)     // Catch: java.security.GeneralSecurityException -> Le6
            int r6 = r7.position()     // Catch: java.security.GeneralSecurityException -> Le6
            int r6 = r6 + r3
            r7.position(r6)     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.CharBuffer r3 = r3.decode(r5)     // Catch: java.security.GeneralSecurityException -> Le6
            java.lang.String r3 = r3.toString()     // Catch: java.security.GeneralSecurityException -> Le6
            r1.add(r3)     // Catch: java.security.GeneralSecurityException -> Le6
            goto L6a
        L91:
            int r7 = r1.size()     // Catch: java.security.GeneralSecurityException -> Le6
            if (r7 != r4) goto La2
            java.lang.Object r7 = r1.valueAt(r8)     // Catch: java.security.GeneralSecurityException -> Le6
            boolean r7 = r0.equals(r7)     // Catch: java.security.GeneralSecurityException -> Le6
            if (r7 == 0) goto La2
            goto Le5
        La2:
            return r1
        La3:
            byte r7 = r7.get()     // Catch: java.security.GeneralSecurityException -> Le6
            if (r7 == 0) goto Laa
            r8 = r4
        Laa:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r8)     // Catch: java.security.GeneralSecurityException -> Le6
            return r7
        Laf:
            float r7 = r7.getFloat()     // Catch: java.security.GeneralSecurityException -> Le6
            java.lang.Float r7 = java.lang.Float.valueOf(r7)     // Catch: java.security.GeneralSecurityException -> Le6
            return r7
        Lb8:
            long r7 = r7.getLong()     // Catch: java.security.GeneralSecurityException -> Le6
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.security.GeneralSecurityException -> Le6
            return r7
        Lc1:
            int r7 = r7.getInt()     // Catch: java.security.GeneralSecurityException -> Le6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.security.GeneralSecurityException -> Le6
            return r7
        Lca:
            int r8 = r7.getInt()     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.ByteBuffer r1 = r7.slice()     // Catch: java.security.GeneralSecurityException -> Le6
            r7.limit(r8)     // Catch: java.security.GeneralSecurityException -> Le6
            java.nio.CharBuffer r7 = r3.decode(r1)     // Catch: java.security.GeneralSecurityException -> Le6
            java.lang.String r7 = r7.toString()     // Catch: java.security.GeneralSecurityException -> Le6
            boolean r8 = r7.equals(r0)     // Catch: java.security.GeneralSecurityException -> Le6
            if (r8 == 0) goto Le4
            goto Le5
        Le4:
            return r7
        Le5:
            return r2
        Le6:
            r7 = move-exception
            java.lang.SecurityException r8 = new java.lang.SecurityException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not decrypt value. "
            r0.<init>(r1)
            java.lang.String r1 = r7.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0, r7)
            throw r8
        Lff:
            java.lang.SecurityException r7 = new java.lang.SecurityException
            java.lang.String r0 = " is a reserved key for the encryption keyset."
            java.lang.String r8 = A.c.d(r8, r0)
            r7.<init>(r8)
            throw r7
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(java.lang.String r2) {
            r1 = this;
            boolean r0 = c(r2)
            if (r0 != 0) goto L11
            java.lang.String r2 = r1.a(r2)
            android.content.SharedPreferences r1 = r1.f65724a
            boolean r1 = r1.contains(r2)
            return r1
        L11:
            java.lang.SecurityException r1 = new java.lang.SecurityException
            java.lang.String r0 = " is a reserved key for the encryption keyset."
            java.lang.String r2 = A.c.d(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    @Override // android.content.SharedPreferences
    public final android.content.SharedPreferences.Editor edit() {
            r2 = this;
            n5.a$b r0 = new n5.a$b
            android.content.SharedPreferences r1 = r2.f65724a
            android.content.SharedPreferences$Editor r1 = r1.edit()
            r0.<init>(r2, r1)
            return r0
    }

    @Override // android.content.SharedPreferences
    public final java.util.Map<java.lang.String, ?> getAll() {
            r5 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            android.content.SharedPreferences r1 = r5.f65724a
            java.util.Map r1 = r1.getAll()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L72
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = c(r3)
            if (r3 != 0) goto L13
            java.lang.Object r2 = r2.getKey()
            java.lang.String r2 = (java.lang.String) r2
            bg.c r3 = r5.f65727d     // Catch: java.security.GeneralSecurityException -> L59
            byte[] r2 = p208jg.e.a(r2)     // Catch: java.security.GeneralSecurityException -> L59
            java.lang.String r4 = "storeapi_encrypted_keystore"
            byte[] r4 = r4.getBytes()     // Catch: java.security.GeneralSecurityException -> L59
            byte[] r2 = r3.b(r2, r4)     // Catch: java.security.GeneralSecurityException -> L59
            java.lang.String r3 = new java.lang.String     // Catch: java.security.GeneralSecurityException -> L59
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.security.GeneralSecurityException -> L59
            r3.<init>(r2, r4)     // Catch: java.security.GeneralSecurityException -> L59
            java.lang.String r2 = "__NULL__"
            boolean r2 = r3.equals(r2)     // Catch: java.security.GeneralSecurityException -> L59
            if (r2 == 0) goto L51
            r3 = 0
        L51:
            java.lang.Object r2 = r5.b(r3)
            r0.put(r3, r2)
            goto L13
        L59:
            r5 = move-exception
            java.lang.SecurityException r0 = new java.lang.SecurityException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not decrypt key. "
            r1.<init>(r2)
            java.lang.String r2 = r5.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r5)
            throw r0
        L72:
            return r0
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(java.lang.String r1, boolean r2) {
            r0 = this;
            java.lang.Object r0 = r0.b(r1)
            if (r0 == 0) goto L11
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L11
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L11:
            return r2
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(java.lang.String r1, float r2) {
            r0 = this;
            java.lang.Object r0 = r0.b(r1)
            if (r0 == 0) goto L11
            boolean r1 = r0 instanceof java.lang.Float
            if (r1 == 0) goto L11
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            return r0
        L11:
            return r2
    }

    @Override // android.content.SharedPreferences
    public final int getInt(java.lang.String r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.b(r1)
            if (r0 == 0) goto L11
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L11
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            return r0
        L11:
            return r2
    }

    @Override // android.content.SharedPreferences
    public final long getLong(java.lang.String r1, long r2) {
            r0 = this;
            java.lang.Object r0 = r0.b(r1)
            if (r0 == 0) goto L11
            boolean r1 = r0 instanceof java.lang.Long
            if (r1 == 0) goto L11
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            return r0
        L11:
            return r2
    }

    @Override // android.content.SharedPreferences
    public final java.lang.String getString(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.lang.Object r0 = r0.b(r1)
            if (r0 == 0) goto Ld
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Ld
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Ld:
            return r2
    }

    @Override // android.content.SharedPreferences
    public final java.util.Set<java.lang.String> getStringSet(java.lang.String r1, java.util.Set<java.lang.String> r2) {
            r0 = this;
            java.lang.Object r0 = r0.b(r1)
            boolean r1 = r0 instanceof java.util.Set
            if (r1 == 0) goto Lb
            java.util.Set r0 = (java.util.Set) r0
            goto L10
        Lb:
            android.util.ArraySet r0 = new android.util.ArraySet
            r0.<init>()
        L10:
            int r1 = r0.size()
            if (r1 <= 0) goto L17
            return r0
        L17:
            return r2
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f65725b
            r0.add(r1)
            return
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f65725b
            r0.remove(r1)
            return
    }
}
