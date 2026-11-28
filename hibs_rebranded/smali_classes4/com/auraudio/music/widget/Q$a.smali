.class public Lcom/auraudio/music/widget/Q$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/Q;->a0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/Q;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/Q$a;->a:Lcom/auraudio/music/widget/Q;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$a;->a:Lcom/auraudio/music/widget/Q;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130381

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$a;->a:Lcom/auraudio/music/widget/Q;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130382

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$a;->a:Lcom/auraudio/music/widget/Q;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Landroid/content/Intent;

    .line 28
    .line 29
    sget-object v1, LP6/F1;->N:Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$a;->a:Lcom/auraudio/music/widget/Q;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/widget/Q;->s(Lcom/auraudio/music/widget/Q;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
