package com.apple.mediaservices.amskit.bag;

import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedBagService;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVector;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import p388Sa.C5766C;
import p388Sa.C5767D;
import p477X.C7540c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\b\u0010\u001e\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagImpl;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/IBag;)V", "getBag", "()Lcom/apple/mediaservices/amskit/bindings/IBag;", "expiry", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "getExpiry", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "isExpired", "", "()Z", "arrayForKey", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "key", "", "boolForKey", "dictionaryForKey", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "doubleForKey", "", "intForKey", "", "stringForKey", "urlForKey", "Ljava/net/URL;", "getUnderlyingMap", "Helpers", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagImpl implements Bag {
    private final IBag bag;

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {"AMSKit/Android/library/src/main/cpp/BagUtils.hpp"})
    @Namespace("::AMSCore")
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagImpl$Helpers;", "", "<init>", "()V", "bagFromString", "Lcom/apple/mediaservices/amskit/bindings/ExpectedBagService;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfo", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "json", "", "expirationTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Helpers {
        public static final Helpers INSTANCE = new Helpers();

        private Helpers() {
        }

        @ByVal
        public static final native ExpectedBagService bagFromString(@ByRef Session session, @ByVal @SharedPtr BundleInfoWrapper bundleInfo, String json, @ByVal Chrono.TimePoint expirationTimePoint);
    }

    public BagImpl(IBag bag) {
        C19981l.m26525g(bag, "bag");
        this.bag = bag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final URL urlForKey$lambda$2(AMSURL amsurl) {
        return new URL(amsurl.getStringRepresentation());
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<AMSAnyVector> arrayForKey(String key) {
        C19981l.m26525g(key, "key");
        return ExpectedKt.map(this.bag.getVectorValueForKey(key).toExpected(), new C7540c(3));
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<Boolean> boolForKey(String key) {
        C19981l.m26525g(key, "key");
        return this.bag.getBoolValueForKey(key).toExpected();
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<AMSAnyMap> dictionaryForKey(String key) {
        C19981l.m26525g(key, "key");
        return ExpectedKt.map(this.bag.getMapValueForKey(key).toExpected(), new C5767D(4));
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<Double> doubleForKey(String key) {
        C19981l.m26525g(key, "key");
        return this.bag.getDoubleValueForKey(key).toExpected();
    }

    public final IBag getBag() {
        return this.bag;
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Chrono.TimePoint getExpiry() {
        Chrono.TimePoint expirationTimePoint = this.bag.getExpirationTimePoint();
        C19981l.m26524f(expirationTimePoint, "getExpirationTimePoint(...)");
        return expirationTimePoint;
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public AMSAnyMap getUnderlyingMap() {
        return this.bag.getUnderlyingMap().get().wrap();
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<Long> intForKey(String key) {
        C19981l.m26525g(key, "key");
        return this.bag.getIntValueForKey(key).toExpected();
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public boolean isExpired() {
        return this.bag.getIsExpired();
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<String> stringForKey(String key) {
        C19981l.m26525g(key, "key");
        return this.bag.getStringValueForKey(key).toExpected();
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public Expected<URL> urlForKey(String key) {
        C19981l.m26525g(key, "key");
        return ExpectedKt.map(this.bag.getURLValueForKey(key).toExpected(), new C5766C(4));
    }
}
