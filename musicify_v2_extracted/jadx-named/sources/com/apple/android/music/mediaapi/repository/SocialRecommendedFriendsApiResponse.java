package com.apple.android.music.mediaapi.repository;

import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0005\u0019\u001a\u001b\u001c\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B%\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "results", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "getResults", "()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "getResults$annotations", "Companion", "Results", "ContactGroup", "ContactEntry", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class SocialRecommendedFriendsApiResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Results results;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SocialRecommendedFriendsApiResponse> serializer() {
            return SocialRecommendedFriendsApiResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018R(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;", "friends", "contacts", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getFriends", "()Ljava/util/List;", "getFriends$annotations", "getContacts", "getContacts$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public static final class ContactGroup {
        private static final InterfaceC10091c<Object>[] $childSerializers;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final List<ContactEntry> contacts;
        private final List<ContactEntry> friends;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final InterfaceC10091c<ContactGroup> serializer() {
                return SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        static {
            SocialRecommendedFriendsApiResponse$ContactEntry$$serializer socialRecommendedFriendsApiResponse$ContactEntry$$serializer = SocialRecommendedFriendsApiResponse$ContactEntry$$serializer.INSTANCE;
            $childSerializers = new InterfaceC10091c[]{new C18545e(socialRecommendedFriendsApiResponse$ContactEntry$$serializer), new C18545e(socialRecommendedFriendsApiResponse$ContactEntry$$serializer)};
        }

        public ContactGroup() {
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(ContactGroup self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
            InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
            if (output.mo24452u0(serialDesc) || self.friends != null) {
                output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.friends);
            }
            if (!output.mo24452u0(serialDesc) && self.contacts == null) {
                return;
            }
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.contacts);
        }

        public final List<ContactEntry> getContacts() {
            return this.contacts;
        }

        public final List<ContactEntry> getFriends() {
            return this.friends;
        }

        public /* synthetic */ ContactGroup(int i10, List list, List list2, C18558k0 c18558k0) {
            if ((i10 & 1) == 0) {
                this.friends = null;
            } else {
                this.friends = list;
            }
            if ((i10 & 2) == 0) {
                this.contacts = null;
            } else {
                this.contacts = list2;
            }
        }

        public static /* synthetic */ void getContacts$annotations() {
        }

        public static /* synthetic */ void getFriends$annotations() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "friendsToFollow", "contactsToInvite", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "getFriendsToFollow", "()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;", "getFriendsToFollow$annotations", "getContactsToInvite", "getContactsToInvite$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public static final class Results {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ContactGroup contactsToInvite;
        private final ContactGroup friendsToFollow;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final InterfaceC10091c<Results> serializer() {
                return SocialRecommendedFriendsApiResponse$Results$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        public Results() {
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(Results self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
            if (output.mo24452u0(serialDesc) || self.friendsToFollow != null) {
                output.mo3434Z(serialDesc, 0, SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE, self.friendsToFollow);
            }
            if (!output.mo24452u0(serialDesc) && self.contactsToInvite == null) {
                return;
            }
            output.mo3434Z(serialDesc, 1, SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE, self.contactsToInvite);
        }

        public final ContactGroup getContactsToInvite() {
            return this.contactsToInvite;
        }

        public final ContactGroup getFriendsToFollow() {
            return this.friendsToFollow;
        }

        public /* synthetic */ Results(int i10, ContactGroup contactGroup, ContactGroup contactGroup2, C18558k0 c18558k0) {
            if ((i10 & 1) == 0) {
                this.friendsToFollow = null;
            } else {
                this.friendsToFollow = contactGroup;
            }
            if ((i10 & 2) == 0) {
                this.contactsToInvite = null;
            } else {
                this.contactsToInvite = contactGroup2;
            }
        }

        public static /* synthetic */ void getContactsToInvite$annotations() {
        }

        public static /* synthetic */ void getFriendsToFollow$annotations() {
        }
    }

    public SocialRecommendedFriendsApiResponse() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(SocialRecommendedFriendsApiResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (!output.mo24452u0(serialDesc) && self.results == null) {
            return;
        }
        output.mo3434Z(serialDesc, 0, SocialRecommendedFriendsApiResponse$Results$$serializer.INSTANCE, self.results);
    }

    public final Results getResults() {
        return this.results;
    }

    public /* synthetic */ SocialRecommendedFriendsApiResponse(int i10, Results results, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.results = null;
        } else {
            this.results = results;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;", "", "<init>", "()V", "", "seen0", "", "contactId", "payload", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getContactId", "()Ljava/lang/String;", "getContactId$annotations", "getPayload", "getPayload$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public static final class ContactEntry {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String contactId;
        private final String payload;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final InterfaceC10091c<ContactEntry> serializer() {
                return SocialRecommendedFriendsApiResponse$ContactEntry$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        public ContactEntry() {
            this.contactId = "";
            this.payload = "";
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(ContactEntry self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
            if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.contactId, "")) {
                output.mo3460w0(serialDesc, 0, self.contactId);
            }
            if (!output.mo24452u0(serialDesc) && C19981l.m26521c(self.payload, "")) {
                return;
            }
            output.mo3460w0(serialDesc, 1, self.payload);
        }

        public final String getContactId() {
            return this.contactId;
        }

        public final String getPayload() {
            return this.payload;
        }

        public /* synthetic */ ContactEntry(int i10, String str, String str2, C18558k0 c18558k0) {
            if ((i10 & 1) == 0) {
                this.contactId = "";
            } else {
                this.contactId = str;
            }
            if ((i10 & 2) == 0) {
                this.payload = "";
            } else {
                this.payload = str2;
            }
        }

        public static /* synthetic */ void getContactId$annotations() {
        }

        public static /* synthetic */ void getPayload$annotations() {
        }
    }

    public static /* synthetic */ void getResults$annotations() {
    }
}
