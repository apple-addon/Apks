package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p195J3.C2446B;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "", "organizerStoreFront", "", "tosObjects", "", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "terms", "", "disclosureText", "versions", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getOrganizerStoreFront", "()Ljava/lang/String;", "getTosObjects", "()Ljava/util/List;", "getTerms", "()Ljava/util/Map;", "getDisclosureText", "getVersions", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ParentConsentTermsConditionsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("disclosureText")
    private final String disclosureText;

    @SerializedName("organizer-storefront")
    private final String organizerStoreFront;

    @SerializedName("terms")
    private final Map<String, Object> terms;

    @SerializedName("tosObjects")
    private final List<ICloudTermsConditions> tosObjects;

    @SerializedName("tos-versions")
    private final String versions;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "toParentConsentTermsConditionsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ParentConsentTermsConditionsResponse toParentConsentTermsConditionsResponse(C23313f<? extends Response> c23313f) {
            return (ParentConsentTermsConditionsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), ParentConsentTermsConditionsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public ParentConsentTermsConditionsResponse() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParentConsentTermsConditionsResponse copy$default(ParentConsentTermsConditionsResponse parentConsentTermsConditionsResponse, String str, List list, Map map, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = parentConsentTermsConditionsResponse.organizerStoreFront;
        }
        if ((i10 & 2) != 0) {
            list = parentConsentTermsConditionsResponse.tosObjects;
        }
        if ((i10 & 4) != 0) {
            map = parentConsentTermsConditionsResponse.terms;
        }
        if ((i10 & 8) != 0) {
            str2 = parentConsentTermsConditionsResponse.disclosureText;
        }
        if ((i10 & 16) != 0) {
            str3 = parentConsentTermsConditionsResponse.versions;
        }
        String str4 = str3;
        Map map2 = map;
        return parentConsentTermsConditionsResponse.copy(str, list, map2, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrganizerStoreFront() {
        return this.organizerStoreFront;
    }

    public final List<ICloudTermsConditions> component2() {
        return this.tosObjects;
    }

    public final Map<String, Object> component3() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisclosureText() {
        return this.disclosureText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVersions() {
        return this.versions;
    }

    public final ParentConsentTermsConditionsResponse copy(String organizerStoreFront, List<ICloudTermsConditions> tosObjects, Map<String, ? extends Object> terms, String disclosureText, String versions) {
        return new ParentConsentTermsConditionsResponse(organizerStoreFront, tosObjects, terms, disclosureText, versions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentConsentTermsConditionsResponse)) {
            return false;
        }
        ParentConsentTermsConditionsResponse parentConsentTermsConditionsResponse = (ParentConsentTermsConditionsResponse) other;
        return C19981l.m26521c(this.organizerStoreFront, parentConsentTermsConditionsResponse.organizerStoreFront) && C19981l.m26521c(this.tosObjects, parentConsentTermsConditionsResponse.tosObjects) && C19981l.m26521c(this.terms, parentConsentTermsConditionsResponse.terms) && C19981l.m26521c(this.disclosureText, parentConsentTermsConditionsResponse.disclosureText) && C19981l.m26521c(this.versions, parentConsentTermsConditionsResponse.versions);
    }

    public final String getDisclosureText() {
        return this.disclosureText;
    }

    public final String getOrganizerStoreFront() {
        return this.organizerStoreFront;
    }

    public final Map<String, Object> getTerms() {
        return this.terms;
    }

    public final List<ICloudTermsConditions> getTosObjects() {
        return this.tosObjects;
    }

    public final String getVersions() {
        return this.versions;
    }

    public int hashCode() {
        String str = this.organizerStoreFront;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ICloudTermsConditions> list = this.tosObjects;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.terms;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.disclosureText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.versions;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.organizerStoreFront;
        List<ICloudTermsConditions> list = this.tosObjects;
        Map<String, Object> map = this.terms;
        String str2 = this.disclosureText;
        String str3 = this.versions;
        StringBuilder sb2 = new StringBuilder("ParentConsentTermsConditionsResponse(organizerStoreFront=");
        sb2.append(str);
        sb2.append(", tosObjects=");
        sb2.append(list);
        sb2.append(", terms=");
        sb2.append(map);
        sb2.append(", disclosureText=");
        sb2.append(str2);
        sb2.append(", versions=");
        return C2446B.m3847a(sb2, str3, ")");
    }

    public ParentConsentTermsConditionsResponse(String str, List<ICloudTermsConditions> list, Map<String, ? extends Object> map, String str2, String str3) {
        this.organizerStoreFront = str;
        this.tosObjects = list;
        this.terms = map;
        this.disclosureText = str2;
        this.versions = str3;
    }

    public /* synthetic */ ParentConsentTermsConditionsResponse(String str, List list, Map map, String str2, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3);
    }
}
