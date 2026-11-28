package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "provider", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)V", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "getDeviceType", "Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FairPlayCoreProviderAdaptor extends FairPlayCoreProviderImpl {
    private final IFairPlayCoreProvider provider;

    public FairPlayCoreProviderAdaptor(IFairPlayCoreProvider provider) {
        C19981l.m26525g(provider, "provider");
        this.provider = provider;
    }

    @Override // com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl
    public ExpectedInteger getDeviceType() {
        try {
            return new ExpectedInteger(Integer.valueOf(this.provider.getDeviceType()));
        } catch (Throwable th2) {
            return new ExpectedInteger(Error.INSTANCE.exceptionToError(th2));
        }
    }

    public final IFairPlayCoreProvider getProvider() {
        return this.provider;
    }
}
