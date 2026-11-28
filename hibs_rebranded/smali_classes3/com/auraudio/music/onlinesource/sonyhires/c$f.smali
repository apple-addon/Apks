.class public Lcom/auraudio/music/onlinesource/sonyhires/c$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/N0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;->u(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/Exception;

    .line 4
    .line 5
    const-string v2, "cancel"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->onError(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onComplete(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->i(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 5
    .line 6
    .line 7
    const-string v0, "code"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->a:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->k(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$f;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->securityBindSony(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c$f$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c$f;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public onException(Ljava/lang/String;)V
    .locals 0

    return-void
.end method
