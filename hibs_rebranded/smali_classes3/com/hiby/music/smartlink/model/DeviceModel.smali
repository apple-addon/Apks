.class public Lcom/hiby/music/smartlink/model/DeviceModel;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ConnectType_Ble:I = 0x8

.field public static final ConnectType_ClassicBt:I = 0x1

.field public static final ConnectType_USB:I = 0x4

.field public static final ConnectType_Unknown:I = 0x0

.field public static final ConnectType_Wifi:I = 0x2

.field public static final Connect_Interrupt:I = 0x1

.field public static final Connect_Success:I


# instance fields
.field public action:I

.field public uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/smartlink/model/DeviceModel;->uuid:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lcom/hiby/music/smartlink/model/DeviceModel;->action:I

    .line 7
    .line 8
    return-void
.end method
