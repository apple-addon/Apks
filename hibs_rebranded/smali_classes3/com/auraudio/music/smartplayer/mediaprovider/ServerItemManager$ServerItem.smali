.class public final Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ServerItem"
.end annotation


# static fields
.field public static final TYPE_DLNA:I = 0x2

.field public static final TYPE_SMB:I = 0x1


# instance fields
.field private count:I

.field private id:Ljava/lang/Long;

.field private name:Ljava/lang/String;

.field private target:Ljava/lang/String;

.field private type:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->id:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/Long;)Ljava/lang/Long;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->id:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->target:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->target:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->count:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->count:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->type:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->type:I

    .line 2
    .line 3
    return p1
.end method

.method public static toServerItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->count:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->id:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTarget()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->target:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public setCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->count:I

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->id:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTarget(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->target:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->type:I

    .line 2
    .line 3
    return-void
.end method
