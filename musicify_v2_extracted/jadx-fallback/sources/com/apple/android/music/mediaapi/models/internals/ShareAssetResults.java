package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0014\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "Ljava/io/Serializable;", "Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;", "shareAsset", "<init>", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/ShareAsset;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;", "getShareAsset", "()Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;", "setShareAsset", "getShareAsset$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ShareAssetResults implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.ShareAssetResults.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.internals.ShareAsset shareAsset;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.ShareAssetResults> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults$Companion r0 = new com.apple.android.music.mediaapi.models.internals.ShareAssetResults$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults.Companion = r0
            return
    }

    public ShareAssetResults() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ ShareAssetResults(int r1, com.apple.android.music.mediaapi.models.internals.ShareAsset r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.shareAsset = r1
            return
        Lb:
            r0.shareAsset = r2
            return
    }

    public ShareAssetResults(com.apple.android.music.mediaapi.models.internals.ShareAsset r1) {
            r0 = this;
            r0.<init>()
            r0.shareAsset = r1
            return
    }

    public /* synthetic */ ShareAssetResults(com.apple.android.music.mediaapi.models.internals.ShareAsset r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void getShareAsset$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.ShareAssetResults r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.models.internals.ShareAsset r0 = r2.shareAsset
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.models.internals.ShareAsset$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ShareAsset$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.ShareAsset r2 = r2.shareAsset
            r1 = 0
            r3.Z(r4, r1, r0, r2)
        L13:
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.ShareAsset getShareAsset() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ShareAsset r0 = r0.shareAsset
            return r0
    }

    public final void setShareAsset(com.apple.android.music.mediaapi.models.internals.ShareAsset r1) {
            r0 = this;
            r0.shareAsset = r1
            return
    }
}
