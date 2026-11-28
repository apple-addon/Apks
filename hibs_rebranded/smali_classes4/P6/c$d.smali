.class public LP6/c$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:LP6/c;


# direct methods
.method public constructor <init>(LP6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/c$d;->a:LP6/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 2
    .line 3
    invoke-static {v0}, LP6/c;->e(LP6/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 10
    .line 11
    invoke-static {v0}, LP6/c;->g(LP6/c;)I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 15
    .line 16
    invoke-static {v0}, LP6/c;->f(LP6/c;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const-wide/16 v1, 0x3e8

    .line 21
    .line 22
    if-lez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 25
    .line 26
    invoke-static {v0}, LP6/c;->i(LP6/c;)Landroid/os/Handler;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v3, p0, LP6/c$d;->a:LP6/c;

    .line 31
    .line 32
    invoke-static {v3}, LP6/c;->h(LP6/c;)LP6/c$d;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 41
    .line 42
    invoke-static {v0}, LP6/c;->d(LP6/c;)LP6/c$c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 49
    .line 50
    invoke-static {v0}, LP6/c;->d(LP6/c;)LP6/c$c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, LP6/c$c;->b()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LP6/c$d;->a:LP6/c;

    .line 58
    .line 59
    invoke-static {v0}, LP6/c;->b(LP6/c;)Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 64
    .line 65
    .line 66
    move-result-wide v3

    .line 67
    iget-object v5, p0, LP6/c$d;->a:LP6/c;

    .line 68
    .line 69
    invoke-static {v5}, LP6/c;->c(LP6/c;)J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    sub-long/2addr v3, v5

    .line 74
    div-long/2addr v3, v1

    .line 75
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->interruptAdvertisement(Landroid/content/Context;J)V

    .line 76
    .line 77
    .line 78
    :cond_1
    :goto_0
    return-void
.end method
