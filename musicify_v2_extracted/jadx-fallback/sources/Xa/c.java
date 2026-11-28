package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Xa.c.a> {
        private static final /* synthetic */ Xa.c.a[] $VALUES = null;
        public static final Xa.c.a approve = null;
        public static final Xa.c.a approveAll = null;
        public static final Xa.c.a cancel = null;
        public static final Xa.c.a decline = null;

        static {
                Xa.c$a r0 = new Xa.c$a
                java.lang.String r1 = "cancel"
                r2 = 0
                r0.<init>(r1, r2)
                Xa.c.a.cancel = r0
                Xa.c$a r1 = new Xa.c$a
                java.lang.String r2 = "approve"
                r3 = 1
                r1.<init>(r2, r3)
                Xa.c.a.approve = r1
                Xa.c$a r2 = new Xa.c$a
                java.lang.String r3 = "decline"
                r4 = 2
                r2.<init>(r3, r4)
                Xa.c.a.decline = r2
                Xa.c$a r3 = new Xa.c$a
                java.lang.String r4 = "approveAll"
                r5 = 3
                r3.<init>(r4, r5)
                Xa.c.a.approveAll = r3
                Xa.c$a[] r0 = new Xa.c.a[]{r0, r1, r2, r3}
                Xa.c.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Xa.c.a valueOf(java.lang.String r1) {
                java.lang.Class<Xa.c$a> r0 = Xa.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Xa.c$a r1 = (Xa.c.a) r1
                return r1
        }

        public static Xa.c.a[] values() {
                Xa.c$a[] r0 = Xa.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Xa.c$a[] r0 = (Xa.c.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Xa.c.b> {
        private static final /* synthetic */ Xa.c.b[] $VALUES = null;
        public static final Xa.c.b hide = null;
        public static final Xa.c.b unhide = null;

        static {
                Xa.c$b r0 = new Xa.c$b
                java.lang.String r1 = "hide"
                r2 = 0
                r0.<init>(r1, r2)
                Xa.c.b.hide = r0
                Xa.c$b r1 = new Xa.c$b
                java.lang.String r2 = "unhide"
                r3 = 1
                r1.<init>(r2, r3)
                Xa.c.b.unhide = r1
                Xa.c$b[] r0 = new Xa.c.b[]{r0, r1}
                Xa.c.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Xa.c.b valueOf(java.lang.String r1) {
                java.lang.Class<Xa.c$b> r0 = Xa.c.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Xa.c$b r1 = (Xa.c.b) r1
                return r1
        }

        public static Xa.c.b[] values() {
                Xa.c$b[] r0 = Xa.c.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Xa.c$b[] r0 = (Xa.c.b[]) r0
                return r0
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a(com.apple.android.music.model.PageModule r7, java.util.List<com.apple.android.music.model.SocialNetwork> r8) {
            java.util.Map r0 = r7.getRecommendedProfilesToSocialNetworks()
            java.util.Map r1 = r7.getRecommendedProfilesToSocialNetworks()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L64
            r1 = 0
        Lf:
            int r2 = r7.getItemCount()
            if (r1 >= r2) goto L64
            com.apple.android.music.model.CollectionItemView r2 = r7.getItemAtIndex(r1)
            java.lang.String r3 = r2.getId()
            boolean r3 = r0.containsKey(r3)
            if (r3 == 0) goto L61
            boolean r3 = r2 instanceof com.apple.android.music.model.SocialProfile
            if (r3 == 0) goto L61
            java.lang.String r3 = r2.getId()
            java.lang.Object r3 = r0.get(r3)
            com.apple.android.music.model.PageModuleExtras r3 = (com.apple.android.music.model.PageModuleExtras) r3
            com.apple.android.music.model.SocialProfile r2 = (com.apple.android.music.model.SocialProfile) r2
            java.lang.String r4 = r3.getReason()
            r2.setSecondarySubTitle(r4)
            if (r8 == 0) goto L61
            java.lang.String r3 = r3.getSource()
            java.util.Iterator r4 = r8.iterator()
        L44:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L61
            java.lang.Object r5 = r4.next()
            com.apple.android.music.model.SocialNetwork r5 = (com.apple.android.music.model.SocialNetwork) r5
            java.lang.String r6 = r5.getName()
            boolean r6 = r6.equals(r3)
            if (r6 == 0) goto L44
            java.lang.String r3 = r5.getImageUrl()
            r2.setNetworkBadgeUrl(r3)
        L61:
            int r1 = r1 + 1
            goto Lf
        L64:
            java.util.List r7 = r7.getChildren()
            java.util.Iterator r7 = r7.iterator()
        L6c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r7.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            a(r0, r8)
            goto L6c
        L7c:
            return
    }

    public static com.apple.android.music.model.SocialProfile b(com.apple.android.music.model.Contact r2, com.apple.android.music.model.ContactRequestBodyModel r3, boolean r4) {
            com.apple.android.music.model.SocialProfile r0 = new com.apple.android.music.model.SocialProfile
            r0.<init>()
            java.lang.String r1 = r2.getStringForDisplay()
            r0.setCaption(r1)
            boolean r1 = r2.isPrivate()
            r0.setPrivate(r1)
            java.lang.String r1 = r2.getSocialProfileId()
            r0.setId(r1)
            r0.setContactDetails(r3)
            java.lang.String r1 = r2.getProfileImage()
            if (r1 == 0) goto L2b
            java.lang.String r1 = r2.getProfileImage()
            r0.setImageUrl(r1)
            goto L34
        L2b:
            if (r3 == 0) goto L34
            java.lang.String r1 = r3.getImageUrl()
            r0.setImageUrl(r1)
        L34:
            java.lang.String r1 = r2.getName()
            if (r1 == 0) goto L42
            java.lang.String r3 = r2.getName()
            r0.setTitle(r3)
            goto L49
        L42:
            java.lang.String r3 = r3.getName()
            r0.setTitle(r3)
        L49:
            java.lang.String r2 = r2.getStringForDisplay()
            r0.setSecondarySubTitle(r2)
            if (r4 == 0) goto L55
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            goto L57
        L55:
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
        L57:
            r0.setSocialProfileFollowStatus(r2)
            return r0
    }

    public static com.apple.android.music.storeapi.model.UserProfile c() {
            long r0 = J3.F.b()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r2 = r2.i()
            com.apple.android.music.storeapi.model.UserProfile r0 = r2.userProfile(r0)
            return r0
    }

    public static java.util.ArrayList d(java.util.Map r5, java.util.Map r6, java.util.List r7, boolean r8) {
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            if (r7 == 0) goto Ldd
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto Ldd
            java.util.Iterator r7 = r7.iterator()
        L11:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Ldd
            java.lang.Object r1 = r7.next()
            com.apple.android.music.model.Contact r1 = (com.apple.android.music.model.Contact) r1
            boolean r2 = r1.isHashedContact()
            if (r2 == 0) goto La0
            java.lang.String r2 = r1.getContactId()
            java.lang.Object r2 = r6.get(r2)
            com.apple.android.music.model.ContactHash r2 = (com.apple.android.music.model.ContactHash) r2
            if (r2 == 0) goto L11
            java.lang.String r3 = r2.fullHash
            if (r3 != 0) goto L34
            goto L11
        L34:
            java.lang.String r1 = r1.getPayload()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.String r3 = r2.fullHash     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            Za.b$b r4 = Za.b.EnumC0319b.AES_256     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.String r1 = Za.b.b(r1, r3, r4)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            if (r5 == 0) goto L11
            boolean r3 = r5.isEmpty()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            if (r3 != 0) goto L11
            int r3 = r1.length()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            if (r3 == 0) goto L11
            com.apple.android.music.model.Contact r1 = com.apple.android.music.utils.B0.b(r1)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            if (r8 == 0) goto L7c
            java.lang.String r3 = r2.localContactId     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.Object r3 = r5.get(r3)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            com.apple.android.music.model.ContactRequestBodyModel r3 = (com.apple.android.music.model.ContactRequestBodyModel) r3     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.String r4 = r3.getId()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            boolean r4 = r0.containsKey(r4)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            if (r4 != 0) goto L11
            java.lang.String r3 = r3.getId()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.String r2 = r2.localContactId     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.Object r2 = r5.get(r2)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            com.apple.android.music.model.ContactRequestBodyModel r2 = (com.apple.android.music.model.ContactRequestBodyModel) r2     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            com.apple.android.music.model.SocialProfile r1 = b(r1, r2, r8)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            r0.put(r3, r1)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            goto L11
        L7a:
            r1 = move-exception
            goto L9b
        L7c:
            java.lang.String r3 = r1.getSocialProfileId()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            boolean r3 = r0.containsKey(r3)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            if (r3 != 0) goto L11
            java.lang.String r3 = r1.getSocialProfileId()     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.String r2 = r2.localContactId     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            java.lang.Object r2 = r5.get(r2)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            com.apple.android.music.model.ContactRequestBodyModel r2 = (com.apple.android.music.model.ContactRequestBodyModel) r2     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            com.apple.android.music.model.SocialProfile r1 = b(r1, r2, r8)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            r0.put(r3, r1)     // Catch: Za.a -> L11 java.lang.Exception -> L7a
            goto L11
        L9b:
            r1.getMessage()
            goto L11
        La0:
            r2 = 0
            if (r8 == 0) goto Lc0
            java.lang.String r3 = r1.getSocialProfileId()
            if (r3 == 0) goto L11
            java.lang.String r3 = r1.getSocialProfileId()
            boolean r3 = r0.containsKey(r3)
            if (r3 != 0) goto L11
            java.lang.String r3 = r1.getSocialProfileId()
            com.apple.android.music.model.SocialProfile r1 = b(r1, r2, r8)
            r0.put(r3, r1)
            goto L11
        Lc0:
            java.lang.String r3 = r1.getSocialProfileId()
            if (r3 == 0) goto L11
            java.lang.String r3 = r1.getSocialProfileId()
            boolean r3 = r0.containsKey(r3)
            if (r3 != 0) goto L11
            java.lang.String r3 = r1.getSocialProfileId()
            com.apple.android.music.model.SocialProfile r1 = b(r1, r2, r8)
            r0.put(r3, r1)
            goto L11
        Ldd:
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.Collection r6 = r0.values()
            r5.<init>(r6)
            return r5
    }

    public static boolean e() {
            boolean r0 = A.b.g()
            if (r0 != 0) goto L7
            goto L1f
        L7:
            boolean r0 = p202ja.T0.a()
            if (r0 == 0) goto L1f
            boolean r0 = p202ja.a1.k()
            if (r0 == 0) goto L14
            goto L1f
        L14:
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L1f
            boolean r0 = r0.isAMFEnabled()
            return r0
        L1f:
            r0 = 0
            return r0
    }

    public static Mh.a f(java.lang.String r2, java.lang.String r3) {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "id"
            r0.put(r1, r2)     // Catch: org.json.JSONException -> La
        La:
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "jsonBody"
            kotlin.jvm.internal.l.g(r2, r0)
            kb.y r0 = new kb.y
            r0.<init>(r3, r2)
            Mh.a r2 = new Mh.a
            r2.<init>(r0)
            return r2
    }

    public static Mh.a g(com.apple.android.music.model.SocialProfileAdditionalSettings r3) {
            java.lang.String r3 = com.apple.android.music.utils.B0.v(r3)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "listeningToSettings"
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L13
            r2.<init>(r3)     // Catch: org.json.JSONException -> L13
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L13
        L13:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "jsonBody"
            kotlin.jvm.internal.l.g(r3, r0)
            kb.z r0 = new kb.z
            r0.<init>(r3)
            Mh.a r3 = new Mh.a
            r3.<init>(r0)
            return r3
    }
}
