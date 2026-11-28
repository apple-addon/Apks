package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;", "-initializevolumeControlCapabilitiesDidChangeMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;", "volumeControlCapabilitiesDidChangeMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobuf;", "Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;", "getCapabilitiesOrNull", "(Lcom/apple/android/music/remoteclient/generated/VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/VolumeControlAvailabilityProtobuf;", "capabilitiesOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class VolumeControlCapabilitiesDidChangeMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializevolumeControlCapabilitiesDidChangeMessageProtobuf, reason: not valid java name */
    public static final VolumeControlCapabilitiesDidChangeMessageProtobuf m32463initializevolumeControlCapabilitiesDidChangeMessageProtobuf(InterfaceC21233l<? super VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl.Companion companion = VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl.INSTANCE;
        VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder builderNewBuilder = VolumeControlCapabilitiesDidChangeMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ VolumeControlCapabilitiesDidChangeMessageProtobuf copy(VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf, InterfaceC21233l<? super VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(volumeControlCapabilitiesDidChangeMessageProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl.Companion companion = VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl.INSTANCE;
        VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder builder = volumeControlCapabilitiesDidChangeMessageProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        VolumeControlCapabilitiesDidChangeMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final VolumeControlAvailabilityProtobuf getCapabilitiesOrNull(VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder volumeControlCapabilitiesDidChangeMessageProtobufOrBuilder) {
        C19981l.m26525g(volumeControlCapabilitiesDidChangeMessageProtobufOrBuilder, "<this>");
        if (volumeControlCapabilitiesDidChangeMessageProtobufOrBuilder.hasCapabilities()) {
            return volumeControlCapabilitiesDidChangeMessageProtobufOrBuilder.getCapabilities();
        }
        return null;
    }
}
