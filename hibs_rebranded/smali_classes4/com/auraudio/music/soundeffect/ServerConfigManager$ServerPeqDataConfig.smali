.class public final Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/soundeffect/ServerConfigManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ServerPeqDataConfig"
.end annotation


# instance fields
.field private bands:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;",
            ">;"
        }
    .end annotation
.end field

.field private pre_amp:D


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

.method public static synthetic access$702(Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->bands:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$802(Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;D)D
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->pre_amp:D

    .line 2
    .line 3
    return-wide p1
.end method


# virtual methods
.method public getBands()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->bands:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPre_amp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->pre_amp:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public setBands(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->bands:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setPre_amp(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->pre_amp:D

    .line 2
    .line 3
    return-void
.end method
