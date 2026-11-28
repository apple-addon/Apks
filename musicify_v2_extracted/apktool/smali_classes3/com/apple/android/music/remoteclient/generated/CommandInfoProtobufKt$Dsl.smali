.class public final Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$CurrentPlaybackSessionTypesProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$PreferredIntervalProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedCustomQueueIdentifierProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedInsertionPositionsProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackQueueTypesProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionIdentifiersProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionTypesProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedQueueEndActionsProxy;,
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedRateProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008!\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u00080\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0008\u0007\u0018\u0000 \u00af\u00022\u00020\u0001:\u0014\u00af\u0002\u00b0\u0002\u00b1\u0002\u00b2\u0002\u00b3\u0002\u00b4\u0002\u00b5\u0002\u00b6\u0002\u00b7\u0002\u00b8\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\n\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u001cH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u001cH\u0087\n\u00a2\u0006\u0004\u0008!\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010*\u001a\u00020\t\u00a2\u0006\u0004\u0008*\u0010\u000bJ\r\u0010+\u001a\u00020\u000c\u00a2\u0006\u0004\u0008+\u0010\u000eJ\r\u0010,\u001a\u00020\t\u00a2\u0006\u0004\u0008,\u0010\u000bJ\r\u0010-\u001a\u00020\u000c\u00a2\u0006\u0004\u0008-\u0010\u000eJ\r\u0010.\u001a\u00020\t\u00a2\u0006\u0004\u0008.\u0010\u000bJ\r\u0010/\u001a\u00020\u000c\u00a2\u0006\u0004\u0008/\u0010\u000eJ\r\u00100\u001a\u00020\t\u00a2\u0006\u0004\u00080\u0010\u000bJ\r\u00101\u001a\u00020\u000c\u00a2\u0006\u0004\u00081\u0010\u000eJ\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u0006\u0010\u0016\u001a\u000202H\u0007\u00a2\u0006\u0004\u00084\u00105J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u0006\u0010\u0016\u001a\u000202H\u0087\n\u00a2\u0006\u0004\u00086\u00105J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u0002020\u001cH\u0007\u00a2\u0006\u0004\u00087\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u0002020\u001cH\u0087\n\u00a2\u0006\u0004\u00088\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u000202H\u0087\u0002\u00a2\u0006\u0004\u00089\u0010:J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0013H\u0007\u00a2\u0006\u0004\u0008;\u0010(J\r\u0010<\u001a\u00020\t\u00a2\u0006\u0004\u0008<\u0010\u000bJ\r\u0010=\u001a\u00020\u000c\u00a2\u0006\u0004\u0008=\u0010\u000eJ\r\u0010>\u001a\u00020\t\u00a2\u0006\u0004\u0008>\u0010\u000bJ\r\u0010?\u001a\u00020\u000c\u00a2\u0006\u0004\u0008?\u0010\u000eJ\r\u0010@\u001a\u00020\t\u00a2\u0006\u0004\u0008@\u0010\u000bJ\r\u0010A\u001a\u00020\u000c\u00a2\u0006\u0004\u0008A\u0010\u000eJ\r\u0010B\u001a\u00020\t\u00a2\u0006\u0004\u0008B\u0010\u000bJ\r\u0010C\u001a\u00020\u000c\u00a2\u0006\u0004\u0008C\u0010\u000eJ\r\u0010D\u001a\u00020\t\u00a2\u0006\u0004\u0008D\u0010\u000bJ\r\u0010E\u001a\u00020\u000c\u00a2\u0006\u0004\u0008E\u0010\u000eJ\r\u0010F\u001a\u00020\t\u00a2\u0006\u0004\u0008F\u0010\u000bJ\r\u0010G\u001a\u00020\u000c\u00a2\u0006\u0004\u0008G\u0010\u000eJ\r\u0010H\u001a\u00020\t\u00a2\u0006\u0004\u0008H\u0010\u000bJ\r\u0010I\u001a\u00020\u000c\u00a2\u0006\u0004\u0008I\u0010\u000eJ\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008K\u0010LJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0087\n\u00a2\u0006\u0004\u0008M\u0010LJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001cH\u0007\u00a2\u0006\u0004\u0008N\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001cH\u0087\n\u00a2\u0006\u0004\u0008O\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"H\u0087\u0002\u00a2\u0006\u0004\u0008P\u0010QJ\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u0013H\u0007\u00a2\u0006\u0004\u0008R\u0010(J\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0007\u00a2\u0006\u0004\u0008U\u0010VJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0087\n\u00a2\u0006\u0004\u0008W\u0010VJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020S0\u001cH\u0007\u00a2\u0006\u0004\u0008X\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020S0\u001cH\u0087\n\u00a2\u0006\u0004\u0008Y\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020SH\u0087\u0002\u00a2\u0006\u0004\u0008Z\u0010[J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u0013H\u0007\u00a2\u0006\u0004\u0008\\\u0010(J\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008^\u0010LJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0087\n\u00a2\u0006\u0004\u0008_\u0010LJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001cH\u0007\u00a2\u0006\u0004\u0008`\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001cH\u0087\n\u00a2\u0006\u0004\u0008a\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"H\u0087\u0002\u00a2\u0006\u0004\u0008b\u0010QJ\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u0013H\u0007\u00a2\u0006\u0004\u0008c\u0010(J\r\u0010d\u001a\u00020\t\u00a2\u0006\u0004\u0008d\u0010\u000bJ\r\u0010e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008e\u0010\u000eJ\r\u0010f\u001a\u00020\t\u00a2\u0006\u0004\u0008f\u0010\u000bJ\r\u0010g\u001a\u00020\u000c\u00a2\u0006\u0004\u0008g\u0010\u000eJ\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0007\u00a2\u0006\u0004\u0008i\u0010VJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0087\n\u00a2\u0006\u0004\u0008j\u0010VJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020S0\u001cH\u0007\u00a2\u0006\u0004\u0008k\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020S0\u001cH\u0087\n\u00a2\u0006\u0004\u0008l\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020SH\u0087\u0002\u00a2\u0006\u0004\u0008m\u0010[J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u0013H\u0007\u00a2\u0006\u0004\u0008n\u0010(J\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0007\u00a2\u0006\u0004\u0008p\u0010VJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0087\n\u00a2\u0006\u0004\u0008q\u0010VJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020S0\u001cH\u0007\u00a2\u0006\u0004\u0008r\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020S0\u001cH\u0087\n\u00a2\u0006\u0004\u0008s\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020SH\u0087\u0002\u00a2\u0006\u0004\u0008t\u0010[J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u0013H\u0007\u00a2\u0006\u0004\u0008u\u0010(J\r\u0010v\u001a\u00020\t\u00a2\u0006\u0004\u0008v\u0010\u000bJ\r\u0010w\u001a\u00020\u000c\u00a2\u0006\u0004\u0008w\u0010\u000eJ\r\u0010x\u001a\u00020\t\u00a2\u0006\u0004\u0008x\u0010\u000bJ\r\u0010y\u001a\u00020\u000c\u00a2\u0006\u0004\u0008y\u0010\u000eJ\'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u0006\u0010\u0016\u001a\u00020zH\u0007\u00a2\u0006\u0004\u0008|\u0010}J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u0006\u0010\u0016\u001a\u00020zH\u0087\n\u00a2\u0006\u0004\u0008~\u0010}J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020z0\u001cH\u0007\u00a2\u0006\u0004\u0008\u007f\u0010\u001fJ/\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020z0\u001cH\u0087\n\u00a2\u0006\u0005\u0008\u0080\u0001\u0010\u001fJ2\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020zH\u0087\u0002\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001J \u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u0013H\u0007\u00a2\u0006\u0005\u0008\u0083\u0001\u0010(J\u000f\u0010\u0084\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0084\u0001\u0010\u000bJ\u000f\u0010\u0085\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0085\u0001\u0010\u000eJ,\u0010\u0019\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\u0007\u0010\u0016\u001a\u00030\u0086\u0001H\u0007\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J-\u0010\u001b\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\u0007\u0010\u0016\u001a\u00030\u0086\u0001H\u0087\n\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u0089\u0001J1\u0010 \u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\r\u0010\u001d\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u001cH\u0007\u00a2\u0006\u0005\u0008\u008b\u0001\u0010\u001fJ2\u0010\u001b\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\r\u0010\u001d\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u001cH\u0087\n\u00a2\u0006\u0005\u0008\u008c\u0001\u0010\u001fJ5\u0010&\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\u0006\u0010#\u001a\u00020\"2\u0007\u0010\u0016\u001a\u00030\u0086\u0001H\u0087\u0002\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001J\"\u0010)\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u0013H\u0007\u00a2\u0006\u0005\u0008\u008f\u0001\u0010(J\u000f\u0010\u0090\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0090\u0001\u0010\u000bJ\u000f\u0010\u0091\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0091\u0001\u0010\u000eJ\u000f\u0010\u0092\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0092\u0001\u0010\u000bJ\u000f\u0010\u0093\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0093\u0001\u0010\u000eJ\u000f\u0010\u0094\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0094\u0001\u0010\u000bJ\u000f\u0010\u0095\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0095\u0001\u0010\u000eJ\u000f\u0010\u0096\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0096\u0001\u0010\u000bJ\u000f\u0010\u0097\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0097\u0001\u0010\u000eJ\u000f\u0010\u0098\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0098\u0001\u0010\u000bJ\u000f\u0010\u0099\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0099\u0001\u0010\u000eJ\u000f\u0010\u009a\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u009a\u0001\u0010\u000bJ\u000f\u0010\u009b\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u009b\u0001\u0010\u000eJ\u000f\u0010\u009c\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u009c\u0001\u0010\u000bJ\u000f\u0010\u009d\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u009d\u0001\u0010\u000eJ\u000f\u0010\u009e\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u009e\u0001\u0010\u000bJ\u000f\u0010\u009f\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u009f\u0001\u0010\u000eJ\u000f\u0010\u00a0\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u00a0\u0001\u0010\u000bJ\u000f\u0010\u00a1\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u00a1\u0001\u0010\u000eJ\u000f\u0010\u00a2\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u00a2\u0001\u0010\u000bJ\u000f\u0010\u00a3\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u00a3\u0001\u0010\u000eR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0003\u0010\u00a4\u0001R+\u0010\u00aa\u0001\u001a\u00030\u00a5\u00012\u0007\u0010\u0016\u001a\u00030\u00a5\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001\"\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001R(\u0010\u00ae\u0001\u001a\u00020\u000c2\u0006\u0010\u0016\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ab\u0001\u0010\u000e\"\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001R(\u0010\u00b1\u0001\u001a\u00020\u000c2\u0006\u0010\u0016\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00af\u0001\u0010\u000e\"\u0006\u0008\u00b0\u0001\u0010\u00ad\u0001R \u0010\u00b4\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R)\u0010\u00b9\u0001\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001\"\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001R)\u0010\u00bc\u0001\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ba\u0001\u0010\u00b6\u0001\"\u0006\u0008\u00bb\u0001\u0010\u00b8\u0001R)\u0010\u00c1\u0001\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00bd\u0001\u0010\u00be\u0001\"\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001R)\u0010\u00c4\u0001\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c2\u0001\u0010\u00be\u0001\"\u0006\u0008\u00c3\u0001\u0010\u00c0\u0001R \u0010\u00c6\u0001\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00c5\u0001\u0010\u00b3\u0001R+\u0010\u00cc\u0001\u001a\u00030\u00c7\u00012\u0007\u0010\u0016\u001a\u00030\u00c7\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001\"\u0006\u0008\u00ca\u0001\u0010\u00cb\u0001R+\u0010\u00d2\u0001\u001a\u00030\u00cd\u00012\u0007\u0010\u0016\u001a\u00030\u00cd\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ce\u0001\u0010\u00cf\u0001\"\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001R)\u0010\u00d7\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R)\u0010\u00da\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d8\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00d9\u0001\u0010\u00d6\u0001R)\u0010\u00dd\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00db\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00dc\u0001\u0010\u00d6\u0001R)\u0010\u00e0\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00de\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00df\u0001\u0010\u00d6\u0001R)\u0010\u00e3\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00e1\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00e2\u0001\u0010\u00d6\u0001R \u0010\u00e5\u0001\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e4\u0001\u0010\u00b3\u0001R \u0010\u00e7\u0001\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e6\u0001\u0010\u00b3\u0001R \u0010\u00e9\u0001\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e8\u0001\u0010\u00b3\u0001R)\u0010\u00ec\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ea\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00eb\u0001\u0010\u00d6\u0001R)\u0010\u00ef\u0001\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ed\u0001\u0010\u00be\u0001\"\u0006\u0008\u00ee\u0001\u0010\u00c0\u0001R \u0010\u00f1\u0001\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f0\u0001\u0010\u00b3\u0001R \u0010\u00f3\u0001\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f2\u0001\u0010\u00b3\u0001R)\u0010\u00f6\u0001\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f4\u0001\u0010\u00b6\u0001\"\u0006\u0008\u00f5\u0001\u0010\u00b8\u0001R)\u0010\u00fb\u0001\u001a\u00020z2\u0006\u0010\u0016\u001a\u00020z8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f7\u0001\u0010\u00f8\u0001\"\u0006\u0008\u00f9\u0001\u0010\u00fa\u0001R \u0010\u00fd\u0001\u001a\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u00fc\u0001\u0010\u00b3\u0001R+\u0010\u0083\u0002\u001a\u00030\u00fe\u00012\u0007\u0010\u0016\u001a\u00030\u00fe\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ff\u0001\u0010\u0080\u0002\"\u0006\u0008\u0081\u0002\u0010\u0082\u0002R\"\u0010\u0085\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00138F\u00a2\u0006\u0008\u001a\u0006\u0008\u0084\u0002\u0010\u00b3\u0001R+\u0010\u008b\u0002\u001a\u00030\u0086\u00022\u0007\u0010\u0016\u001a\u00030\u0086\u00028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0087\u0002\u0010\u0088\u0002\"\u0006\u0008\u0089\u0002\u0010\u008a\u0002R\u001b\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u0086\u0002*\u00020\u00008F\u00a2\u0006\u0008\u001a\u0006\u0008\u008c\u0002\u0010\u008d\u0002R(\u0010\u0091\u0002\u001a\u00020\u000c2\u0006\u0010\u0016\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008f\u0002\u0010\u000e\"\u0006\u0008\u0090\u0002\u0010\u00ad\u0001R)\u0010\u0094\u0002\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0092\u0002\u0010\u00be\u0001\"\u0006\u0008\u0093\u0002\u0010\u00c0\u0001R)\u0010\u0097\u0002\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0095\u0002\u0010\u00be\u0001\"\u0006\u0008\u0096\u0002\u0010\u00c0\u0001R)\u0010\u009a\u0002\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0098\u0002\u0010\u00be\u0001\"\u0006\u0008\u0099\u0002\u0010\u00c0\u0001R(\u0010\u009d\u0002\u001a\u00020\u000c2\u0006\u0010\u0016\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009b\u0002\u0010\u000e\"\u0006\u0008\u009c\u0002\u0010\u00ad\u0001R)\u0010\u00a2\u0002\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00148G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009e\u0002\u0010\u009f\u0002\"\u0006\u0008\u00a0\u0002\u0010\u00a1\u0002R+\u0010\u00a8\u0002\u001a\u00030\u00a3\u00022\u0007\u0010\u0016\u001a\u00030\u00a3\u00028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a4\u0002\u0010\u00a5\u0002\"\u0006\u0008\u00a6\u0002\u0010\u00a7\u0002R)\u0010\u00ab\u0002\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00148G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a9\u0002\u0010\u009f\u0002\"\u0006\u0008\u00aa\u0002\u0010\u00a1\u0002R)\u0010\u00ae\u0002\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ac\u0002\u0010\u00b6\u0001\"\u0006\u0008\u00ad\u0002\u0010\u00b8\u0001\u00a8\u0006\u00b9\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;",
        "",
        "clearCommand",
        "()V",
        "",
        "hasCommand",
        "()Z",
        "clearEnabled",
        "hasEnabled",
        "clearActive",
        "hasActive",
        "Ldh/a;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$PreferredIntervalProxy;",
        "value",
        "addPreferredInterval",
        "(Ldh/a;D)V",
        "add",
        "plusAssignPreferredInterval",
        "plusAssign",
        "",
        "values",
        "addAllPreferredInterval",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllPreferredInterval",
        "",
        "index",
        "setPreferredInterval",
        "(Ldh/a;ID)V",
        "set",
        "clearPreferredInterval",
        "(Ldh/a;)V",
        "clear",
        "clearLocalizedTitle",
        "hasLocalizedTitle",
        "clearLocalizedShortTitle",
        "hasLocalizedShortTitle",
        "clearMinimumRating",
        "hasMinimumRating",
        "clearMaximumRating",
        "hasMaximumRating",
        "",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedRateProxy;",
        "addSupportedRate",
        "(Ldh/a;F)V",
        "plusAssignSupportedRate",
        "addAllSupportedRate",
        "plusAssignAllSupportedRate",
        "setSupportedRate",
        "(Ldh/a;IF)V",
        "clearSupportedRate",
        "clearRepeatMode",
        "hasRepeatMode",
        "clearShuffleMode",
        "hasShuffleMode",
        "clearPresentationStyle",
        "hasPresentationStyle",
        "clearSkipInterval",
        "hasSkipInterval",
        "clearNumAvailableSkips",
        "hasNumAvailableSkips",
        "clearSkipFrequency",
        "hasSkipFrequency",
        "clearCanScrub",
        "hasCanScrub",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackQueueTypesProxy;",
        "addSupportedPlaybackQueueTypes",
        "(Ldh/a;I)V",
        "plusAssignSupportedPlaybackQueueTypes",
        "addAllSupportedPlaybackQueueTypes",
        "plusAssignAllSupportedPlaybackQueueTypes",
        "setSupportedPlaybackQueueTypes",
        "(Ldh/a;II)V",
        "clearSupportedPlaybackQueueTypes",
        "",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedCustomQueueIdentifierProxy;",
        "addSupportedCustomQueueIdentifier",
        "(Ldh/a;Ljava/lang/String;)V",
        "plusAssignSupportedCustomQueueIdentifier",
        "addAllSupportedCustomQueueIdentifier",
        "plusAssignAllSupportedCustomQueueIdentifier",
        "setSupportedCustomQueueIdentifier",
        "(Ldh/a;ILjava/lang/String;)V",
        "clearSupportedCustomQueueIdentifier",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedInsertionPositionsProxy;",
        "addSupportedInsertionPositions",
        "plusAssignSupportedInsertionPositions",
        "addAllSupportedInsertionPositions",
        "plusAssignAllSupportedInsertionPositions",
        "setSupportedInsertionPositions",
        "clearSupportedInsertionPositions",
        "clearUpNextItemCount",
        "hasUpNextItemCount",
        "clearPreferredPlaybackRate",
        "hasPreferredPlaybackRate",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionTypesProxy;",
        "addSupportedPlaybackSessionTypes",
        "plusAssignSupportedPlaybackSessionTypes",
        "addAllSupportedPlaybackSessionTypes",
        "plusAssignAllSupportedPlaybackSessionTypes",
        "setSupportedPlaybackSessionTypes",
        "clearSupportedPlaybackSessionTypes",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$CurrentPlaybackSessionTypesProxy;",
        "addCurrentPlaybackSessionTypes",
        "plusAssignCurrentPlaybackSessionTypes",
        "addAllCurrentPlaybackSessionTypes",
        "plusAssignAllCurrentPlaybackSessionTypes",
        "setCurrentPlaybackSessionTypes",
        "clearCurrentPlaybackSessionTypes",
        "clearPlaybackSessionIdentifier",
        "hasPlaybackSessionIdentifier",
        "clearCurrentQueueEndAction",
        "hasCurrentQueueEndAction",
        "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedQueueEndActionsProxy;",
        "addSupportedQueueEndActions",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V",
        "plusAssignSupportedQueueEndActions",
        "addAllSupportedQueueEndActions",
        "plusAssignAllSupportedQueueEndActions",
        "setSupportedQueueEndActions",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V",
        "clearSupportedQueueEndActions",
        "clearDisabledReason",
        "hasDisabledReason",
        "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionIdentifiersProxy;",
        "addSupportedPlaybackSessionIdentifiers",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V",
        "plusAssignSupportedPlaybackSessionIdentifiers",
        "addAllSupportedPlaybackSessionIdentifiers",
        "plusAssignAllSupportedPlaybackSessionIdentifiers",
        "setSupportedPlaybackSessionIdentifiers",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V",
        "clearSupportedPlaybackSessionIdentifiers",
        "clearProactiveCommandOptions",
        "hasProactiveCommandOptions",
        "clearVocalsControlActive",
        "hasVocalsControlActive",
        "clearVocalsControlLevel",
        "hasVocalsControlLevel",
        "clearVocalsControlMaxLevel",
        "hasVocalsControlMaxLevel",
        "clearVocalsControlMinLevel",
        "hasVocalsControlMinLevel",
        "clearVocalsControlContinuous",
        "hasVocalsControlContinuous",
        "clearSleepTimerTime",
        "hasSleepTimerTime",
        "clearSleepTimerStopMode",
        "hasSleepTimerStopMode",
        "clearSleepTimerFireDate",
        "hasSleepTimerFireDate",
        "clearTailInsertionContentItemID",
        "hasTailInsertionContentItemID",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;",
        "Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;",
        "getCommand",
        "()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;",
        "setCommand",
        "(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V",
        "command",
        "getEnabled",
        "setEnabled",
        "(Z)V",
        "enabled",
        "getActive",
        "setActive",
        "active",
        "getPreferredInterval",
        "()Ldh/a;",
        "preferredInterval",
        "getLocalizedTitle",
        "()Ljava/lang/String;",
        "setLocalizedTitle",
        "(Ljava/lang/String;)V",
        "localizedTitle",
        "getLocalizedShortTitle",
        "setLocalizedShortTitle",
        "localizedShortTitle",
        "getMinimumRating",
        "()F",
        "setMinimumRating",
        "(F)V",
        "minimumRating",
        "getMaximumRating",
        "setMaximumRating",
        "maximumRating",
        "getSupportedRate",
        "supportedRate",
        "Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;",
        "getRepeatMode",
        "()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;",
        "setRepeatMode",
        "(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V",
        "repeatMode",
        "Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;",
        "getShuffleMode",
        "()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;",
        "setShuffleMode",
        "(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V",
        "shuffleMode",
        "getPresentationStyle",
        "()I",
        "setPresentationStyle",
        "(I)V",
        "presentationStyle",
        "getSkipInterval",
        "setSkipInterval",
        "skipInterval",
        "getNumAvailableSkips",
        "setNumAvailableSkips",
        "numAvailableSkips",
        "getSkipFrequency",
        "setSkipFrequency",
        "skipFrequency",
        "getCanScrub",
        "setCanScrub",
        "canScrub",
        "getSupportedPlaybackQueueTypes",
        "supportedPlaybackQueueTypes",
        "getSupportedCustomQueueIdentifier",
        "supportedCustomQueueIdentifier",
        "getSupportedInsertionPositions",
        "supportedInsertionPositions",
        "getUpNextItemCount",
        "setUpNextItemCount",
        "upNextItemCount",
        "getPreferredPlaybackRate",
        "setPreferredPlaybackRate",
        "preferredPlaybackRate",
        "getSupportedPlaybackSessionTypes",
        "supportedPlaybackSessionTypes",
        "getCurrentPlaybackSessionTypes",
        "currentPlaybackSessionTypes",
        "getPlaybackSessionIdentifier",
        "setPlaybackSessionIdentifier",
        "playbackSessionIdentifier",
        "getCurrentQueueEndAction",
        "()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
        "setCurrentQueueEndAction",
        "(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V",
        "currentQueueEndAction",
        "getSupportedQueueEndActions",
        "supportedQueueEndActions",
        "Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;",
        "getDisabledReason",
        "()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;",
        "setDisabledReason",
        "(Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;)V",
        "disabledReason",
        "getSupportedPlaybackSessionIdentifiers",
        "supportedPlaybackSessionIdentifiers",
        "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
        "getProactiveCommandOptions",
        "()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
        "setProactiveCommandOptions",
        "(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V",
        "proactiveCommandOptions",
        "getProactiveCommandOptionsOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
        "proactiveCommandOptionsOrNull",
        "getVocalsControlActive",
        "setVocalsControlActive",
        "vocalsControlActive",
        "getVocalsControlLevel",
        "setVocalsControlLevel",
        "vocalsControlLevel",
        "getVocalsControlMaxLevel",
        "setVocalsControlMaxLevel",
        "vocalsControlMaxLevel",
        "getVocalsControlMinLevel",
        "setVocalsControlMinLevel",
        "vocalsControlMinLevel",
        "getVocalsControlContinuous",
        "setVocalsControlContinuous",
        "vocalsControlContinuous",
        "getSleepTimerTime",
        "()D",
        "setSleepTimerTime",
        "(D)V",
        "sleepTimerTime",
        "Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;",
        "getSleepTimerStopMode",
        "()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;",
        "setSleepTimerStopMode",
        "(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)V",
        "sleepTimerStopMode",
        "getSleepTimerFireDate",
        "setSleepTimerFireDate",
        "sleepTimerFireDate",
        "getTailInsertionContentItemID",
        "setTailInsertionContentItemID",
        "tailInsertionContentItemID",
        "Companion",
        "PreferredIntervalProxy",
        "SupportedRateProxy",
        "SupportedPlaybackQueueTypesProxy",
        "SupportedCustomQueueIdentifierProxy",
        "SupportedInsertionPositionsProxy",
        "SupportedPlaybackSessionTypesProxy",
        "CurrentPlaybackSessionTypesProxy",
        "SupportedQueueEndActionsProxy",
        "SupportedPlaybackSessionIdentifiersProxy",
        "SV_RemoteClient_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "build(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic addAllCurrentPlaybackSessionTypes(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllCurrentPlaybackSessionTypes(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllPreferredInterval(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllPreferredInterval(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedCustomQueueIdentifier(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedCustomQueueIdentifier(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedInsertionPositions(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedInsertionPositions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedPlaybackQueueTypes(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedPlaybackQueueTypes(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedPlaybackSessionIdentifiers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedPlaybackSessionIdentifiers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedPlaybackSessionTypes(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedPlaybackSessionTypes(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedQueueEndActions(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedQueueEndActions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllSupportedRate(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addAllSupportedRate(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addCurrentPlaybackSessionTypes(Ldh/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addCurrentPlaybackSessionTypes(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addPreferredInterval(Ldh/a;D)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addPreferredInterval(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic addSupportedCustomQueueIdentifier(Ldh/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedCustomQueueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addSupportedInsertionPositions(Ldh/a;I)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedInsertionPositions(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic addSupportedPlaybackQueueTypes(Ldh/a;I)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedPlaybackQueueTypes(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic addSupportedPlaybackSessionIdentifiers(Ldh/a;Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedPlaybackSessionIdentifiers(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addSupportedPlaybackSessionTypes(Ldh/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedPlaybackSessionTypes(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addSupportedQueueEndActions(Ldh/a;Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedQueueEndActions(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addSupportedRate(Ldh/a;F)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addSupportedRate(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearActive()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearActive()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearCanScrub()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearCanScrub()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearCommand()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearCommand()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearCurrentPlaybackSessionTypes(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearCurrentPlaybackSessionTypes()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearCurrentQueueEndAction()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDisabledReason()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearDisabledReason()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearEnabled()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearEnabled()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLocalizedShortTitle()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearLocalizedShortTitle()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLocalizedTitle()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearLocalizedTitle()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearMaximumRating()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearMaximumRating()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearMinimumRating()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearMinimumRating()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearNumAvailableSkips()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearNumAvailableSkips()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPlaybackSessionIdentifier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearPlaybackSessionIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearPreferredInterval(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearPreferredInterval()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearPreferredPlaybackRate()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearPreferredPlaybackRate()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPresentationStyle()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearPresentationStyle()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearProactiveCommandOptions()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRepeatMode()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearRepeatMode()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearShuffleMode()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearShuffleMode()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSkipFrequency()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSkipFrequency()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSkipInterval()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSkipInterval()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSleepTimerFireDate()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSleepTimerFireDate()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSleepTimerStopMode()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSleepTimerTime()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSleepTimerTime()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearSupportedCustomQueueIdentifier(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedCustomQueueIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearSupportedInsertionPositions(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedInsertionPositions()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearSupportedPlaybackQueueTypes(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedPlaybackQueueTypes()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearSupportedPlaybackSessionIdentifiers(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedPlaybackSessionIdentifiers()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearSupportedPlaybackSessionTypes(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedPlaybackSessionTypes()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearSupportedQueueEndActions(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedQueueEndActions()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearSupportedRate(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearSupportedRate()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearTailInsertionContentItemID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearTailInsertionContentItemID()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearUpNextItemCount()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearUpNextItemCount()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearVocalsControlActive()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearVocalsControlActive()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearVocalsControlContinuous()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearVocalsControlContinuous()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearVocalsControlLevel()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearVocalsControlLevel()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearVocalsControlMaxLevel()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearVocalsControlMaxLevel()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearVocalsControlMinLevel()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearVocalsControlMinLevel()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getCanScrub()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getCanScrub()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getCommand(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getCurrentPlaybackSessionTypes()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getCurrentPlaybackSessionTypesList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getCurrentQueueEndAction(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getDisabledReason()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getDisabledReason()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDisabledReason(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLocalizedShortTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getLocalizedShortTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLocalizedShortTitle(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLocalizedTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getLocalizedTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLocalizedTitle(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getMaximumRating()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getMaximumRating()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getMinimumRating()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getMinimumRating()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getNumAvailableSkips()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getNumAvailableSkips()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPlaybackSessionIdentifier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getPreferredInterval()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getPreferredIntervalList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getPreferredIntervalList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getPreferredPlaybackRate()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getPreferredPlaybackRate()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPresentationStyle()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getPresentationStyle()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getProactiveCommandOptions(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getProactiveCommandOptionsOrNull(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKtKt;->getProactiveCommandOptionsOrNull(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getRepeatMode(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getShuffleMode(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSkipFrequency()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSkipFrequency()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSkipInterval()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSkipInterval()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSleepTimerFireDate()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSleepTimerFireDate()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSleepTimerStopMode(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSleepTimerTime()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSleepTimerTime()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final synthetic getSupportedCustomQueueIdentifier()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedCustomQueueIdentifierList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getSupportedInsertionPositions()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedInsertionPositionsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedInsertionPositionsList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getSupportedPlaybackQueueTypes()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackQueueTypesList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedPlaybackQueueTypesList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getSupportedPlaybackSessionIdentifiers()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedPlaybackSessionIdentifiersList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getSupportedPlaybackSessionTypes()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedPlaybackSessionTypesList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getSupportedQueueEndActions()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedQueueEndActionsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedQueueEndActionsList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getSupportedRate()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedRateList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSupportedRateList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getTailInsertionContentItemID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getTailInsertionContentItemID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTailInsertionContentItemID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getUpNextItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getUpNextItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getVocalsControlActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getVocalsControlActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getVocalsControlContinuous()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getVocalsControlLevel()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getVocalsControlLevel()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getVocalsControlMaxLevel()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getVocalsControlMaxLevel()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getVocalsControlMinLevel()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getVocalsControlMinLevel()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasCanScrub()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasCanScrub()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasCommand()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasCommand()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasCurrentQueueEndAction()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasCurrentQueueEndAction()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDisabledReason()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasDisabledReason()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocalizedShortTitle()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasLocalizedShortTitle()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocalizedTitle()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasLocalizedTitle()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasMaximumRating()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasMaximumRating()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasMinimumRating()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasMinimumRating()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasNumAvailableSkips()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasNumAvailableSkips()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPlaybackSessionIdentifier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasPlaybackSessionIdentifier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPreferredPlaybackRate()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasPreferredPlaybackRate()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPresentationStyle()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasPresentationStyle()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasProactiveCommandOptions()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasProactiveCommandOptions()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRepeatMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasRepeatMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasShuffleMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasShuffleMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSkipFrequency()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasSkipFrequency()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSkipInterval()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasSkipInterval()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSleepTimerFireDate()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasSleepTimerFireDate()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSleepTimerStopMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasSleepTimerStopMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSleepTimerTime()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasSleepTimerTime()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasTailInsertionContentItemID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasTailInsertionContentItemID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasUpNextItemCount()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasUpNextItemCount()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasVocalsControlActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasVocalsControlActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasVocalsControlContinuous()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasVocalsControlLevel()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasVocalsControlLevel()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasVocalsControlMaxLevel()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasVocalsControlMaxLevel()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasVocalsControlMinLevel()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasVocalsControlMinLevel()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllCurrentPlaybackSessionTypes(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$CurrentPlaybackSessionTypesProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllCurrentPlaybackSessionTypes(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllPreferredInterval(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Double;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$PreferredIntervalProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllPreferredInterval(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedCustomQueueIdentifier(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedCustomQueueIdentifierProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedCustomQueueIdentifier(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedInsertionPositions(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedInsertionPositionsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedInsertionPositions(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedPlaybackQueueTypes(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackQueueTypesProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedPlaybackQueueTypes(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedPlaybackSessionIdentifiers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionIdentifiersProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedPlaybackSessionIdentifiers(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedPlaybackSessionTypes(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionTypesProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedPlaybackSessionTypes(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedQueueEndActions(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedQueueEndActionsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedQueueEndActions(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllSupportedRate(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Float;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedRateProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addAllSupportedRate(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignCurrentPlaybackSessionTypes(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$CurrentPlaybackSessionTypesProxy;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addCurrentPlaybackSessionTypes(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignPreferredInterval(Ldh/a;D)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Double;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$PreferredIntervalProxy;",
            ">;D)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addPreferredInterval(Ldh/a;D)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic plusAssignSupportedCustomQueueIdentifier(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedCustomQueueIdentifierProxy;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedCustomQueueIdentifier(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignSupportedInsertionPositions(Ldh/a;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedInsertionPositionsProxy;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedInsertionPositions(Ldh/a;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic plusAssignSupportedPlaybackQueueTypes(Ldh/a;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackQueueTypesProxy;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedPlaybackQueueTypes(Ldh/a;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic plusAssignSupportedPlaybackSessionIdentifiers(Ldh/a;Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionIdentifiersProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedPlaybackSessionIdentifiers(Ldh/a;Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignSupportedPlaybackSessionTypes(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionTypesProxy;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedPlaybackSessionTypes(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignSupportedQueueEndActions(Ldh/a;Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedQueueEndActionsProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedQueueEndActions(Ldh/a;Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignSupportedRate(Ldh/a;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/Float;",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedRateProxy;",
            ">;F)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->addSupportedRate(Ldh/a;F)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setActive(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCanScrub(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCanScrub(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setCurrentPlaybackSessionTypes(Ldh/a;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCurrentPlaybackSessionTypes(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setCurrentQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCurrentQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setDisabledReason(Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setDisabledReason(Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setEnabled(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLocalizedShortTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setLocalizedShortTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLocalizedTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setLocalizedTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setMaximumRating(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setMaximumRating(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setMinimumRating(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setMinimumRating(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setNumAvailableSkips(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setNumAvailableSkips(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPlaybackSessionIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setPlaybackSessionIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setPreferredInterval(Ldh/a;ID)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3, p4}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setPreferredInterval(ID)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPreferredPlaybackRate(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setPreferredPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPresentationStyle(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setPresentationStyle(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setProactiveCommandOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setProactiveCommandOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSkipFrequency(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSkipFrequency(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSkipInterval(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSkipInterval(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSleepTimerFireDate(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSleepTimerFireDate(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSleepTimerStopMode(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSleepTimerStopMode(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSleepTimerTime(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSleepTimerTime(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic setSupportedCustomQueueIdentifier(Ldh/a;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedCustomQueueIdentifier(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setSupportedInsertionPositions(Ldh/a;II)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedInsertionPositions(II)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setSupportedPlaybackQueueTypes(Ldh/a;II)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedPlaybackQueueTypes(II)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setSupportedPlaybackSessionIdentifiers(Ldh/a;ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedPlaybackSessionIdentifiers(ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setSupportedPlaybackSessionTypes(Ldh/a;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedPlaybackSessionTypes(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setSupportedQueueEndActions(Ldh/a;ILcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedQueueEndActions(ILcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setSupportedRate(Ldh/a;IF)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSupportedRate(IF)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTailInsertionContentItemID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setTailInsertionContentItemID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setUpNextItemCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setUpNextItemCount(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVocalsControlActive(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVocalsControlContinuous(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlContinuous(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVocalsControlLevel(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVocalsControlMaxLevel(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlMaxLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVocalsControlMinLevel(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlMinLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
