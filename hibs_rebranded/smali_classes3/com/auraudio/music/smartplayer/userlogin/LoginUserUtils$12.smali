.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->checkActivate(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$12;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$12;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onErrorResponse(LG2/t;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$12;->val$success:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlerror(I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$12;->val$context:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->err_server_error:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
