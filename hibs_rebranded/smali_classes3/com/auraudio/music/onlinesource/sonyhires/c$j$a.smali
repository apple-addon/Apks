.class public Lcom/auraudio/music/onlinesource/sonyhires/c$j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/c$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c$j;->onFail(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/c$j;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isLogin()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$j;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 10
    .line 11
    invoke-virtual {v1, v2, v3, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$j;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
