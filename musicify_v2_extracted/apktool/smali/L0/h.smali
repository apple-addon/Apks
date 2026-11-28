.class public final synthetic LL0/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LL0/h;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget p0, p0, LL0/h;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, LD1/p;

    .line 9
    .line 10
    iget p0, p2, LD1/p;->a:I

    .line 11
    .line 12
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    check-cast p1, Lm1/u;

    .line 18
    .line 19
    check-cast p2, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-interface {p1, p0}, Lm1/u;->f(I)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_1
    check-cast p1, LL0/w;

    .line 35
    .line 36
    check-cast p2, LL0/l;

    .line 37
    .line 38
    iget-object p0, p2, LL0/l;->b:LF/K;

    .line 39
    .line 40
    iget-object p1, p0, LF/V;->b:[Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v0, p0, LF/V;->c:[Ljava/lang/Object;

    .line 43
    .line 44
    iget-object p0, p0, LF/V;->a:[J

    .line 45
    .line 46
    array-length v1, p0

    .line 47
    add-int/lit8 v1, v1, -0x2

    .line 48
    .line 49
    iget-object p2, p2, LL0/l;->a:Ljava/util/Map;

    .line 50
    .line 51
    if-ltz v1, :cond_4

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    move v3, v2

    .line 55
    :goto_0
    aget-wide v4, p0, v3

    .line 56
    .line 57
    not-long v6, v4

    .line 58
    const/4 v8, 0x7

    .line 59
    shl-long/2addr v6, v8

    .line 60
    and-long/2addr v6, v4

    .line 61
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    and-long/2addr v6, v8

    .line 67
    cmp-long v6, v6, v8

    .line 68
    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    sub-int v6, v3, v1

    .line 72
    .line 73
    not-int v6, v6

    .line 74
    ushr-int/lit8 v6, v6, 0x1f

    .line 75
    .line 76
    const/16 v7, 0x8

    .line 77
    .line 78
    rsub-int/lit8 v6, v6, 0x8

    .line 79
    .line 80
    move v8, v2

    .line 81
    :goto_1
    if-ge v8, v6, :cond_2

    .line 82
    .line 83
    const-wide/16 v9, 0xff

    .line 84
    .line 85
    and-long/2addr v9, v4

    .line 86
    const-wide/16 v11, 0x80

    .line 87
    .line 88
    cmp-long v9, v9, v11

    .line 89
    .line 90
    if-gez v9, :cond_1

    .line 91
    .line 92
    shl-int/lit8 v9, v3, 0x3

    .line 93
    .line 94
    add-int/2addr v9, v8

    .line 95
    aget-object v10, p1, v9

    .line 96
    .line 97
    aget-object v9, v0, v9

    .line 98
    .line 99
    check-cast v9, LL0/n;

    .line 100
    .line 101
    invoke-interface {v9}, LL0/n;->c()Ljava/util/Map;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-interface {v9}, Ljava/util/Map;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    if-eqz v11, :cond_0

    .line 110
    .line 111
    invoke-interface {p2, v10}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_0
    invoke-interface {p2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    :cond_1
    :goto_2
    shr-long/2addr v4, v7

    .line 119
    add-int/lit8 v8, v8, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_2
    if-ne v6, v7, :cond_4

    .line 123
    .line 124
    :cond_3
    if-eq v3, v1, :cond_4

    .line 125
    .line 126
    add-int/lit8 v3, v3, 0x1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_5

    .line 134
    .line 135
    const/4 p2, 0x0

    .line 136
    :cond_5
    return-object p2

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
