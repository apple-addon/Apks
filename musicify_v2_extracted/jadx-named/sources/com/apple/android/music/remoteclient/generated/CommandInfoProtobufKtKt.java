package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;", "-initializecommandInfoProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;", "commandInfoProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "getProactiveCommandOptionsOrNull", "(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "proactiveCommandOptionsOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CommandInfoProtobufKtKt {
    /* JADX INFO: renamed from: -initializecommandInfoProtobuf, reason: not valid java name */
    public static final CommandInfoProtobuf m32346initializecommandInfoProtobuf(InterfaceC21233l<? super CommandInfoProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        CommandInfoProtobufKt.Dsl.Companion companion = CommandInfoProtobufKt.Dsl.INSTANCE;
        CommandInfoProtobuf.Builder builderNewBuilder = CommandInfoProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        CommandInfoProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ CommandInfoProtobuf copy(CommandInfoProtobuf commandInfoProtobuf, InterfaceC21233l<? super CommandInfoProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(commandInfoProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        CommandInfoProtobufKt.Dsl.Companion companion = CommandInfoProtobufKt.Dsl.INSTANCE;
        CommandInfoProtobuf.Builder builder = commandInfoProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        CommandInfoProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final CommandOptionsProtobuf getProactiveCommandOptionsOrNull(CommandInfoProtobufOrBuilder commandInfoProtobufOrBuilder) {
        C19981l.m26525g(commandInfoProtobufOrBuilder, "<this>");
        if (commandInfoProtobufOrBuilder.hasProactiveCommandOptions()) {
            return commandInfoProtobufOrBuilder.getProactiveCommandOptions();
        }
        return null;
    }
}
