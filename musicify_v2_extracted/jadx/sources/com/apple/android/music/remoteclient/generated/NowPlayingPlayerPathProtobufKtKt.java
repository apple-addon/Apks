package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "-initializenowPlayingPlayerPathProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "nowPlayingPlayerPathProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/OriginProtobuf;", "getOriginOrNull", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/OriginProtobuf;", "originOrNull", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "getClientOrNull", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "clientOrNull", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;", "getPlayerOrNull", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;", "playerOrNull", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NowPlayingPlayerPathProtobufKtKt {
    /* JADX INFO: renamed from: -initializenowPlayingPlayerPathProtobuf, reason: not valid java name */
    public static final NowPlayingPlayerPathProtobuf m92initializenowPlayingPlayerPathProtobuf(l<? super NowPlayingPlayerPathProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder = NowPlayingPlayerPathProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ NowPlayingPlayerPathProtobuf copy(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf, l<? super NowPlayingPlayerPathProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(nowPlayingPlayerPathProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builder = nowPlayingPlayerPathProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NowPlayingClientProtobuf getClientOrNull(NowPlayingPlayerPathProtobufOrBuilder nowPlayingPlayerPathProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(nowPlayingPlayerPathProtobufOrBuilder, "<this>");
        if (nowPlayingPlayerPathProtobufOrBuilder.hasClient()) {
            return nowPlayingPlayerPathProtobufOrBuilder.getClient();
        }
        return null;
    }

    public static final OriginProtobuf getOriginOrNull(NowPlayingPlayerPathProtobufOrBuilder nowPlayingPlayerPathProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(nowPlayingPlayerPathProtobufOrBuilder, "<this>");
        if (nowPlayingPlayerPathProtobufOrBuilder.hasOrigin()) {
            return nowPlayingPlayerPathProtobufOrBuilder.getOrigin();
        }
        return null;
    }

    public static final NowPlayingPlayerProtobuf getPlayerOrNull(NowPlayingPlayerPathProtobufOrBuilder nowPlayingPlayerPathProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(nowPlayingPlayerPathProtobufOrBuilder, "<this>");
        if (nowPlayingPlayerPathProtobufOrBuilder.hasPlayer()) {
            return nowPlayingPlayerPathProtobufOrBuilder.getPlayer();
        }
        return null;
    }
}
