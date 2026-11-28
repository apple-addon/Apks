.class public final Lcom/apple/android/music/collection/mediaapi/fragment/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/a1;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lp1/a1;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->a:Lp1/a1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->c:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/4 p2, 0x1

    .line 41
    xor-int/lit8 v2, p1, 0x1

    .line 42
    .line 43
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 44
    .line 45
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lbc/a;

    .line 50
    .line 51
    iget-wide v3, p1, Lbc/a;->l:J

    .line 52
    .line 53
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/t0;

    .line 54
    .line 55
    iget-object v8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 56
    .line 57
    invoke-direct {p1, v8}, Lcom/apple/android/music/collection/mediaapi/fragment/t0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;)V

    .line 58
    .line 59
    .line 60
    const v0, -0x425dbcfd

    .line 61
    .line 62
    .line 63
    invoke-static {v0, p2, p1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const p1, -0x32d13706

    .line 68
    .line 69
    .line 70
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->a:Lp1/a1;

    .line 74
    .line 75
    invoke-interface {v5, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-interface {v5, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    or-int/2addr p1, p2

    .line 84
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    if-nez p1, :cond_2

    .line 89
    .line 90
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    if-ne p2, p1, :cond_3

    .line 93
    .line 94
    :cond_2
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/fragment/s0;

    .line 95
    .line 96
    iget-object v9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->d:Lz0/t0;

    .line 97
    .line 98
    iget-object v10, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u0;->e:Lz0/t0;

    .line 99
    .line 100
    const/4 v11, 0x0

    .line 101
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/collection/mediaapi/fragment/s0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v5, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    move-object p2, v6

    .line 108
    :cond_3
    move-object v1, p2

    .line 109
    check-cast v1, Loi/a;

    .line 110
    .line 111
    invoke-interface {v5}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    const/4 v6, 0x6

    .line 115
    const/4 v7, 0x0

    .line 116
    invoke-static/range {v0 .. v7}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 117
    .line 118
    .line 119
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0
.end method
