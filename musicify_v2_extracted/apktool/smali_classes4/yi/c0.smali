.class public final Lyi/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/e0;

.field public final b:Loi/a;


# direct methods
.method public constructor <init>(Lyi/e0;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/c0;->a:Lyi/e0;

    .line 5
    .line 6
    iput-object p2, p0, Lyi/c0;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lyi/c0;->a:Lyi/e0;

    .line 2
    .line 3
    iget-object v1, v0, Lyi/e0;->a:Luj/z;

    .line 4
    .line 5
    invoke-virtual {v1}, Luj/z;->y()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object v2, Lai/m;->PUBLICATION:Lai/m;

    .line 19
    .line 20
    new-instance v3, Lcom/apple/android/music/library3/b0;

    .line 21
    .line 22
    const/4 v4, 0x2

    .line 23
    invoke-direct {v3, v0, v4}, Lcom/apple/android/music/library3/b0;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v1, Ljava/lang/Iterable;

    .line 31
    .line 32
    new-instance v3, Ljava/util/ArrayList;

    .line 33
    .line 34
    const/16 v4, 0xa

    .line 35
    .line 36
    invoke-static {v1, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v4, 0x0

    .line 48
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_7

    .line 53
    .line 54
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    add-int/lit8 v6, v4, 0x1

    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    if-ltz v4, :cond_6

    .line 62
    .line 63
    check-cast v5, Luj/d0;

    .line 64
    .line 65
    invoke-interface {v5}, Luj/d0;->b()Z

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    if-eqz v8, :cond_1

    .line 70
    .line 71
    sget-object v4, Lvi/r;->c:Lvi/r;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_1
    new-instance v8, Lyi/e0;

    .line 75
    .line 76
    invoke-interface {v5}, Luj/d0;->getType()Luj/z;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    const-string v10, "getType(...)"

    .line 81
    .line 82
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v10, p0, Lyi/c0;->b:Loi/a;

    .line 86
    .line 87
    if-nez v10, :cond_2

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    new-instance v7, Lyi/d0;

    .line 91
    .line 92
    invoke-direct {v7, v0, v4, v2}, Lyi/d0;-><init>(Lyi/e0;ILai/k;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    invoke-direct {v8, v9, v7}, Lyi/e0;-><init>(Luj/z;Loi/a;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v5}, Luj/d0;->c()Luj/p0;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    sget-object v5, Lyi/e0$a;->a:[I

    .line 103
    .line 104
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    aget v4, v5, v4

    .line 109
    .line 110
    const/4 v5, 0x1

    .line 111
    if-eq v4, v5, :cond_5

    .line 112
    .line 113
    const/4 v5, 0x2

    .line 114
    if-eq v4, v5, :cond_4

    .line 115
    .line 116
    const/4 v5, 0x3

    .line 117
    if-ne v4, v5, :cond_3

    .line 118
    .line 119
    new-instance v4, Lvi/r;

    .line 120
    .line 121
    sget-object v5, Lvi/s;->OUT:Lvi/s;

    .line 122
    .line 123
    invoke-direct {v4, v5, v8}, Lvi/r;-><init>(Lvi/s;Lyi/e0;)V

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_3
    new-instance p0, Lai/n;

    .line 128
    .line 129
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 130
    .line 131
    .line 132
    throw p0

    .line 133
    :cond_4
    new-instance v4, Lvi/r;

    .line 134
    .line 135
    sget-object v5, Lvi/s;->IN:Lvi/s;

    .line 136
    .line 137
    invoke-direct {v4, v5, v8}, Lvi/r;-><init>(Lvi/s;Lyi/e0;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    new-instance v4, Lvi/r;

    .line 142
    .line 143
    sget-object v5, Lvi/s;->INVARIANT:Lvi/s;

    .line 144
    .line 145
    invoke-direct {v4, v5, v8}, Lvi/r;-><init>(Lvi/s;Lyi/e0;)V

    .line 146
    .line 147
    .line 148
    :goto_2
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move v4, v6

    .line 152
    goto :goto_0

    .line 153
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 154
    .line 155
    .line 156
    throw v7

    .line 157
    :cond_7
    return-object v3
.end method
