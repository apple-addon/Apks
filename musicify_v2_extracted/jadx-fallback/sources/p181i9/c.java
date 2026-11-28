package p181i9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Mf.c f59740d;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<i9.c.a> {
        private static final /* synthetic */ i9.c.a[] $VALUES = null;
        public static final i9.c.a DEFAULT = null;
        public static final i9.c.a MOVIE = null;
        public static final i9.c.a VIDEO = null;

        static {
                i9.c$a r0 = new i9.c$a
                java.lang.String r1 = "DEFAULT"
                r2 = 0
                r0.<init>(r1, r2)
                i9.c.a.DEFAULT = r0
                i9.c$a r1 = new i9.c$a
                java.lang.String r2 = "VIDEO"
                r3 = 1
                r1.<init>(r2, r3)
                i9.c.a.VIDEO = r1
                i9.c$a r2 = new i9.c$a
                java.lang.String r3 = "MOVIE"
                r4 = 2
                r2.<init>(r3, r4)
                i9.c.a.MOVIE = r2
                i9.c$a[] r0 = new i9.c.a[]{r0, r1, r2}
                i9.c.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static i9.c.a valueOf(java.lang.String r1) {
                java.lang.Class<i9.c$a> r0 = i9.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                i9.c$a r1 = (i9.c.a) r1
                return r1
        }

        public static i9.c.a[] values() {
                i9.c$a[] r0 = i9.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                i9.c$a[] r0 = (i9.c.a[]) r0
                return r0
        }
    }

    public c() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f59739c = r0
            Mf.c r0 = new Mf.c
            r0.<init>()
            java.lang.Class<i9.c$a> r1 = i9.c.a.class
            java.lang.Object[] r1 = r1.getEnumConstants()
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            r0.f12486a = r1
            r2.f59740d = r0
            return
    }

    @Override // com.apple.android.music.common.C3568x
    public final int a(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            if (r1 == 0) goto Lb
            int r1 = r1.getContentType()
            int r0 = r0.b(r1)
            return r0
        Lb:
            int r0 = r0.f42692a
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r4) {
            r3 = this;
            Mf.c r0 = r3.f59740d
            int r1 = r0.a()
            int r1 = r4 >>> r1
            java.lang.Object r2 = r0.f12486a
            java.lang.Enum[] r2 = (java.lang.Enum[]) r2
            r1 = r2[r1]
            int r1 = r1.ordinal()
            int r0 = r0.a()
            int r0 = r1 << r0
            r4 = r4 ^ r0
            r0 = 3
            if (r4 == r0) goto L63
            r0 = 4
            if (r4 == r0) goto L63
            r0 = 5
            if (r4 == r0) goto L63
            r0 = 17
            if (r4 == r0) goto L59
            r0 = 26
            if (r4 == r0) goto L63
            r0 = 52
            if (r4 == r0) goto L55
            r0 = 58
            if (r4 == r0) goto L55
            r0 = 100
            if (r4 == r0) goto L51
            r0 = 101(0x65, float:1.42E-43)
            if (r4 == r0) goto L4d
            r0 = 1111(0x457, float:1.557E-42)
            if (r4 == r0) goto L49
            r0 = 1112(0x458, float:1.558E-42)
            if (r4 == r0) goto L45
            int r3 = r3.f42692a
            return r3
        L45:
            r3 = 2131560288(0x7f0d0760, float:1.8745944E38)
            return r3
        L49:
            r3 = 2131559341(0x7f0d03ad, float:1.8744023E38)
            return r3
        L4d:
            r3 = 2131559420(0x7f0d03fc, float:1.8744184E38)
            return r3
        L51:
            r3 = 2131559352(0x7f0d03b8, float:1.8744046E38)
            return r3
        L55:
            r3 = 2131559408(0x7f0d03f0, float:1.874416E38)
            return r3
        L59:
            int r3 = r3.f59739c
            r4 = -1
            if (r3 == r4) goto L5f
            return r3
        L5f:
            r3 = 2131559389(0x7f0d03dd, float:1.874412E38)
            return r3
        L63:
            r3 = 2131559318(0x7f0d0396, float:1.8743977E38)
            return r3
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r5, com.apple.android.music.model.CollectionItemView r6) {
            r4 = this;
            i9.c$a r0 = i9.c.a.DEFAULT
            boolean r1 = r6 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r1 == 0) goto L1f
            r1 = r6
            com.apple.android.music.model.AlbumCollectionItem r1 = (com.apple.android.music.model.AlbumCollectionItem) r1
            int r2 = r1.getItemCount()
            r3 = 1
            if (r2 != r3) goto L1f
            int r6 = r1.getAlbumMediaType()
            r1 = 4
            if (r6 != r1) goto L1a
            i9.c$a r0 = i9.c.a.MOVIE
            goto L35
        L1a:
            if (r6 != r3) goto L35
            i9.c$a r0 = i9.c.a.VIDEO
            goto L35
        L1f:
            if (r6 == 0) goto L35
            int r1 = r6.getContentType()
            r2 = 2
            if (r1 != r2) goto L2b
            i9.c$a r0 = i9.c.a.VIDEO
            goto L35
        L2b:
            int r6 = r6.getContentType()
            r1 = 30
            if (r6 != r1) goto L35
            i9.c$a r0 = i9.c.a.MOVIE
        L35:
            com.apple.android.music.L1 r6 = r4.f42693b
            int r5 = r6.f(r5)
            Mf.c r4 = r4.f59740d
            r4.getClass()
            int r6 = r0.ordinal()
            int r4 = r4.a()
            int r4 = r6 << r4
            r4 = r4 | r5
            return r4
    }
}
