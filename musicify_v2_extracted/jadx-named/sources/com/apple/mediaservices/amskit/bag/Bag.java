package com.apple.mediaservices.amskit.bag;

import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVector;
import java.net.URL;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH'J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\f\u001a\u00020\rH'J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\f\u001a\u00020\rH'J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\f\u001a\u00020\rH'J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\f\u001a\u00020\rH'J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\f\u001a\u00020\rH'J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\u0006\u0010\f\u001a\u00020\rH'J\b\u0010\u0018\u001a\u00020\u0010H'R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\u0019\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/Bag;", "", "expiry", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "getExpiry", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "isExpired", "", "()Z", "arrayForKey", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "key", "", "boolForKey", "dictionaryForKey", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "doubleForKey", "", "intForKey", "", "stringForKey", "urlForKey", "Ljava/net/URL;", "getUnderlyingMap", "Lcom/apple/mediaservices/amskit/bag/BagImpl;", "Lcom/apple/mediaservices/amskit/bag/BagStub;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface Bag {
    Expected<AMSAnyVector> arrayForKey(String key);

    Expected<Boolean> boolForKey(String key);

    Expected<AMSAnyMap> dictionaryForKey(String key);

    Expected<Double> doubleForKey(String key);

    Chrono.TimePoint getExpiry();

    AMSAnyMap getUnderlyingMap();

    Expected<Long> intForKey(String key);

    boolean isExpired();

    Expected<String> stringForKey(String key);

    Expected<URL> urlForKey(String key);
}
