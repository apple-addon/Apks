package com.apple.android.music.commerce.model;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p326Pb.C4603e;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "offers", "", "Lcom/apple/android/music/commerce/model/DeviceOffer;", "getOffers", "()Ljava/util/List;", "setOffers", "(Ljava/util/List;)V", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DeviceOffersResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<DeviceOffer> offers;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/DeviceOffersResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "toDeviceOffersResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final DeviceOffersResponse toDeviceOffersResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            B b10 = c23313f.f77956b;
            if (C19981l.m26521c(b10.getHeaders().get("Content-type"), AppleHeaderName.ContentTypeApplicationJson)) {
                Object objFromJson = new Gson().fromJson(b10.bodyAsString(), (Class<Object>) DeviceOffersResponse.class);
                C19981l.m26522d(objFromJson);
                return (DeviceOffersResponse) objFromJson;
            }
            Object objFromJson2 = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6903d(b10)), (Class<Object>) DeviceOffersResponse.class);
            C19981l.m26522d(objFromJson2);
            return (DeviceOffersResponse) objFromJson2;
        }

        private Companion() {
        }
    }

    public final List<DeviceOffer> getOffers() {
        return this.offers;
    }

    public final void setOffers(List<DeviceOffer> list) {
        this.offers = list;
    }
}
