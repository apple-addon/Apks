.class public final Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x1(Ljava/util/List;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LV/v;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LCk/c0;

.field public final synthetic c:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

.field public final synthetic d:Loi/l;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Landroid/content/Context;


# direct methods
.method public constructor <init>(Ljava/util/List;LCk/c0;Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Loi/l;Loi/a;Lz0/t0;Lz0/t0;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->b:LCk/c0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->c:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->h:Landroid/content/Context;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LV/v;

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
    move-result v8

    .line 15
    move-object/from16 v2, p3

    .line 16
    .line 17
    check-cast v2, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    and-int/lit8 v4, v3, 0x6

    .line 28
    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v4, 0x2

    .line 40
    :goto_0
    or-int/2addr v4, v3

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v4, v3

    .line 43
    :goto_1
    and-int/lit8 v3, v3, 0x30

    .line 44
    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    invoke-interface {v2, v8}, Lz0/n;->e(I)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    const/16 v3, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v3, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v4, v3

    .line 59
    :cond_3
    move v12, v4

    .line 60
    and-int/lit16 v3, v12, 0x93

    .line 61
    .line 62
    const/16 v4, 0x92

    .line 63
    .line 64
    const/4 v13, 0x1

    .line 65
    if-eq v3, v4, :cond_4

    .line 66
    .line 67
    move v3, v13

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/4 v3, 0x0

    .line 70
    :goto_3
    and-int/lit8 v4, v12, 0x1

    .line 71
    .line 72
    invoke-interface {v2, v4, v3}, Lz0/n;->s(IZ)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_5

    .line 77
    .line 78
    iget-object v3, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->a:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    move-object v4, v3

    .line 85
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 86
    .line 87
    const v3, 0x1388092e

    .line 88
    .line 89
    .line 90
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    new-instance v6, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v7, "library-pin_item-key-type:"

    .line 104
    .line 105
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v3, "-pid:"

    .line 112
    .line 113
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 124
    .line 125
    const v3, 0x7f0701a3

    .line 126
    .line 127
    .line 128
    invoke-static {v2, v3}, LE1/M;->f(Lz0/n;I)F

    .line 129
    .line 130
    .line 131
    move-result v19

    .line 132
    const/16 v16, 0x0

    .line 133
    .line 134
    const/16 v20, 0x7

    .line 135
    .line 136
    const/16 v17, 0x0

    .line 137
    .line 138
    const/16 v18, 0x0

    .line 139
    .line 140
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    new-instance v3, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;

    .line 145
    .line 146
    iget-object v11, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->h:Landroid/content/Context;

    .line 147
    .line 148
    iget-object v5, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->c:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 149
    .line 150
    iget-object v6, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->d:Loi/l;

    .line 151
    .line 152
    iget-object v7, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->e:Loi/a;

    .line 153
    .line 154
    iget-object v9, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->f:Lz0/t0;

    .line 155
    .line 156
    iget-object v10, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->g:Lz0/t0;

    .line 157
    .line 158
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Loi/l;Loi/a;ILz0/t0;Lz0/t0;Landroid/content/Context;)V

    .line 159
    .line 160
    .line 161
    const v4, 0x3521fdf

    .line 162
    .line 163
    .line 164
    invoke-static {v4, v13, v3, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    and-int/lit8 v3, v12, 0xe

    .line 169
    .line 170
    const/high16 v4, 0x180000

    .line 171
    .line 172
    or-int v8, v3, v4

    .line 173
    .line 174
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;->b:LCk/c0;

    .line 175
    .line 176
    const/16 v9, 0x18

    .line 177
    .line 178
    const/4 v4, 0x0

    .line 179
    const/4 v5, 0x0

    .line 180
    move-object v3, v1

    .line 181
    move-object v1, v0

    .line 182
    move-object v0, v3

    .line 183
    move-object v7, v2

    .line 184
    move-object v2, v14

    .line 185
    move-object v3, v15

    .line 186
    invoke-static/range {v0 .. v9}, LCk/Y;->a(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;Lz0/n;II)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v7}, Lz0/n;->J()V

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_5
    move-object v7, v2

    .line 194
    invoke-interface {v7}, Lz0/n;->I()V

    .line 195
    .line 196
    .line 197
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    .line 199
    return-object v0
.end method
