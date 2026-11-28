.class Lcom/auraudio/music/smartplayer/user/UserManager$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->securityBindSony(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Loa/c;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$11;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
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
    check-cast p1, Loa/c;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$11;->accept(Loa/c;)V

    return-void
.end method

.method public accept(Loa/c;)V
    .locals 1
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$11;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$11;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v0, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGINING:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 5
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 6
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/AccountNotValidException;

    const-string v0, "Not login"

    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/exception/AccountNotValidException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
