package p187ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<p187ig.x, ig.x.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    private static final p187ig.x DEFAULT_INSTANCE = null;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y<p187ig.x> PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    private int hash_;
    private int tagSize_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59885a = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ig.x.a.f59885a = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ig.x.a.f59885a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = ig.x.a.f59885a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = ig.x.a.f59885a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = ig.x.a.f59885a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = ig.x.a.f59885a     // Catch: java.lang.NoSuchFieldError -> L49
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = ig.x.a.f59885a     // Catch: java.lang.NoSuchFieldError -> L54
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<p187ig.x, ig.x.b> implements com.google.crypto.tink.shaded.protobuf.Q {
    }

    static {
            ig.x r0 = new ig.x
            r0.<init>()
            p187ig.x.DEFAULT_INSTANCE = r0
            java.lang.Class<ig.x> r1 = p187ig.x.class
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.o(r1, r0)
            return
    }

    public x() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p187ig.x p() {
            ig.x r0 = p187ig.x.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r3) {
            r2 = this;
            int[] r2 = ig.x.a.f59885a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L50;
                case 2: goto L48;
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
            com.google.crypto.tink.shaded.protobuf.Y<ig.x> r2 = p187ig.x.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<ig.x> r3 = p187ig.x.class
            monitor-enter(r3)
            com.google.crypto.tink.shaded.protobuf.Y<ig.x> r2 = p187ig.x.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            com.google.crypto.tink.shaded.protobuf.w$b r2 = new com.google.crypto.tink.shaded.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p187ig.x.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
            ig.x r2 = p187ig.x.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "hash_"
            java.lang.String r3 = "tagSize_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b"
            ig.x r0 = p187ig.x.DEFAULT_INSTANCE
            com.google.crypto.tink.shaded.protobuf.d0 r1 = new com.google.crypto.tink.shaded.protobuf.d0
            r1.<init>(r0, r3, r2)
            return r1
        L48:
            ig.x$b r2 = new ig.x$b
            ig.x r3 = p187ig.x.DEFAULT_INSTANCE
            r2.<init>(r3)
            return r2
        L50:
            ig.x r2 = new ig.x
            r2.<init>()
            return r2
    }

    public final p187ig.u q() {
            r1 = this;
            int r1 = r1.hash_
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
            ig.u r1 = p187ig.u.SHA512
            goto L20
        L15:
            ig.u r1 = p187ig.u.SHA256
            goto L20
        L18:
            ig.u r1 = p187ig.u.SHA384
            goto L20
        L1b:
            ig.u r1 = p187ig.u.SHA1
            goto L20
        L1e:
            ig.u r1 = p187ig.u.UNKNOWN_HASH
        L20:
            if (r1 != 0) goto L24
            ig.u r1 = p187ig.u.UNRECOGNIZED
        L24:
            return r1
    }

    public final int r() {
            r0 = this;
            int r0 = r0.tagSize_
            return r0
    }
}
