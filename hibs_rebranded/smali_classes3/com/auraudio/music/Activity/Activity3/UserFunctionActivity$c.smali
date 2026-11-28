.class public Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->G3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 2
    .line 3
    const v0, 0x7f130381

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->z3(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;->A3(Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 15
    .line 16
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Landroid/content/Intent;

    .line 21
    .line 22
    sget-object v1, LP6/F1;->N:Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 33
    .line 34
    .line 35
    return-void
.end method
