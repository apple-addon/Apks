.class public final synthetic Lcom/apple/android/music/library/fragments/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Loi/l;Loi/a;Loi/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/library/fragments/e;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library/fragments/e;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/library/fragments/e;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/library/fragments/e;->b:Loi/a;

    iput-object p4, p0, Lcom/apple/android/music/library/fragments/e;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LAa/f;Lm0/q;Lm0/L;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/library/fragments/e;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library/fragments/e;->b:Loi/a;

    iput-object p2, p0, Lcom/apple/android/music/library/fragments/e;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/library/fragments/e;->d:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/android/music/library/fragments/e;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/e;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/e;->d:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/e;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/e;->b:Loi/a;

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    iget p0, p0, Lcom/apple/android/music/library/fragments/e;->a:I

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast p1, Le0/g;

    .line 17
    .line 18
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    check-cast v3, LAa/f;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v3}, LAa/f;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    :cond_0
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Le0/g;->close()V

    .line 38
    .line 39
    .line 40
    :cond_1
    check-cast v1, Lm0/q;

    .line 41
    .line 42
    check-cast v0, Lm0/L;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lm0/q;->w(Lm0/L;)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_0
    check-cast p1, LU/E;

    .line 51
    .line 52
    const-string p0, "$this$LazyColumnBottomSheet"

    .line 53
    .line 54
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 58
    .line 59
    sget-object p0, Lcom/apple/android/music/library/fragments/h;->b:Lz0/C0;

    .line 60
    .line 61
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/lang/Integer;

    .line 66
    .line 67
    check-cast v3, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 68
    .line 69
    if-nez p0, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    const v6, 0x7f0a006b

    .line 77
    .line 78
    .line 79
    if-ne p0, v6, :cond_4

    .line 80
    .line 81
    const/16 p0, 0x64

    .line 82
    .line 83
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/16 v6, 0x65

    .line 88
    .line 89
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    filled-new-array {v0, v7}, [Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isOnlyFavoriteFilterActive()Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_3

    .line 102
    .line 103
    move p0, v6

    .line 104
    :cond_3
    new-instance v3, LAa/l;

    .line 105
    .line 106
    check-cast v1, Loi/l;

    .line 107
    .line 108
    const/4 v6, 0x3

    .line 109
    invoke-direct {v3, v1, v6, v4}, LAa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    new-instance v1, LSb/k0;

    .line 113
    .line 114
    invoke-direct {v1, v0, v5}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    new-instance v4, Lcom/apple/android/music/library/fragments/j;

    .line 118
    .line 119
    invoke-direct {v4, v0, v3, p0}, Lcom/apple/android/music/library/fragments/j;-><init>([Ljava/lang/Integer;LAa/l;I)V

    .line 120
    .line 121
    .line 122
    new-instance p0, LH0/h;

    .line 123
    .line 124
    const v0, 0x34239100

    .line 125
    .line 126
    .line 127
    invoke-direct {p0, v0, v4, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 128
    .line 129
    .line 130
    const/4 v0, 0x2

    .line 131
    invoke-static {p1, v0, v1, p0, v5}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_4
    :goto_0
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getAvailableSortOptions()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    const-string v1, "getAvailableSortOptions(...)"

    .line 140
    .line 141
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSortOrderPosition()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    invoke-static {}, LOa/d;->values()[LOa/d;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    sub-int/2addr v1, v2

    .line 153
    const/4 v6, 0x0

    .line 154
    invoke-static {v1, v6}, Ljava/lang/Math;->max(II)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    array-length v6, v3

    .line 159
    sub-int/2addr v6, v2

    .line 160
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    aget-object v1, v3, v1

    .line 165
    .line 166
    const-string v3, "valueOf(...)"

    .line 167
    .line 168
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance v3, LAa/m;

    .line 172
    .line 173
    check-cast v0, Loi/l;

    .line 174
    .line 175
    invoke-direct {v3, v0, v5, v4}, LAa/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    new-instance v4, LSb/j0;

    .line 183
    .line 184
    invoke-direct {v4, p0, v5}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 185
    .line 186
    .line 187
    new-instance v6, Lcom/apple/android/music/library/fragments/n;

    .line 188
    .line 189
    invoke-direct {v6, p0, v3, v1}, Lcom/apple/android/music/library/fragments/n;-><init>(Ljava/util/List;LAa/m;LOa/d;)V

    .line 190
    .line 191
    .line 192
    new-instance p0, LH0/h;

    .line 193
    .line 194
    const v1, 0x2445c7d6

    .line 195
    .line 196
    .line 197
    invoke-direct {p0, v1, v6, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 198
    .line 199
    .line 200
    invoke-static {p1, v0, v4, p0, v5}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 201
    .line 202
    .line 203
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object p0

    .line 206
    nop

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
