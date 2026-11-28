package com.apple.mediaservices.amskit.bag;

import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVector;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagStub;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "<init>", "()V", "expiry", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "getExpiry", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "isExpired", "", "()Z", "arrayForKey", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "key", "", "boolForKey", "dictionaryForKey", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "doubleForKey", "", "intForKey", "", "stringForKey", "urlForKey", "Ljava/net/URL;", "getUnderlyingMap", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagStub implements Bag {
    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<AMSAnyVector> arrayForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<Boolean> boolForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<AMSAnyMap> dictionaryForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<Double> doubleForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Chrono.TimePoint getExpiry() {
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public AMSAnyMap getUnderlyingMap() {
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<Long> intForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public boolean isExpired() {
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<String> stringForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<URL> urlForKey(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalStateException("Not yet implemented");
    }
}
