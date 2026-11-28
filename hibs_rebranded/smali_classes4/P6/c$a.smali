.class public LP6/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/c;->k(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/c;


# direct methods
.method public constructor <init>(LP6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/c$a;->a:LP6/c;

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
    iget-object p1, p0, LP6/c$a;->a:LP6/c;

    .line 2
    .line 3
    invoke-static {p1}, LP6/c;->a(LP6/c;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, LP6/c$a;->a:LP6/c;

    .line 11
    .line 12
    invoke-static {p1}, LP6/c;->b(LP6/c;)Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iget-object v2, p0, LP6/c$a;->a:LP6/c;

    .line 21
    .line 22
    invoke-static {v2}, LP6/c;->c(LP6/c;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    sub-long/2addr v0, v2

    .line 27
    const-wide/16 v2, 0x3e8

    .line 28
    .line 29
    div-long/2addr v0, v2

    .line 30
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->enterAdvertisement(Landroid/content/Context;J)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LP6/c$a;->a:LP6/c;

    .line 34
    .line 35
    invoke-static {p1}, LP6/c;->d(LP6/c;)LP6/c$c;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v1, ""

    .line 50
    .line 51
    const-string v2, "jump_link"

    .line 52
    .line 53
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, LP6/c$a;->a:LP6/c;

    .line 58
    .line 59
    invoke-virtual {v0}, LP6/c;->r()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LP6/c$a;->a:LP6/c;

    .line 63
    .line 64
    invoke-static {v0}, LP6/c;->d(LP6/c;)LP6/c$c;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v0, p1}, LP6/c$c;->c(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void
.end method
