package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Metrics/MetricsLoggingEvent.hpp"})
@Namespace("std")
@NoOffset
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\n\u001a\u00020\u0003H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;", "Lorg/bytedeco/javacpp/Pointer;", "timePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "anyMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "allocate", "", "first", "second", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"pair<AMSCore::TimePoint, AMSCore::AnyMap>"})
public final class TimePointAnyMapPair extends Pointer {
    public TimePointAnyMapPair(Chrono.TimePoint timePoint, AMSAnyMapImpl anyMap) {
        C19981l.m26525g(timePoint, "timePoint");
        C19981l.m26525g(anyMap, "anyMap");
        allocate(timePoint, anyMap);
    }

    private final native void allocate(@ByVal Chrono.TimePoint timePoint, @ByVal AMSAnyMapImpl anyMap);

    @ByVal
    @MemberGetter
    public final native Chrono.TimePoint first();

    @ByVal
    @MemberGetter
    public final native AMSAnyMapImpl second();
}
