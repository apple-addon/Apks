package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;", "-initializenotificationMessageProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;", "notificationMessageProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationMessageProtobufKtKt {
    /* JADX INFO: renamed from: -initializenotificationMessageProtobuf, reason: not valid java name */
    public static final NotificationMessageProtobuf m32393initializenotificationMessageProtobuf(InterfaceC21233l<? super NotificationMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        NotificationMessageProtobufKt.Dsl.Companion companion = NotificationMessageProtobufKt.Dsl.INSTANCE;
        NotificationMessageProtobuf.Builder builderNewBuilder = NotificationMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        NotificationMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ NotificationMessageProtobuf copy(NotificationMessageProtobuf notificationMessageProtobuf, InterfaceC21233l<? super NotificationMessageProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(notificationMessageProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        NotificationMessageProtobufKt.Dsl.Companion companion = NotificationMessageProtobufKt.Dsl.INSTANCE;
        NotificationMessageProtobuf.Builder builder = notificationMessageProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        NotificationMessageProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
