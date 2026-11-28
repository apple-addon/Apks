.class public LP6/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/b;->k(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/b;


# direct methods
.method public constructor <init>(LP6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/b$a;->a:LP6/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, LP6/b$a;->a:LP6/b;

    .line 2
    .line 3
    invoke-static {p1}, LP6/b;->a(LP6/b;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-object v2, p0, LP6/b$a;->a:LP6/b;

    .line 12
    .line 13
    invoke-static {v2}, LP6/b;->b(LP6/b;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    sub-long/2addr v0, v2

    .line 18
    const-wide/16 v2, 0x3e8

    .line 19
    .line 20
    div-long/2addr v0, v2

    .line 21
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->enterAdvertisement(Landroid/content/Context;J)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LP6/b$a;->a:LP6/b;

    .line 25
    .line 26
    invoke-static {p1}, LP6/b;->c(LP6/b;)LP6/b$c;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, ""

    .line 41
    .line 42
    const-string v2, "jump_link"

    .line 43
    .line 44
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v0, p0, LP6/b$a;->a:LP6/b;

    .line 49
    .line 50
    invoke-virtual {v0}, LP6/b;->p()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, LP6/b$a;->a:LP6/b;

    .line 54
    .line 55
    invoke-static {v0}, LP6/b;->c(LP6/b;)LP6/b$c;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {v0, p1}, LP6/b$c;->c(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
.end method
