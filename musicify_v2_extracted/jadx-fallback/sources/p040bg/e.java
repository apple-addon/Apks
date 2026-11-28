package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p187ig.A f36124a;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36125a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f36126b = null;

        static {
                bg.e$b[] r0 = bg.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                bg.e.a.f36126b = r0
                r1 = 1
                bg.e$b r2 = bg.e.b.TINK     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = bg.e.a.f36126b     // Catch: java.lang.NoSuchFieldError -> L1d
                bg.e$b r3 = bg.e.b.LEGACY     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = bg.e.a.f36126b     // Catch: java.lang.NoSuchFieldError -> L28
                bg.e$b r4 = bg.e.b.RAW     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                r3 = 4
                int[] r4 = bg.e.a.f36126b     // Catch: java.lang.NoSuchFieldError -> L33
                bg.e$b r5 = bg.e.b.CRUNCHY     // Catch: java.lang.NoSuchFieldError -> L33
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r4[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                ig.I[] r4 = p187ig.I.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                bg.e.a.f36125a = r4
                ig.I r5 = p187ig.I.TINK     // Catch: java.lang.NoSuchFieldError -> L44
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r4[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                int[] r1 = bg.e.a.f36125a     // Catch: java.lang.NoSuchFieldError -> L4e
                ig.I r4 = p187ig.I.LEGACY     // Catch: java.lang.NoSuchFieldError -> L4e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r1[r4] = r0     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = bg.e.a.f36125a     // Catch: java.lang.NoSuchFieldError -> L58
                ig.I r1 = p187ig.I.RAW     // Catch: java.lang.NoSuchFieldError -> L58
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L58
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L58
            L58:
                int[] r0 = bg.e.a.f36125a     // Catch: java.lang.NoSuchFieldError -> L62
                ig.I r1 = p187ig.I.CRUNCHY     // Catch: java.lang.NoSuchFieldError -> L62
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L62
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L62
            L62:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<bg.e.b> {
        private static final /* synthetic */ bg.e.b[] $VALUES = null;
        public static final bg.e.b CRUNCHY = null;
        public static final bg.e.b LEGACY = null;
        public static final bg.e.b RAW = null;
        public static final bg.e.b TINK = null;

        static {
                bg.e$b r0 = new bg.e$b
                java.lang.String r1 = "TINK"
                r2 = 0
                r0.<init>(r1, r2)
                bg.e.b.TINK = r0
                bg.e$b r1 = new bg.e$b
                java.lang.String r2 = "LEGACY"
                r3 = 1
                r1.<init>(r2, r3)
                bg.e.b.LEGACY = r1
                bg.e$b r2 = new bg.e$b
                java.lang.String r3 = "RAW"
                r4 = 2
                r2.<init>(r3, r4)
                bg.e.b.RAW = r2
                bg.e$b r3 = new bg.e$b
                java.lang.String r4 = "CRUNCHY"
                r5 = 3
                r3.<init>(r4, r5)
                bg.e.b.CRUNCHY = r3
                bg.e$b[] r0 = new bg.e.b[]{r0, r1, r2, r3}
                bg.e.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static bg.e.b valueOf(java.lang.String r1) {
                java.lang.Class<bg.e$b> r0 = bg.e.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                bg.e$b r1 = (bg.e.b) r1
                return r1
        }

        public static bg.e.b[] values() {
                bg.e$b[] r0 = bg.e.b.$VALUES
                java.lang.Object r0 = r0.clone()
                bg.e$b[] r0 = (bg.e.b[]) r0
                return r0
        }
    }

    public e(p187ig.A r1) {
            r0 = this;
            r0.<init>()
            r0.f36124a = r1
            return
    }

    public static p040bg.e a(java.lang.String r3, byte[] r4, bg.e.b r5) {
            bg.e r0 = new bg.e
            ig.A$b r1 = p187ig.A.x()
            r1.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r1.f55534b
            ig.A r2 = (p187ig.A) r2
            p187ig.A.q(r2, r3)
            int r3 = r4.length
            r2 = 0
            com.google.crypto.tink.shaded.protobuf.h$f r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r4, r2, r3)
            r1.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r1.f55534b
            ig.A r4 = (p187ig.A) r4
            p187ig.A.r(r4, r3)
            int[] r3 = bg.e.a.f36126b
            int r4 = r5.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L45
            r4 = 2
            if (r3 == r4) goto L42
            r4 = 3
            if (r3 == r4) goto L3f
            r4 = 4
            if (r3 != r4) goto L37
            ig.I r3 = p187ig.I.CRUNCHY
            goto L47
        L37:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Unknown output prefix type"
            r3.<init>(r4)
            throw r3
        L3f:
            ig.I r3 = p187ig.I.RAW
            goto L47
        L42:
            ig.I r3 = p187ig.I.LEGACY
            goto L47
        L45:
            ig.I r3 = p187ig.I.TINK
        L47:
            r1.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r1.f55534b
            ig.A r4 = (p187ig.A) r4
            p187ig.A.s(r4, r3)
            com.google.crypto.tink.shaded.protobuf.w r3 = r1.f()
            ig.A r3 = (p187ig.A) r3
            r0.<init>(r3)
            return r0
    }
}
