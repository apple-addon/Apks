package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;", "-initializeupdateContentItemMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;", "updateContentItemMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;", "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpdateContentItemMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializeupdateContentItemMessageProtobuf, reason: not valid java name */
    public static final UpdateContentItemMessageProtobuf m32458initializeupdateContentItemMessageProtobuf(InterfaceC21233l<? super UpdateContentItemMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        UpdateContentItemMessageProtobufKt.Dsl.Companion companion = UpdateContentItemMessageProtobufKt.Dsl.INSTANCE;
        UpdateContentItemMessageProtobuf.Builder builderNewBuilder = UpdateContentItemMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        UpdateContentItemMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ UpdateContentItemMessageProtobuf copy(UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf, InterfaceC21233l<? super UpdateContentItemMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(updateContentItemMessageProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        UpdateContentItemMessageProtobufKt.Dsl.Companion companion = UpdateContentItemMessageProtobufKt.Dsl.INSTANCE;
        UpdateContentItemMessageProtobuf.Builder builder = updateContentItemMessageProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        UpdateContentItemMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(UpdateContentItemMessageProtobufOrBuilder updateContentItemMessageProtobufOrBuilder) {
        C19981l.m26525g(updateContentItemMessageProtobufOrBuilder, "<this>");
        if (updateContentItemMessageProtobufOrBuilder.hasPlayerPath()) {
            return updateContentItemMessageProtobufOrBuilder.getPlayerPath();
        }
        return null;
    }
}
