package com.apple.mediaservices.amskit.fairplay;

import ai.C8537n;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl;
import com.apple.mediaservices.amskit.bindings.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m26487d2 = {"loadFPDIProvider", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "libraryName", "", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MakeDlopenFPDIProviderKt {
    public static final Expected<Unit> loadFPDIProvider(Session session, String libraryName) {
        C19981l.m26525g(session, "session");
        C19981l.m26525g(libraryName, "libraryName");
        Expected<FairPlayDeviceIdentityProviderImpl> expected = AppleMediaServicesCore.makeDlopenNativeFairPlayDeviceIdentityProvider(session, libraryName).toExpected();
        if (expected instanceof Expected.Success) {
            session.setFairPlayDeviceIdentityProvider((FairPlayDeviceIdentityProviderImpl) ((Expected.Success) expected).getValue());
            return Expected.INSTANCE.success(Unit.f64582a);
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
    }
}
