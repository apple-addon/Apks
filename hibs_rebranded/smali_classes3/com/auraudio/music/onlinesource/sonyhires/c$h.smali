.class public Lcom/auraudio/music/onlinesource/sonyhires/c$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/N0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;->v(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->b:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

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
    .locals 0

    return-void
.end method

.method public onComplete(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "code"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->k(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$h;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 31
    .line 32
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->securityBindSony(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c$h$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c$h;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onException(Ljava/lang/String;)V
    .locals 0

    return-void
.end method
