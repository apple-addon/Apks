package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends N6.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public N6.g.a f13133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13135t;

    /* JADX INFO: renamed from: N6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0127a extends java.lang.Enum<N6.a.EnumC0127a> {
        private static final /* synthetic */ N6.a.EnumC0127a[] $VALUES = null;
        public static final N6.a.EnumC0127a ALBUM = null;
        public static final N6.a.EnumC0127a COMPILATION = null;
        public static final N6.a.EnumC0127a NONE = null;
        private int type;

        static {
                N6.a$a r0 = new N6.a$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.a.EnumC0127a.NONE = r0
                N6.a$a r1 = new N6.a$a
                java.lang.String r2 = "ALBUM"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.a.EnumC0127a.ALBUM = r1
                N6.a$a r2 = new N6.a$a
                java.lang.String r3 = "COMPILATION"
                r4 = 2
                r2.<init>(r3, r4, r4)
                N6.a.EnumC0127a.COMPILATION = r2
                N6.a$a[] r0 = new N6.a.EnumC0127a[]{r0, r1, r2}
                N6.a.EnumC0127a.$VALUES = r0
                return
        }

        public EnumC0127a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static N6.a.EnumC0127a valueOf(java.lang.String r1) {
                java.lang.Class<N6.a$a> r0 = N6.a.EnumC0127a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.a$a r1 = (N6.a.EnumC0127a) r1
                return r1
        }

        public static N6.a.EnumC0127a[] values() {
                N6.a$a[] r0 = N6.a.EnumC0127a.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.a$a[] r0 = (N6.a.EnumC0127a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends N6.h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f13137n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public N6.g.a f13138o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13139p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f13140q;

        public b() {
                r2 = this;
                r2.<init>()
                N6.a$a r0 = N6.a.EnumC0127a.ALBUM
                int r0 = r0.a()
                r2.f13136m = r0
                N6.g$c r0 = N6.g.c.MediaTypeSong
                int r0 = r0.a()
                N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
                int r1 = r1.a()
                r0 = r0 | r1
                r2.f13137n = r0
                N6.g$a r0 = N6.g.a.None
                r2.f13138o = r0
                r0 = 1
                r2.f13139p = r0
                r0 = 0
                r2.f13140q = r0
                return
        }

        @Override // N6.h.a
        public final N6.g a() {
                r13 = this;
                N6.a r0 = new N6.a
                N6.l r1 = r13.f13176a
                N6.j r2 = r13.f13177b
                N6.g$a r3 = r13.f13178c
                N6.g$b r4 = r13.f13179d
                N6.d r5 = r13.f13180e
                boolean r6 = r13.f13181f
                boolean r7 = r13.f13182g
                int r8 = r13.f13184i
                boolean r9 = r13.f13183h
                boolean r10 = r13.f13185j
                boolean r12 = r13.f13186k
                r11 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                int r1 = r13.f13136m
                r0.f13131p = r1
                int r1 = r13.f13137n
                r0.f13132q = r1
                N6.g$a r1 = r13.f13138o
                r0.f13133r = r1
                boolean r1 = r13.f13139p
                r0.f13134s = r1
                boolean r13 = r13.f13140q
                r0.f13135t = r13
                return r0
        }

        public final void b(N6.a.EnumC0127a r2) {
                r1 = this;
                int r0 = r1.f13136m
                int r2 = r2.a()
                r2 = r2 | r0
                r1.f13136m = r2
                return
        }

        public final void c(N6.g.c r2) {
                r1 = this;
                int r0 = r1.f13137n
                int r2 = r2.a()
                r2 = r2 | r0
                r1.f13137n = r2
                return
        }

        public final void d(N6.a.EnumC0127a r1) {
                r0 = this;
                int r1 = r1.a()
                r0.f13136m = r1
                return
        }

        public final void e(N6.g.c r1) {
                r0 = this;
                int r1 = r1.a()
                r0.f13137n = r1
                return
        }
    }

    @Override // N6.h
    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            return
    }

    @Override // N6.g
    public final com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
            r14 = this;
            N6.l r2 = r14.f13162a
            N6.g$a r4 = r14.f13164c
            N6.d r6 = r14.f13166e
            boolean r7 = r14.f13167f
            boolean r11 = r14.l
            int r0 = r14.f13131p
            int r1 = r14.f13132q
            N6.j r3 = r14.f13163b
            N6.g$a r5 = r14.f13133r
            boolean r8 = r14.f13134s
            int r9 = r14.f13169h
            boolean r10 = r14.f13170i
            boolean r12 = r14.f13174n
            boolean r13 = r14.f13135t
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = com.apple.android.medialibrary.javanative.medialibrary.query.params.SVAlbumQueryParams.SVAlbumQueryParamsPtr.create(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            M6.d r1 = r14.f13172k
            if (r1 == 0) goto L2f
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative r1 = r0.get()
            M6.d r14 = r14.f13172k
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r14 = r14.f12307a
            r1.setItemInfo(r14)
        L2f:
            return r0
    }
}
