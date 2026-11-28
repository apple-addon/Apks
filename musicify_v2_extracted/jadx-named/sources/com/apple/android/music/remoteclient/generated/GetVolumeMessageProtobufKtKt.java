package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;", "-initializegetVolumeMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;", "getVolumeMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GetVolumeMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializegetVolumeMessageProtobuf, reason: not valid java name */
    public static final GetVolumeMessageProtobuf m32376initializegetVolumeMessageProtobuf(InterfaceC21233l<? super GetVolumeMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        GetVolumeMessageProtobufKt.Dsl.Companion companion = GetVolumeMessageProtobufKt.Dsl.INSTANCE;
        GetVolumeMessageProtobuf.Builder builderNewBuilder = GetVolumeMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        GetVolumeMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ GetVolumeMessageProtobuf copy(GetVolumeMessageProtobuf getVolumeMessageProtobuf, InterfaceC21233l<? super GetVolumeMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(getVolumeMessageProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        GetVolumeMessageProtobufKt.Dsl.Companion companion = GetVolumeMessageProtobufKt.Dsl.INSTANCE;
        GetVolumeMessageProtobuf.Builder builder = getVolumeMessageProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        GetVolumeMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
