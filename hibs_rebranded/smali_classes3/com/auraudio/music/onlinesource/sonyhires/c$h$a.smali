.class public Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c$h;->onComplete(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/HibyUser;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->i(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->a:Landroid/content/Context;

    .line 16
    .line 17
    const v0, 0x7f13037e

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->l(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 37
    .line 38
    invoke-interface {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->isLogin()V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->l(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->a:Landroid/content/Context;

    .line 11
    .line 12
    const v0, 0x7f130377

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->a:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->w(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;->a(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
