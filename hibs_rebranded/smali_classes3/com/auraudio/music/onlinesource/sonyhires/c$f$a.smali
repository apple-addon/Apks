.class public Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c$f;->onComplete(Landroid/os/Bundle;)V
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
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->a:Landroid/content/Context;

    .line 8
    .line 9
    const v0, 0x7f13037e

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->l(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->isLogin()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->w(Landroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->l(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->a:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->a:Landroid/content/Context;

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;->a(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
