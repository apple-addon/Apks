.class public final Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/soundeffect/ServerConfigManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ServerMsebDataConfig"
.end annotation


# instance fields
.field private datalist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private range:I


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


# virtual methods
.method public getDatalist()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->datalist:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRange()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->range:I

    .line 2
    .line 3
    return v0
.end method

.method public setDatalist(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->datalist:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setRange(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->range:I

    .line 2
    .line 3
    return-void
.end method
