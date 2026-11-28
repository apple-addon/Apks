package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;", "-initializeplayerClientPropertiesMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;", "playerClientPropertiesMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlayerClientPropertiesMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializeplayerClientPropertiesMessageProtobuf, reason: not valid java name */
    public static final PlayerClientPropertiesMessageProtobuf m105initializeplayerClientPropertiesMessageProtobuf(l<? super PlayerClientPropertiesMessageProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        PlayerClientPropertiesMessageProtobufKt.Dsl.Companion companion = PlayerClientPropertiesMessageProtobufKt.Dsl.INSTANCE;
        PlayerClientPropertiesMessageProtobuf.Builder builderNewBuilder = PlayerClientPropertiesMessageProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        PlayerClientPropertiesMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ PlayerClientPropertiesMessageProtobuf copy(PlayerClientPropertiesMessageProtobuf playerClientPropertiesMessageProtobuf, l<? super PlayerClientPropertiesMessageProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(playerClientPropertiesMessageProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        PlayerClientPropertiesMessageProtobufKt.Dsl.Companion companion = PlayerClientPropertiesMessageProtobufKt.Dsl.INSTANCE;
        PlayerClientPropertiesMessageProtobuf.Builder builder = playerClientPropertiesMessageProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        PlayerClientPropertiesMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(PlayerClientPropertiesMessageProtobufOrBuilder playerClientPropertiesMessageProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(playerClientPropertiesMessageProtobufOrBuilder, "<this>");
        if (playerClientPropertiesMessageProtobufOrBuilder.hasPlayerPath()) {
            return playerClientPropertiesMessageProtobufOrBuilder.getPlayerPath();
        }
        return null;
    }
}
