package com.apple.mediaservices.amskit.purchase.commerceapi;

import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Metadata;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
public final class CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 implements a<AMSAnyMap> {
    final /* synthetic */ HTTPResponse $response;

    public CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1(HTTPResponse hTTPResponse) {
        this.$response = hTTPResponse;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p308oi.a
    public final AMSAnyMap invoke() {
        HTTPResponse hTTPResponse = this.$response;
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        aMSAnyMapBuilder.put(AMSException.HTTPResponseBody, hTTPResponse.getBody());
        return aMSAnyMapBuilder.getData();
    }
}
