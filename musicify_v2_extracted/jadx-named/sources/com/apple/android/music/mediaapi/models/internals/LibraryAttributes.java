package com.apple.android.music.mediaapi.models.internals;

import bi.C10055G;
import bi.C10086y;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.ArtworkVariantsInfo$$serializer;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p234L0.C3408a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b4\b\u0017\u0018\u0000 W2\u00020\u0001:\u0002XWB¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001bB©\u0001\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001fJ'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b\t\u00105\"\u0004\b8\u00107R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b9\u0010*\"\u0004\b:\u0010\u001bR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\bB\u0010.\"\u0004\bC\u00100R.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00103\u001a\u0004\b\u0014\u00105\"\u0004\bN\u00107R\"\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00103\u001a\u0004\b\u0015\u00105\"\u0004\bO\u00107R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010;\u001a\u0004\bP\u0010=\"\u0004\bQ\u0010?R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006Y"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "Ljava/io/Serializable;", "", "persistentId", "", "cloudId", "universalCloudId", "", "inMyLibrary", "isDownloaded", "fileSize", "", "likeState", "pinAction", "fetchableArtworkToken", "", "Lcom/apple/android/music/model/ArtworkVariantType;", "allArtworkTokens", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "artworkVariants", "isPublic", "isSubscribed", "actionButtonState", "", "relevanceScore", "<init>", "(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZID)V", "(J)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Lek/b;Ldk/e;)V", "J", "getPersistentId", "()J", "setPersistentId", "Ljava/lang/String;", "getCloudId", "()Ljava/lang/String;", "setCloudId", "(Ljava/lang/String;)V", "getUniversalCloudId", "setUniversalCloudId", "Z", "getInMyLibrary", "()Z", "setInMyLibrary", "(Z)V", "setDownloaded", "getFileSize", "setFileSize", "I", "getLikeState", "()I", "setLikeState", "(I)V", "getPinAction", "setPinAction", "getFetchableArtworkToken", "setFetchableArtworkToken", "Ljava/util/Map;", "getAllArtworkTokens", "()Ljava/util/Map;", "setAllArtworkTokens", "(Ljava/util/Map;)V", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "getArtworkVariants", "()Lcom/apple/android/music/model/ArtworkVariantsInfo;", "setArtworkVariants", "(Lcom/apple/android/music/model/ArtworkVariantsInfo;)V", "setPublic", "setSubscribed", "getActionButtonState", "setActionButtonState", "D", "getRelevanceScore", "()D", "setRelevanceScore", "(D)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class LibraryAttributes implements Serializable {
    private int actionButtonState;
    private Map<ArtworkVariantType, String> allArtworkTokens;
    private ArtworkVariantsInfo artworkVariants;
    private String cloudId;
    private String fetchableArtworkToken;
    private long fileSize;
    private boolean inMyLibrary;
    private boolean isDownloaded;
    private boolean isPublic;
    private boolean isSubscribed;
    private int likeState;
    private long persistentId;
    private int pinAction;
    private double relevanceScore;
    private String universalCloudId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, new C18523L(C3408a.m5306k("com.apple.android.music.model.ArtworkVariantType", ArtworkVariantType.values()), C18566o0.f59891a), null, null, null, null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<LibraryAttributes> serializer() {
            return LibraryAttributes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public LibraryAttributes(int i10, long j10, String str, String str2, boolean z10, boolean z11, long j11, int i11, int i12, String str3, Map map, ArtworkVariantsInfo artworkVariantsInfo, boolean z12, boolean z13, int i13, double d10, C18558k0 c18558k0) {
        Map mapM14318o;
        if (1 != (i10 & 1)) {
            C2933e.m4762h(i10, 1, LibraryAttributes$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.persistentId = j10;
        if ((i10 & 2) == 0) {
            this.cloudId = null;
        } else {
            this.cloudId = str;
        }
        if ((i10 & 4) == 0) {
            this.universalCloudId = null;
        } else {
            this.universalCloudId = str2;
        }
        if ((i10 & 8) == 0) {
            this.inMyLibrary = false;
        } else {
            this.inMyLibrary = z10;
        }
        if ((i10 & 16) == 0) {
            this.isDownloaded = false;
        } else {
            this.isDownloaded = z11;
        }
        if ((i10 & 32) == 0) {
            this.fileSize = 0L;
        } else {
            this.fileSize = j11;
        }
        if ((i10 & 64) == 0) {
            this.likeState = 0;
        } else {
            this.likeState = i11;
        }
        if ((i10 & 128) == 0) {
            this.pinAction = 0;
        } else {
            this.pinAction = i12;
        }
        if ((i10 & 256) == 0) {
            this.fetchableArtworkToken = null;
        } else {
            this.fetchableArtworkToken = str3;
        }
        if ((i10 & 512) == 0) {
            String str4 = this.fetchableArtworkToken;
            mapM14318o = str4 != null ? C10055G.m14318o(new Pair(ArtworkVariantType.DEFAULT, str4)) : C10086y.f36820a;
        } else {
            mapM14318o = map;
        }
        this.allArtworkTokens = mapM14318o;
        if ((i10 & 1024) == 0) {
            this.artworkVariants = null;
        } else {
            this.artworkVariants = artworkVariantsInfo;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.isPublic = false;
        } else {
            this.isPublic = z12;
        }
        if ((i10 & 4096) == 0) {
            this.isSubscribed = false;
        } else {
            this.isSubscribed = z13;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.actionButtonState = 0;
        } else {
            this.actionButtonState = i13;
        }
        this.relevanceScore = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 ? 0.0d : d10;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    public static final void write$Self(LibraryAttributes self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        output.mo3431S(serialDesc, 0, self.persistentId);
        if (output.mo24452u0(serialDesc) || self.cloudId != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.cloudId);
        }
        if (output.mo24452u0(serialDesc) || self.universalCloudId != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.universalCloudId);
        }
        if (output.mo24452u0(serialDesc) || self.inMyLibrary) {
            output.mo3462y(serialDesc, 3, self.inMyLibrary);
        }
        if (output.mo24452u0(serialDesc) || self.isDownloaded) {
            output.mo3462y(serialDesc, 4, self.isDownloaded);
        }
        if (output.mo24452u0(serialDesc) || self.fileSize != 0) {
            output.mo3431S(serialDesc, 5, self.fileSize);
        }
        if (output.mo24452u0(serialDesc) || self.likeState != 0) {
            output.mo3433Y(6, self.likeState, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.pinAction != 0) {
            output.mo3433Y(7, self.pinAction, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.fetchableArtworkToken != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.fetchableArtworkToken);
        }
        if (output.mo24452u0(serialDesc)) {
            output.mo3458v(serialDesc, 9, interfaceC10091cArr[9], self.allArtworkTokens);
        } else {
            Map<ArtworkVariantType, String> map = self.allArtworkTokens;
            String str = self.fetchableArtworkToken;
            if (!C19981l.m26521c(map, str != null ? C10055G.m14318o(new Pair(ArtworkVariantType.DEFAULT, str)) : C10086y.f36820a)) {
                output.mo3458v(serialDesc, 9, interfaceC10091cArr[9], self.allArtworkTokens);
            }
        }
        if (output.mo24452u0(serialDesc) || self.artworkVariants != null) {
            output.mo3434Z(serialDesc, 10, ArtworkVariantsInfo$$serializer.INSTANCE, self.artworkVariants);
        }
        if (output.mo24452u0(serialDesc) || self.isPublic) {
            output.mo3462y(serialDesc, 11, self.isPublic);
        }
        if (output.mo24452u0(serialDesc) || self.isSubscribed) {
            output.mo3462y(serialDesc, 12, self.isSubscribed);
        }
        if (output.mo24452u0(serialDesc) || self.actionButtonState != 0) {
            output.mo3433Y(13, self.actionButtonState, serialDesc);
        }
        if (!output.mo24452u0(serialDesc) && Double.compare(self.relevanceScore, 0.0d) == 0) {
            return;
        }
        output.mo3430N(serialDesc, 14, self.relevanceScore);
    }

    public final int getActionButtonState() {
        return this.actionButtonState;
    }

    public final Map<ArtworkVariantType, String> getAllArtworkTokens() {
        return this.allArtworkTokens;
    }

    public final ArtworkVariantsInfo getArtworkVariants() {
        return this.artworkVariants;
    }

    public final String getCloudId() {
        return this.cloudId;
    }

    public final String getFetchableArtworkToken() {
        return this.fetchableArtworkToken;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final boolean getInMyLibrary() {
        return this.inMyLibrary;
    }

    public final int getLikeState() {
        return this.likeState;
    }

    public final long getPersistentId() {
        return this.persistentId;
    }

    public final int getPinAction() {
        return this.pinAction;
    }

    public final double getRelevanceScore() {
        return this.relevanceScore;
    }

    public final String getUniversalCloudId() {
        return this.universalCloudId;
    }

    /* JADX INFO: renamed from: isDownloaded, reason: from getter */
    public final boolean getIsDownloaded() {
        return this.isDownloaded;
    }

    /* JADX INFO: renamed from: isPublic, reason: from getter */
    public final boolean getIsPublic() {
        return this.isPublic;
    }

    /* JADX INFO: renamed from: isSubscribed, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    public final void setActionButtonState(int i10) {
        this.actionButtonState = i10;
    }

    public final void setAllArtworkTokens(Map<ArtworkVariantType, String> map) {
        C19981l.m26525g(map, "<set-?>");
        this.allArtworkTokens = map;
    }

    public final void setArtworkVariants(ArtworkVariantsInfo artworkVariantsInfo) {
        this.artworkVariants = artworkVariantsInfo;
    }

    public final void setCloudId(String str) {
        this.cloudId = str;
    }

    public final void setDownloaded(boolean z10) {
        this.isDownloaded = z10;
    }

    public final void setFetchableArtworkToken(String str) {
        this.fetchableArtworkToken = str;
    }

    public final void setFileSize(long j10) {
        this.fileSize = j10;
    }

    public final void setInMyLibrary(boolean z10) {
        this.inMyLibrary = z10;
    }

    public final void setLikeState(int i10) {
        this.likeState = i10;
    }

    public final void setPersistentId(long j10) {
        this.persistentId = j10;
    }

    public final void setPinAction(int i10) {
        this.pinAction = i10;
    }

    public final void setPublic(boolean z10) {
        this.isPublic = z10;
    }

    public final void setRelevanceScore(double d10) {
        this.relevanceScore = d10;
    }

    public final void setSubscribed(boolean z10) {
        this.isSubscribed = z10;
    }

    public final void setUniversalCloudId(String str) {
        this.universalCloudId = str;
    }

    public LibraryAttributes(long j10, String str, String str2, boolean z10, boolean z11, long j11, int i10, int i11, String str3, Map<ArtworkVariantType, String> allArtworkTokens, ArtworkVariantsInfo artworkVariantsInfo, boolean z12, boolean z13, int i12, double d10) {
        C19981l.m26525g(allArtworkTokens, "allArtworkTokens");
        this.persistentId = j10;
        this.cloudId = str;
        this.universalCloudId = str2;
        this.inMyLibrary = z10;
        this.isDownloaded = z11;
        this.fileSize = j11;
        this.likeState = i10;
        this.pinAction = i11;
        this.fetchableArtworkToken = str3;
        this.allArtworkTokens = allArtworkTokens;
        this.artworkVariants = artworkVariantsInfo;
        this.isPublic = z12;
        this.isSubscribed = z13;
        this.actionButtonState = i12;
        this.relevanceScore = d10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LibraryAttributes(long j10, String str, String str2, boolean z10, boolean z11, long j11, int i10, int i11, String str3, Map map, ArtworkVariantsInfo artworkVariantsInfo, boolean z12, boolean z13, int i12, double d10, int i13, C19976g c19976g) {
        Map map2;
        Map mapM14318o;
        String str4 = (i13 & 2) != 0 ? null : str;
        String str5 = (i13 & 4) != 0 ? null : str2;
        boolean z14 = (i13 & 8) != 0 ? false : z10;
        boolean z15 = (i13 & 16) != 0 ? false : z11;
        long j12 = (i13 & 32) != 0 ? 0L : j11;
        int i14 = (i13 & 64) != 0 ? 0 : i10;
        int i15 = (i13 & 128) != 0 ? 0 : i11;
        String str6 = (i13 & 256) != 0 ? null : str3;
        if ((i13 & 512) != 0) {
            if (str6 != null) {
                mapM14318o = C10055G.m14318o(new Pair(ArtworkVariantType.DEFAULT, str6));
            } else {
                mapM14318o = C10086y.f36820a;
            }
            map2 = mapM14318o;
        } else {
            map2 = map;
        }
        this(j10, str4, str5, z14, z15, j12, i14, i15, str6, map2, (i13 & 1024) != 0 ? null : artworkVariantsInfo, (i13 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? false : z12, (i13 & 4096) != 0 ? false : z13, (i13 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? 0 : i12, (i13 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? 0.0d : d10);
    }

    public LibraryAttributes(long j10) {
        this(j10, (String) null, (String) null, false, false, 0L, 0, 0, (String) null, (Map) null, (ArtworkVariantsInfo) null, false, false, 0, 0.0d, 32764, (C19976g) null);
    }
}
