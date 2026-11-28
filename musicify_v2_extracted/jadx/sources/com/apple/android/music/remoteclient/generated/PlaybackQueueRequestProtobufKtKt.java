package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "-initializeplaybackQueueRequestProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "playbackQueueRequestProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "getContextOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "contextOrNull", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlaybackQueueRequestProtobufKtKt {
    /* JADX INFO: renamed from: -initializeplaybackQueueRequestProtobuf, reason: not valid java name */
    public static final PlaybackQueueRequestProtobuf m102initializeplaybackQueueRequestProtobuf(l<? super PlaybackQueueRequestProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        PlaybackQueueRequestProtobufKt.Dsl.Companion companion = PlaybackQueueRequestProtobufKt.Dsl.INSTANCE;
        PlaybackQueueRequestProtobuf.Builder builderNewBuilder = PlaybackQueueRequestProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        PlaybackQueueRequestProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ PlaybackQueueRequestProtobuf copy(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf, l<? super PlaybackQueueRequestProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(playbackQueueRequestProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        PlaybackQueueRequestProtobufKt.Dsl.Companion companion = PlaybackQueueRequestProtobufKt.Dsl.INSTANCE;
        PlaybackQueueRequestProtobuf.Builder builder = playbackQueueRequestProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        PlaybackQueueRequestProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final PlaybackQueueContextProtobuf getContextOrNull(PlaybackQueueRequestProtobufOrBuilder playbackQueueRequestProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(playbackQueueRequestProtobufOrBuilder, "<this>");
        if (playbackQueueRequestProtobufOrBuilder.hasContext()) {
            return playbackQueueRequestProtobufOrBuilder.getContext();
        }
        return null;
    }

    public static final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(PlaybackQueueRequestProtobufOrBuilder playbackQueueRequestProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(playbackQueueRequestProtobufOrBuilder, "<this>");
        if (playbackQueueRequestProtobufOrBuilder.hasPlayerPath()) {
            return playbackQueueRequestProtobufOrBuilder.getPlayerPath();
        }
        return null;
    }
}
