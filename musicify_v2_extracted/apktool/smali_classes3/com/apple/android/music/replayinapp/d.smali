.class public final Lcom/apple/android/music/replayinapp/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/replayinapp/s$d;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/s$d;Loi/l;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/replayinapp/s$d;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/d;->a:Lcom/apple/android/music/replayinapp/s$d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/d;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/d;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v7, p2

    .line 4
    check-cast v7, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$DropdownMenu"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_1
    :goto_0
    sget-object p1, LRb/n;->i:Lz0/E1;

    .line 35
    .line 36
    invoke-interface {v7, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, LN8/q;

    .line 41
    .line 42
    iget-object p2, p0, Lcom/apple/android/music/replayinapp/d;->a:Lcom/apple/android/music/replayinapp/s$d;

    .line 43
    .line 44
    iget-object p2, p2, Lcom/apple/android/music/replayinapp/s$d;->a:Ljava/util/List;

    .line 45
    .line 46
    check-cast p2, Ljava/lang/Iterable;

    .line 47
    .line 48
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-eqz p3, :cond_4

    .line 57
    .line 58
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    new-instance v0, Lw0/M3;

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    invoke-direct {v0, p3, v1}, Lw0/M3;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    const v1, 0x7f5518fb

    .line 71
    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-static {v1, v2, v0, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const v1, -0x13dcf5e6

    .line 79
    .line 80
    .line 81
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v7, p3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    iget-object v2, p0, Lcom/apple/android/music/replayinapp/d;->b:Loi/l;

    .line 89
    .line 90
    invoke-interface {v7, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    or-int/2addr v1, v3

    .line 95
    invoke-interface {v7, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    or-int/2addr v1, v3

    .line 100
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-nez v1, :cond_2

    .line 105
    .line 106
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 107
    .line 108
    if-ne v3, v1, :cond_3

    .line 109
    .line 110
    :cond_2
    new-instance v3, Lwa/O;

    .line 111
    .line 112
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/d;->c:Lz0/t0;

    .line 113
    .line 114
    invoke-direct {v3, p3, v2, p1, v1}, Lwa/O;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;LN8/q;Lz0/t0;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v7, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    move-object v1, v3

    .line 121
    check-cast v1, Loi/a;

    .line 122
    .line 123
    invoke-interface {v7}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    const/4 v8, 0x6

    .line 127
    const/16 v9, 0x1fc

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    const/4 v3, 0x0

    .line 131
    const/4 v4, 0x0

    .line 132
    const/4 v5, 0x0

    .line 133
    const/4 v6, 0x0

    .line 134
    invoke-static/range {v0 .. v9}, Lw0/r;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0
.end method
