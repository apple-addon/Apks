package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobuf;", "-initializegetVolumeControlCapabilitiesResultMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobuf;", "getVolumeControlCapabilitiesResultMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobuf;", "Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;", "getCapabilitiesOrNull", "(Lcom/apple/android/music/remoteclient/generated/GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;", "capabilitiesOrNull", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GetVolumeControlCapabilitiesResultMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializegetVolumeControlCapabilitiesResultMessageProtobuf, reason: not valid java name */
    public static final GetVolumeControlCapabilitiesResultMessageProtobuf m70initializegetVolumeControlCapabilitiesResultMessageProtobuf(l<? super GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl.Companion companion = GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl.INSTANCE;
        GetVolumeControlCapabilitiesResultMessageProtobuf.Builder builderNewBuilder = GetVolumeControlCapabilitiesResultMessageProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ GetVolumeControlCapabilitiesResultMessageProtobuf copy(GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf, l<? super GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(getVolumeControlCapabilitiesResultMessageProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl.Companion companion = GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl.INSTANCE;
        GetVolumeControlCapabilitiesResultMessageProtobuf.Builder builder = getVolumeControlCapabilitiesResultMessageProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        GetVolumeControlCapabilitiesResultMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final VolumeControlAvailabilityProtobuf getCapabilitiesOrNull(GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder getVolumeControlCapabilitiesResultMessageProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(getVolumeControlCapabilitiesResultMessageProtobufOrBuilder, "<this>");
        if (getVolumeControlCapabilitiesResultMessageProtobufOrBuilder.hasCapabilities()) {
            return getVolumeControlCapabilitiesResultMessageProtobufOrBuilder.getCapabilities();
        }
        return null;
    }
}
