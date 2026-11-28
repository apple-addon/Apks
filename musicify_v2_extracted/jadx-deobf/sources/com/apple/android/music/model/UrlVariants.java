package com.apple.android.music.model;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p174I3.C2212d;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ@\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u001b¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/model/UrlVariants;", "", "Lcom/apple/android/music/model/AssetUrls;", "assetUrls", "", "id", "shortUrl", "url", "<init>", "(Lcom/apple/android/music/model/AssetUrls;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/AssetUrls;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/UrlVariants;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/model/AssetUrls;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lcom/apple/android/music/model/AssetUrls;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/UrlVariants;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/model/AssetUrls;", "getAssetUrls", "Ljava/lang/String;", "getId", "getShortUrl", "getUrl", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class UrlVariants {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AssetUrls assetUrls;
    private final String id;
    private final String shortUrl;
    private final String url;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/UrlVariants$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/UrlVariants;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<UrlVariants> serializer() {
            return UrlVariants$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public UrlVariants() {
        this((AssetUrls) null, (String) null, (String) null, (String) null, 15, (C19976g) null);
    }

    public static /* synthetic */ UrlVariants copy$default(UrlVariants urlVariants, AssetUrls assetUrls, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            assetUrls = urlVariants.assetUrls;
        }
        if ((i10 & 2) != 0) {
            str = urlVariants.id;
        }
        if ((i10 & 4) != 0) {
            str2 = urlVariants.shortUrl;
        }
        if ((i10 & 8) != 0) {
            str3 = urlVariants.url;
        }
        return urlVariants.copy(assetUrls, str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(UrlVariants self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.assetUrls != null) {
            output.mo3434Z(serialDesc, 0, AssetUrls$$serializer.INSTANCE, self.assetUrls);
        }
        if (output.mo24452u0(serialDesc) || self.id != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.id);
        }
        if (output.mo24452u0(serialDesc) || self.shortUrl != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.shortUrl);
        }
        if (!output.mo24452u0(serialDesc) && self.url == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.url);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssetUrls getAssetUrls() {
        return this.assetUrls;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShortUrl() {
        return this.shortUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final UrlVariants copy(AssetUrls assetUrls, String id2, String shortUrl, String url) {
        return new UrlVariants(assetUrls, id2, shortUrl, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UrlVariants)) {
            return false;
        }
        UrlVariants urlVariants = (UrlVariants) other;
        return C19981l.m26521c(this.assetUrls, urlVariants.assetUrls) && C19981l.m26521c(this.id, urlVariants.id) && C19981l.m26521c(this.shortUrl, urlVariants.shortUrl) && C19981l.m26521c(this.url, urlVariants.url);
    }

    public final AssetUrls getAssetUrls() {
        return this.assetUrls;
    }

    public final String getId() {
        return this.id;
    }

    public final String getShortUrl() {
        return this.shortUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        AssetUrls assetUrls = this.assetUrls;
        int iHashCode = (assetUrls == null ? 0 : assetUrls.hashCode()) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shortUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        AssetUrls assetUrls = this.assetUrls;
        String str = this.id;
        String str2 = this.shortUrl;
        String str3 = this.url;
        StringBuilder sb2 = new StringBuilder("UrlVariants(assetUrls=");
        sb2.append(assetUrls);
        sb2.append(", id=");
        sb2.append(str);
        sb2.append(", shortUrl=");
        return C2212d.m3578e(sb2, str2, ", url=", str3, ")");
    }

    public /* synthetic */ UrlVariants(int i10, AssetUrls assetUrls, String str, String str2, String str3, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.assetUrls = null;
        } else {
            this.assetUrls = assetUrls;
        }
        if ((i10 & 2) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i10 & 4) == 0) {
            this.shortUrl = null;
        } else {
            this.shortUrl = str2;
        }
        if ((i10 & 8) == 0) {
            this.url = null;
        } else {
            this.url = str3;
        }
    }

    public UrlVariants(AssetUrls assetUrls, String str, String str2, String str3) {
        this.assetUrls = assetUrls;
        this.id = str;
        this.shortUrl = str2;
        this.url = str3;
    }

    public /* synthetic */ UrlVariants(AssetUrls assetUrls, String str, String str2, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : assetUrls, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
