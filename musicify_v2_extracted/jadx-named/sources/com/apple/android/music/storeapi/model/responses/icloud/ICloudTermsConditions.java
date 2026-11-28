package com.apple.android.music.storeapi.model.responses.icloud;

import android.util.Base64;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.gson.annotations.SerializedName;
import dk.InterfaceC18177e;
import fk.C18529S;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;
import p149Gj.C1711b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0011J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJL\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010)R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u001fR\u0013\u0010.\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b-\u0010\u0011R\u0013\u00100\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b/\u0010\u0011R\u0013\u00102\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b1\u0010\u0011¨\u00065"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "", "", "_content", "_summary", "_title", "type", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lfk/k0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;Lek/b;Ldk/e;)V", "write$Self", "component4", "component5", "()Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "Ljava/lang/Long;", "getVersion", "getContent", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "getSummary", "summary", "getTitle", "title", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ICloudTermsConditions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)
    private final String _content;

    @SerializedName("summary")
    private final String _summary;

    @SerializedName("title")
    private final String _title;

    @SerializedName("type")
    private final String type;

    @SerializedName("version")
    private final Long version;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ICloudTermsConditions> serializer() {
            return ICloudTermsConditions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ICloudTermsConditions() {
        this((String) null, (String) null, (String) null, (String) null, (Long) null, 31, (C19976g) null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String get_content() {
        return this._content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String get_summary() {
        return this._summary;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String get_title() {
        return this._title;
    }

    public static /* synthetic */ ICloudTermsConditions copy$default(ICloudTermsConditions iCloudTermsConditions, String str, String str2, String str3, String str4, Long l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iCloudTermsConditions._content;
        }
        if ((i10 & 2) != 0) {
            str2 = iCloudTermsConditions._summary;
        }
        if ((i10 & 4) != 0) {
            str3 = iCloudTermsConditions._title;
        }
        if ((i10 & 8) != 0) {
            str4 = iCloudTermsConditions.type;
        }
        if ((i10 & 16) != 0) {
            l = iCloudTermsConditions.version;
        }
        Long l10 = l;
        String str5 = str3;
        return iCloudTermsConditions.copy(str, str2, str5, str4, l10);
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(ICloudTermsConditions self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self._content != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self._content);
        }
        if (output.mo24452u0(serialDesc) || self._summary != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self._summary);
        }
        if (output.mo24452u0(serialDesc) || self._title != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self._title);
        }
        if (output.mo24452u0(serialDesc) || self.type != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.type);
        }
        if (!output.mo24452u0(serialDesc) && self.version == null) {
            return;
        }
        output.mo3434Z(serialDesc, 4, C18529S.f59830a, self.version);
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getVersion() {
        return this.version;
    }

    public final ICloudTermsConditions copy(String _content, String _summary, String _title, String type, Long version) {
        return new ICloudTermsConditions(_content, _summary, _title, type, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ICloudTermsConditions)) {
            return false;
        }
        ICloudTermsConditions iCloudTermsConditions = (ICloudTermsConditions) other;
        return C19981l.m26521c(this._content, iCloudTermsConditions._content) && C19981l.m26521c(this._summary, iCloudTermsConditions._summary) && C19981l.m26521c(this._title, iCloudTermsConditions._title) && C19981l.m26521c(this.type, iCloudTermsConditions.type) && C19981l.m26521c(this.version, iCloudTermsConditions.version);
    }

    public final String getContent() {
        String str = this._content;
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        C19981l.m26524f(bArrDecode, "decode(...)");
        return new String(bArrDecode, C1711b.f5563b);
    }

    public final String getSummary() {
        String str = this._summary;
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        C19981l.m26524f(bArrDecode, "decode(...)");
        return new String(bArrDecode, C1711b.f5563b);
    }

    public final String getTitle() {
        String str = this._title;
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        C19981l.m26524f(bArrDecode, "decode(...)");
        return new String(bArrDecode, C1711b.f5563b);
    }

    public final String getType() {
        return this.type;
    }

    public final Long getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this._content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this._summary;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this._title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.version;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        String str = this._content;
        String str2 = this._summary;
        String str3 = this._title;
        String str4 = this.type;
        Long l = this.version;
        StringBuilder sbM226b = C0087m.m226b("ICloudTermsConditions(_content=", str, ", _summary=", str2, ", _title=");
        C1505A.m2596c(sbM226b, str3, ", type=", str4, ", version=");
        sbM226b.append(l);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ ICloudTermsConditions(int i10, String str, String str2, String str3, String str4, Long l, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this._content = null;
        } else {
            this._content = str;
        }
        if ((i10 & 2) == 0) {
            this._summary = null;
        } else {
            this._summary = str2;
        }
        if ((i10 & 4) == 0) {
            this._title = null;
        } else {
            this._title = str3;
        }
        if ((i10 & 8) == 0) {
            this.type = null;
        } else {
            this.type = str4;
        }
        if ((i10 & 16) == 0) {
            this.version = null;
        } else {
            this.version = l;
        }
    }

    public ICloudTermsConditions(String str, String str2, String str3, String str4, Long l) {
        this._content = str;
        this._summary = str2;
        this._title = str3;
        this.type = str4;
        this.version = l;
    }

    public /* synthetic */ ICloudTermsConditions(String str, String str2, String str3, String str4, Long l, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : l);
    }
}
