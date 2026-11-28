package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class B extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<p187ig.B, ig.B.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    public static final int CATALOGUE_NAME_FIELD_NUMBER = 5;
    private static final p187ig.B DEFAULT_INSTANCE = null;
    public static final int KEY_MANAGER_VERSION_FIELD_NUMBER = 3;
    public static final int NEW_KEY_ALLOWED_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y<p187ig.B> PARSER = null;
    public static final int PRIMITIVE_NAME_FIELD_NUMBER = 1;
    public static final int TYPE_URL_FIELD_NUMBER = 2;
    private java.lang.String catalogueName_;
    private int keyManagerVersion_;
    private boolean newKeyAllowed_;
    private java.lang.String primitiveName_;
    private java.lang.String typeUrl_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59853a = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ig.B.a.f59853a = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ig.B.a.f59853a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = ig.B.a.f59853a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = ig.B.a.f59853a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = ig.B.a.f59853a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = ig.B.a.f59853a     // Catch: java.lang.NoSuchFieldError -> L49
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = ig.B.a.f59853a     // Catch: java.lang.NoSuchFieldError -> L54
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<p187ig.B, ig.B.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    }

    static {
            ig.B r0 = new ig.B
            r0.<init>()
            p187ig.B.DEFAULT_INSTANCE = r0
            java.lang.Class<ig.B> r1 = p187ig.B.class
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.o(r1, r0)
            return
    }

    public B() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.primitiveName_ = r0
            r1.typeUrl_ = r0
            r1.catalogueName_ = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r4) {
            r3 = this;
            int[] r3 = ig.B.a.f59853a
            int r4 = r4.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L56;
                case 2: goto L4e;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            r3.<init>()
            throw r3
        L11:
            r3 = 0
            return r3
        L13:
            r3 = 1
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            return r3
        L19:
            com.google.crypto.tink.shaded.protobuf.Y<ig.B> r3 = p187ig.B.PARSER
            if (r3 != 0) goto L32
            java.lang.Class<ig.B> r4 = p187ig.B.class
            monitor-enter(r4)
            com.google.crypto.tink.shaded.protobuf.Y<ig.B> r3 = p187ig.B.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r3 != 0) goto L2e
            com.google.crypto.tink.shaded.protobuf.w$b r3 = new com.google.crypto.tink.shaded.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r3.<init>()     // Catch: java.lang.Throwable -> L2c
            p187ig.B.PARSER = r3     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r3 = move-exception
            goto L30
        L2e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
            return r3
        L30:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L32:
            return r3
        L33:
            ig.B r3 = p187ig.B.DEFAULT_INSTANCE
            return r3
        L36:
            java.lang.String r3 = "primitiveName_"
            java.lang.String r4 = "typeUrl_"
            java.lang.String r0 = "keyManagerVersion_"
            java.lang.String r1 = "newKeyAllowed_"
            java.lang.String r2 = "catalogueName_"
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0, r1, r2}
            java.lang.String r4 = "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ"
            ig.B r0 = p187ig.B.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.d0 r1 = new com.google.crypto.tink.shaded.protobuf.d0
            r1.<init>(r0, r4, r3)
            return r1
        L4e:
            ig.B$b r3 = new ig.B$b
            ig.B r4 = p187ig.B.DEFAULT_INSTANCE
            r3.<init>(r4)
            return r3
        L56:
            ig.B r3 = new ig.B
            r3.<init>()
            return r3
    }
}
