.class public final Lo7/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final synthetic a:Lo7/N;


# direct methods
.method public constructor <init>(Lo7/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/L;->a:Lo7/N;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lo7/L;->a:Lo7/N;

    .line 6
    .line 7
    iput-object p1, p0, Lo7/N;->e:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lo7/N;->d:J

    .line 14
    .line 15
    iget-object p1, p0, Lo7/N;->b:Landroid/os/Handler;

    .line 16
    .line 17
    const-wide/16 v0, 0x3e8

    .line 18
    .line 19
    iget-object p0, p0, Lo7/N;->f:Lo7/K;

    .line 20
    .line 21
    invoke-virtual {p1, p0, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/L;->a:Lo7/N;

    .line 2
    .line 3
    iget-object p1, p0, Lo7/N;->b:Landroid/os/Handler;

    .line 4
    .line 5
    iget-object p0, p0, Lo7/N;->f:Lo7/K;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
