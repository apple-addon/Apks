.class public final synthetic Lcom/apple/android/music/profiles2/ArtistFragment$d;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 4
    .line 5
    sget v0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object v0, Lk7/f;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, LN8/d;->e(Ljava/lang/String;)LN8/c;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    new-instance v1, LN8/c$b;

    .line 21
    .line 22
    invoke-direct {v1}, LN8/c$b;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, v1, LN8/c$b;->a:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, v1, LN8/c$b;->h:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "bubbleTip"

    .line 30
    .line 31
    iput-object v0, v1, LN8/c$b;->b:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v0, -0x1

    .line 34
    iput v0, v1, LN8/c$b;->d:I

    .line 35
    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    invoke-virtual {v1, v2, v3}, LN8/c$b;->b(J)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 48
    .line 49
    const-string v1, "0"

    .line 50
    .line 51
    invoke-virtual {p0, v0, v1}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, LN8/d;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
