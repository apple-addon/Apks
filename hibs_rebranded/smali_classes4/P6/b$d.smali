.class public LP6/b$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:LP6/b;


# direct methods
.method public constructor <init>(LP6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/b$d;->a:LP6/b;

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
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 2
    .line 3
    invoke-static {v0}, LP6/b;->d(LP6/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 10
    .line 11
    invoke-static {v0}, LP6/b;->f(LP6/b;)I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 15
    .line 16
    invoke-static {v0}, LP6/b;->e(LP6/b;)I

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
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 25
    .line 26
    invoke-static {v0}, LP6/b;->g(LP6/b;)Landroid/widget/TextView;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v4, p0, LP6/b$d;->a:LP6/b;

    .line 36
    .line 37
    invoke-static {v4}, LP6/b;->e(LP6/b;)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v4, ""

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 57
    .line 58
    invoke-static {v0}, LP6/b;->i(LP6/b;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v3, p0, LP6/b$d;->a:LP6/b;

    .line 63
    .line 64
    invoke-static {v3}, LP6/b;->h(LP6/b;)LP6/b$d;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 73
    .line 74
    invoke-static {v0}, LP6/b;->c(LP6/b;)LP6/b$c;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 81
    .line 82
    invoke-static {v0}, LP6/b;->c(LP6/b;)LP6/b$c;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-interface {v0}, LP6/b$c;->b()V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, LP6/b$d;->a:LP6/b;

    .line 90
    .line 91
    invoke-static {v0}, LP6/b;->a(LP6/b;)Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 96
    .line 97
    .line 98
    move-result-wide v3

    .line 99
    iget-object v5, p0, LP6/b$d;->a:LP6/b;

    .line 100
    .line 101
    invoke-static {v5}, LP6/b;->b(LP6/b;)J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    sub-long/2addr v3, v5

    .line 106
    div-long/2addr v3, v1

    .line 107
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->interruptAdvertisement(Landroid/content/Context;J)V

    .line 108
    .line 109
    .line 110
    :cond_1
    :goto_0
    return-void
.end method
