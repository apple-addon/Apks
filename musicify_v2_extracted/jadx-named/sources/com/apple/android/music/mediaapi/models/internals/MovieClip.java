package com.apple.android.music.mediaapi.models.internals;

import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJR\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b6\u0010\u001c¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MovieClip;", "Ljava/io/Serializable;", "", "title", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "previewArtwork", "", "Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "clipAssets", "", "durationInMilliseconds", "hlsUrl", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "component3", "()[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "component4", "()Ljava/lang/Integer;", "component5", "copy", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/MovieClip;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getPreviewArtwork", "[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "getClipAssets", "Ljava/lang/Integer;", "getDurationInMilliseconds", "getHlsUrl", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class MovieClip implements Serializable {
    private final ClipAsset[] clipAssets;
    private final Integer durationInMilliseconds;
    private final String hlsUrl;
    private final Artwork previewArtwork;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, new C18554i0(C19965G.f64588a.mo26494b(ClipAsset.class), ClipAsset$$serializer.INSTANCE), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/MovieClip;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MovieClip> serializer() {
            return MovieClip$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ MovieClip(int i10, String str, Artwork artwork, ClipAsset[] clipAssetArr, Integer num, String str2, C18558k0 c18558k0) {
        if (16 != (i10 & 16)) {
            C2933e.m4762h(i10, 16, MovieClip$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i10 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i10 & 2) == 0) {
            this.previewArtwork = null;
        } else {
            this.previewArtwork = artwork;
        }
        if ((i10 & 4) == 0) {
            this.clipAssets = null;
        } else {
            this.clipAssets = clipAssetArr;
        }
        if ((i10 & 8) == 0) {
            this.durationInMilliseconds = 0;
        } else {
            this.durationInMilliseconds = num;
        }
        this.hlsUrl = str2;
    }

    public static /* synthetic */ MovieClip copy$default(MovieClip movieClip, String str, Artwork artwork, ClipAsset[] clipAssetArr, Integer num, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = movieClip.title;
        }
        if ((i10 & 2) != 0) {
            artwork = movieClip.previewArtwork;
        }
        if ((i10 & 4) != 0) {
            clipAssetArr = movieClip.clipAssets;
        }
        if ((i10 & 8) != 0) {
            num = movieClip.durationInMilliseconds;
        }
        if ((i10 & 16) != 0) {
            str2 = movieClip.hlsUrl;
        }
        String str3 = str2;
        ClipAsset[] clipAssetArr2 = clipAssetArr;
        return movieClip.copy(str, artwork, clipAssetArr2, num, str3);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MovieClip self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        Integer num;
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.previewArtwork != null) {
            output.mo3434Z(serialDesc, 1, Artwork$$serializer.INSTANCE, self.previewArtwork);
        }
        if (output.mo24452u0(serialDesc) || self.clipAssets != null) {
            output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.clipAssets);
        }
        if (output.mo24452u0(serialDesc) || (num = self.durationInMilliseconds) == null || num.intValue() != 0) {
            output.mo3434Z(serialDesc, 3, C18521J.f59822a, self.durationInMilliseconds);
        }
        output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.hlsUrl);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Artwork getPreviewArtwork() {
        return this.previewArtwork;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ClipAsset[] getClipAssets() {
        return this.clipAssets;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDurationInMilliseconds() {
        return this.durationInMilliseconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHlsUrl() {
        return this.hlsUrl;
    }

    public final MovieClip copy(String title, Artwork previewArtwork, ClipAsset[] clipAssets, Integer durationInMilliseconds, String hlsUrl) {
        return new MovieClip(title, previewArtwork, clipAssets, durationInMilliseconds, hlsUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MovieClip)) {
            return false;
        }
        MovieClip movieClip = (MovieClip) other;
        return C19981l.m26521c(this.title, movieClip.title) && C19981l.m26521c(this.previewArtwork, movieClip.previewArtwork) && C19981l.m26521c(this.clipAssets, movieClip.clipAssets) && C19981l.m26521c(this.durationInMilliseconds, movieClip.durationInMilliseconds) && C19981l.m26521c(this.hlsUrl, movieClip.hlsUrl);
    }

    public final ClipAsset[] getClipAssets() {
        return this.clipAssets;
    }

    public final Integer getDurationInMilliseconds() {
        return this.durationInMilliseconds;
    }

    public final String getHlsUrl() {
        return this.hlsUrl;
    }

    public final Artwork getPreviewArtwork() {
        return this.previewArtwork;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Artwork artwork = this.previewArtwork;
        int iHashCode2 = (iHashCode + (artwork == null ? 0 : artwork.hashCode())) * 31;
        ClipAsset[] clipAssetArr = this.clipAssets;
        int iHashCode3 = (iHashCode2 + (clipAssetArr == null ? 0 : Arrays.hashCode(clipAssetArr))) * 31;
        Integer num = this.durationInMilliseconds;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.hlsUrl;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        Artwork artwork = this.previewArtwork;
        String string = Arrays.toString(this.clipAssets);
        Integer num = this.durationInMilliseconds;
        String str2 = this.hlsUrl;
        StringBuilder sb2 = new StringBuilder("MovieClip(title=");
        sb2.append(str);
        sb2.append(", previewArtwork=");
        sb2.append(artwork);
        sb2.append(", clipAssets=");
        sb2.append(string);
        sb2.append(", durationInMilliseconds=");
        sb2.append(num);
        sb2.append(", hlsUrl=");
        return C2446B.m3847a(sb2, str2, ")");
    }

    public MovieClip(String str, Artwork artwork, ClipAsset[] clipAssetArr, Integer num, String str2) {
        this.title = str;
        this.previewArtwork = artwork;
        this.clipAssets = clipAssetArr;
        this.durationInMilliseconds = num;
        this.hlsUrl = str2;
    }

    public /* synthetic */ MovieClip(String str, Artwork artwork, ClipAsset[] clipAssetArr, Integer num, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : artwork, (i10 & 4) != 0 ? null : clipAssetArr, (i10 & 8) != 0 ? 0 : num, str2);
    }
}
