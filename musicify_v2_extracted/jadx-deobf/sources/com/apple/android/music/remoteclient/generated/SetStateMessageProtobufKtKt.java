package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0017\u0010\"\u001a\u0004\u0018\u00010\u001f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;", "-initializesetStateMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;", "setStateMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "getNowPlayingInfoOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "nowPlayingInfoOrNull", "Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "getSupportedCommandsOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "supportedCommandsOrNull", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "getPlaybackQueueOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "playbackQueueOrNull", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;", "getPlaybackQueueCapabilitiesOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;", "playbackQueueCapabilitiesOrNull", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "getRequestOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "requestOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SetStateMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializesetStateMessageProtobuf, reason: not valid java name */
    public static final SetStateMessageProtobuf m32442initializesetStateMessageProtobuf(InterfaceC21233l<? super SetStateMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        SetStateMessageProtobufKt.Dsl.Companion companion = SetStateMessageProtobufKt.Dsl.INSTANCE;
        SetStateMessageProtobuf.Builder builderNewBuilder = SetStateMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        SetStateMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SetStateMessageProtobuf copy(SetStateMessageProtobuf setStateMessageProtobuf, InterfaceC21233l<? super SetStateMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(setStateMessageProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        SetStateMessageProtobufKt.Dsl.Companion companion = SetStateMessageProtobufKt.Dsl.INSTANCE;
        SetStateMessageProtobuf.Builder builder = setStateMessageProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        SetStateMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NowPlayingInfoProtobuf getNowPlayingInfoOrNull(SetStateMessageProtobufOrBuilder setStateMessageProtobufOrBuilder) {
        C19981l.m26525g(setStateMessageProtobufOrBuilder, "<this>");
        if (setStateMessageProtobufOrBuilder.hasNowPlayingInfo()) {
            return setStateMessageProtobufOrBuilder.getNowPlayingInfo();
        }
        return null;
    }

    public static final PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilitiesOrNull(SetStateMessageProtobufOrBuilder setStateMessageProtobufOrBuilder) {
        C19981l.m26525g(setStateMessageProtobufOrBuilder, "<this>");
        if (setStateMessageProtobufOrBuilder.hasPlaybackQueueCapabilities()) {
            return setStateMessageProtobufOrBuilder.getPlaybackQueueCapabilities();
        }
        return null;
    }

    public static final PlaybackQueueProtobuf getPlaybackQueueOrNull(SetStateMessageProtobufOrBuilder setStateMessageProtobufOrBuilder) {
        C19981l.m26525g(setStateMessageProtobufOrBuilder, "<this>");
        if (setStateMessageProtobufOrBuilder.hasPlaybackQueue()) {
            return setStateMessageProtobufOrBuilder.getPlaybackQueue();
        }
        return null;
    }

    public static final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(SetStateMessageProtobufOrBuilder setStateMessageProtobufOrBuilder) {
        C19981l.m26525g(setStateMessageProtobufOrBuilder, "<this>");
        if (setStateMessageProtobufOrBuilder.hasPlayerPath()) {
            return setStateMessageProtobufOrBuilder.getPlayerPath();
        }
        return null;
    }

    public static final PlaybackQueueRequestProtobuf getRequestOrNull(SetStateMessageProtobufOrBuilder setStateMessageProtobufOrBuilder) {
        C19981l.m26525g(setStateMessageProtobufOrBuilder, "<this>");
        if (setStateMessageProtobufOrBuilder.hasRequest()) {
            return setStateMessageProtobufOrBuilder.getRequest();
        }
        return null;
    }

    public static final SupportedCommandsProtobuf getSupportedCommandsOrNull(SetStateMessageProtobufOrBuilder setStateMessageProtobufOrBuilder) {
        C19981l.m26525g(setStateMessageProtobufOrBuilder, "<this>");
        if (setStateMessageProtobufOrBuilder.hasSupportedCommands()) {
            return setStateMessageProtobufOrBuilder.getSupportedCommands();
        }
        return null;
    }
}
