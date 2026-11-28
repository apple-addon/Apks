.class public Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->X1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/nostra13/universalimageloader/core/download/b$a;->e:Lcom/nostra13/universalimageloader/core/download/b$a;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lcom/nostra13/universalimageloader/core/download/b$a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;)Lcom/auraudio/music/ui/widgets/UserIcon;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 22
    .line 23
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->y3(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;)LS7/c;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, p1, v1, v2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;)Lcom/auraudio/music/ui/widgets/UserIcon;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f080304

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/UserIcon;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$a;->a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
