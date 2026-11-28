package com.apple.android.music.storeapi.model.responses.affiliate;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B=\u0012*\b\u0002\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J?\u0010\u0010\u001a\u00020\u00002*\b\u0002\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R8\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;", "", "setCookies", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "redirectUrl", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSetCookies", "()Ljava/util/List;", "getRedirectUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ProcessRedirectUrlResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("redirectUrl")
    private final String redirectUrl;

    @SerializedName("setCookies")
    private final List<HashMap<String, String>> setCookies;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;", "toProcessRedirectUrlResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/affiliate/ProcessRedirectUrlResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ProcessRedirectUrlResponse toProcessRedirectUrlResponse(C23313f<? extends Response> c23313f) {
            return (ProcessRedirectUrlResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), ProcessRedirectUrlResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProcessRedirectUrlResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProcessRedirectUrlResponse copy$default(ProcessRedirectUrlResponse processRedirectUrlResponse, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = processRedirectUrlResponse.setCookies;
        }
        if ((i10 & 2) != 0) {
            str = processRedirectUrlResponse.redirectUrl;
        }
        return processRedirectUrlResponse.copy(list, str);
    }

    public final List<HashMap<String, String>> component1() {
        return this.setCookies;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final ProcessRedirectUrlResponse copy(List<? extends HashMap<String, String>> setCookies, String redirectUrl) {
        C19981l.m26525g(setCookies, "setCookies");
        C19981l.m26525g(redirectUrl, "redirectUrl");
        return new ProcessRedirectUrlResponse(setCookies, redirectUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessRedirectUrlResponse)) {
            return false;
        }
        ProcessRedirectUrlResponse processRedirectUrlResponse = (ProcessRedirectUrlResponse) other;
        return C19981l.m26521c(this.setCookies, processRedirectUrlResponse.setCookies) && C19981l.m26521c(this.redirectUrl, processRedirectUrlResponse.redirectUrl);
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final List<HashMap<String, String>> getSetCookies() {
        return this.setCookies;
    }

    public int hashCode() {
        return this.redirectUrl.hashCode() + (this.setCookies.hashCode() * 31);
    }

    public String toString() {
        return "ProcessRedirectUrlResponse(setCookies=" + this.setCookies + ", redirectUrl=" + this.redirectUrl + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProcessRedirectUrlResponse(List<? extends HashMap<String, String>> setCookies, String redirectUrl) {
        C19981l.m26525g(setCookies, "setCookies");
        C19981l.m26525g(redirectUrl, "redirectUrl");
        this.setCookies = setCookies;
        this.redirectUrl = redirectUrl;
    }

    public /* synthetic */ ProcessRedirectUrlResponse(List list, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? C10085x.f36819a : list, (i10 & 2) != 0 ? "" : str);
    }
}
