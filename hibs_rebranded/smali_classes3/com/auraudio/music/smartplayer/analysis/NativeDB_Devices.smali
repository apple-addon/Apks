.class public Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "nativedb_devices"
.end annotation


# static fields
.field public static final COLUMN_JSON:Ljava/lang/String; = "Json"

.field public static final COLUMN_TYPE:Ljava/lang/String; = "Type"

.field public static final COLUMN_UUID:Ljava/lang/String; = "Uuid"

.field public static final DEVICE_TYPE_AMPLIFIER:I = 0x4

.field public static final DEVICE_TYPE_DAC:I = 0x2

.field public static final DEVICE_TYPE_EARPHONE:I = 0x3

.field public static final DEVICE_TYPE_PHONE:I = 0x1


# instance fields
.field public json:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Json"
    .end annotation
.end field

.field public type:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Type"
    .end annotation
.end field

.field public uuid:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Uuid"
        unique = true
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 3
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->type:I

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->json:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->uuid:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v1, v2, :cond_1

    .line 15
    .line 16
    return v3

    .line 17
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;

    .line 18
    .line 19
    iget v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->type:I

    .line 20
    .line 21
    iget v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->type:I

    .line 22
    .line 23
    if-eq v1, v2, :cond_2

    .line 24
    .line 25
    return v3

    .line 26
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->uuid:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->uuid:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    return v3

    .line 35
    :cond_3
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->uuid:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_4

    .line 42
    .line 43
    return v3

    .line 44
    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->type:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    mul-int/lit8 v0, v0, 0x1f

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_Devices;->uuid:Ljava/lang/String;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    :goto_0
    add-int/2addr v0, v1

    .line 19
    return v0
.end method
