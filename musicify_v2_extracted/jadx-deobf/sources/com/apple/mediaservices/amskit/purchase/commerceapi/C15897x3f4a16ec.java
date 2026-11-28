package com.apple.mediaservices.amskit.purchase.commerceapi;

import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Metadata;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
public final class C15897x3f4a16ec implements InterfaceC21222a<AMSAnyMap> {
    final /* synthetic */ HTTPResponse $response;

    public C15897x3f4a16ec(HTTPResponse hTTPResponse) {
        this.$response = hTTPResponse;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p803oi.InterfaceC21222a
    public final AMSAnyMap invoke() {
        HTTPResponse hTTPResponse = this.$response;
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        aMSAnyMapBuilder.put(AMSException.HTTPResponseBody, hTTPResponse.getBody());
        return aMSAnyMapBuilder.getData();
    }
}
