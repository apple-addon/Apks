package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\u001a+\u0010\b\u001a\u00020\r*\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000f\"\u0017\u0010\u0013\u001a\u0004\u0018\u00010\r*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\n*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "-initializesystemPlaybackQueueProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "systemPlaybackQueueProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;", "getCustomDataOrNull", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "customDataOrNull", "getTracklistOrNull", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "tracklistOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SystemPlaybackQueueProtobufKtKt {
    /* JADX INFO: renamed from: -initializesystemPlaybackQueueProtobuf, reason: not valid java name */
    public static final SystemPlaybackQueueProtobuf m32452initializesystemPlaybackQueueProtobuf(InterfaceC21233l<? super SystemPlaybackQueueProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        SystemPlaybackQueueProtobufKt.Dsl.Companion companion = SystemPlaybackQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.Builder builderNewBuilder = SystemPlaybackQueueProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        SystemPlaybackQueueProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SystemPlaybackQueueProtobuf copy(SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf, InterfaceC21233l<? super SystemPlaybackQueueProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(systemPlaybackQueueProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        SystemPlaybackQueueProtobufKt.Dsl.Companion companion = SystemPlaybackQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.Builder builder = systemPlaybackQueueProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        SystemPlaybackQueueProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomDataOrNull(SystemPlaybackQueueProtobufOrBuilder systemPlaybackQueueProtobufOrBuilder) {
        C19981l.m26525g(systemPlaybackQueueProtobufOrBuilder, "<this>");
        if (systemPlaybackQueueProtobufOrBuilder.hasCustomData()) {
            return systemPlaybackQueueProtobufOrBuilder.getCustomData();
        }
        return null;
    }

    public static final SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklistOrNull(SystemPlaybackQueueProtobufOrBuilder systemPlaybackQueueProtobufOrBuilder) {
        C19981l.m26525g(systemPlaybackQueueProtobufOrBuilder, "<this>");
        if (systemPlaybackQueueProtobufOrBuilder.hasTracklist()) {
            return systemPlaybackQueueProtobufOrBuilder.getTracklist();
        }
        return null;
    }

    public static final /* synthetic */ SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf copy(SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf, InterfaceC21233l<? super SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(systemPlaybackGenericTracklistQueueProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.Companion companion = SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder builder = systemPlaybackGenericTracklistQueueProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf copy(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf, InterfaceC21233l<? super SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(systemPlaybackCustomDataQueueProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl.Companion companion = SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder builder = systemPlaybackCustomDataQueueProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
