.class Lcom/auraudio/music/smartplayer/user/UserManager$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->getUserCover(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/io/File;",
        "Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$17;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/io/File;)Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;
    .locals 4
    .param p1    # Ljava/io/File;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x64

    if-ge v1, v2, :cond_1

    const-wide/16 v2, 0x64

    .line 2
    :try_start_0
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    nop

    .line 3
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$17;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1700(Lcom/auraudio/music/smartplayer/user/UserManager;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 4
    :cond_1
    :goto_2
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    const-string v2, "OK"

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, v0, v2, p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 6
    :cond_2
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/GetUserCoverException;

    const-string v0, "failed to get userCover file"

    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/exception/GetUserCoverException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/io/File;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$17;->apply(Ljava/io/File;)Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    move-result-object p1

    return-object p1
.end method
