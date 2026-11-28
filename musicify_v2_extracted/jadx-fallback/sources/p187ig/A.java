package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<p187ig.A, ig.A.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    private static final p187ig.A DEFAULT_INSTANCE = null;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y<p187ig.A> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private java.lang.String typeUrl_;
    private com.google.crypto.tink.shaded.protobuf.AbstractC4857h value_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59852a = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ig.A.a.f59852a = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ig.A.a.f59852a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = ig.A.a.f59852a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = ig.A.a.f59852a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = ig.A.a.f59852a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = ig.A.a.f59852a     // Catch: java.lang.NoSuchFieldError -> L49
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = ig.A.a.f59852a     // Catch: java.lang.NoSuchFieldError -> L54
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<p187ig.A, ig.A.b> implements com.google.crypto.tink.shaded.protobuf.Q {
        public b() {
                r1 = this;
                ig.A r0 = p187ig.A.p()
                r1.<init>(r0)
                return
        }
    }

    static {
            ig.A r0 = new ig.A
            r0.<init>()
            p187ig.A.DEFAULT_INSTANCE = r0
            java.lang.Class<ig.A> r1 = p187ig.A.class
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.o(r1, r0)
            return
    }

    public A() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.typeUrl_ = r0
            com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r1.value_ = r0
            return
    }

    public static /* synthetic */ p187ig.A p() {
            ig.A r0 = p187ig.A.DEFAULT_INSTANCE
            return r0
    }

    public static void q(p187ig.A r0, java.lang.String r1) {
            r0.getClass()
            r0.typeUrl_ = r1
            return
    }

    public static void r(p187ig.A r0, com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f r1) {
            r0.getClass()
            r0.value_ = r1
            return
    }

    public static void s(p187ig.A r0, p187ig.I r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.outputPrefixType_ = r1
            return
    }

    public static p187ig.A t() {
            ig.A r0 = p187ig.A.DEFAULT_INSTANCE
            return r0
    }

    public static ig.A.b x() {
            ig.A r0 = p187ig.A.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.w$a r0 = r0.h()
            ig.A$b r0 = (ig.A.b) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r3) {
            r2 = this;
            int[] r2 = ig.A.a.f59852a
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
            com.google.crypto.tink.shaded.protobuf.Y<ig.A> r2 = p187ig.A.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<ig.A> r3 = p187ig.A.class
            monitor-enter(r3)
            com.google.crypto.tink.shaded.protobuf.Y<ig.A> r2 = p187ig.A.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            com.google.crypto.tink.shaded.protobuf.w$b r2 = new com.google.crypto.tink.shaded.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p187ig.A.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
            ig.A r2 = p187ig.A.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "typeUrl_"
            java.lang.String r3 = "value_"
            java.lang.String r0 = "outputPrefixType_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f"
            ig.A r0 = p187ig.A.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.d0 r1 = new com.google.crypto.tink.shaded.protobuf.d0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            ig.A$b r2 = new ig.A$b
            r2.<init>()
            return r2
        L50:
            ig.A r2 = new ig.A
            r2.<init>()
            return r2
    }

    public final p187ig.I u() {
            r0 = this;
            int r0 = r0.outputPrefixType_
            ig.I r0 = p187ig.I.a(r0)
            if (r0 != 0) goto La
            ig.I r0 = p187ig.I.UNRECOGNIZED
        La:
            return r0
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
