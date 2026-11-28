.class public final Lcom/apple/android/music/utils/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/y;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/net/Network;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;Ljava/lang/String;Landroid/net/Network;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/D;->a:Lcom/apple/android/music/utils/y;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/D;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/utils/D;->c:Landroid/net/Network;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/D;->a:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/utils/D;->c:Landroid/net/Network;

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/utils/D;->b:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v2, Ljava/lang/Thread;

    .line 18
    .line 19
    new-instance v3, LJ6/g;

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v3, v1, p0, v0, v4}, LJ6/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    const-string v1, ""

    .line 33
    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    move-object p0, v1

    .line 37
    :cond_1
    iget-object v2, v0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    move-object v1, v2

    .line 43
    :goto_0
    new-instance v2, LH7/b;

    .line 44
    .line 45
    invoke-direct {v2, p0, v1}, LH7/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, LMh/a;

    .line 49
    .line 50
    invoke-direct {p0, v2}, LMh/a;-><init>(Lzh/p;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, LId/j;

    .line 54
    .line 55
    invoke-direct {v1, v0}, LId/j;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 59
    .line 60
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    new-instance v3, LG8/w;

    .line 64
    .line 65
    const/16 v4, 0x8

    .line 66
    .line 67
    invoke-direct {v3, v0, v4}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0, v1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 77
    .line 78
    .line 79
    return-void
.end method
