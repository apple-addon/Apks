.class public final synthetic Lcom/apple/android/music/ui/modal/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/ui/modal/c0;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, Lcom/apple/android/music/ui/modal/a0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/ui/modal/a0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lcom/apple/android/music/ui/modal/a0;->a:I

    iput-object p1, p0, Lcom/apple/android/music/ui/modal/a0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/apple/android/music/ui/modal/a0;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Ljava/util/Set;

    .line 11
    .line 12
    move-object/from16 v2, p2

    .line 13
    .line 14
    check-cast v2, LM0/g;

    .line 15
    .line 16
    instance-of v2, v1, LB0/e;

    .line 17
    .line 18
    const/4 v3, 0x4

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    move-object v2, v1

    .line 22
    check-cast v2, LB0/e;

    .line 23
    .line 24
    iget-object v2, v2, LB0/e;->a:LF/X;

    .line 25
    .line 26
    iget-object v4, v2, LF/X;->b:[Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v2, v2, LF/X;->a:[J

    .line 29
    .line 30
    array-length v5, v2

    .line 31
    add-int/lit8 v5, v5, -0x2

    .line 32
    .line 33
    if-ltz v5, :cond_7

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    move v7, v6

    .line 37
    :goto_0
    aget-wide v8, v2, v7

    .line 38
    .line 39
    not-long v10, v8

    .line 40
    const/4 v12, 0x7

    .line 41
    shl-long/2addr v10, v12

    .line 42
    and-long/2addr v10, v8

    .line 43
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long/2addr v10, v12

    .line 49
    cmp-long v10, v10, v12

    .line 50
    .line 51
    if-eqz v10, :cond_2

    .line 52
    .line 53
    sub-int v10, v7, v5

    .line 54
    .line 55
    not-int v10, v10

    .line 56
    ushr-int/lit8 v10, v10, 0x1f

    .line 57
    .line 58
    const/16 v11, 0x8

    .line 59
    .line 60
    rsub-int/lit8 v10, v10, 0x8

    .line 61
    .line 62
    move v12, v6

    .line 63
    :goto_1
    if-ge v12, v10, :cond_1

    .line 64
    .line 65
    const-wide/16 v13, 0xff

    .line 66
    .line 67
    and-long/2addr v13, v8

    .line 68
    const-wide/16 v15, 0x80

    .line 69
    .line 70
    cmp-long v13, v13, v15

    .line 71
    .line 72
    if-gez v13, :cond_0

    .line 73
    .line 74
    shl-int/lit8 v13, v7, 0x3

    .line 75
    .line 76
    add-int/2addr v13, v12

    .line 77
    aget-object v13, v4, v13

    .line 78
    .line 79
    instance-of v14, v13, LM0/x;

    .line 80
    .line 81
    if-eqz v14, :cond_6

    .line 82
    .line 83
    check-cast v13, LM0/x;

    .line 84
    .line 85
    invoke-virtual {v13, v3}, LM0/x;->h(I)Z

    .line 86
    .line 87
    .line 88
    move-result v13

    .line 89
    if-eqz v13, :cond_0

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_0
    shr-long/2addr v8, v11

    .line 93
    add-int/lit8 v12, v12, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    if-ne v10, v11, :cond_7

    .line 97
    .line 98
    :cond_2
    if-eq v7, v5, :cond_7

    .line 99
    .line 100
    add-int/lit8 v7, v7, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    move-object v2, v1

    .line 104
    check-cast v2, Ljava/lang/Iterable;

    .line 105
    .line 106
    instance-of v4, v2, Ljava/util/Collection;

    .line 107
    .line 108
    if-eqz v4, :cond_4

    .line 109
    .line 110
    move-object v4, v2

    .line 111
    check-cast v4, Ljava/util/Collection;

    .line 112
    .line 113
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_4

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_7

    .line 129
    .line 130
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    instance-of v5, v4, LM0/x;

    .line 135
    .line 136
    if-eqz v5, :cond_6

    .line 137
    .line 138
    check-cast v4, LM0/x;

    .line 139
    .line 140
    invoke-virtual {v4, v3}, LM0/x;->h(I)Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-eqz v4, :cond_5

    .line 145
    .line 146
    :cond_6
    :goto_2
    iget-object v0, v0, Lcom/apple/android/music/ui/modal/a0;->b:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v0, LPj/c;

    .line 149
    .line 150
    invoke-interface {v0, v1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    :cond_7
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object v0

    .line 156
    :pswitch_0
    move-object/from16 v1, p1

    .line 157
    .line 158
    check-cast v1, Lkotlin/Pair;

    .line 159
    .line 160
    move-object/from16 v2, p2

    .line 161
    .line 162
    check-cast v2, Lkotlin/Pair;

    .line 163
    .line 164
    iget-object v0, v0, Lcom/apple/android/music/ui/modal/a0;->b:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 167
    .line 168
    invoke-static {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->a(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Lkotlin/Pair;Lkotlin/Pair;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    return-object v0

    .line 173
    :pswitch_1
    move-object/from16 v1, p1

    .line 174
    .line 175
    check-cast v1, Lz0/n;

    .line 176
    .line 177
    move-object/from16 v2, p2

    .line 178
    .line 179
    check-cast v2, Ljava/lang/Integer;

    .line 180
    .line 181
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    const/4 v2, 0x1

    .line 185
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    iget-object v0, v0, Lcom/apple/android/music/ui/modal/a0;->b:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v0, Lcom/apple/android/music/ui/modal/c0;

    .line 192
    .line 193
    invoke-static {v0, v1, v2}, Lcom/apple/android/music/ui/modal/b0;->b(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 194
    .line 195
    .line 196
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object v0

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
