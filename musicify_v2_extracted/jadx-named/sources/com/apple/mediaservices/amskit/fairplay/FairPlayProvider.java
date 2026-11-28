package com.apple.mediaservices.amskit.fairplay;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/FairPlayProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "fairPlayProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "getFairPlayProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "getDeviceType", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FairPlayProvider implements IFairPlayCoreProvider {
    private final AMSKit amsKit;

    public FairPlayProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final FairPlayCoreProviderImpl getFairPlayProviderImpl() {
        FairPlayCoreProviderImpl fairPlayCoreProvider$AMSKit_fullRelease = this.amsKit.getFairPlayCoreProvider$AMSKit_fullRelease();
        C19981l.m26524f(fairPlayCoreProvider$AMSKit_fullRelease, "<get-fairPlayCoreProvider>(...)");
        return fairPlayCoreProvider$AMSKit_fullRelease;
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider
    public int getDeviceType() {
        Integer orThrow = getFairPlayProviderImpl().getDeviceType().toExpected().getOrThrow();
        C19981l.m26524f(orThrow, "getOrThrow(...)");
        return orThrow.intValue();
    }
}
