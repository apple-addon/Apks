package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;", "-initializeclientUpdatesConfigurationProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;", "clientUpdatesConfigurationProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ClientUpdatesConfigurationProtobufKtKt {
    /* JADX INFO: renamed from: -initializeclientUpdatesConfigurationProtobuf, reason: not valid java name */
    public static final ClientUpdatesConfigurationProtobuf m39initializeclientUpdatesConfigurationProtobuf(l<? super ClientUpdatesConfigurationProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        ClientUpdatesConfigurationProtobufKt.Dsl.Companion companion = ClientUpdatesConfigurationProtobufKt.Dsl.INSTANCE;
        ClientUpdatesConfigurationProtobuf.Builder builderNewBuilder = ClientUpdatesConfigurationProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        ClientUpdatesConfigurationProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ClientUpdatesConfigurationProtobuf copy(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf, l<? super ClientUpdatesConfigurationProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(clientUpdatesConfigurationProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        ClientUpdatesConfigurationProtobufKt.Dsl.Companion companion = ClientUpdatesConfigurationProtobufKt.Dsl.INSTANCE;
        ClientUpdatesConfigurationProtobuf.Builder builder = clientUpdatesConfigurationProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        ClientUpdatesConfigurationProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
