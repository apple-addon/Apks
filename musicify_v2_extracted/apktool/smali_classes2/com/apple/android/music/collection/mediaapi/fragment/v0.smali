.class public final Lcom/apple/android/music/collection/mediaapi/fragment/v0;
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


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/v0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v0}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 30
    .line 31
    const v2, -0x5be0477f

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, v2}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 42
    .line 43
    if-ne v2, v3, :cond_2

    .line 44
    .line 45
    new-instance v2, LK/o;

    .line 46
    .line 47
    const/4 v3, 0x5

    .line 48
    invoke-direct {v2, v3}, LK/o;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    check-cast v2, Loi/l;

    .line 55
    .line 56
    invoke-interface {v0}, Lz0/n;->J()V

    .line 57
    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    invoke-static {v1, v3, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    move-object/from16 v2, p0

    .line 65
    .line 66
    iget-object v2, v2, Lcom/apple/android/music/collection/mediaapi/fragment/v0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 67
    .line 68
    const v3, 0x7f140907

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v3, "getString(...)"

    .line 76
    .line 77
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 81
    .line 82
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Lbc/a;

    .line 87
    .line 88
    iget-wide v3, v3, Lbc/a;->l:J

    .line 89
    .line 90
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 91
    .line 92
    invoke-interface {v0, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lbc/g;

    .line 97
    .line 98
    iget-object v5, v5, Lbc/g;->n:Lg8/a;

    .line 99
    .line 100
    invoke-virtual {v5, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 101
    .line 102
    .line 103
    move-result-object v20

    .line 104
    const/16 v23, 0x0

    .line 105
    .line 106
    const v24, 0x1fff8

    .line 107
    .line 108
    .line 109
    move-object/from16 v21, v0

    .line 110
    .line 111
    move-object v0, v2

    .line 112
    move-wide v2, v3

    .line 113
    const-wide/16 v4, 0x0

    .line 114
    .line 115
    const/4 v6, 0x0

    .line 116
    const/4 v7, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    const-wide/16 v9, 0x0

    .line 119
    .line 120
    const/4 v11, 0x0

    .line 121
    const/4 v12, 0x0

    .line 122
    const-wide/16 v13, 0x0

    .line 123
    .line 124
    const/4 v15, 0x0

    .line 125
    const/16 v16, 0x0

    .line 126
    .line 127
    const/16 v17, 0x0

    .line 128
    .line 129
    const/16 v18, 0x0

    .line 130
    .line 131
    const/16 v19, 0x0

    .line 132
    .line 133
    const/16 v22, 0x0

    .line 134
    .line 135
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 136
    .line 137
    .line 138
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object v0
.end method
