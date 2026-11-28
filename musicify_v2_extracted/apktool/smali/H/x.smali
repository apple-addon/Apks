.class public final LH/x;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LH/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LH/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LH/x;->c:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, LH/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LT4/n;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object v0, p1, LT4/n;->d:Landroidx/paging/y;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    sget-object v0, Landroidx/paging/y;->d:Landroidx/paging/y;

    .line 15
    .line 16
    :cond_1
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object v1, p1, LT4/n;->e:Landroidx/paging/y;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    const/4 v1, 0x0

    .line 22
    :goto_0
    iget-object v2, p0, LH/x;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, LT4/D;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const-string v3, "loadType"

    .line 30
    .line 31
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object v3, Landroidx/paging/y$a;->a:[I

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    aget v2, v3, v2

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    const/4 v4, 0x3

    .line 44
    if-eq v2, v3, :cond_5

    .line 45
    .line 46
    const/4 v3, 0x2

    .line 47
    if-eq v2, v3, :cond_4

    .line 48
    .line 49
    if-ne v2, v4, :cond_3

    .line 50
    .line 51
    const/4 v2, 0x6

    .line 52
    invoke-static {v0, v2}, Landroidx/paging/y;->a(Landroidx/paging/y;I)Landroidx/paging/y;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    new-instance p0, Lai/n;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_4
    const/4 v2, 0x5

    .line 64
    invoke-static {v0, v2}, Landroidx/paging/y;->a(Landroidx/paging/y;I)Landroidx/paging/y;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    invoke-static {v0, v4}, Landroidx/paging/y;->a(Landroidx/paging/y;I)Landroidx/paging/y;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :goto_1
    iget-object p0, p0, LH/x;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Landroidx/paging/A;

    .line 76
    .line 77
    invoke-static {p0, p1, v0, v1}, Landroidx/paging/A;->a(Landroidx/paging/A;LT4/n;Landroidx/paging/y;Landroidx/paging/y;)LT4/n;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iget-object v0, p0, LH/x;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, LH/r;

    .line 91
    .line 92
    iget-object v1, v0, LH/r;->e:LF/K;

    .line 93
    .line 94
    iget-object v2, v0, LH/r;->a:LI/C0;

    .line 95
    .line 96
    iget-object v2, v2, LI/C0;->d:Lz0/C0;

    .line 97
    .line 98
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v1, v2}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lz0/D1;

    .line 107
    .line 108
    if-eqz v1, :cond_6

    .line 109
    .line 110
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, LO1/l;

    .line 115
    .line 116
    iget-wide v1, v1, LO1/l;->a:J

    .line 117
    .line 118
    :goto_2
    move-wide v6, v1

    .line 119
    goto :goto_3

    .line 120
    :cond_6
    const-wide/16 v1, 0x0

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :goto_3
    int-to-long v1, p1

    .line 124
    const/16 p1, 0x20

    .line 125
    .line 126
    shl-long v3, v1, p1

    .line 127
    .line 128
    const-wide v8, 0xffffffffL

    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    and-long/2addr v1, v8

    .line 134
    or-long v4, v3, v1

    .line 135
    .line 136
    iget-object v3, v0, LH/r;->b:LO0/c;

    .line 137
    .line 138
    sget-object v8, LO1/n;->Ltr:LO1/n;

    .line 139
    .line 140
    invoke-interface/range {v3 .. v8}, LO0/c;->a(JJLO1/n;)J

    .line 141
    .line 142
    .line 143
    move-result-wide v0

    .line 144
    shr-long/2addr v0, p1

    .line 145
    long-to-int v0, v0

    .line 146
    neg-int v0, v0

    .line 147
    shr-long v1, v6, p1

    .line 148
    .line 149
    long-to-int p1, v1

    .line 150
    add-int/2addr v0, p1

    .line 151
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object p0, p0, LH/x;->c:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast p0, Loi/l;

    .line 158
    .line 159
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    check-cast p0, Ljava/lang/Integer;

    .line 164
    .line 165
    return-object p0

    .line 166
    nop

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
