package com.apple.android.music.mediaapi.models.internals;

import ek.b;
import fk.k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0014\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "Ljava/io/Serializable;", "Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;", "shareAsset", "<init>", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/ShareAsset;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;", "getShareAsset", "()Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;", "setShareAsset", "getShareAsset$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class ShareAssetResults implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ShareAsset shareAsset;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<ShareAssetResults> serializer() {
            return ShareAssetResults$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShareAssetResults() {
        this((ShareAsset) null, 1, (C5263g) (0 == true ? 1 : 0));
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(ShareAssetResults self, b output, e serialDesc) {
        if (!output.u0(serialDesc) && self.shareAsset == null) {
            return;
        }
        output.Z(serialDesc, 0, ShareAsset$$serializer.INSTANCE, self.shareAsset);
    }

    public final ShareAsset getShareAsset() {
        return this.shareAsset;
    }

    public final void setShareAsset(ShareAsset shareAsset) {
        this.shareAsset = shareAsset;
    }

    public /* synthetic */ ShareAssetResults(int i10, ShareAsset shareAsset, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.shareAsset = null;
        } else {
            this.shareAsset = shareAsset;
        }
    }

    public ShareAssetResults(ShareAsset shareAsset) {
        this.shareAsset = shareAsset;
    }

    public /* synthetic */ ShareAssetResults(ShareAsset shareAsset, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : shareAsset);
    }

    public static /* synthetic */ void getShareAsset$annotations() {
    }
}
