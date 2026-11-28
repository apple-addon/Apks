.class Lcom/auraudio/music/smartplayer/user/UserManager$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->securityLogin(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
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

.field final synthetic val$pwd:Ljava/lang/String;

.field final synthetic val$userName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->val$userName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->val$pwd:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$9;->accept(Loa/c;)V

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->val$userName:Ljava/lang/String;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1500(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->val$pwd:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$9;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v0, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGINING:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 6
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 7
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/PassworkNotValidException;

    const-string v0, "Pwd invalid"

    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/exception/PassworkNotValidException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 8
    :cond_1
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/AccountNotValidException;

    const-string v0, "User invalid"

    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/exception/AccountNotValidException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
