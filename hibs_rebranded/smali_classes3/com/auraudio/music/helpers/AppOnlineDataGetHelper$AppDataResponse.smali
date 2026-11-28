.class public Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AppDataResponse"
.end annotation


# instance fields
.field result:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;"
        }
    .end annotation
.end field

.field resultCode:I

.field final synthetic this$0:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->this$0:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getResult()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->result:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResultCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->resultCode:I

    .line 2
    .line 3
    return v0
.end method

.method public setResult(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->result:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setResultCode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->resultCode:I

    .line 2
    .line 3
    return-void
.end method
