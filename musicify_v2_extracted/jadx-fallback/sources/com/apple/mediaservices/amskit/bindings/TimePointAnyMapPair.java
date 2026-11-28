package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Metrics/MetricsLoggingEvent.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("std")
@org.bytedeco.javacpp.annotation.NoOffset
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\n\u001a\u00020\u0003H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;", "Lorg/bytedeco/javacpp/Pointer;", "timePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "anyMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "allocate", "", "first", "second", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"pair<AMSCore::TimePoint, AMSCore::AnyMap>"})
public final class TimePointAnyMapPair extends org.bytedeco.javacpp.Pointer {
    public TimePointAnyMapPair(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3) {
            r1 = this;
            java.lang.String r0 = "timePoint"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "anyMap"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.allocate(r2, r3)
            return
    }

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint first();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl second();
}
