package p187ig;

/* JADX INFO: renamed from: ig.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5069d extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<p187ig.C5069d, p187ig.C5069d.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final p187ig.C5069d DEFAULT_INSTANCE = null;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y<p187ig.C5069d> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private p187ig.C5071f aesCtrKey_;
    private p187ig.v hmacKey_;
    private int version_;

    /* JADX INFO: renamed from: ig.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59866a = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p187ig.C5069d.a.f59866a = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p187ig.C5069d.a.f59866a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p187ig.C5069d.a.f59866a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = p187ig.C5069d.a.f59866a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = p187ig.C5069d.a.f59866a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = p187ig.C5069d.a.f59866a     // Catch: java.lang.NoSuchFieldError -> L49
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = p187ig.C5069d.a.f59866a     // Catch: java.lang.NoSuchFieldError -> L54
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: renamed from: ig.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<p187ig.C5069d, p187ig.C5069d.b> implements com.google.crypto.tink.shaded.protobuf.Q {
        public b() {
                r1 = this;
                ig.d r0 = p187ig.C5069d.p()
                r1.<init>(r0)
                return
        }
    }

    static {
            ig.d r0 = new ig.d
            r0.<init>()
            p187ig.C5069d.DEFAULT_INSTANCE = r0
            java.lang.Class<ig.d> r1 = p187ig.C5069d.class
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.o(r1, r0)
            return
    }

    public C5069d() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ p187ig.C5069d p() {
            ig.d r0 = p187ig.C5069d.DEFAULT_INSTANCE
            return r0
    }

    public static void q(p187ig.C5069d r1) {
            r0 = 0
            r1.version_ = r0
            return
    }

    public static void r(p187ig.C5069d r0, p187ig.C5071f r1) {
            r0.getClass()
            r1.getClass()
            r0.aesCtrKey_ = r1
            return
    }

    public static void s(p187ig.C5069d r0, p187ig.v r1) {
            r0.getClass()
            r1.getClass()
            r0.hmacKey_ = r1
            return
    }

    public static p187ig.C5069d.b w() {
            ig.d r0 = p187ig.C5069d.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.w$a r0 = r0.h()
            ig.d$b r0 = (p187ig.C5069d.b) r0
            return r0
    }

    public static p187ig.C5069d x(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1, com.google.crypto.tink.shaded.protobuf.C4864o r2) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            ig.d r0 = p187ig.C5069d.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.w r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.m(r0, r1, r2)
            ig.d r1 = (p187ig.C5069d) r1
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r3) {
            r2 = this;
            int[] r2 = p187ig.C5069d.a.f59866a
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
            com.google.crypto.tink.shaded.protobuf.Y<ig.d> r2 = p187ig.C5069d.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<ig.d> r3 = p187ig.C5069d.class
            monitor-enter(r3)
            com.google.crypto.tink.shaded.protobuf.Y<ig.d> r2 = p187ig.C5069d.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            com.google.crypto.tink.shaded.protobuf.w$b r2 = new com.google.crypto.tink.shaded.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p187ig.C5069d.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
            ig.d r2 = p187ig.C5069d.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "version_"
            java.lang.String r3 = "aesCtrKey_"
            java.lang.String r0 = "hmacKey_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t"
            ig.d r0 = p187ig.C5069d.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.d0 r1 = new com.google.crypto.tink.shaded.protobuf.d0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            ig.d$b r2 = new ig.d$b
            r2.<init>()
            return r2
        L50:
            ig.d r2 = new ig.d
            r2.<init>()
            return r2
    }

    public final p187ig.C5071f t() {
            r0 = this;
            ig.f r0 = r0.aesCtrKey_
            if (r0 != 0) goto L8
            ig.f r0 = p187ig.C5071f.t()
        L8:
            return r0
    }

    public final p187ig.v u() {
            r0 = this;
            ig.v r0 = r0.hmacKey_
            if (r0 != 0) goto L8
            ig.v r0 = p187ig.v.t()
        L8:
            return r0
    }

    public final int v() {
            r0 = this;
            int r0 = r0.version_
            return r0
    }
}
