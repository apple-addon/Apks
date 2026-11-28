package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse.Results.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class SocialRecommendedFriendsApiResponse$Results$$serializer implements fk.C<com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results> {
    public static final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer r0 = new com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results"
            r3 = 2
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "friendsToFollow"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "contactsToInvite"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.descriptor = r1
            return
    }

    private SocialRecommendedFriendsApiResponse$Results$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r3 = this;
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer r3 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE
            bk.c r0 = p066ck.a.b(r3)
            bk.c r3 = p066ck.a.b(r3)
            r1 = 2
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 1
            r1[r0] = r3
            return r1
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results deserialize(ek.c r10) {
            r9 = this;
            java.lang.String r9 = "decoder"
            kotlin.jvm.internal.l.g(r10, r9)
            dk.e r9 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.descriptor
            ek.a r10 = r10.e(r9)
            r0 = 1
            r1 = 0
            r2 = 0
            r3 = r0
            r4 = r1
            r5 = r2
            r6 = r5
        L12:
            if (r3 == 0) goto L3d
            int r7 = r10.v0(r9)
            r8 = -1
            if (r7 == r8) goto L3b
            if (r7 == 0) goto L30
            if (r7 != r0) goto L2a
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer r7 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE
            java.lang.Object r6 = r10.z0(r9, r0, r7, r6)
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r6 = (com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup) r6
            r4 = r4 | 2
            goto L12
        L2a:
            bk.k r9 = new bk.k
            r9.<init>(r7)
            throw r9
        L30:
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer r7 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE
            java.lang.Object r5 = r10.z0(r9, r1, r7, r5)
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r5 = (com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactGroup) r5
            r4 = r4 | 1
            goto L12
        L3b:
            r3 = r1
            goto L12
        L3d:
            r10.c(r9)
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r9 = new com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results
            r9.<init>(r4, r5, r6, r2)
            return r9
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r2 = (com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results) r2
            r0.serialize(r1, r2)
            return
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
            r0 = this;
            bk.c<?>[] r0 = fk.C4960c0.f58308a
            return r0
    }
}
