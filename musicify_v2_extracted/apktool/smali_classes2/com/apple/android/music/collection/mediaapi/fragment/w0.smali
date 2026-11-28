.class public final Lcom/apple/android/music/collection/mediaapi/fragment/w0;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/util/ArrayList;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w0;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w0;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    const p1, -0x32cfffd2

    .line 27
    .line 28
    .line 29
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 37
    .line 38
    if-ne p1, p2, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w0;->b:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-interface {v5, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    move-object v1, p1

    .line 46
    check-cast v1, Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v5}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/v0;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 54
    .line 55
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/v0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;)V

    .line 56
    .line 57
    .line 58
    const v2, -0xb0f2bde

    .line 59
    .line 60
    .line 61
    const/4 v3, 0x1

    .line 62
    invoke-static {v2, v3, p1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const v2, -0x32cff028

    .line 67
    .line 68
    .line 69
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v5, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-nez v2, :cond_3

    .line 81
    .line 82
    if-ne v3, p2, :cond_4

    .line 83
    .line 84
    :cond_3
    new-instance v3, Lb9/N;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w0;->c:Lz0/t0;

    .line 87
    .line 88
    const/4 v2, 0x2

    .line 89
    invoke-direct {v3, v0, v2, p0}, Lb9/N;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v5, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    check-cast v3, Loi/a;

    .line 96
    .line 97
    const p0, -0x32cff6e7    # -1.8458664E8f

    .line 98
    .line 99
    .line 100
    invoke-static {v5, p0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, p2, :cond_5

    .line 105
    .line 106
    new-instance p0, Lb0/A;

    .line 107
    .line 108
    const/4 p2, 0x1

    .line 109
    invoke-direct {p0, p2}, Lb0/A;-><init>(I)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v5, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_5
    move-object v4, p0

    .line 116
    check-cast v4, Loi/l;

    .line 117
    .line 118
    invoke-interface {v5}, Lz0/n;->J()V

    .line 119
    .line 120
    .line 121
    const/4 v2, 0x0

    .line 122
    const/16 v6, 0x6006

    .line 123
    .line 124
    const/4 v7, 0x4

    .line 125
    move-object v0, p1

    .line 126
    invoke-static/range {v0 .. v7}, LSb/E;->a(LH0/h;Ljava/util/List;ZLoi/a;Loi/l;Lz0/n;II)V

    .line 127
    .line 128
    .line 129
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method
