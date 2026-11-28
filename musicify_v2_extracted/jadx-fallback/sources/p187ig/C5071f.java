package p187ig;

/* JADX INFO: renamed from: ig.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5071f extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<p187ig.C5071f, p187ig.C5071f.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    private static final p187ig.C5071f DEFAULT_INSTANCE = null;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y<p187ig.C5071f> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.AbstractC4857h keyValue_;
    private p187ig.C5073h params_;
    private int version_;

    /* JADX INFO: renamed from: ig.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59868a = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p187ig.C5071f.a.f59868a = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p187ig.C5071f.a.f59868a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p187ig.C5071f.a.f59868a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = p187ig.C5071f.a.f59868a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = p187ig.C5071f.a.f59868a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = p187ig.C5071f.a.f59868a     // Catch: java.lang.NoSuchFieldError -> L49
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = p187ig.C5071f.a.f59868a     // Catch: java.lang.NoSuchFieldError -> L54
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: renamed from: ig.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<p187ig.C5071f, p187ig.C5071f.b> implements com.google.crypto.tink.shaded.protobuf.Q {
        public b() {
                r1 = this;
                ig.f r0 = p187ig.C5071f.p()
                r1.<init>(r0)
                return
        }
    }

    static {
            ig.f r0 = new ig.f
            r0.<init>()
            p187ig.C5071f.DEFAULT_INSTANCE = r0
            java.lang.Class<ig.f> r1 = p187ig.C5071f.class
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.o(r1, r0)
            return
    }

    public C5071f() {
            r1 = this;
            r1.<init>()
            com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r1.keyValue_ = r0
            return
    }

    public static /* synthetic */ p187ig.C5071f p() {
            ig.f r0 = p187ig.C5071f.DEFAULT_INSTANCE
            return r0
    }

    public static void q(p187ig.C5071f r1) {
            r0 = 0
            r1.version_ = r0
            return
    }

    public static void r(p187ig.C5071f r0, p187ig.C5073h r1) {
            r0.getClass()
            r1.getClass()
            r0.params_ = r1
            return
    }

    public static void s(p187ig.C5071f r0, com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f r1) {
            r0.getClass()
            r0.keyValue_ = r1
            return
    }

    public static p187ig.C5071f t() {
            ig.f r0 = p187ig.C5071f.DEFAULT_INSTANCE
            return r0
    }

    public static p187ig.C5071f.b x() {
            ig.f r0 = p187ig.C5071f.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.w$a r0 = r0.h()
            ig.f$b r0 = (p187ig.C5071f.b) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r3) {
            r2 = this;
            int[] r2 = p187ig.C5071f.a.f59868a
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
            com.google.crypto.tink.shaded.protobuf.Y<ig.f> r2 = p187ig.C5071f.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<ig.f> r3 = p187ig.C5071f.class
            monitor-enter(r3)
            com.google.crypto.tink.shaded.protobuf.Y<ig.f> r2 = p187ig.C5071f.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            com.google.crypto.tink.shaded.protobuf.w$b r2 = new com.google.crypto.tink.shaded.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p187ig.C5071f.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
            ig.f r2 = p187ig.C5071f.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "version_"
            java.lang.String r3 = "params_"
            java.lang.String r0 = "keyValue_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n"
            ig.f r0 = p187ig.C5071f.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.d0 r1 = new com.google.crypto.tink.shaded.protobuf.d0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            ig.f$b r2 = new ig.f$b
            r2.<init>()
            return r2
        L50:
            ig.f r2 = new ig.f
            r2.<init>()
            return r2
    }

    public final com.google.crypto.tink.shaded.protobuf.AbstractC4857h u() {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.h r0 = r0.keyValue_
            return r0
    }

    public final p187ig.C5073h v() {
            r0 = this;
            ig.h r0 = r0.params_
            if (r0 != 0) goto L8
            ig.h r0 = p187ig.C5073h.p()
        L8:
            return r0
    }

    public final int w() {
            r0 = this;
            int r0 = r0.version_
            return r0
    }
}
