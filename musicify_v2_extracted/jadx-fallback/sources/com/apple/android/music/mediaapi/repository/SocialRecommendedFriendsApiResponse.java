package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0005\u0019\u001a\u001b\u001c\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B%\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "results", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "getResults", "()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "getResults$annotations", "Companion", "Results", "ContactGroup", "ContactEntry", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SocialRecommendedFriendsApiResponse {
    public static final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Companion Companion = null;
    private final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;", "", "<init>", "()V", "", "seen0", "", "contactId", "payload", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getContactId", "()Ljava/lang/String;", "getContactId$annotations", "getPayload", "getPayload$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class ContactEntry {
        public static final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry.Companion Companion = null;
        private final java.lang.String contactId;
        private final java.lang.String payload;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry> serializer() {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry$Companion r0 = new com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry.Companion = r0
                return
        }

        public ContactEntry() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.contactId = r0
                r1.payload = r0
                return
        }

        public /* synthetic */ ContactEntry(int r2, java.lang.String r3, java.lang.String r4, fk.k0 r5) {
                r1 = this;
                r1.<init>()
                r5 = r2 & 1
                java.lang.String r0 = ""
                if (r5 != 0) goto Lc
                r1.contactId = r0
                goto Le
            Lc:
                r1.contactId = r3
            Le:
                r2 = r2 & 2
                if (r2 != 0) goto L15
                r1.payload = r0
                return
            L15:
                r1.payload = r4
                return
        }

        public static /* synthetic */ void getContactId$annotations() {
                return
        }

        public static /* synthetic */ void getPayload$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry r3, ek.b r4, p088dk.e r5) {
                boolean r0 = r4.u0(r5)
                java.lang.String r1 = ""
                if (r0 == 0) goto L9
                goto L11
            L9:
                java.lang.String r0 = r3.contactId
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L17
            L11:
                java.lang.String r0 = r3.contactId
                r2 = 0
                r4.w0(r5, r2, r0)
            L17:
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L1e
                goto L26
            L1e:
                java.lang.String r0 = r3.payload
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2c
            L26:
                java.lang.String r3 = r3.payload
                r0 = 1
                r4.w0(r5, r0, r3)
            L2c:
                return
        }

        public final java.lang.String getContactId() {
                r0 = this;
                java.lang.String r0 = r0.contactId
                return r0
        }

        public final java.lang.String getPayload() {
                r0 = this;
                java.lang.String r0 = r0.payload
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018R(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;", "friends", "contacts", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getFriends", "()Ljava/util/List;", "getFriends$annotations", "getContacts", "getContacts$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class ContactGroup {
        private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
        public static final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup.Companion Companion = null;
        private final java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry> contacts;
        private final java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry> friends;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup> serializer() {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$Companion r0 = new com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup.Companion = r0
                fk.e r0 = new fk.e
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry$$serializer r1 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry$$serializer.INSTANCE
                r0.<init>(r1)
                fk.e r2 = new fk.e
                r2.<init>(r1)
                r1 = 2
                bk.c[] r1 = new p044bk.c[r1]
                r3 = 0
                r1[r3] = r0
                r0 = 1
                r1[r0] = r2
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup.$childSerializers = r1
                return
        }

        public ContactGroup() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ ContactGroup(int r2, java.util.List r3, java.util.List r4, fk.k0 r5) {
                r1 = this;
                r1.<init>()
                r5 = r2 & 1
                r0 = 0
                if (r5 != 0) goto Lb
                r1.friends = r0
                goto Ld
            Lb:
                r1.friends = r3
            Ld:
                r2 = r2 & 2
                if (r2 != 0) goto L14
                r1.contacts = r0
                return
            L14:
                r1.contacts = r4
                return
        }

        public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup.$childSerializers
                return r0
        }

        public static /* synthetic */ void getContacts$annotations() {
                return
        }

        public static /* synthetic */ void getFriends$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup r4, ek.b r5, p088dk.e r6) {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup.$childSerializers
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L9
                goto Ld
            L9:
                java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry> r1 = r4.friends
                if (r1 == 0) goto L15
            Ld:
                r1 = 0
                r2 = r0[r1]
                java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry> r3 = r4.friends
                r5.Z(r6, r1, r2, r3)
            L15:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L1c
                goto L20
            L1c:
                java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry> r1 = r4.contacts
                if (r1 == 0) goto L28
            L20:
                r1 = 1
                r0 = r0[r1]
                java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry> r4 = r4.contacts
                r5.Z(r6, r1, r0, r4)
            L28:
                return
        }

        public final java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry> getContacts() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry> r0 = r0.contacts
                return r0
        }

        public final java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry> getFriends() {
                r0 = this;
                java.util.List<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry> r0 = r0.friends
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "friendsToFollow", "contactsToInvite", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "getFriendsToFollow", "()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "getFriendsToFollow$annotations", "getContactsToInvite", "getContactsToInvite$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class Results {
        public static final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results.Companion Companion = null;
        private final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup contactsToInvite;
        private final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup friendsToFollow;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results> serializer() {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$Companion r0 = new com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results.Companion = r0
                return
        }

        public Results() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Results(int r2, com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup r3, com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup r4, fk.k0 r5) {
                r1 = this;
                r1.<init>()
                r5 = r2 & 1
                r0 = 0
                if (r5 != 0) goto Lb
                r1.friendsToFollow = r0
                goto Ld
            Lb:
                r1.friendsToFollow = r3
            Ld:
                r2 = r2 & 2
                if (r2 != 0) goto L14
                r1.contactsToInvite = r0
                return
            L14:
                r1.contactsToInvite = r4
                return
        }

        public static /* synthetic */ void getContactsToInvite$annotations() {
                return
        }

        public static /* synthetic */ void getFriendsToFollow$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results r3, ek.b r4, p088dk.e r5) {
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L7
                goto Lb
            L7:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r0 = r3.friendsToFollow
                if (r0 == 0) goto L13
            Lb:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r1 = r3.friendsToFollow
                r2 = 0
                r4.Z(r5, r2, r0, r1)
            L13:
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L1a
                goto L1e
            L1a:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r0 = r3.contactsToInvite
                if (r0 == 0) goto L26
            L1e:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r3 = r3.contactsToInvite
                r1 = 1
                r4.Z(r5, r1, r0, r3)
            L26:
                return
        }

        public final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup getContactsToInvite() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r0 = r0.contactsToInvite
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup getFriendsToFollow() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r0 = r0.friendsToFollow
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Companion = r0
            return
    }

    public SocialRecommendedFriendsApiResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SocialRecommendedFriendsApiResponse(int r1, com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.results = r1
            return
        Lb:
            r0.results = r2
            return
    }

    public static /* synthetic */ void getResults$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r0 = r2.results
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.INSTANCE
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r2 = r2.results
            r1 = 0
            r3.Z(r4, r1, r0, r2)
        L13:
            return
    }

    public final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r0 = r0.results
            return r0
    }
}
