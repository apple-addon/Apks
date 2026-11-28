.class public final Lcom/apple/android/music/replayinapp/ReplayRoomFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->headers(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

.field public final synthetic b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$c;->a:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$c;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LU/d;

    .line 3
    .line 4
    move-object/from16 v11, p2

    .line 5
    .line 6
    check-cast v11, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v1, p3

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-string v2, "$this$item"

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    and-int/lit8 v0, v1, 0x11

    .line 22
    .line 23
    const/16 v1, 0x10

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 40
    .line 41
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 42
    .line 43
    invoke-interface {v11, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lbc/l;

    .line 48
    .line 49
    iget v2, v0, Lbc/l;->b:F

    .line 50
    .line 51
    const v0, 0x7f07056e

    .line 52
    .line 53
    .line 54
    invoke-static {v11, v0}, LE1/M;->f(Lz0/n;I)F

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    const/4 v4, 0x0

    .line 59
    const/4 v6, 0x6

    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const v0, 0x7f1407d1

    .line 66
    .line 67
    .line 68
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const v0, 0x7f140a0e

    .line 73
    .line 74
    .line 75
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    const v0, -0x73d8f2ae

    .line 80
    .line 81
    .line 82
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$c;->a:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 86
    .line 87
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$c;->b:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-interface {v11, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    or-int/2addr v2, v3

    .line 98
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 103
    .line 104
    if-nez v2, :cond_2

    .line 105
    .line 106
    if-ne v3, v4, :cond_3

    .line 107
    .line 108
    :cond_2
    new-instance v3, LSa/u;

    .line 109
    .line 110
    const/4 v2, 0x1

    .line 111
    invoke-direct {v3, v0, v2, p0}, LSa/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    move-object v9, v3

    .line 118
    check-cast v9, Loi/a;

    .line 119
    .line 120
    invoke-interface {v11}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    const v2, -0x73d8dfaf

    .line 124
    .line 125
    .line 126
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    invoke-interface {v11, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    or-int/2addr v2, v3

    .line 138
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-nez v2, :cond_4

    .line 143
    .line 144
    if-ne v3, v4, :cond_5

    .line 145
    .line 146
    :cond_4
    new-instance v3, Lcb/H0;

    .line 147
    .line 148
    const/4 v2, 0x4

    .line 149
    invoke-direct {v3, v0, v2, p0}, Lcb/H0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_5
    move-object v10, v3

    .line 156
    check-cast v10, Loi/a;

    .line 157
    .line 158
    invoke-interface {v11}, Lz0/n;->J()V

    .line 159
    .line 160
    .line 161
    const/high16 v12, 0x1b0000

    .line 162
    .line 163
    const/4 v13, 0x6

    .line 164
    const-wide/16 v2, 0x0

    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    const v7, 0x7f0803b2

    .line 168
    .line 169
    .line 170
    const v8, 0x7f0803b8

    .line 171
    .line 172
    .line 173
    invoke-static/range {v1 .. v13}, LSb/a6;->b(LO0/i;JLg8/a;Ljava/lang/String;Ljava/lang/String;IILoi/a;Loi/a;Lz0/n;II)V

    .line 174
    .line 175
    .line 176
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0
.end method
