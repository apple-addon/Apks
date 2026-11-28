package com.apple.android.music.playback.player.kotlinlease.lease;

import bi.C10085x;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import dk.InterfaceC18177e;
import fk.C18529S;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;
import p134G4.C1513I;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.InterfaceC18822q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18822q
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBg\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&Jj\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b3\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b8\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b9\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010&¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "", "", "URL", "artworkURL", "downloadKey", "", "fileSize", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "md5", "", "Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;", "sinfs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getURL", "getArtworkURL", "getDownloadKey", "Ljava/lang/Long;", "getFileSize", "getFileSize$annotations", "()V", "getFlavor", "getMd5", "Ljava/util/List;", "getSinfs", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class PlaybackAsset {
    private final String URL;
    private final String artworkURL;
    private final String downloadKey;
    private final Long fileSize;
    private final String flavor;
    private final String md5;
    private final List<Sinf> sinfs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, null, new C18545e(Sinf$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<PlaybackAsset> serializer() {
            return PlaybackAsset$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ PlaybackAsset(int i10, String str, String str2, String str3, Long l, String str4, String str5, List list, C18558k0 c18558k0) {
        if (17 != (i10 & 17)) {
            C2933e.m4762h(i10, 17, PlaybackAsset$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.URL = str;
        if ((i10 & 2) == 0) {
            this.artworkURL = null;
        } else {
            this.artworkURL = str2;
        }
        if ((i10 & 4) == 0) {
            this.downloadKey = null;
        } else {
            this.downloadKey = str3;
        }
        if ((i10 & 8) == 0) {
            this.fileSize = 0L;
        } else {
            this.fileSize = l;
        }
        this.flavor = str4;
        if ((i10 & 32) == 0) {
            this.md5 = null;
        } else {
            this.md5 = str5;
        }
        if ((i10 & 64) == 0) {
            this.sinfs = C10085x.f36819a;
        } else {
            this.sinfs = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaybackAsset copy$default(PlaybackAsset playbackAsset, String str, String str2, String str3, Long l, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playbackAsset.URL;
        }
        if ((i10 & 2) != 0) {
            str2 = playbackAsset.artworkURL;
        }
        if ((i10 & 4) != 0) {
            str3 = playbackAsset.downloadKey;
        }
        if ((i10 & 8) != 0) {
            l = playbackAsset.fileSize;
        }
        if ((i10 & 16) != 0) {
            str4 = playbackAsset.flavor;
        }
        if ((i10 & 32) != 0) {
            str5 = playbackAsset.md5;
        }
        if ((i10 & 64) != 0) {
            list = playbackAsset.sinfs;
        }
        String str6 = str5;
        List list2 = list;
        String str7 = str4;
        String str8 = str3;
        return playbackAsset.copy(str, str2, str8, l, str7, str6, list2);
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(PlaybackAsset self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        Long l;
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        C18566o0 c18566o0 = C18566o0.f59891a;
        output.mo3434Z(serialDesc, 0, c18566o0, self.URL);
        if (output.mo24452u0(serialDesc) || self.artworkURL != null) {
            output.mo3434Z(serialDesc, 1, c18566o0, self.artworkURL);
        }
        if (output.mo24452u0(serialDesc) || self.downloadKey != null) {
            output.mo3434Z(serialDesc, 2, c18566o0, self.downloadKey);
        }
        if (output.mo24452u0(serialDesc) || (l = self.fileSize) == null || l.longValue() != 0) {
            output.mo3434Z(serialDesc, 3, C18529S.f59830a, self.fileSize);
        }
        output.mo3434Z(serialDesc, 4, c18566o0, self.flavor);
        if (output.mo24452u0(serialDesc) || self.md5 != null) {
            output.mo3434Z(serialDesc, 5, c18566o0, self.md5);
        }
        if (!output.mo24452u0(serialDesc) && C19981l.m26521c(self.sinfs, C10085x.f36819a)) {
            return;
        }
        output.mo3434Z(serialDesc, 6, interfaceC10091cArr[6], self.sinfs);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getURL() {
        return this.URL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArtworkURL() {
        return this.artworkURL;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDownloadKey() {
        return this.downloadKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlavor() {
        return this.flavor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final List<Sinf> component7() {
        return this.sinfs;
    }

    public final PlaybackAsset copy(String URL, String artworkURL, String downloadKey, Long fileSize, String flavor, String md5, List<Sinf> sinfs) {
        return new PlaybackAsset(URL, artworkURL, downloadKey, fileSize, flavor, md5, sinfs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackAsset)) {
            return false;
        }
        PlaybackAsset playbackAsset = (PlaybackAsset) other;
        return C19981l.m26521c(this.URL, playbackAsset.URL) && C19981l.m26521c(this.artworkURL, playbackAsset.artworkURL) && C19981l.m26521c(this.downloadKey, playbackAsset.downloadKey) && C19981l.m26521c(this.fileSize, playbackAsset.fileSize) && C19981l.m26521c(this.flavor, playbackAsset.flavor) && C19981l.m26521c(this.md5, playbackAsset.md5) && C19981l.m26521c(this.sinfs, playbackAsset.sinfs);
    }

    public final String getArtworkURL() {
        return this.artworkURL;
    }

    public final String getDownloadKey() {
        return this.downloadKey;
    }

    public final Long getFileSize() {
        return this.fileSize;
    }

    public final String getFlavor() {
        return this.flavor;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final List<Sinf> getSinfs() {
        return this.sinfs;
    }

    public final String getURL() {
        return this.URL;
    }

    public int hashCode() {
        String str = this.URL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.artworkURL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.downloadKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.fileSize;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.flavor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.md5;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Sinf> list = this.sinfs;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.URL;
        String str2 = this.artworkURL;
        String str3 = this.downloadKey;
        Long l = this.fileSize;
        String str4 = this.flavor;
        String str5 = this.md5;
        List<Sinf> list = this.sinfs;
        StringBuilder sbM226b = C0087m.m226b("PlaybackAsset(URL=", str, ", artworkURL=", str2, ", downloadKey=");
        sbM226b.append(str3);
        sbM226b.append(", fileSize=");
        sbM226b.append(l);
        sbM226b.append(", flavor=");
        C1505A.m2596c(sbM226b, str4, ", md5=", str5, ", sinfs=");
        return C1513I.m2608b(sbM226b, list, ")");
    }

    public PlaybackAsset(String str, String str2, String str3, Long l, String str4, String str5, List<Sinf> list) {
        this.URL = str;
        this.artworkURL = str2;
        this.downloadKey = str3;
        this.fileSize = l;
        this.flavor = str4;
        this.md5 = str5;
        this.sinfs = list;
    }

    public /* synthetic */ PlaybackAsset(String str, String str2, String str3, Long l, String str4, String str5, List list, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? 0L : l, str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? C10085x.f36819a : list);
    }

    public static /* synthetic */ void getFileSize$annotations() {
    }
}
