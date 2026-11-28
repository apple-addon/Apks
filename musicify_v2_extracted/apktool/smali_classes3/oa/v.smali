.class public final Loa/v;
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
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic b:Ljava/lang/Integer;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loa/q;

.field public final synthetic f:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Loa/q;Loi/q;Loi/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loa/v;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 5
    .line 6
    iput-object p2, p0, Loa/v;->b:Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p3, p0, Loa/v;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Loa/v;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Loa/v;->e:Loa/q;

    .line 13
    .line 14
    iput-object p6, p0, Loa/v;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, Loa/v;->g:Loi/q;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x3

    .line 16
    and-int/2addr v1, v2

    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v1, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v1, v0, Loa/v;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "expanded"

    .line 39
    .line 40
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    iget-object v7, v0, Loa/v;->b:Ljava/lang/Integer;

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    invoke-static {v7, v5, v8}, Lcom/apple/android/music/radio3/f;->b(Ljava/lang/Integer;Ljava/lang/String;I)LW8/c;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const/4 v2, 0x1

    .line 77
    :goto_1
    iget-object v4, v0, Loa/v;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v9

    .line 83
    const v4, -0x734d8034

    .line 84
    .line 85
    .line 86
    invoke-interface {v15, v4}, Lz0/n;->P(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v15, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    iget-object v7, v0, Loa/v;->f:Loi/q;

    .line 94
    .line 95
    invoke-interface {v15, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    or-int/2addr v4, v8

    .line 100
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 105
    .line 106
    if-nez v4, :cond_4

    .line 107
    .line 108
    if-ne v8, v10, :cond_5

    .line 109
    .line 110
    :cond_4
    new-instance v8, LX/r;

    .line 111
    .line 112
    const/4 v4, 0x1

    .line 113
    invoke-direct {v8, v7, v1, v4}, LX/r;-><init>(Ljava/lang/Object;Ljava/io/Serializable;I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v15, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    move-object v12, v8

    .line 120
    check-cast v12, Loi/q;

    .line 121
    .line 122
    invoke-interface {v15}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    const v1, -0x734d302b

    .line 126
    .line 127
    .line 128
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 129
    .line 130
    .line 131
    iget-object v1, v0, Loa/v;->g:Loi/q;

    .line 132
    .line 133
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    if-nez v4, :cond_6

    .line 142
    .line 143
    if-ne v7, v10, :cond_7

    .line 144
    .line 145
    :cond_6
    new-instance v7, Loa/u;

    .line 146
    .line 147
    const/4 v4, 0x0

    .line 148
    invoke-direct {v7, v1, v4}, Loa/u;-><init>(Lai/f;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_7
    move-object v13, v7

    .line 155
    check-cast v13, Loi/p;

    .line 156
    .line 157
    invoke-interface {v15}, Lz0/n;->J()V

    .line 158
    .line 159
    .line 160
    const/16 v17, 0x0

    .line 161
    .line 162
    const/16 v18, 0xb0d

    .line 163
    .line 164
    const/4 v1, 0x0

    .line 165
    move-object v4, v5

    .line 166
    move v5, v2

    .line 167
    const/4 v2, 0x0

    .line 168
    move-object v7, v1

    .line 169
    move-object v1, v3

    .line 170
    iget-object v3, v0, Loa/v;->d:Ljava/util/List;

    .line 171
    .line 172
    move-object v8, v7

    .line 173
    const/4 v7, 0x0

    .line 174
    move-object v10, v8

    .line 175
    const/4 v8, 0x0

    .line 176
    move-object v11, v10

    .line 177
    const/4 v10, 0x0

    .line 178
    iget-object v0, v0, Loa/v;->e:Loa/q;

    .line 179
    .line 180
    const/16 v16, 0x0

    .line 181
    .line 182
    move v14, v6

    .line 183
    move-object/from16 v19, v11

    .line 184
    .line 185
    move-object v11, v0

    .line 186
    move-object/from16 v0, v19

    .line 187
    .line 188
    invoke-static/range {v0 .. v18}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 189
    .line 190
    .line 191
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 192
    .line 193
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 194
    .line 195
    invoke-interface {v15, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    check-cast v1, Lbc/l;

    .line 200
    .line 201
    iget v1, v1, Lbc/l;->h:F

    .line 202
    .line 203
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v0, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 211
    .line 212
    return-object v0
.end method
