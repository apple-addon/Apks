.class public Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;->Q3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;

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
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;

    .line 2
    .line 3
    const v0, 0x7f13037b

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;

    .line 14
    .line 15
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Landroid/content/Intent;

    .line 20
    .line 21
    sget-object v1, LP6/F1;->N:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
