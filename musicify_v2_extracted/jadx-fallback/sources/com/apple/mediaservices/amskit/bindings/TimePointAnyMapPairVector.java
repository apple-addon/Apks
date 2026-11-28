package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Metrics/MetricsLoggingEvent.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("")
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0082 J\t\u0010\b\u001a\u00020\tH\u0096 J\u0011\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0096 J\u0013\u0010\f\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\u0003H\u0097 J\u0011\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH\u0097 ¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;", "<init>", "()V", "allocate", "", "size", "", "reserve", "i", "pushBack", "entry", "at", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >"})
public final class TimePointAnyMapPairVector extends org.bytedeco.javacpp.Pointer implements com.apple.mediaservices.amskit.bindings.IMutableNativeVector<com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair> {
    public TimePointAnyMapPairVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair at(long r1);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public /* bridge */ /* synthetic */ java.lang.Object at(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair r0 = r0.at(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Name({"push_back"})
    /* JADX INFO: renamed from: pushBack, reason: avoid collision after fix types in other method */
    public native void pushBack2(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair r1);

    @Override // com.apple.mediaservices.amskit.bindings.IMutableNativeVector
    public /* bridge */ /* synthetic */ void pushBack(com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair r1 = (com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair) r1
            r0.pushBack2(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IMutableNativeVector
    public native void reserve(long r1);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public native long size();
}
