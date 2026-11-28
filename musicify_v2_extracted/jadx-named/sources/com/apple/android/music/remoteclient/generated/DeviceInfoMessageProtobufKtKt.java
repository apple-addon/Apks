package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u0004*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "-initializedeviceInfoMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "deviceInfoMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;", "getLeaderDeviceInfoOrNull", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "leaderDeviceInfoOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DeviceInfoMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializedeviceInfoMessageProtobuf, reason: not valid java name */
    public static final DeviceInfoMessageProtobuf m32370initializedeviceInfoMessageProtobuf(InterfaceC21233l<? super DeviceInfoMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        DeviceInfoMessageProtobufKt.Dsl.Companion companion = DeviceInfoMessageProtobufKt.Dsl.INSTANCE;
        DeviceInfoMessageProtobuf.Builder builderNewBuilder = DeviceInfoMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        DeviceInfoMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ DeviceInfoMessageProtobuf copy(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf, InterfaceC21233l<? super DeviceInfoMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(deviceInfoMessageProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        DeviceInfoMessageProtobufKt.Dsl.Companion companion = DeviceInfoMessageProtobufKt.Dsl.INSTANCE;
        DeviceInfoMessageProtobuf.Builder builder = deviceInfoMessageProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        DeviceInfoMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DeviceInfoMessageProtobuf getLeaderDeviceInfoOrNull(DeviceInfoMessageProtobufOrBuilder deviceInfoMessageProtobufOrBuilder) {
        C19981l.m26525g(deviceInfoMessageProtobufOrBuilder, "<this>");
        if (deviceInfoMessageProtobufOrBuilder.hasLeaderDeviceInfo()) {
            return deviceInfoMessageProtobufOrBuilder.getLeaderDeviceInfo();
        }
        return null;
    }
}
