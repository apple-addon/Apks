package com.apple.android.music.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u0016¨\u0006\""}, d2 = {"Lcom/apple/android/music/data/SocialPlaylistFollowerResponse;", "Lcom/apple/android/music/model/BaseStorePlatformResponse;", "<init>", "()V", "", "seen0", "", "", "ids", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/SocialPlaylistFollowerResponse;Lek/b;Ldk/e;)V", "write$Self", "getItemIds", "()Ljava/util/List;", "getItemCount", "()I", "index", "Lcom/apple/android/music/model/CollectionItemView;", "getItemAtIndex", "(I)Lcom/apple/android/music/model/CollectionItemView;", "Ljava/util/List;", "getIds", "getIds$annotations", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SocialPlaylistFollowerResponse extends com.apple.android.music.model.BaseStorePlatformResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.data.SocialPlaylistFollowerResponse.Companion Companion = null;
    private final java.util.List<java.lang.String> ids;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/SocialPlaylistFollowerResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/SocialPlaylistFollowerResponse;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.data.SocialPlaylistFollowerResponse> serializer() {
                r0 = this;
                com.apple.android.music.data.SocialPlaylistFollowerResponse$$serializer r0 = com.apple.android.music.data.SocialPlaylistFollowerResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.data.SocialPlaylistFollowerResponse$Companion r0 = new com.apple.android.music.data.SocialPlaylistFollowerResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.SocialPlaylistFollowerResponse.Companion = r0
            r0 = 8
            com.apple.android.music.data.SocialPlaylistFollowerResponse.$stable = r0
            fk.e r0 = new fk.e
            fk.o0 r1 = fk.o0.f58340a
            r0.<init>(r1)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.data.SocialPlaylistFollowerResponse.$childSerializers = r1
            return
    }

    public SocialPlaylistFollowerResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SocialPlaylistFollowerResponse(int r1, java.util.List r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.ids = r1
            return
        Lb:
            r0.ids = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.data.SocialPlaylistFollowerResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ void getIds$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.data.SocialPlaylistFollowerResponse r2, ek.b r3, p088dk.e r4) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.data.SocialPlaylistFollowerResponse.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.List<java.lang.String> r1 = r2.ids
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.List<java.lang.String> r2 = r2.ids
            r3.Z(r4, r1, r0, r2)
        L15:
            return
    }

    public final java.util.List<java.lang.String> getIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.ids
            return r0
    }

    @Override // Z6.c, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r2) {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.ids
            if (r0 == 0) goto L17
            java.lang.Object r2 = p042bi.v.e0(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L17
            java.util.Map r1 = r1.getStorePlatformData()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L17:
            r1 = 0
            return r1
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.ids
            if (r0 == 0) goto L9
            int r0 = r0.size()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public /* bridge */ /* synthetic */ java.util.Collection getItemIds() {
            r0 = this;
            java.util.List r0 = r0.getItemIds()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.List<java.lang.String> getItemIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.ids
            if (r0 != 0) goto L6
            bi.x r0 = p042bi.x.f36258a
        L6:
            return r0
    }
}
