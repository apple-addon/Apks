.class public final LQ5/i;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR5/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS5/p;)V
    .locals 9

    .line 1
    const-string v0, "trackers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LR5/d;

    .line 7
    .line 8
    iget-object v1, p1, LS5/p;->b:LS5/i;

    .line 9
    .line 10
    invoke-direct {v0, v1}, LR5/d;-><init>(LS5/i;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LR5/e;

    .line 14
    .line 15
    iget-object v2, p1, LS5/p;->c:LS5/c;

    .line 16
    .line 17
    invoke-direct {v1, v2}, LR5/e;-><init>(LS5/c;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, LR5/k;

    .line 21
    .line 22
    iget-object v3, p1, LS5/p;->e:LS5/i;

    .line 23
    .line 24
    invoke-direct {v2, v3}, LR5/k;-><init>(LS5/i;)V

    .line 25
    .line 26
    .line 27
    new-instance v3, LR5/g;

    .line 28
    .line 29
    iget-object v4, p1, LS5/p;->d:LS5/i;

    .line 30
    .line 31
    invoke-direct {v3, v4}, LR5/g;-><init>(LS5/i;)V

    .line 32
    .line 33
    .line 34
    new-instance v5, LR5/j;

    .line 35
    .line 36
    invoke-direct {v5, v4}, LR5/j;-><init>(LS5/i;)V

    .line 37
    .line 38
    .line 39
    new-instance v6, LR5/i;

    .line 40
    .line 41
    invoke-direct {v6, v4}, LR5/i;-><init>(LS5/i;)V

    .line 42
    .line 43
    .line 44
    new-instance v7, LR5/h;

    .line 45
    .line 46
    invoke-direct {v7, v4}, LR5/h;-><init>(LS5/i;)V

    .line 47
    .line 48
    .line 49
    sget v4, LQ5/k;->a:I

    .line 50
    .line 51
    iget-object p1, p1, LS5/p;->a:Landroid/content/Context;

    .line 52
    .line 53
    const-string v4, "context"

    .line 54
    .line 55
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v4, "connectivity"

    .line 59
    .line 60
    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v4, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 65
    .line 66
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 70
    .line 71
    new-instance v4, LQ5/e;

    .line 72
    .line 73
    invoke-direct {v4, p1}, LQ5/e;-><init>(Landroid/net/ConnectivityManager;)V

    .line 74
    .line 75
    .line 76
    const/16 p1, 0x8

    .line 77
    .line 78
    new-array p1, p1, [LR5/f;

    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    aput-object v0, p1, v8

    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    aput-object v1, p1, v0

    .line 85
    .line 86
    const/4 v0, 0x2

    .line 87
    aput-object v2, p1, v0

    .line 88
    .line 89
    const/4 v0, 0x3

    .line 90
    aput-object v3, p1, v0

    .line 91
    .line 92
    const/4 v0, 0x4

    .line 93
    aput-object v5, p1, v0

    .line 94
    .line 95
    const/4 v0, 0x5

    .line 96
    aput-object v6, p1, v0

    .line 97
    .line 98
    const/4 v0, 0x6

    .line 99
    aput-object v7, p1, v0

    .line 100
    .line 101
    const/4 v0, 0x7

    .line 102
    aput-object v4, p1, v0

    .line 103
    .line 104
    invoke-static {p1}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, LQ5/i;->a:Ljava/util/List;

    .line 112
    .line 113
    return-void
.end method
