package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static F9.o.a f4129a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<java.lang.Throwable> {
        @Override // Dh.e
        public final void accept(java.lang.Throwable r1) throws java.lang.Throwable {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                r1.printStackTrace()
                r1.getMessage()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    public static void a(com.apple.android.music.model.BaseContentItem r3, android.content.Context r4) {
            boolean r0 = s(r3)
            if (r0 != 0) goto L7
            goto L5a
        L7:
            if (r4 == 0) goto L66
            if (r3 == 0) goto L66
            boolean r0 = r3.isExplicit()
            if (r0 == 0) goto L66
            boolean r0 = p202ja.L0.d()
            if (r0 != 0) goto L66
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L5b
            boolean r1 = r0.isExplicitAgeVerificationRequired()
            if (r1 == 0) goto L5b
            java.lang.String r1 = "korea"
            java.lang.String r0 = r0.getExplicitBadgeTreatment()
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L5b
            boolean r0 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L5a
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "adamId"
            java.lang.String r3 = r3.getId()
            r0.put(r1, r3)
            r3 = r4
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            com.apple.android.music.utils.K0 r1 = new com.apple.android.music.utils.K0
            java.lang.String r2 = "korAgeVerificationUrl"
            r1.<init>(r2)
            java.lang.String r4 = com.apple.android.music.player.L0.o(r4)
            r1.f51143c = r4
            java.lang.String r4 = ""
            r1.f51142b = r4
            r1.f51144d = r0
            r3.q0(r1)
        L5a:
            return
        L5b:
            com.apple.android.music.utils.i r3 = com.apple.android.music.utils.C4153i.f51285a
            com.apple.android.music.utils.i$b r0 = com.apple.android.music.utils.C4153i.b.ADD
            r3.getClass()
            com.apple.android.music.utils.C4153i.D(r4, r0)
            return
        L66:
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r4 = new com.apple.android.music.medialibrary.actions.AddToLibraryMLAction
            r4.<init>(r3)
            r3 = 1
            r4.f2833e = r3
            r4.d()
            return
    }

    public static void b(com.apple.android.music.model.PlaylistCollectionItem r2, B6.k r3) {
            long r0 = r3.f907a
            r2.setPersistentId(r0)
            java.lang.String r0 = r3.f908b
            r2.setDescription(r0)
            boolean r0 = r3.f917k
            r2.setInLibrary(r0)
            int r0 = r3.f916j
            r2.setLikeState(r0)
            boolean r0 = r3.f914h
            r2.setEditable(r0)
            boolean r0 = r3.f912f
            r2.setOwner(r0)
            boolean r0 = r3.f910d
            r2.setSmart(r0)
            boolean r0 = r3.f909c
            r2.setIsSmartGenius(r0)
            long r0 = r3.f911e
            r2.setParentPersistentId(r0)
            boolean r0 = r3.l
            r2.setHasCloudArtwork(r0)
            boolean r0 = r3.f915i
            r2.setShareable(r0)
            boolean r3 = r3.f913g
            r2.setSubscribed(r3)
            return
    }

    public static M6.d c(F9.a r6) {
            int r0 = r6.f4104b
            r1 = 0
            if (r0 <= 0) goto L1c
            r2 = 0
            long r4 = r6.f4106d
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 <= 0) goto L1c
            if (r0 <= 0) goto L1c
            r6 = 7
            if (r0 == r6) goto L13
            goto L1c
        L13:
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            M6.d$b r0 = M6.d.b.ID_TYPE_PID
            M6.d r1 = new M6.d
            r1.<init>(r6, r0, r4)
        L1c:
            return r1
    }

    public static p522zh.m d(int r1, java.lang.String r2, boolean r3) {
            r0 = 0
            M6.d r1 = k(r2, r1, r3, r0)
            boolean r2 = t()
            if (r2 != 0) goto L17
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r2 = "MediaLibraryUtil : getBaseContentItemFromML: MediaLibrary is null"
            r1.<init>(r2)
            Mh.h r1 = p522zh.m.e(r1)
            return r1
        L17:
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            zh.m r1 = r2.C(r1, r0)
            F9.i r2 = new F9.i
            r2.<init>()
            Mh.l r1 = r1.h(r2)
            return r1
    }

    public static Dh.e<java.lang.Throwable> e() {
            F9.o$a r0 = F9.o.f4129a
            if (r0 != 0) goto Lb
            F9.o$a r0 = new F9.o$a
            r0.<init>()
            F9.o.f4129a = r0
        Lb:
            F9.o$a r0 = F9.o.f4129a
            return r0
    }

    public static p522zh.m f(int r3, long r4, boolean r6) {
            boolean r0 = t()
            r1 = 0
            if (r0 != 0) goto L10
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            Mh.k r3 = p522zh.m.g(r3)
            return r3
        L10:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r5 = 1
            r0 = 0
            M6.d r4 = k(r4, r3, r5, r0)
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            r0.f13156n = r5
            if (r6 == 0) goto L26
            N6.g$a r6 = N6.g.a.Downloaded
            goto L28
        L26:
            N6.g$a r6 = N6.g.a.None
        L28:
            r0.f13178c = r6
            boolean r6 = p202ja.L0.d()
            if (r6 != 0) goto L49
            com.apple.android.music.storeapi.model.BagConfig r6 = H.C1151a.b()
            if (r6 == 0) goto L3d
            boolean r6 = r6.isExplicitAgeVerificationRequired()
            if (r6 == 0) goto L3d
            goto L49
        L3d:
            N6.d r6 = new N6.d
            r6.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r2 = r6.f13147a
            r2.setRestrictExplicitLyrics(r5)
            r0.f13180e = r6
        L49:
            C3.k r6 = new C3.k
            r6.<init>()
            r2 = 3
            if (r3 == r2) goto L77
            r2 = 5
            if (r3 != r2) goto L55
            goto L77
        L55:
            r2 = 4
            if (r3 != r2) goto L6e
            r0.f13181f = r1
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            N6.f r5 = new N6.f
            r5.<init>(r0)
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r3 = r3.e(r4, r5)
            Mh.l r3 = r3.h(r6)
            return r3
        L6e:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            Mh.k r3 = p522zh.m.g(r3)
            return r3
        L77:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            N6.f r5 = new N6.f
            r5.<init>(r0)
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r3 = r3.d(r4, r5)
            Mh.l r3 = r3.h(r6)
            return r3
    }

    public static p522zh.m g(int r4, java.lang.String r5) {
            r0 = 1
            r1 = 0
            M6.d r5 = k(r5, r4, r0, r1)
            boolean r0 = t()
            if (r0 != 0) goto L18
            java.lang.Throwable r4 = new java.lang.Throwable
            java.lang.String r5 = "MediaLibraryUtil : getTracksFromML: MediaLibrary is null"
            r4.<init>(r5)
            Mh.h r4 = p522zh.m.e(r4)
            return r4
        L18:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r2 = 26
            r3 = 0
            if (r4 == r2) goto L9d
            r2 = 27
            if (r4 == r2) goto L8c
            r2 = 30
            if (r4 == r2) goto L8c
            r2 = 33
            if (r4 == r2) goto L60
            r2 = 36
            if (r4 == r2) goto L8c
            switch(r4) {
                case 1: goto L8c;
                case 2: goto L8c;
                case 3: goto L9d;
                case 4: goto L3e;
                case 5: goto L9d;
                case 6: goto L60;
                default: goto L34;
            }
        L34:
            com.apple.android.mediaservices.utils.b r4 = new com.apple.android.mediaservices.utils.b
            r4.<init>(r1)
            Mh.k r4 = p522zh.m.g(r4)
            return r4
        L3e:
            N6.f$a r4 = new N6.f$a
            r4.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r4.c(r1)
            r4.f13181f = r3
            N6.f r1 = new N6.f
            r1.<init>(r4)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r4 = r0.e(r5, r1)
            F9.h r5 = new F9.h
            r0 = 0
            r5.<init>(r0)
            Mh.l r4 = r4.h(r5)
            return r4
        L60:
            N6.f$a r4 = new N6.f$a
            r4.<init>()
            r4.f13181f = r3
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r4.c(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r4.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeTVShow
            r4.b(r1)
            N6.f r1 = new N6.f
            r1.<init>(r4)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r4 = r0.k(r5, r1)
            F9.g r5 = new F9.g
            r0 = 0
            r5.<init>(r0)
            Mh.l r4 = r4.h(r5)
            return r4
        L8c:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r4 = r0.C(r5, r1)
            F9.e r5 = new F9.e
            r0 = 0
            r5.<init>(r0)
            Mh.l r4 = r4.h(r5)
            return r4
        L9d:
            N6.f$a r4 = new N6.f$a
            r4.<init>()
            r4.f13181f = r3
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r4.c(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r4.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeTVShow
            r4.b(r1)
            N6.f r1 = new N6.f
            r1.<init>(r4)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r4 = r0.d(r5, r1)
            F9.f r5 = new F9.f
            r5.<init>()
            Mh.l r4 = r4.h(r5)
            return r4
    }

    public static M6.d h(int r0, long r1) {
            java.lang.String r1 = java.lang.String.valueOf(r1)
            M6.d r0 = i(r0, r1)
            return r0
    }

    public static M6.d i(int r3, java.lang.String r4) {
            r0 = 1
            if (r3 != 0) goto L4
            r3 = r0
        L4:
            if (r3 == r0) goto L6d
            r0 = 2
            if (r3 == r0) goto L6d
            r0 = 4
            if (r3 == r0) goto L30
            r0 = 14
            if (r3 == r0) goto L7b
            r0 = 27
            if (r3 == r0) goto L6d
            r0 = 30
            if (r3 == r0) goto L6d
            r0 = 36
            if (r3 == r0) goto L6d
            r0 = 42
            if (r3 == r0) goto L7b
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = w(r3)
            M6.d$b r0 = M6.d.b.ID_TYPE_PID     // Catch: java.lang.NumberFormatException -> L7b
            long r1 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L7b
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> L7b
            r4.<init>(r3, r0, r1)     // Catch: java.lang.NumberFormatException -> L7b
            return r4
        L30:
            if (r4 == 0) goto L41
            boolean r3 = r4.isEmpty()
            if (r3 != 0) goto L41
            java.lang.String r3 = "pl."
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L41
            goto L51
        L41:
            if (r4 == 0) goto L5b
            boolean r3 = r4.isEmpty()
            if (r3 != 0) goto L5b
            java.lang.String r3 = "p."
            boolean r3 = r4.startsWith(r3)
            if (r3 == 0) goto L5b
        L51:
            M6.d$b r3 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d r1 = new M6.d
            r1.<init>(r0, r3, r4)
            return r1
        L5b:
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r1 = r4.longValue()
            M6.d r4 = new M6.d
            r4.<init>(r0, r3, r1)
            return r4
        L6d:
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NumberFormatException -> L7b
            M6.d$b r0 = M6.d.b.ID_TYPE_PID     // Catch: java.lang.NumberFormatException -> L7b
            long r1 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L7b
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> L7b
            r4.<init>(r3, r0, r1)     // Catch: java.lang.NumberFormatException -> L7b
            return r4
        L7b:
            r3 = 0
            return r3
    }

    public static M6.d j(com.apple.android.music.model.CollectionItemView r4) {
            long r0 = r4.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L1d
            long r2 = r4.getPersistentId()
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r4 = r4.getContentType()
            r2 = 1
            M6.d r4 = k(r0, r4, r2, r1)
            return r4
        L1d:
            java.lang.String r0 = r4.getId()
            int r4 = r4.getContentType()
            r2 = 0
            M6.d r4 = k(r0, r4, r2, r1)
            return r4
    }

    public static M6.d k(java.lang.String r4, int r5, boolean r6, com.apple.android.music.model.BaseContentItem r7) {
            r0 = 1
            if (r5 != 0) goto L4
            r5 = r0
        L4:
            r1 = 0
            if (r5 == r0) goto Lbe
            r0 = 2
            if (r5 == r0) goto Lbe
            r0 = 4
            if (r5 == r0) goto L3d
            r7 = 27
            if (r5 == r7) goto Lbe
            r7 = 30
            if (r5 == r7) goto Lbe
            r7 = 36
            if (r5 == r7) goto Lbe
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(r5)
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            if (r5 != r7) goto L23
            goto Ldc
        L23:
            if (r6 != 0) goto L31
            M6.d$b r6 = M6.d.b.ID_TYPE_STORE_ID     // Catch: java.lang.NumberFormatException -> Ldc
            long r2 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Ldc
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> Ldc
            r4.<init>(r5, r6, r2)     // Catch: java.lang.NumberFormatException -> Ldc
            return r4
        L31:
            M6.d$b r6 = M6.d.b.ID_TYPE_PID     // Catch: java.lang.NumberFormatException -> Ldc
            long r2 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Ldc
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> Ldc
            r4.<init>(r5, r6, r2)     // Catch: java.lang.NumberFormatException -> Ldc
            return r4
        L3d:
            if (r4 != 0) goto L59
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Getting item info with id null "
            r5.<init>(r0)
            if (r7 == 0) goto L4d
            java.lang.String r0 = r7.getTitle()
            goto L4f
        L4d:
            java.lang.String r0 = ""
        L4f:
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            p080dc.c.b(r5)
        L59:
            if (r6 == 0) goto L6d
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r0 = r4.longValue()
            M6.d r4 = new M6.d
            r4.<init>(r6, r5, r0)
            return r4
        L6d:
            if (r4 == 0) goto L87
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L87
            java.lang.String r5 = "pl."
            boolean r5 = r4.contains(r5)
            if (r5 == 0) goto L87
            M6.d$b r5 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d r7 = new M6.d
            r7.<init>(r6, r5, r4)
            return r7
        L87:
            if (r4 == 0) goto La3
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto La3
            boolean r5 = android.text.TextUtils.isDigitsOnly(r4)
            if (r5 == 0) goto La3
            long r4 = java.lang.Long.parseLong(r4)
            M6.d r6 = new M6.d
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r0 = M6.d.b.ID_TYPE_SAGA_ID
            r6.<init>(r7, r0, r4)
            return r6
        La3:
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NumberFormatException -> Lae
            M6.d$b r6 = M6.d.b.ID_TYPE_PID     // Catch: java.lang.NumberFormatException -> Lae
            if (r7 == 0) goto Lb0
            long r2 = r7.getPersistentId()     // Catch: java.lang.NumberFormatException -> Lae
            goto Lb4
        Lae:
            r4 = move-exception
            goto Lba
        Lb0:
            long r2 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Lae
        Lb4:
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> Lae
            r4.<init>(r5, r6, r2)     // Catch: java.lang.NumberFormatException -> Lae
            return r4
        Lba:
            r4.getMessage()
            return r1
        Lbe:
            if (r6 != 0) goto Lce
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NumberFormatException -> Ldc
            M6.d$b r6 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID     // Catch: java.lang.NumberFormatException -> Ldc
            long r2 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Ldc
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> Ldc
            r4.<init>(r5, r6, r2)     // Catch: java.lang.NumberFormatException -> Ldc
            return r4
        Lce:
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NumberFormatException -> Ldc
            M6.d$b r6 = M6.d.b.ID_TYPE_PID     // Catch: java.lang.NumberFormatException -> Ldc
            long r2 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Ldc
            M6.d r4 = new M6.d     // Catch: java.lang.NumberFormatException -> Ldc
            r4.<init>(r5, r6, r2)     // Catch: java.lang.NumberFormatException -> Ldc
            return r4
        Ldc:
            return r1
    }

    public static Kh.o l(p522zh.k r2, p522zh.k r3) {
            Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
            F9.p r1 = new F9.p
            r1.<init>(r2, r3)
            r0.getClass()
            Kh.o r2 = new Kh.o
            r2.<init>(r0, r1)
            return r2
    }

    public static p522zh.m m(int r3, java.lang.String r4) {
            boolean r0 = t()
            if (r0 != 0) goto L11
            r3 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Mh.k r3 = p522zh.m.g(r3)
            return r3
        L11:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            r2 = 0
            M6.d r3 = k(r4, r3, r1, r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r3 = r0.C(r3, r2)
            F9.d r4 = new F9.d
            r0 = 0
            r4.<init>(r0)
            Mh.l r3 = r3.h(r4)
            return r3
    }

    public static p522zh.m<java.lang.Long> n(com.apple.android.music.model.BaseContentItem r4) {
            r0 = 0
            if (r4 == 0) goto L19
            long r2 = r4.getPersistentId()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L19
            long r0 = r4.getPersistentId()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            Mh.k r4 = p522zh.m.g(r4)
            return r4
        L19:
            boolean r2 = t()
            if (r2 != 0) goto L28
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            Mh.k r4 = p522zh.m.g(r4)
            return r4
        L28:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            M6.d r4 = j(r4)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r1 = 0
            zh.m r4 = r0.C(r4, r1)
            F9.b r0 = new F9.b
            r1 = 0
            r0.<init>(r1)
            Mh.l r4 = r4.h(r0)
            return r4
    }

    public static p522zh.m<com.apple.android.medialibrary.results.l> o(java.util.Collection<java.lang.String> r4) {
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            N6.i$a r1 = new N6.i$a
            r1.<init>()
            N6.i$b r2 = N6.i.b.USER_CREATED_PLAYLISTS
            r1.b(r2)
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r4.next()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d r2 = M6.d.b(r3, r2)
            r0.add(r2)
            goto L13
        L29:
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            N6.g r1 = r1.a()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.D(r0, r1)
            return r4
    }

    public static p522zh.m p(int r3, java.lang.Object r4, boolean r5) {
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L14
            java.lang.String r4 = (java.lang.String) r4
            zh.m r4 = m(r3, r4)
            F9.l r0 = new F9.l
            r0.<init>(r3, r5)
            Mh.i r3 = r4.f(r0)
            return r3
        L14:
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            r4 = 3
            if (r3 == r4) goto L2a
            r4 = 4
            if (r3 == r4) goto L2a
            r4 = 5
            if (r3 == r4) goto L2a
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            Mh.k r3 = p522zh.m.g(r3)
            return r3
        L2a:
            r4 = 1
            zh.m r4 = f(r3, r0, r4)
            zh.l r2 = p502yh.a.a()
            Mh.m r4 = r4.i(r2)
            r2 = 0
            zh.m r3 = f(r3, r0, r2)
            zh.l r0 = p502yh.a.a()
            Mh.m r3 = r3.i(r0)
            F9.m r0 = new F9.m
            r0.<init>(r5)
            zh.m r3 = p522zh.m.m(r3, r4, r0)
            return r3
    }

    public static boolean q(int r1) {
            r0 = 3
            if (r1 == r0) goto L10
            r0 = 4
            if (r1 == r0) goto L10
            r0 = 26
            if (r1 == r0) goto L10
            r0 = 5
            if (r1 != r0) goto Le
            goto L10
        Le:
            r1 = 0
            return r1
        L10:
            r1 = 1
            return r1
    }

    public static boolean r(int r1) {
            if (r1 == 0) goto L25
            boolean r0 = u(r1)
            if (r0 != 0) goto L23
            r0 = 3
            if (r1 == r0) goto L23
            r0 = 4
            if (r1 == r0) goto L23
            r0 = 6
            if (r1 == r0) goto L23
            r0 = 33
            if (r1 == r0) goto L23
            r0 = 26
            if (r1 == r0) goto L23
            r0 = 7
            if (r1 == r0) goto L23
            r0 = 8
            if (r1 == r0) goto L23
            r0 = 5
            if (r1 != r0) goto L25
        L23:
            r1 = 1
            return r1
        L25:
            r1 = 0
            return r1
    }

    public static boolean s(com.apple.android.music.model.BaseContentItem r1) {
            if (r1 == 0) goto L1f
            boolean r0 = A.b.g()
            if (r0 == 0) goto L1f
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L1f
            int r1 = r1.getContentType()
            boolean r1 = r(r1)
            if (r1 == 0) goto L1f
            r1 = 1
            return r1
        L1f:
            r1 = 0
            return r1
    }

    public static boolean t() {
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L44
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L42
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r0 == r1) goto L42
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r0 == r1) goto L42
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.f0()
            if (r0 != 0) goto L42
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.E()
            if (r0 == 0) goto L44
        L42:
            r0 = 1
            return r0
        L44:
            r0 = 0
            return r0
    }

    public static boolean u(int r2) {
            r0 = 1
            if (r2 == r0) goto L19
            r1 = 2
            if (r2 == r1) goto L19
            r1 = 27
            if (r2 == r1) goto L19
            r1 = 31
            if (r2 == r1) goto L19
            r1 = 30
            if (r2 == r1) goto L19
            r1 = 36
            if (r2 != r1) goto L17
            goto L19
        L17:
            r2 = 0
            return r2
        L19:
            return r0
    }

    public static void v(com.apple.android.music.model.BaseContentItem r1, com.apple.android.medialibrary.library.MediaLibrary.f r2, int r3, boolean r4) {
            boolean r0 = s(r1)
            if (r0 != 0) goto L7
            return
        L7:
            D9.p r0 = new D9.p
            r0.<init>(r1, r2, r3)
            r0.f2830i = r4
            r0.d()
            return
    }

    public static final com.apple.android.medialibrary.library.MediaLibrary.e w(int r1) {
            r0 = 26
            if (r1 == r0) goto L2c
            r0 = 27
            if (r1 == r0) goto L29
            r0 = 30
            if (r1 == r0) goto L29
            r0 = 33
            if (r1 == r0) goto L26
            r0 = 36
            if (r1 == r0) goto L29
            switch(r1) {
                case 1: goto L29;
                case 2: goto L29;
                case 3: goto L2c;
                case 4: goto L23;
                case 5: goto L2c;
                case 6: goto L20;
                case 7: goto L1d;
                case 8: goto L1a;
                default: goto L17;
            }
        L17:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            return r1
        L1a:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            return r1
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            return r1
        L20:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            return r1
        L23:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            return r1
        L26:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist
            return r1
        L29:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            return r1
        L2c:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            return r1
    }

    public static p522zh.m<com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView>> x(com.apple.android.music.model.BaseContentItem r2) {
            boolean r0 = t()
            r1 = 0
            if (r0 == 0) goto L32
            boolean r0 = s(r2)
            if (r0 != 0) goto Le
            goto L32
        Le:
            M6.d r2 = j(r2)
            if (r2 != 0) goto L1e
            com.apple.android.mediaservices.utils.b r2 = new com.apple.android.mediaservices.utils.b
            r2.<init>(r1)
            Mh.k r2 = p522zh.m.g(r2)
            return r2
        L1e:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.C(r2, r1)
            F9.c r0 = new F9.c
            r0.<init>()
            Mh.l r2 = r2.h(r0)
            return r2
        L32:
            com.apple.android.mediaservices.utils.b r2 = new com.apple.android.mediaservices.utils.b
            r2.<init>(r1)
            Mh.k r2 = p522zh.m.g(r2)
            return r2
    }

    public static void y(android.content.Context r2, com.apple.android.music.model.BaseContentItem r3, java.lang.String r4) {
            boolean r0 = s(r3)
            if (r0 != 0) goto L7
            return
        L7:
            java.util.Objects.toString(r2)
            D9.c r0 = new D9.c
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r2)
            r0.<init>(r1, r3)
            r2 = 1
            r0.f2831c = r2
            r0.f45401g = r4
            r2 = -1
            r0.f2834f = r2
            r0.d()
            return
    }

    public static void z(com.apple.android.music.model.BaseContentItem r9, boolean r10) {
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            int r0 = r9.getContentType()
            boolean r0 = r(r0)
            if (r0 != 0) goto Ld
            return
        Ld:
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r0 = new com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction
            r2 = 1
            r3 = 0
            r6 = -1
            r7 = -1
            r1 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.d()
            return
    }
}
