.class public final Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AirplayReceiversProxy;,
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AllClusteredDevicesProxy;,
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$ClusteredDevicesProxy;,
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$GroupedDevicesProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u00084\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008%\n\u0002\u0010\t\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\\\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0007\u0018\u0000 \u00cd\u00022\u00020\u0001:\n\u00cd\u0002\u00ce\u0002\u00cf\u0002\u00d0\u0002\u00d1\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\u000c\u00a2\u0006\u0004\u0008 \u0010\u000eJ\r\u0010!\u001a\u00020\t\u00a2\u0006\u0004\u0008!\u0010\u000bJ\r\u0010\"\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\"\u0010\u000eJ\r\u0010#\u001a\u00020\t\u00a2\u0006\u0004\u0008#\u0010\u000bJ\r\u0010$\u001a\u00020\u000c\u00a2\u0006\u0004\u0008$\u0010\u000eJ\r\u0010%\u001a\u00020\t\u00a2\u0006\u0004\u0008%\u0010\u000bJ\r\u0010&\u001a\u00020\u000c\u00a2\u0006\u0004\u0008&\u0010\u000eJ\r\u0010\'\u001a\u00020\t\u00a2\u0006\u0004\u0008\'\u0010\u000bJ\r\u0010(\u001a\u00020\u000c\u00a2\u0006\u0004\u0008(\u0010\u000eJ\r\u0010)\u001a\u00020\t\u00a2\u0006\u0004\u0008)\u0010\u000bJ\r\u0010*\u001a\u00020\u000c\u00a2\u0006\u0004\u0008*\u0010\u000eJ\r\u0010+\u001a\u00020\t\u00a2\u0006\u0004\u0008+\u0010\u000bJ\r\u0010,\u001a\u00020\u000c\u00a2\u0006\u0004\u0008,\u0010\u000eJ\r\u0010-\u001a\u00020\t\u00a2\u0006\u0004\u0008-\u0010\u000bJ\r\u0010.\u001a\u00020\u000c\u00a2\u0006\u0004\u0008.\u0010\u000eJ\r\u0010/\u001a\u00020\t\u00a2\u0006\u0004\u0008/\u0010\u000bJ\r\u00100\u001a\u00020\u000c\u00a2\u0006\u0004\u00080\u0010\u000eJ\r\u00101\u001a\u00020\t\u00a2\u0006\u0004\u00081\u0010\u000bJ\r\u00102\u001a\u00020\u000c\u00a2\u0006\u0004\u00082\u0010\u000eJ\r\u00103\u001a\u00020\t\u00a2\u0006\u0004\u00083\u0010\u000bJ\r\u00104\u001a\u00020\u000c\u00a2\u0006\u0004\u00084\u0010\u000eJ\r\u00105\u001a\u00020\t\u00a2\u0006\u0004\u00085\u0010\u000bJ\r\u00106\u001a\u00020\u000c\u00a2\u0006\u0004\u00086\u0010\u000eJ\r\u00107\u001a\u00020\t\u00a2\u0006\u0004\u00087\u0010\u000bJ\r\u00108\u001a\u00020\u000c\u00a2\u0006\u0004\u00088\u0010\u000eJ\r\u00109\u001a\u00020\t\u00a2\u0006\u0004\u00089\u0010\u000bJ\r\u0010:\u001a\u00020\u000c\u00a2\u0006\u0004\u0008:\u0010\u000eJ\r\u0010;\u001a\u00020\t\u00a2\u0006\u0004\u0008;\u0010\u000bJ\r\u0010<\u001a\u00020\u000c\u00a2\u0006\u0004\u0008<\u0010\u000eJ\r\u0010=\u001a\u00020\t\u00a2\u0006\u0004\u0008=\u0010\u000bJ\r\u0010>\u001a\u00020\u000c\u00a2\u0006\u0004\u0008>\u0010\u000eJ\r\u0010?\u001a\u00020\t\u00a2\u0006\u0004\u0008?\u0010\u000bJ\r\u0010@\u001a\u00020\u000c\u00a2\u0006\u0004\u0008@\u0010\u000eJ\'\u0010F\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008D\u0010EJ(\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020\u0006H\u0087\n\u00a2\u0006\u0004\u0008G\u0010EJ-\u0010M\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0007\u00a2\u0006\u0004\u0008K\u0010LJ.\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0087\n\u00a2\u0006\u0004\u0008N\u0010LJ0\u0010S\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020\u0006H\u0087\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u001f\u0010V\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0AH\u0007\u00a2\u0006\u0004\u0008T\u0010UJ\r\u0010W\u001a\u00020\t\u00a2\u0006\u0004\u0008W\u0010\u000bJ\r\u0010X\u001a\u00020\u000c\u00a2\u0006\u0004\u0008X\u0010\u000eJ\r\u0010Y\u001a\u00020\t\u00a2\u0006\u0004\u0008Y\u0010\u000bJ\r\u0010Z\u001a\u00020\u000c\u00a2\u0006\u0004\u0008Z\u0010\u000eJ\r\u0010[\u001a\u00020\t\u00a2\u0006\u0004\u0008[\u0010\u000bJ\r\u0010\\\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\\\u0010\u000eJ\r\u0010]\u001a\u00020\t\u00a2\u0006\u0004\u0008]\u0010\u000bJ\r\u0010^\u001a\u00020\u000c\u00a2\u0006\u0004\u0008^\u0010\u000eJ\'\u0010F\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u0006\u0010C\u001a\u00020_H\u0007\u00a2\u0006\u0004\u0008a\u0010bJ(\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u0006\u0010C\u001a\u00020_H\u0087\n\u00a2\u0006\u0004\u0008c\u0010bJ-\u0010M\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020_0IH\u0007\u00a2\u0006\u0004\u0008d\u0010LJ.\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020_0IH\u0087\n\u00a2\u0006\u0004\u0008e\u0010LJ0\u0010S\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020_H\u0087\u0002\u00a2\u0006\u0004\u0008f\u0010gJ\u001f\u0010V\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0AH\u0007\u00a2\u0006\u0004\u0008h\u0010UJ\r\u0010i\u001a\u00020\t\u00a2\u0006\u0004\u0008i\u0010\u000bJ\r\u0010j\u001a\u00020\u000c\u00a2\u0006\u0004\u0008j\u0010\u000eJ\r\u0010k\u001a\u00020\t\u00a2\u0006\u0004\u0008k\u0010\u000bJ\r\u0010l\u001a\u00020\u000c\u00a2\u0006\u0004\u0008l\u0010\u000eJ\r\u0010m\u001a\u00020\t\u00a2\u0006\u0004\u0008m\u0010\u000bJ\r\u0010n\u001a\u00020\u000c\u00a2\u0006\u0004\u0008n\u0010\u000eJ\r\u0010o\u001a\u00020\t\u00a2\u0006\u0004\u0008o\u0010\u000bJ\r\u0010p\u001a\u00020\u000c\u00a2\u0006\u0004\u0008p\u0010\u000eJ\r\u0010q\u001a\u00020\t\u00a2\u0006\u0004\u0008q\u0010\u000bJ\r\u0010r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008r\u0010\u000eJ\r\u0010s\u001a\u00020\t\u00a2\u0006\u0004\u0008s\u0010\u000bJ\r\u0010t\u001a\u00020\u000c\u00a2\u0006\u0004\u0008t\u0010\u000eJ\r\u0010u\u001a\u00020\t\u00a2\u0006\u0004\u0008u\u0010\u000bJ\r\u0010v\u001a\u00020\u000c\u00a2\u0006\u0004\u0008v\u0010\u000eJ\r\u0010w\u001a\u00020\t\u00a2\u0006\u0004\u0008w\u0010\u000bJ\r\u0010x\u001a\u00020\u000c\u00a2\u0006\u0004\u0008x\u0010\u000eJ\r\u0010y\u001a\u00020\t\u00a2\u0006\u0004\u0008y\u0010\u000bJ\r\u0010z\u001a\u00020\u000c\u00a2\u0006\u0004\u0008z\u0010\u000eJ\r\u0010{\u001a\u00020\t\u00a2\u0006\u0004\u0008{\u0010\u000bJ\r\u0010|\u001a\u00020\u000c\u00a2\u0006\u0004\u0008|\u0010\u000eJ\'\u0010F\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u0006\u0010C\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008~\u0010EJ(\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u0006\u0010C\u001a\u00020\u0006H\u0087\n\u00a2\u0006\u0004\u0008\u007f\u0010EJ.\u0010M\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0007\u00a2\u0006\u0005\u0008\u0080\u0001\u0010LJ/\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0087\n\u00a2\u0006\u0005\u0008\u0081\u0001\u0010LJ1\u0010S\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020\u0006H\u0087\u0002\u00a2\u0006\u0005\u0008\u0082\u0001\u0010RJ \u0010V\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0AH\u0007\u00a2\u0006\u0005\u0008\u0083\u0001\u0010UJ\u000f\u0010\u0084\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0084\u0001\u0010\u000bJ\u000f\u0010\u0085\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0085\u0001\u0010\u000eJ\u000f\u0010\u0086\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0086\u0001\u0010\u000bJ\u000f\u0010\u0087\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0087\u0001\u0010\u000eJ\u000f\u0010\u0088\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0088\u0001\u0010\u000bJ\u000f\u0010\u0089\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0089\u0001\u0010\u000eJ)\u0010F\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u0006\u0010C\u001a\u00020\u0006H\u0007\u00a2\u0006\u0005\u0008\u0080\u0001\u0010EJ*\u0010H\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u0006\u0010C\u001a\u00020\u0006H\u0087\n\u00a2\u0006\u0005\u0008\u0081\u0001\u0010EJ/\u0010M\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0007\u00a2\u0006\u0005\u0008\u008b\u0001\u0010LJ0\u0010H\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u000c\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0087\n\u00a2\u0006\u0005\u0008\u008c\u0001\u0010LJ2\u0010S\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020\u0006H\u0087\u0002\u00a2\u0006\u0005\u0008\u008d\u0001\u0010RJ!\u0010V\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010AH\u0007\u00a2\u0006\u0005\u0008\u008e\u0001\u0010UJ\u000f\u0010\u008f\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u008f\u0001\u0010\u000bJ\u000f\u0010\u0090\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0090\u0001\u0010\u000eJ\u000f\u0010\u0091\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0091\u0001\u0010\u000bJ\u000f\u0010\u0092\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0092\u0001\u0010\u000eJ\u000f\u0010\u0093\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0093\u0001\u0010\u000bJ\u000f\u0010\u0094\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0094\u0001\u0010\u000eJ\u000f\u0010\u0095\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0095\u0001\u0010\u000bJ\u000f\u0010\u0096\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0096\u0001\u0010\u000eJ\u000f\u0010\u0097\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0097\u0001\u0010\u000bJ\u000f\u0010\u0098\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u0098\u0001\u0010\u000eJ\u000f\u0010\u0099\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u0099\u0001\u0010\u000bJ\u000f\u0010\u009a\u0001\u001a\u00020\u000c\u00a2\u0006\u0005\u0008\u009a\u0001\u0010\u000eR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0003\u0010\u009b\u0001R)\u0010\u00a0\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009c\u0001\u0010\u009d\u0001\"\u0006\u0008\u009e\u0001\u0010\u009f\u0001R)\u0010\u00a3\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a1\u0001\u0010\u009d\u0001\"\u0006\u0008\u00a2\u0001\u0010\u009f\u0001R)\u0010\u00a6\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a4\u0001\u0010\u009d\u0001\"\u0006\u0008\u00a5\u0001\u0010\u009f\u0001R)\u0010\u00a9\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a7\u0001\u0010\u009d\u0001\"\u0006\u0008\u00a8\u0001\u0010\u009f\u0001R)\u0010\u00ac\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00aa\u0001\u0010\u009d\u0001\"\u0006\u0008\u00ab\u0001\u0010\u009f\u0001R)\u0010\u00af\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ad\u0001\u0010\u009d\u0001\"\u0006\u0008\u00ae\u0001\u0010\u009f\u0001R+\u0010\u00b5\u0001\u001a\u00030\u00b0\u00012\u0007\u0010C\u001a\u00030\u00b0\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00b1\u0001\u0010\u00b2\u0001\"\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001R)\u0010\u00ba\u0001\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001\"\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R(\u0010\u00be\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00bb\u0001\u0010\u000e\"\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001R(\u0010\u00c1\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00bf\u0001\u0010\u000e\"\u0006\u0008\u00c0\u0001\u0010\u00bd\u0001R(\u0010\u00c4\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c2\u0001\u0010\u000e\"\u0006\u0008\u00c3\u0001\u0010\u00bd\u0001R)\u0010\u00c7\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c5\u0001\u0010\u009d\u0001\"\u0006\u0008\u00c6\u0001\u0010\u009f\u0001R(\u0010\u00ca\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c8\u0001\u0010\u000e\"\u0006\u0008\u00c9\u0001\u0010\u00bd\u0001R(\u0010\u00cd\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00cb\u0001\u0010\u000e\"\u0006\u0008\u00cc\u0001\u0010\u00bd\u0001R(\u0010\u00d0\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ce\u0001\u0010\u000e\"\u0006\u0008\u00cf\u0001\u0010\u00bd\u0001R+\u0010\u00d6\u0001\u001a\u00030\u00d1\u00012\u0007\u0010C\u001a\u00030\u00d1\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001\"\u0006\u0008\u00d4\u0001\u0010\u00d5\u0001R)\u0010\u00d9\u0001\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d7\u0001\u0010\u00b7\u0001\"\u0006\u0008\u00d8\u0001\u0010\u00b9\u0001R)\u0010\u00dc\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00da\u0001\u0010\u009d\u0001\"\u0006\u0008\u00db\u0001\u0010\u009f\u0001R)\u0010\u00df\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00dd\u0001\u0010\u009d\u0001\"\u0006\u0008\u00de\u0001\u0010\u009f\u0001R+\u0010\u00e5\u0001\u001a\u00030\u00e0\u00012\u0007\u0010C\u001a\u00030\u00e0\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001\"\u0006\u0008\u00e3\u0001\u0010\u00e4\u0001R)\u0010\u00e8\u0001\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00e6\u0001\u0010\u00b7\u0001\"\u0006\u0008\u00e7\u0001\u0010\u00b9\u0001R(\u0010\u00eb\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e9\u0001\u0010\u000e\"\u0006\u0008\u00ea\u0001\u0010\u00bd\u0001R(\u0010\u00ee\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ec\u0001\u0010\u000e\"\u0006\u0008\u00ed\u0001\u0010\u00bd\u0001R)\u0010\u00f1\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ef\u0001\u0010\u009d\u0001\"\u0006\u0008\u00f0\u0001\u0010\u009f\u0001R)\u0010\u00f4\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f2\u0001\u0010\u009d\u0001\"\u0006\u0008\u00f3\u0001\u0010\u009f\u0001R)\u0010\u00f7\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f5\u0001\u0010\u009d\u0001\"\u0006\u0008\u00f6\u0001\u0010\u009f\u0001R \u0010\u00fa\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f8\u0001\u0010\u00f9\u0001R(\u0010\u00fd\u0001\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00fb\u0001\u0010\u000e\"\u0006\u0008\u00fc\u0001\u0010\u00bd\u0001R(\u0010\u0080\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00fe\u0001\u0010\u000e\"\u0006\u0008\u00ff\u0001\u0010\u00bd\u0001R)\u0010\u0083\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0081\u0002\u0010\u009d\u0001\"\u0006\u0008\u0082\u0002\u0010\u009f\u0001R)\u0010\u0086\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0084\u0002\u0010\u009d\u0001\"\u0006\u0008\u0085\u0002\u0010\u009f\u0001R \u0010\u0088\u0002\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0087\u0002\u0010\u00f9\u0001R)\u0010\u008b\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0089\u0002\u0010\u009d\u0001\"\u0006\u0008\u008a\u0002\u0010\u009f\u0001R)\u0010\u008e\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008c\u0002\u0010\u009d\u0001\"\u0006\u0008\u008d\u0002\u0010\u009f\u0001R)\u0010\u0091\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008f\u0002\u0010\u009d\u0001\"\u0006\u0008\u0090\u0002\u0010\u009f\u0001R)\u0010\u0094\u0002\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0092\u0002\u0010\u00b7\u0001\"\u0006\u0008\u0093\u0002\u0010\u00b9\u0001R(\u0010\u0097\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0095\u0002\u0010\u000e\"\u0006\u0008\u0096\u0002\u0010\u00bd\u0001R)\u0010\u009a\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0098\u0002\u0010\u009d\u0001\"\u0006\u0008\u0099\u0002\u0010\u009f\u0001R(\u0010\u009d\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009b\u0002\u0010\u000e\"\u0006\u0008\u009c\u0002\u0010\u00bd\u0001R)\u0010\u00a0\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009e\u0002\u0010\u009d\u0001\"\u0006\u0008\u009f\u0002\u0010\u009f\u0001R)\u0010\u00a3\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a1\u0002\u0010\u009d\u0001\"\u0006\u0008\u00a2\u0002\u0010\u009f\u0001R)\u0010\u00a6\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a4\u0002\u0010\u009d\u0001\"\u0006\u0008\u00a5\u0002\u0010\u009f\u0001R \u0010\u00a8\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00a7\u0002\u0010\u00f9\u0001R(\u0010\u00ab\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00a9\u0002\u0010\u000e\"\u0006\u0008\u00aa\u0002\u0010\u00bd\u0001R(\u0010\u00ae\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ac\u0002\u0010\u000e\"\u0006\u0008\u00ad\u0002\u0010\u00bd\u0001R)\u0010\u00b1\u0002\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00af\u0002\u0010\u00b7\u0001\"\u0006\u0008\u00b0\u0002\u0010\u00b9\u0001R!\u0010\u00b3\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00b2\u0002\u0010\u00f9\u0001R(\u0010\u00b6\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00b4\u0002\u0010\u000e\"\u0006\u0008\u00b5\u0002\u0010\u00bd\u0001R)\u0010\u00b9\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00b7\u0002\u0010\u009d\u0001\"\u0006\u0008\u00b8\u0002\u0010\u009f\u0001R)\u0010\u00bc\u0002\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ba\u0002\u0010\u00b7\u0001\"\u0006\u0008\u00bb\u0002\u0010\u00b9\u0001R+\u0010\u00c2\u0002\u001a\u00030\u00bd\u00022\u0007\u0010C\u001a\u00030\u00bd\u00028G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00be\u0002\u0010\u00bf\u0002\"\u0006\u0008\u00c0\u0002\u0010\u00c1\u0002R(\u0010\u00c6\u0002\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c3\u0002\u0010\u0008\"\u0006\u0008\u00c4\u0002\u0010\u00c5\u0002R\u001a\u0010\u00c9\u0002\u001a\u0004\u0018\u00010\u0006*\u00020\u00008F\u00a2\u0006\u0008\u001a\u0006\u0008\u00c7\u0002\u0010\u00c8\u0002R(\u0010\u00cc\u0002\u001a\u00020\u000c2\u0006\u0010C\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ca\u0002\u0010\u000e\"\u0006\u0008\u00cb\u0002\u0010\u00bd\u0001\u00a8\u0006\u00d2\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
        "",
        "clearUniqueIdentifier",
        "()V",
        "",
        "hasUniqueIdentifier",
        "()Z",
        "clearName",
        "hasName",
        "clearLocalizedModelName",
        "hasLocalizedModelName",
        "clearSystemBuildVersion",
        "hasSystemBuildVersion",
        "clearApplicationBundleIdentifier",
        "hasApplicationBundleIdentifier",
        "clearApplicationBundleVersion",
        "hasApplicationBundleVersion",
        "clearProtocolVersion",
        "hasProtocolVersion",
        "clearLastSupportedMessageType",
        "hasLastSupportedMessageType",
        "clearSupportsSystemPairing",
        "hasSupportsSystemPairing",
        "clearAllowsPairing",
        "hasAllowsPairing",
        "clearConnected",
        "hasConnected",
        "clearSystemMediaApplication",
        "hasSystemMediaApplication",
        "clearSupportsACL",
        "hasSupportsACL",
        "clearSupportsSharedQueue",
        "hasSupportsSharedQueue",
        "clearSupportsExtendedMotion",
        "hasSupportsExtendedMotion",
        "clearBluetoothAddress",
        "hasBluetoothAddress",
        "clearSharedQueueVersion",
        "hasSharedQueueVersion",
        "clearDeviceUID",
        "hasDeviceUID",
        "clearManagedConfigDeviceID",
        "hasManagedConfigDeviceID",
        "clearDeviceClass",
        "hasDeviceClass",
        "clearLogicalDeviceCount",
        "hasLogicalDeviceCount",
        "clearTightlySyncedGroup",
        "hasTightlySyncedGroup",
        "clearIsProxyGroupPlayer",
        "hasIsProxyGroupPlayer",
        "clearTightSyncUID",
        "hasTightSyncUID",
        "clearGroupUID",
        "hasGroupUID",
        "clearGroupName",
        "hasGroupName",
        "Ldh/a;",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$GroupedDevicesProxy;",
        "value",
        "addGroupedDevices",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V",
        "add",
        "plusAssignGroupedDevices",
        "plusAssign",
        "",
        "values",
        "addAllGroupedDevices",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllGroupedDevices",
        "",
        "index",
        "setGroupedDevices",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V",
        "set",
        "clearGroupedDevices",
        "(Ldh/a;)V",
        "clear",
        "clearIsGroupLeader",
        "hasIsGroupLeader",
        "clearIsAirplayActive",
        "hasIsAirplayActive",
        "clearSystemPodcastApplication",
        "hasSystemPodcastApplication",
        "clearSenderDefaultGroupUID",
        "hasSenderDefaultGroupUID",
        "",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AirplayReceiversProxy;",
        "addAirplayReceivers",
        "(Ldh/a;Ljava/lang/String;)V",
        "plusAssignAirplayReceivers",
        "addAllAirplayReceivers",
        "plusAssignAllAirplayReceivers",
        "setAirplayReceivers",
        "(Ldh/a;ILjava/lang/String;)V",
        "clearAirplayReceivers",
        "clearLinkAgent",
        "hasLinkAgent",
        "clearClusterID",
        "hasClusterID",
        "clearClusterLeaderID",
        "hasClusterLeaderID",
        "clearClusterType",
        "hasClusterType",
        "clearIsClusterAware",
        "hasIsClusterAware",
        "clearModelID",
        "hasModelID",
        "clearSupportsMultiplayer",
        "hasSupportsMultiplayer",
        "clearRoutingContextID",
        "hasRoutingContextID",
        "clearAirPlayGroupID",
        "hasAirPlayGroupID",
        "clearSystemBooksApplication",
        "hasSystemBooksApplication",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$ClusteredDevicesProxy;",
        "addClusteredDevices",
        "plusAssignClusteredDevices",
        "addAllClusteredDevices",
        "plusAssignAllClusteredDevices",
        "setClusteredDevices",
        "clearClusteredDevices",
        "clearParentGroupContainsDiscoverableGroupLeader",
        "hasParentGroupContainsDiscoverableGroupLeader",
        "clearGroupContainsDiscoverableGroupLeader",
        "hasGroupContainsDiscoverableGroupLeader",
        "clearLastKnownClusterType",
        "hasLastKnownClusterType",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AllClusteredDevicesProxy;",
        "addAllAllClusteredDevices",
        "plusAssignAllAllClusteredDevices",
        "setAllClusteredDevices",
        "clearAllClusteredDevices",
        "clearSupportsOutputContextSync",
        "hasSupportsOutputContextSync",
        "clearComputerName",
        "hasComputerName",
        "clearConfiguredClusterSize",
        "hasConfiguredClusterSize",
        "clearPreferredEncoding",
        "hasPreferredEncoding",
        "clearLeaderDeviceInfo",
        "hasLeaderDeviceInfo",
        "clearIsClusterLeader",
        "hasIsClusterLeader",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
        "getUniqueIdentifier",
        "()Ljava/lang/String;",
        "setUniqueIdentifier",
        "(Ljava/lang/String;)V",
        "uniqueIdentifier",
        "getName",
        "setName",
        "name",
        "getLocalizedModelName",
        "setLocalizedModelName",
        "localizedModelName",
        "getSystemBuildVersion",
        "setSystemBuildVersion",
        "systemBuildVersion",
        "getApplicationBundleIdentifier",
        "setApplicationBundleIdentifier",
        "applicationBundleIdentifier",
        "getApplicationBundleVersion",
        "setApplicationBundleVersion",
        "applicationBundleVersion",
        "",
        "getProtocolVersion",
        "()J",
        "setProtocolVersion",
        "(J)V",
        "protocolVersion",
        "getLastSupportedMessageType",
        "()I",
        "setLastSupportedMessageType",
        "(I)V",
        "lastSupportedMessageType",
        "getSupportsSystemPairing",
        "setSupportsSystemPairing",
        "(Z)V",
        "supportsSystemPairing",
        "getAllowsPairing",
        "setAllowsPairing",
        "allowsPairing",
        "getConnected",
        "setConnected",
        "connected",
        "getSystemMediaApplication",
        "setSystemMediaApplication",
        "systemMediaApplication",
        "getSupportsACL",
        "setSupportsACL",
        "supportsACL",
        "getSupportsSharedQueue",
        "setSupportsSharedQueue",
        "supportsSharedQueue",
        "getSupportsExtendedMotion",
        "setSupportsExtendedMotion",
        "supportsExtendedMotion",
        "Lcom/google/protobuf/h;",
        "getBluetoothAddress",
        "()Lcom/google/protobuf/h;",
        "setBluetoothAddress",
        "(Lcom/google/protobuf/h;)V",
        "bluetoothAddress",
        "getSharedQueueVersion",
        "setSharedQueueVersion",
        "sharedQueueVersion",
        "getDeviceUID",
        "setDeviceUID",
        "deviceUID",
        "getManagedConfigDeviceID",
        "setManagedConfigDeviceID",
        "managedConfigDeviceID",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;",
        "getDeviceClass",
        "()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;",
        "setDeviceClass",
        "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;)V",
        "deviceClass",
        "getLogicalDeviceCount",
        "setLogicalDeviceCount",
        "logicalDeviceCount",
        "getTightlySyncedGroup",
        "setTightlySyncedGroup",
        "tightlySyncedGroup",
        "getIsProxyGroupPlayer",
        "setIsProxyGroupPlayer",
        "isProxyGroupPlayer",
        "getTightSyncUID",
        "setTightSyncUID",
        "tightSyncUID",
        "getGroupUID",
        "setGroupUID",
        "groupUID",
        "getGroupName",
        "setGroupName",
        "groupName",
        "getGroupedDevices",
        "()Ldh/a;",
        "groupedDevices",
        "getIsGroupLeader",
        "setIsGroupLeader",
        "isGroupLeader",
        "getIsAirplayActive",
        "setIsAirplayActive",
        "isAirplayActive",
        "getSystemPodcastApplication",
        "setSystemPodcastApplication",
        "systemPodcastApplication",
        "getSenderDefaultGroupUID",
        "setSenderDefaultGroupUID",
        "senderDefaultGroupUID",
        "getAirplayReceivers",
        "airplayReceivers",
        "getLinkAgent",
        "setLinkAgent",
        "linkAgent",
        "getClusterID",
        "setClusterID",
        "clusterID",
        "getClusterLeaderID",
        "setClusterLeaderID",
        "clusterLeaderID",
        "getClusterType",
        "setClusterType",
        "clusterType",
        "getIsClusterAware",
        "setIsClusterAware",
        "isClusterAware",
        "getModelID",
        "setModelID",
        "modelID",
        "getSupportsMultiplayer",
        "setSupportsMultiplayer",
        "supportsMultiplayer",
        "getRoutingContextID",
        "setRoutingContextID",
        "routingContextID",
        "getAirPlayGroupID",
        "setAirPlayGroupID",
        "airPlayGroupID",
        "getSystemBooksApplication",
        "setSystemBooksApplication",
        "systemBooksApplication",
        "getClusteredDevices",
        "clusteredDevices",
        "getParentGroupContainsDiscoverableGroupLeader",
        "setParentGroupContainsDiscoverableGroupLeader",
        "parentGroupContainsDiscoverableGroupLeader",
        "getGroupContainsDiscoverableGroupLeader",
        "setGroupContainsDiscoverableGroupLeader",
        "groupContainsDiscoverableGroupLeader",
        "getLastKnownClusterType",
        "setLastKnownClusterType",
        "lastKnownClusterType",
        "getAllClusteredDevices",
        "allClusteredDevices",
        "getSupportsOutputContextSync",
        "setSupportsOutputContextSync",
        "supportsOutputContextSync",
        "getComputerName",
        "setComputerName",
        "computerName",
        "getConfiguredClusterSize",
        "setConfiguredClusterSize",
        "configuredClusterSize",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;",
        "getPreferredEncoding",
        "()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;",
        "setPreferredEncoding",
        "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)V",
        "preferredEncoding",
        "getLeaderDeviceInfo",
        "setLeaderDeviceInfo",
        "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V",
        "leaderDeviceInfo",
        "getLeaderDeviceInfoOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
        "leaderDeviceInfoOrNull",
        "getIsClusterLeader",
        "setIsClusterLeader",
        "isClusterLeader",
        "Companion",
        "GroupedDevicesProxy",
        "AirplayReceiversProxy",
        "ClusteredDevicesProxy",
        "AllClusteredDevicesProxy",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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

.method public final synthetic addAirplayReceivers(Ldh/a;Ljava/lang/String;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addAirplayReceivers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllAirplayReceivers(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addAllAirplayReceivers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllAllClusteredDevices(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addAllAllClusteredDevices(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllClusteredDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "value"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addAllClusteredDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-void
.end method

.method public final synthetic addAllClusteredDevices(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "values"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addAllClusteredDevices(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-void
.end method

.method public final synthetic addAllGroupedDevices(Ldh/a;Ljava/lang/Iterable;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addAllGroupedDevices(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addClusteredDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addClusteredDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addGroupedDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addGroupedDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearAirPlayGroupID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearAirPlayGroupID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearAirplayReceivers(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearAirplayReceivers()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearAllClusteredDevices(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearAllClusteredDevices()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearAllowsPairing()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearAllowsPairing()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearApplicationBundleIdentifier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearApplicationBundleIdentifier()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearApplicationBundleVersion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearApplicationBundleVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearBluetoothAddress()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearBluetoothAddress()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearClusterID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearClusterID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearClusterLeaderID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearClusterLeaderID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearClusterType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearClusterType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearClusteredDevices(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearClusteredDevices()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearComputerName()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearComputerName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearConfiguredClusterSize()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearConfiguredClusterSize()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearConnected()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearConnected()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDeviceClass()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDeviceUID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearDeviceUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearGroupContainsDiscoverableGroupLeader()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearGroupContainsDiscoverableGroupLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearGroupName()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearGroupName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearGroupUID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearGroupUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearGroupedDevices(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearGroupedDevices()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearIsAirplayActive()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearIsAirplayActive()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIsClusterAware()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearIsClusterAware()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIsClusterLeader()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearIsClusterLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIsGroupLeader()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearIsGroupLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIsProxyGroupPlayer()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearIsProxyGroupPlayer()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLastKnownClusterType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearLastKnownClusterType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLastSupportedMessageType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearLastSupportedMessageType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLeaderDeviceInfo()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLinkAgent()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearLinkAgent()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLocalizedModelName()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearLocalizedModelName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLogicalDeviceCount()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearLogicalDeviceCount()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearManagedConfigDeviceID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearManagedConfigDeviceID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearModelID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearModelID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearName()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearParentGroupContainsDiscoverableGroupLeader()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearParentGroupContainsDiscoverableGroupLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPreferredEncoding()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearProtocolVersion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearProtocolVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRoutingContextID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearRoutingContextID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSenderDefaultGroupUID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSenderDefaultGroupUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSharedQueueVersion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSharedQueueVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSupportsACL()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSupportsACL()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSupportsExtendedMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSupportsExtendedMotion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSupportsMultiplayer()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSupportsMultiplayer()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSupportsOutputContextSync()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSupportsOutputContextSync()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSupportsSharedQueue()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSupportsSharedQueue()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSupportsSystemPairing()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSupportsSystemPairing()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSystemBooksApplication()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSystemBooksApplication()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSystemBuildVersion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSystemBuildVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSystemMediaApplication()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSystemMediaApplication()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSystemPodcastApplication()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearSystemPodcastApplication()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearTightSyncUID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearTightSyncUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearTightlySyncedGroup()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearTightlySyncedGroup()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearUniqueIdentifier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearUniqueIdentifier()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getAirPlayGroupID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAirPlayGroupID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAirPlayGroupID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getAirplayReceivers()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getAirplayReceiversList(...)"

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

.method public final synthetic getAllClusteredDevices()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getAllClusteredDevicesList(...)"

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

.method public final getAllowsPairing()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllowsPairing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getApplicationBundleIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getApplicationBundleIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getApplicationBundleIdentifier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getApplicationBundleVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getApplicationBundleVersion()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getApplicationBundleVersion(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getBluetoothAddress()Lcom/google/protobuf/h;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getBluetoothAddress()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getBluetoothAddress(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getClusterID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusterID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getClusterID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getClusterLeaderID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusterLeaderID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getClusterLeaderID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getClusterType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusterType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic getClusteredDevices()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getClusteredDevicesList(...)"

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

.method public final getComputerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getComputerName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getComputerName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getConfiguredClusterSize()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getConfiguredClusterSize()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getConnected()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getConnected()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDeviceClass(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getDeviceUID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getDeviceUID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDeviceUID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupContainsDiscoverableGroupLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getGroupName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getGroupName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getGroupUID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupUID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getGroupUID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getGroupedDevices()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getGroupedDevicesList(...)"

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

.method public final getIsAirplayActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getIsAirplayActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsClusterAware()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getIsClusterAware()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsClusterLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getIsClusterLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsGroupLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getIsGroupLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsProxyGroupPlayer()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getIsProxyGroupPlayer()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLastKnownClusterType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLastKnownClusterType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLastSupportedMessageType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLastSupportedMessageType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLeaderDeviceInfo(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLeaderDeviceInfoOrNull(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKtKt;->getLeaderDeviceInfoOrNull(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getLinkAgent()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLinkAgent()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLinkAgent(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLocalizedModelName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLocalizedModelName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLocalizedModelName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLogicalDeviceCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLogicalDeviceCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getManagedConfigDeviceID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getManagedConfigDeviceID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getManagedConfigDeviceID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getModelID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getModelID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getModelID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getParentGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getParentGroupContainsDiscoverableGroupLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPreferredEncoding(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getProtocolVersion()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getProtocolVersion()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getRoutingContextID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getRoutingContextID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getRoutingContextID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSenderDefaultGroupUID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSenderDefaultGroupUID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSenderDefaultGroupUID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSharedQueueVersion()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSharedQueueVersion()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSupportsACL()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSupportsACL()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSupportsExtendedMotion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSupportsExtendedMotion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSupportsMultiplayer()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSupportsMultiplayer()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSupportsOutputContextSync()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSupportsOutputContextSync()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSupportsSharedQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSupportsSharedQueue()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSupportsSystemPairing()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSupportsSystemPairing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSystemBooksApplication()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSystemBooksApplication()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSystemBooksApplication(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSystemBuildVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSystemBuildVersion()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSystemBuildVersion(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSystemMediaApplication()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSystemMediaApplication()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSystemMediaApplication(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSystemPodcastApplication()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getSystemPodcastApplication()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSystemPodcastApplication(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTightSyncUID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getTightSyncUID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTightSyncUID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTightlySyncedGroup()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getTightlySyncedGroup()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getUniqueIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getUniqueIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getUniqueIdentifier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasAirPlayGroupID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasAirPlayGroupID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasAllowsPairing()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasAllowsPairing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasApplicationBundleIdentifier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasApplicationBundleIdentifier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasApplicationBundleVersion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasApplicationBundleVersion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasBluetoothAddress()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasBluetoothAddress()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasClusterID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasClusterID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasClusterLeaderID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasClusterLeaderID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasClusterType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasClusterType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasComputerName()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasComputerName()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasConfiguredClusterSize()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasConfiguredClusterSize()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasConnected()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasConnected()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDeviceClass()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasDeviceClass()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDeviceUID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasDeviceUID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasGroupContainsDiscoverableGroupLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasGroupName()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasGroupName()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasGroupUID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasGroupUID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsAirplayActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasIsAirplayActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsClusterAware()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasIsClusterAware()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsClusterLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasIsClusterLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsGroupLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasIsGroupLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsProxyGroupPlayer()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasIsProxyGroupPlayer()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLastKnownClusterType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasLastKnownClusterType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLastSupportedMessageType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasLastSupportedMessageType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLeaderDeviceInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasLeaderDeviceInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLinkAgent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasLinkAgent()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocalizedModelName()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasLocalizedModelName()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLogicalDeviceCount()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasLogicalDeviceCount()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasManagedConfigDeviceID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasManagedConfigDeviceID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasModelID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasModelID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasName()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasName()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasParentGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasParentGroupContainsDiscoverableGroupLeader()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPreferredEncoding()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasPreferredEncoding()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasProtocolVersion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasProtocolVersion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRoutingContextID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasRoutingContextID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSenderDefaultGroupUID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSenderDefaultGroupUID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSharedQueueVersion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSharedQueueVersion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSupportsACL()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSupportsACL()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSupportsExtendedMotion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSupportsExtendedMotion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSupportsMultiplayer()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSupportsMultiplayer()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSupportsOutputContextSync()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSupportsOutputContextSync()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSupportsSharedQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSupportsSharedQueue()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSupportsSystemPairing()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSupportsSystemPairing()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSystemBooksApplication()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSystemBooksApplication()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSystemBuildVersion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSystemBuildVersion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSystemMediaApplication()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSystemMediaApplication()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSystemPodcastApplication()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasSystemPodcastApplication()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasTightSyncUID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasTightSyncUID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasTightlySyncedGroup()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasTightlySyncedGroup()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasUniqueIdentifier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->hasUniqueIdentifier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAirplayReceivers(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AirplayReceiversProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addAirplayReceivers(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllAirplayReceivers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AirplayReceiversProxy;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addAllAirplayReceivers(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllAllClusteredDevices(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AllClusteredDevicesProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addAllAllClusteredDevices(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllClusteredDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AllClusteredDevicesProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ")V"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addAllClusteredDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    return-void
.end method

.method public final synthetic plusAssignAllClusteredDevices(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$ClusteredDevicesProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "values"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addAllClusteredDevices(Ldh/a;Ljava/lang/Iterable;)V

    return-void
.end method

.method public final synthetic plusAssignAllGroupedDevices(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$GroupedDevicesProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addAllGroupedDevices(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignClusteredDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$ClusteredDevicesProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addClusteredDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignGroupedDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$GroupedDevicesProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->addGroupedDevices(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setAirPlayGroupID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setAirPlayGroupID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setAirplayReceivers(Ldh/a;ILjava/lang/String;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setAirplayReceivers(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setAllClusteredDevices(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setAllClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setAllowsPairing(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setAllowsPairing(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setApplicationBundleIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setApplicationBundleIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setApplicationBundleVersion(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setApplicationBundleVersion(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setBluetoothAddress(Lcom/google/protobuf/h;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setBluetoothAddress(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setClusterID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setClusterID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setClusterLeaderID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setClusterLeaderID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setClusterType(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setClusterType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic setClusteredDevices(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setComputerName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setComputerName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setConfiguredClusterSize(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setConfiguredClusterSize(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setConnected(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setConnected(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setDeviceClass(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setDeviceClass(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setDeviceUID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setDeviceUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setGroupContainsDiscoverableGroupLeader(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setGroupContainsDiscoverableGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setGroupName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setGroupName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setGroupUID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setGroupUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setGroupedDevices(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setGroupedDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setIsAirplayActive(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsAirplayActive(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIsClusterAware(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsClusterAware(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIsClusterLeader(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsClusterLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIsGroupLeader(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIsProxyGroupPlayer(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsProxyGroupPlayer(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLastKnownClusterType(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLastKnownClusterType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLastSupportedMessageType(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLastSupportedMessageType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLeaderDeviceInfo(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLeaderDeviceInfo(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLinkAgent(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLinkAgent(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLocalizedModelName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLocalizedModelName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLogicalDeviceCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLogicalDeviceCount(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setManagedConfigDeviceID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setManagedConfigDeviceID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setModelID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setModelID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setParentGroupContainsDiscoverableGroupLeader(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setParentGroupContainsDiscoverableGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPreferredEncoding(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setPreferredEncoding(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setProtocolVersion(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setProtocolVersion(J)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setRoutingContextID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setRoutingContextID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSenderDefaultGroupUID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSenderDefaultGroupUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSharedQueueVersion(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSharedQueueVersion(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSupportsACL(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsACL(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSupportsExtendedMotion(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsExtendedMotion(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSupportsMultiplayer(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsMultiplayer(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSupportsOutputContextSync(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsOutputContextSync(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSupportsSharedQueue(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsSharedQueue(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSupportsSystemPairing(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsSystemPairing(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSystemBooksApplication(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSystemBooksApplication(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSystemBuildVersion(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSystemBuildVersion(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSystemMediaApplication(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSystemMediaApplication(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSystemPodcastApplication(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSystemPodcastApplication(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTightSyncUID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setTightSyncUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTightlySyncedGroup(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setTightlySyncedGroup(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setUniqueIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setUniqueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
