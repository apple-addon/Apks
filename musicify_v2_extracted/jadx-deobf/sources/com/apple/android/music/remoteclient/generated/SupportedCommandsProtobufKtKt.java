package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "-initializesupportedCommandsProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "supportedCommandsProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SupportedCommandsProtobufKtKt {
    /* JADX INFO: renamed from: -initializesupportedCommandsProtobuf, reason: not valid java name */
    public static final SupportedCommandsProtobuf m32447initializesupportedCommandsProtobuf(InterfaceC21233l<? super SupportedCommandsProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        SupportedCommandsProtobufKt.Dsl.Companion companion = SupportedCommandsProtobufKt.Dsl.INSTANCE;
        SupportedCommandsProtobuf.Builder builderNewBuilder = SupportedCommandsProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        SupportedCommandsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SupportedCommandsProtobuf copy(SupportedCommandsProtobuf supportedCommandsProtobuf, InterfaceC21233l<? super SupportedCommandsProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(supportedCommandsProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        SupportedCommandsProtobufKt.Dsl.Companion companion = SupportedCommandsProtobufKt.Dsl.INSTANCE;
        SupportedCommandsProtobuf.Builder builder = supportedCommandsProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        SupportedCommandsProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
