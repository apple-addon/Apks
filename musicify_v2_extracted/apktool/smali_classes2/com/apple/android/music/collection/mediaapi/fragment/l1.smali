.class public final Lcom/apple/android/music/collection/mediaapi/fragment/l1;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l1;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const v3, -0x3fcfedd0

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, v3}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    if-ne v3, v4, :cond_2

    .line 47
    .line 48
    new-instance v3, LCk/J;

    .line 49
    .line 50
    const/4 v4, 0x5

    .line 51
    invoke-direct {v3, v4}, LCk/J;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    check-cast v3, Loi/l;

    .line 58
    .line 59
    invoke-interface {v1}, Lz0/n;->J()V

    .line 60
    .line 61
    .line 62
    const/4 v4, 0x0

    .line 63
    invoke-static {v2, v4, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/l1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 68
    .line 69
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/l1;->b:Lz0/t0;

    .line 74
    .line 75
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Ljava/lang/Number;

    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const v5, 0x7f120023

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v5, v4, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v3, "getQuantityString(...)"

    .line 101
    .line 102
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 106
    .line 107
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Lbc/a;

    .line 112
    .line 113
    iget-wide v3, v3, Lbc/a;->l:J

    .line 114
    .line 115
    const/16 v23, 0x0

    .line 116
    .line 117
    const v24, 0x3fff8

    .line 118
    .line 119
    .line 120
    move-object/from16 v21, v1

    .line 121
    .line 122
    move-object v1, v2

    .line 123
    move-wide v2, v3

    .line 124
    const-wide/16 v4, 0x0

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v7, 0x0

    .line 128
    const/4 v8, 0x0

    .line 129
    const-wide/16 v9, 0x0

    .line 130
    .line 131
    const/4 v11, 0x0

    .line 132
    const/4 v12, 0x0

    .line 133
    const-wide/16 v13, 0x0

    .line 134
    .line 135
    const/4 v15, 0x0

    .line 136
    const/16 v16, 0x0

    .line 137
    .line 138
    const/16 v17, 0x0

    .line 139
    .line 140
    const/16 v18, 0x0

    .line 141
    .line 142
    const/16 v19, 0x0

    .line 143
    .line 144
    const/16 v20, 0x0

    .line 145
    .line 146
    const/16 v22, 0x0

    .line 147
    .line 148
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 149
    .line 150
    .line 151
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object v0
.end method
