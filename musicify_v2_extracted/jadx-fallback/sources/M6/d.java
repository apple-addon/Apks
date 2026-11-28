package M6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements java.io.Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f12306f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr f12307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.MediaLibrary.e f12308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M6.d.b f12309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f12311e;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12312a = null;

        static {
                M6.d$b[] r0 = M6.d.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                M6.d.a.f12312a = r0
                M6.d$b r1 = M6.d.b.ID_TYPE_NONE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = M6.d.a.f12312a     // Catch: java.lang.NoSuchFieldError -> L1d
                M6.d$b r1 = M6.d.b.ID_TYPE_PID     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = M6.d.a.f12312a     // Catch: java.lang.NoSuchFieldError -> L28
                M6.d$b r1 = M6.d.b.ID_TYPE_SAGA_ID     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = M6.d.a.f12312a     // Catch: java.lang.NoSuchFieldError -> L33
                M6.d$b r1 = M6.d.b.ID_TYPE_STORE_ID     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = M6.d.a.f12312a     // Catch: java.lang.NoSuchFieldError -> L3e
                M6.d$b r1 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = M6.d.a.f12312a     // Catch: java.lang.NoSuchFieldError -> L49
                M6.d$b r1 = M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = M6.d.a.f12312a     // Catch: java.lang.NoSuchFieldError -> L54
                M6.d$b r1 = M6.d.b.ID_TYPE_STORE_CLOUD_ID     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<M6.d.b> {
        private static final /* synthetic */ M6.d.b[] $VALUES = null;
        public static final M6.d.b ID_TYPE_NONE = null;
        public static final M6.d.b ID_TYPE_PID = null;
        public static final M6.d.b ID_TYPE_SAGA_ID = null;
        public static final M6.d.b ID_TYPE_STORE_CLOUD_ID = null;
        public static final M6.d.b ID_TYPE_STORE_ID = null;
        public static final M6.d.b ID_TYPE_SUBSCRIPTION_STORE_ID = null;
        public static final M6.d.b ID_TYPE_UNIVERSAL_CLOUD_ID = null;
        private static M6.d.b[] allValues;
        private int idType;

        static {
                M6.d$b r0 = new M6.d$b
                java.lang.String r1 = "ID_TYPE_NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                M6.d.b.ID_TYPE_NONE = r0
                M6.d$b r1 = new M6.d$b
                java.lang.String r2 = "ID_TYPE_PID"
                r3 = 1
                r1.<init>(r2, r3, r3)
                M6.d.b.ID_TYPE_PID = r1
                M6.d$b r2 = new M6.d$b
                java.lang.String r3 = "ID_TYPE_STORE_ID"
                r4 = 2
                r2.<init>(r3, r4, r4)
                M6.d.b.ID_TYPE_STORE_ID = r2
                M6.d$b r3 = new M6.d$b
                java.lang.String r4 = "ID_TYPE_SUBSCRIPTION_STORE_ID"
                r5 = 3
                r3.<init>(r4, r5, r5)
                M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID = r3
                M6.d$b r4 = new M6.d$b
                java.lang.String r5 = "ID_TYPE_STORE_CLOUD_ID"
                r6 = 4
                r4.<init>(r5, r6, r6)
                M6.d.b.ID_TYPE_STORE_CLOUD_ID = r4
                M6.d$b r5 = new M6.d$b
                java.lang.String r6 = "ID_TYPE_SAGA_ID"
                r7 = 5
                r5.<init>(r6, r7, r7)
                M6.d.b.ID_TYPE_SAGA_ID = r5
                M6.d$b r6 = new M6.d$b
                java.lang.String r7 = "ID_TYPE_UNIVERSAL_CLOUD_ID"
                r8 = 6
                r6.<init>(r7, r8, r8)
                M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID = r6
                M6.d$b[] r0 = new M6.d.b[]{r0, r1, r2, r3, r4, r5, r6}
                M6.d.b.$VALUES = r0
                M6.d$b[] r0 = values()
                M6.d.b.allValues = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.idType = r3
                return
        }

        public static M6.d.b a(int r1) {
                M6.d$b[] r0 = M6.d.b.allValues
                r1 = r0[r1]
                return r1
        }

        public static M6.d.b valueOf(java.lang.String r1) {
                java.lang.Class<M6.d$b> r0 = M6.d.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                M6.d$b r1 = (M6.d.b) r1
                return r1
        }

        public static M6.d.b[] values() {
                M6.d$b[] r0 = M6.d.b.$VALUES
                java.lang.Object r0 = r0.clone()
                M6.d$b[] r0 = (M6.d.b[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.idType
                return r0
        }
    }

    public d(com.apple.android.medialibrary.library.MediaLibrary.e r2, M6.d.b r3, long r4) {
            r1 = this;
            r1.<init>()
            r1.f12308b = r2
            r1.f12309c = r3
            r1.f12310d = r4
            r0 = 0
            r1.f12311e = r0
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative
            r0.<init>()
            int r2 = r2.e()
            int r3 = r3.e()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNative.create(r2, r3, r4)
            r1.f12307a = r2
            return
    }

    public d(com.apple.android.medialibrary.library.MediaLibrary.e r3, M6.d.b r4, java.lang.String r5) {
            r2 = this;
            r2.<init>()
            r2.f12308b = r3
            r2.f12309c = r4
            r2.f12311e = r5
            r0 = 0
            r2.f12310d = r0
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative
            r0.<init>()
            int r3 = r3.e()
            int r4 = r4.e()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNative.create(r3, r4, r5)
            r2.f12307a = r3
            return
    }

    public static M6.d a(com.apple.android.music.model.CollectionItemView r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r4.getContentType()
            r2 = 26
            if (r1 == r2) goto L38
            r2 = 27
            if (r1 == r2) goto L35
            r2 = 30
            if (r1 == r2) goto L35
            r2 = 31
            if (r1 == r2) goto L35
            r2 = 33
            if (r1 == r2) goto L32
            r2 = 36
            if (r1 == r2) goto L35
            switch(r1) {
                case 1: goto L35;
                case 2: goto L35;
                case 3: goto L38;
                case 4: goto L2f;
                case 5: goto L38;
                case 6: goto L2c;
                case 7: goto L29;
                case 8: goto L26;
                default: goto L23;
            }
        L23:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            goto L3a
        L26:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            goto L3a
        L29:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            goto L3a
        L2c:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            goto L3a
        L2f:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            goto L3a
        L32:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist
            goto L3a
        L35:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            goto L3a
        L38:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
        L3a:
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            if (r1 == r2) goto L4a
            M6.d$b r0 = M6.d.b.ID_TYPE_PID
            long r2 = r4.getPersistentId()
            M6.d r4 = new M6.d
            r4.<init>(r1, r0, r2)
            return r4
        L4a:
            return r0
    }

    public static M6.d b(com.apple.android.medialibrary.library.MediaLibrary.e r2, java.lang.String r3) {
            M6.d r0 = new M6.d
            M6.d$b r1 = M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID
            r0.<init>(r2, r1, r3)
            return r0
    }

    public final com.apple.android.medialibrary.library.MediaLibrary.e c() {
            r0 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r0.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = r0.get()
            int r0 = r0.entityType()
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.a(r0)
            return r0
    }

    public final void d() {
            r1 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r1.f12307a
            if (r0 == 0) goto La
            r0.deallocate()
            r0 = 0
            r1.f12307a = r0
        La:
            return
    }

    public final void e(java.util.List<M6.d> r3) {
            r2 = this;
            if (r3 == 0) goto L2c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L2c
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r3.next()
            M6.d r1 = (M6.d) r1
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            r0.pushBack(r1)
            goto L11
        L23:
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = r2.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r2 = r2.get()
            r2.setFilterByEntities(r0)
        L2c:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r4 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof M6.d
            if (r2 != 0) goto Ld
            return r1
        Ld:
            M6.d r4 = (M6.d) r4
            int r4 = r4.hashCode()
            int r3 = r3.hashCode()
            if (r4 == r3) goto L1a
            return r1
        L1a:
            return r0
    }

    public final void f(int r1) {
            r0 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r0.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = r0.get()
            r0.setPinAction(r1)
            return
    }

    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            r0.d()
            return
    }

    public final void g(int r1) {
            r0 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r0.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = r0.get()
            r0.setPinOperation(r1)
            return
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.toString()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r4.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r0 = r0.get()
            int r0 = r0.idType()
            M6.d$b r0 = M6.d.b.a(r0)
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = r4.c()
            M6.d$b r2 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            if (r0 == r2) goto L2e
            M6.d$b r2 = M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID
            if (r0 != r2) goto L1b
            goto L2e
        L1b:
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r4 = r4.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r4 = r4.get()
            long r2 = r4.itemID()
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            java.lang.String r4 = r4.toString()
            goto L38
        L2e:
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r4 = r4.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r4 = r4.get()
            java.lang.String r4 = r4.itemStoreCloudID()
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r1 = r1.toString()
            r2.append(r1)
            java.lang.String r1 = "-"
            r2.append(r1)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            r2.append(r1)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            return r4
    }
}
