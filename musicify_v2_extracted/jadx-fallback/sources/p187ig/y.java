package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<p187ig.y, ig.y.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    private static final p187ig.y DEFAULT_INSTANCE = null;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y<p187ig.y> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private java.lang.String typeUrl_;
    private com.google.crypto.tink.shaded.protobuf.AbstractC4857h value_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59886a = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ig.y.a.f59886a = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ig.y.a.f59886a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = ig.y.a.f59886a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = ig.y.a.f59886a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = ig.y.a.f59886a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = ig.y.a.f59886a     // Catch: java.lang.NoSuchFieldError -> L49
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = ig.y.a.f59886a     // Catch: java.lang.NoSuchFieldError -> L54
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<p187ig.y, ig.y.b> implements com.google.crypto.tink.shaded.protobuf.Q {
        public b() {
                r1 = this;
                ig.y r0 = p187ig.y.p()
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<ig.y.c> implements com.google.crypto.tink.shaded.protobuf.C4873y.a {
        private static final /* synthetic */ ig.y.c[] $VALUES = null;
        public static final ig.y.c ASYMMETRIC_PRIVATE = null;
        public static final int ASYMMETRIC_PRIVATE_VALUE = 2;
        public static final ig.y.c ASYMMETRIC_PUBLIC = null;
        public static final int ASYMMETRIC_PUBLIC_VALUE = 3;
        public static final ig.y.c REMOTE = null;
        public static final int REMOTE_VALUE = 4;
        public static final ig.y.c SYMMETRIC = null;
        public static final int SYMMETRIC_VALUE = 1;
        public static final ig.y.c UNKNOWN_KEYMATERIAL = null;
        public static final int UNKNOWN_KEYMATERIAL_VALUE = 0;
        public static final ig.y.c UNRECOGNIZED = null;
        private static final com.google.crypto.tink.shaded.protobuf.C4873y.b<ig.y.c> internalValueMap = null;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements com.google.crypto.tink.shaded.protobuf.C4873y.b<ig.y.c> {
        }

        static {
                ig.y$c r0 = new ig.y$c
                java.lang.String r1 = "UNKNOWN_KEYMATERIAL"
                r2 = 0
                r0.<init>(r1, r2, r2)
                ig.y.c.UNKNOWN_KEYMATERIAL = r0
                ig.y$c r1 = new ig.y$c
                java.lang.String r2 = "SYMMETRIC"
                r3 = 1
                r1.<init>(r2, r3, r3)
                ig.y.c.SYMMETRIC = r1
                ig.y$c r2 = new ig.y$c
                java.lang.String r3 = "ASYMMETRIC_PRIVATE"
                r4 = 2
                r2.<init>(r3, r4, r4)
                ig.y.c.ASYMMETRIC_PRIVATE = r2
                ig.y$c r3 = new ig.y$c
                java.lang.String r4 = "ASYMMETRIC_PUBLIC"
                r5 = 3
                r3.<init>(r4, r5, r5)
                ig.y.c.ASYMMETRIC_PUBLIC = r3
                ig.y$c r4 = new ig.y$c
                java.lang.String r5 = "REMOTE"
                r6 = 4
                r4.<init>(r5, r6, r6)
                ig.y.c.REMOTE = r4
                ig.y$c r5 = new ig.y$c
                r6 = -1
                java.lang.String r7 = "UNRECOGNIZED"
                r8 = 5
                r5.<init>(r7, r8, r6)
                ig.y.c.UNRECOGNIZED = r5
                ig.y$c[] r0 = new ig.y.c[]{r0, r1, r2, r3, r4, r5}
                ig.y.c.$VALUES = r0
                ig.y$c$a r0 = new ig.y$c$a
                r0.<init>()
                ig.y.c.internalValueMap = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static ig.y.c valueOf(java.lang.String r1) {
                java.lang.Class<ig.y$c> r0 = ig.y.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ig.y$c r1 = (ig.y.c) r1
                return r1
        }

        public static ig.y.c[] values() {
                ig.y$c[] r0 = ig.y.c.$VALUES
                java.lang.Object r0 = r0.clone()
                ig.y$c[] r0 = (ig.y.c[]) r0
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C4873y.a
        public final int getNumber() {
                r1 = this;
                ig.y$c r0 = ig.y.c.UNRECOGNIZED
                if (r1 == r0) goto L7
                int r1 = r1.value
                return r1
            L7:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Can't get the number of an unknown enum value."
                r1.<init>(r0)
                throw r1
        }
    }

    static {
            ig.y r0 = new ig.y
            r0.<init>()
            p187ig.y.DEFAULT_INSTANCE = r0
            java.lang.Class<ig.y> r1 = p187ig.y.class
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.o(r1, r0)
            return
    }

    public y() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.typeUrl_ = r0
            com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r1.value_ = r0
            return
    }

    public static /* synthetic */ p187ig.y p() {
            ig.y r0 = p187ig.y.DEFAULT_INSTANCE
            return r0
    }

    public static void q(p187ig.y r0, java.lang.String r1) {
            r0.getClass()
            r1.getClass()
            r0.typeUrl_ = r1
            return
    }

    public static void r(p187ig.y r0, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) {
            r0.getClass()
            r1.getClass()
            r0.value_ = r1
            return
    }

    public static void s(p187ig.y r0, ig.y.c r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.keyMaterialType_ = r1
            return
    }

    public static p187ig.y t() {
            ig.y r0 = p187ig.y.DEFAULT_INSTANCE
            return r0
    }

    public static ig.y.b x() {
            ig.y r0 = p187ig.y.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.w$a r0 = r0.h()
            ig.y$b r0 = (ig.y.b) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r3) {
            r2 = this;
            int[] r2 = ig.y.a.f59886a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L50;
                case 2: goto L4a;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        L11:
            r2 = 0
            return r2
        L13:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
        L19:
            com.google.crypto.tink.shaded.protobuf.Y<ig.y> r2 = p187ig.y.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<ig.y> r3 = p187ig.y.class
            monitor-enter(r3)
            com.google.crypto.tink.shaded.protobuf.Y<ig.y> r2 = p187ig.y.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            com.google.crypto.tink.shaded.protobuf.w$b r2 = new com.google.crypto.tink.shaded.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p187ig.y.PARSER = r2     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r2 = move-exception
            goto L30
        L2e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return r2
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r2
        L32:
            return r2
        L33:
            ig.y r2 = p187ig.y.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "typeUrl_"
            java.lang.String r3 = "value_"
            java.lang.String r0 = "keyMaterialType_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f"
            ig.y r0 = p187ig.y.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.d0 r1 = new com.google.crypto.tink.shaded.protobuf.d0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            ig.y$b r2 = new ig.y$b
            r2.<init>()
            return r2
        L50:
            ig.y r2 = new ig.y
            r2.<init>()
            return r2
    }

    public final ig.y.c u() {
            r1 = this;
            int r1 = r1.keyMaterialType_
            if (r1 == 0) goto L1e
            r0 = 1
            if (r1 == r0) goto L1b
            r0 = 2
            if (r1 == r0) goto L18
            r0 = 3
            if (r1 == r0) goto L15
            r0 = 4
            if (r1 == r0) goto L12
            r1 = 0
            goto L20
        L12:
            ig.y$c r1 = ig.y.c.REMOTE
            goto L20
        L15:
            ig.y$c r1 = ig.y.c.ASYMMETRIC_PUBLIC
            goto L20
        L18:
            ig.y$c r1 = ig.y.c.ASYMMETRIC_PRIVATE
            goto L20
        L1b:
            ig.y$c r1 = ig.y.c.SYMMETRIC
            goto L20
        L1e:
            ig.y$c r1 = ig.y.c.UNKNOWN_KEYMATERIAL
        L20:
            if (r1 != 0) goto L24
            ig.y$c r1 = ig.y.c.UNRECOGNIZED
        L24:
            return r1
    }

    public final java.lang.String v() {
            r0 = this;
            java.lang.String r0 = r0.typeUrl_
            return r0
    }

    public final com.google.crypto.tink.shaded.protobuf.AbstractC4857h w() {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.h r0 = r0.value_
            return r0
    }
}
