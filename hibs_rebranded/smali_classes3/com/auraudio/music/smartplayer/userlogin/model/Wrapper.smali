.class public Lcom/auraudio/music/smartplayer/userlogin/model/Wrapper;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private impl:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/Wrapper;->impl:Ljava/util/Set;

    return-void
.end method


# virtual methods
.method public getImpl()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/Wrapper;->impl:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public setImpl(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/Wrapper;->impl:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method
