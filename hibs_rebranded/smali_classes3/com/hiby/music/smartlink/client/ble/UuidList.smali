.class public Lcom/hiby/music/smartlink/client/ble/UuidList;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ATT_WRITE_CHARACTERISTIC:Ljava/util/UUID;

.field public static final BLE_SERVICE:Ljava/util/UUID;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "0000c501-0000-1000-8000-00805f9b34fb"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/music/smartlink/client/ble/UuidList;->BLE_SERVICE:Ljava/util/UUID;

    .line 8
    .line 9
    const-string v0, "00001001-0000-1000-8000-00805f9b34fb"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hiby/music/smartlink/client/ble/UuidList;->ATT_WRITE_CHARACTERISTIC:Ljava/util/UUID;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
