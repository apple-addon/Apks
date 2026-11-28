package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "", "acceptDialogString", "", "headerString", "tosObjects", "", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "versions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAcceptDialogString", "()Ljava/lang/String;", "getHeaderString", "getTosObjects", "()Ljava/util/List;", "getVersions", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ICloudTermsConditionsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("acceptDialogString")
    private final String acceptDialogString;

    @SerializedName("headerString")
    private final String headerString;

    @SerializedName("tosObjects")
    private final List<ICloudTermsConditions> tosObjects;

    @SerializedName("versions")
    private final String versions;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "toTermsConditionsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ICloudTermsConditionsResponse toTermsConditionsResponse(C23313f<? extends Response> c23313f) {
            return (ICloudTermsConditionsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), ICloudTermsConditionsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public ICloudTermsConditionsResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ICloudTermsConditionsResponse copy$default(ICloudTermsConditionsResponse iCloudTermsConditionsResponse, String str, String str2, List list, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iCloudTermsConditionsResponse.acceptDialogString;
        }
        if ((i10 & 2) != 0) {
            str2 = iCloudTermsConditionsResponse.headerString;
        }
        if ((i10 & 4) != 0) {
            list = iCloudTermsConditionsResponse.tosObjects;
        }
        if ((i10 & 8) != 0) {
            str3 = iCloudTermsConditionsResponse.versions;
        }
        return iCloudTermsConditionsResponse.copy(str, str2, list, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAcceptDialogString() {
        return this.acceptDialogString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderString() {
        return this.headerString;
    }

    public final List<ICloudTermsConditions> component3() {
        return this.tosObjects;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersions() {
        return this.versions;
    }

    public final ICloudTermsConditionsResponse copy(String acceptDialogString, String headerString, List<ICloudTermsConditions> tosObjects, String versions) {
        return new ICloudTermsConditionsResponse(acceptDialogString, headerString, tosObjects, versions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ICloudTermsConditionsResponse)) {
            return false;
        }
        ICloudTermsConditionsResponse iCloudTermsConditionsResponse = (ICloudTermsConditionsResponse) other;
        return C19981l.m26521c(this.acceptDialogString, iCloudTermsConditionsResponse.acceptDialogString) && C19981l.m26521c(this.headerString, iCloudTermsConditionsResponse.headerString) && C19981l.m26521c(this.tosObjects, iCloudTermsConditionsResponse.tosObjects) && C19981l.m26521c(this.versions, iCloudTermsConditionsResponse.versions);
    }

    public final String getAcceptDialogString() {
        return this.acceptDialogString;
    }

    public final String getHeaderString() {
        return this.headerString;
    }

    public final List<ICloudTermsConditions> getTosObjects() {
        return this.tosObjects;
    }

    public final String getVersions() {
        return this.versions;
    }

    public int hashCode() {
        String str = this.acceptDialogString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerString;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ICloudTermsConditions> list = this.tosObjects;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.versions;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.acceptDialogString;
        String str2 = this.headerString;
        List<ICloudTermsConditions> list = this.tosObjects;
        String str3 = this.versions;
        StringBuilder sbM226b = C0087m.m226b("ICloudTermsConditionsResponse(acceptDialogString=", str, ", headerString=", str2, ", tosObjects=");
        sbM226b.append(list);
        sbM226b.append(", versions=");
        sbM226b.append(str3);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public ICloudTermsConditionsResponse(String str, String str2, List<ICloudTermsConditions> list, String str3) {
        this.acceptDialogString = str;
        this.headerString = str2;
        this.tosObjects = list;
        this.versions = str3;
    }

    public /* synthetic */ ICloudTermsConditionsResponse(String str, String str2, List list, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : str3);
    }
}
