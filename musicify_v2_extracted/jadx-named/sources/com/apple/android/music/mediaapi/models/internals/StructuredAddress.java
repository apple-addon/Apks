package com.apple.android.music.mediaapi.models.internals;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\"!BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;", "Ljava/io/Serializable;", "", "address", "country", "countryIsoCode", TtmlNode.TAG_REGION, "city", "postCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getAddress", "()Ljava/lang/String;", "getCountry", "getCountryIsoCode", "getRegion", "getCity", "getPostCode", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class StructuredAddress implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String address;
    private final String city;
    private final String country;
    private final String countryIsoCode;
    private final String postCode;
    private final String region;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<StructuredAddress> serializer() {
            return StructuredAddress$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public StructuredAddress() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(StructuredAddress self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.address != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.address);
        }
        if (output.mo24452u0(serialDesc) || self.country != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.country);
        }
        if (output.mo24452u0(serialDesc) || self.countryIsoCode != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.countryIsoCode);
        }
        if (output.mo24452u0(serialDesc) || self.region != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.region);
        }
        if (output.mo24452u0(serialDesc) || self.city != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.city);
        }
        if (!output.mo24452u0(serialDesc) && self.postCode == null) {
            return;
        }
        output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.postCode);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getCountryIsoCode() {
        return this.countryIsoCode;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final String getRegion() {
        return this.region;
    }

    public /* synthetic */ StructuredAddress(int i10, String str, String str2, String str3, String str4, String str5, String str6, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.address = null;
        } else {
            this.address = str;
        }
        if ((i10 & 2) == 0) {
            this.country = null;
        } else {
            this.country = str2;
        }
        if ((i10 & 4) == 0) {
            this.countryIsoCode = null;
        } else {
            this.countryIsoCode = str3;
        }
        if ((i10 & 8) == 0) {
            this.region = null;
        } else {
            this.region = str4;
        }
        if ((i10 & 16) == 0) {
            this.city = null;
        } else {
            this.city = str5;
        }
        if ((i10 & 32) == 0) {
            this.postCode = null;
        } else {
            this.postCode = str6;
        }
    }

    public StructuredAddress(String str, String str2, String str3, String str4, String str5, String str6) {
        this.address = str;
        this.country = str2;
        this.countryIsoCode = str3;
        this.region = str4;
        this.city = str5;
        this.postCode = str6;
    }

    public /* synthetic */ StructuredAddress(String str, String str2, String str3, String str4, String str5, String str6, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }
}
