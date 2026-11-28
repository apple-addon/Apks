.class public final Lcom/apple/android/music/library3/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library3/p0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library3/p0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lcom/apple/android/music/library3/p0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library3/p0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/p;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/p;->r()LEi/b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lyi/p;->u()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    const/4 v4, 0x0

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    invoke-static {v0}, Lyi/p0;->g(LEi/b;)LEi/X;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    new-instance v5, Lyi/V;

    .line 34
    .line 35
    sget-object v6, Lvi/k$a;->INSTANCE:Lvi/k$a;

    .line 36
    .line 37
    new-instance v7, Lyi/n;

    .line 38
    .line 39
    invoke-direct {v7, v2}, Lyi/n;-><init>(LEi/X;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v5, p0, v4, v6, v7}, Lyi/V;-><init>(Lyi/p;ILvi/k$a;Loi/a;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move v2, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move v2, v4

    .line 51
    :goto_0
    invoke-interface {v0}, LEi/a;->O()LEi/X;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    new-instance v6, Lyi/V;

    .line 58
    .line 59
    add-int/lit8 v7, v2, 0x1

    .line 60
    .line 61
    sget-object v8, Lvi/k$a;->EXTENSION_RECEIVER:Lvi/k$a;

    .line 62
    .line 63
    new-instance v9, LBi/n;

    .line 64
    .line 65
    const/4 v10, 0x2

    .line 66
    invoke-direct {v9, v5, v10}, LBi/n;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-direct {v6, p0, v2, v8, v9}, Lyi/V;-><init>(Lyi/p;ILvi/k$a;Loi/a;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move v2, v7

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move v2, v4

    .line 78
    :cond_2
    :goto_1
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Ljava/util/Collection;

    .line 83
    .line 84
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    :goto_2
    if-ge v4, v5, :cond_3

    .line 89
    .line 90
    new-instance v6, Lyi/V;

    .line 91
    .line 92
    add-int/lit8 v7, v2, 0x1

    .line 93
    .line 94
    sget-object v8, Lvi/k$a;->VALUE:Lvi/k$a;

    .line 95
    .line 96
    new-instance v9, Lyi/o;

    .line 97
    .line 98
    invoke-direct {v9, v0, v4}, Lyi/o;-><init>(LEi/b;I)V

    .line 99
    .line 100
    .line 101
    invoke-direct {v6, p0, v2, v8, v9}, Lyi/V;-><init>(Lyi/p;ILvi/k$a;Loi/a;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    add-int/lit8 v4, v4, 0x1

    .line 108
    .line 109
    move v2, v7

    .line 110
    goto :goto_2

    .line 111
    :cond_3
    invoke-virtual {p0}, Lyi/p;->t()Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-eqz p0, :cond_4

    .line 116
    .line 117
    instance-of p0, v0, LPi/a;

    .line 118
    .line 119
    if-eqz p0, :cond_4

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-le p0, v3, :cond_4

    .line 126
    .line 127
    new-instance p0, Lyi/p$a;

    .line 128
    .line 129
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-static {v1, p0}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 133
    .line 134
    .line 135
    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->trimToSize()V

    .line 136
    .line 137
    .line 138
    return-object v1

    .line 139
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/library3/p0;->b:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p0, Loi/a;

    .line 142
    .line 143
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    check-cast p0, Ljava/lang/Iterable;

    .line 148
    .line 149
    invoke-static {p0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0

    .line 154
    :pswitch_1
    iget-object p0, p0, Lcom/apple/android/music/library3/p0;->b:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->invoke()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
