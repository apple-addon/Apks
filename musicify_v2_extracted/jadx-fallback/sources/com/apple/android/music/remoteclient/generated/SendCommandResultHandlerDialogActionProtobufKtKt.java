package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;", "-initializesendCommandResultHandlerDialogActionProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;", "sendCommandResultHandlerDialogActionProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;", "getEventOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;", "eventOrNull", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SendCommandResultHandlerDialogActionProtobufKtKt {
    /* JADX INFO: renamed from: -initializesendCommandResultHandlerDialogActionProtobuf, reason: not valid java name */
    public static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf m122initializesendCommandResultHandlerDialogActionProtobuf(p308oi.l<? super com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt.Dsl, kotlin.Unit> r3) {
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt$Dsl r0 = r0._create(r1)
            r3.invoke(r0)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3 = r0._build()
            return r3
    }

    public static final /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf copy(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2, p308oi.l<? super com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt.Dsl, kotlin.Unit> r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r2 = r2.toBuilder()
            java.lang.String r1 = "toBuilder(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufKt$Dsl r2 = r0._create(r2)
            r3.invoke(r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2 = r2._build()
            return r2
    }

    public static final com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf getEventOrNull(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.hasEvent()
            if (r0 == 0) goto L10
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r1.getEvent()
            return r1
        L10:
            r1 = 0
            return r1
    }
}
