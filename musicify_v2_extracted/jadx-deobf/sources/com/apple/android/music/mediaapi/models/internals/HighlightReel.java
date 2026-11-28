package com.apple.android.music.mediaapi.models.internals;

import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBO\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "Ljava/io/Serializable;", "", "title", "ctaTitle", "url", "", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReelArtwork;", "artwork", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getCtaTitle", "setCtaTitle", "getUrl", "setUrl", "Ljava/util/Map;", "getArtwork", "()Ljava/util/Map;", "setArtwork", "(Ljava/util/Map;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class HighlightReel implements Serializable {
    private Map<String, HighlightReelArtwork> artwork;
    private String ctaTitle;
    private String title;
    private String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, new C18523L(C18566o0.f59891a, HighlightReelArtwork$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<HighlightReel> serializer() {
            return HighlightReel$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public HighlightReel() {
        this((String) null, (String) null, (String) null, (Map) null, 15, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(HighlightReel self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.ctaTitle != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.ctaTitle);
        }
        if (output.mo24452u0(serialDesc) || self.url != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.url);
        }
        if (!output.mo24452u0(serialDesc) && self.artwork == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, interfaceC10091cArr[3], self.artwork);
    }

    public final Map<String, HighlightReelArtwork> getArtwork() {
        return this.artwork;
    }

    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setArtwork(Map<String, HighlightReelArtwork> map) {
        this.artwork = map;
    }

    public final void setCtaTitle(String str) {
        this.ctaTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public /* synthetic */ HighlightReel(int i10, String str, String str2, String str3, Map map, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i10 & 2) == 0) {
            this.ctaTitle = null;
        } else {
            this.ctaTitle = str2;
        }
        if ((i10 & 4) == 0) {
            this.url = null;
        } else {
            this.url = str3;
        }
        if ((i10 & 8) == 0) {
            this.artwork = null;
        } else {
            this.artwork = map;
        }
    }

    public HighlightReel(String str, String str2, String str3, Map<String, HighlightReelArtwork> map) {
        this.title = str;
        this.ctaTitle = str2;
        this.url = str3;
        this.artwork = map;
    }

    public /* synthetic */ HighlightReel(String str, String str2, String str3, Map map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : map);
    }
}
