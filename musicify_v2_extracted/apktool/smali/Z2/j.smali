.class public final synthetic LZ2/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LZ2/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LZ2/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LZ2/j;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LZ2/j;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    and-int/lit8 v0, p2, 0x3

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    move v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    and-int/2addr p2, v2

    .line 24
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    sget-object p2, Lq0/z0;->a:Lz0/E1;

    .line 31
    .line 32
    iget-object v0, p0, LZ2/j;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lq0/S;

    .line 35
    .line 36
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const/16 v0, 0x8

    .line 41
    .line 42
    iget-object p0, p0, LZ2/j;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, LH0/h;

    .line 45
    .line 46
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 51
    .line 52
    .line 53
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_0
    and-int/lit8 p2, p2, 0x3

    .line 57
    .line 58
    const/4 v0, 0x2

    .line 59
    if-ne p2, v0, :cond_3

    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-nez p2, :cond_2

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    invoke-interface {p1}, Lz0/n;->I()V

    .line 69
    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    :goto_2
    sget-object p2, LX2/j;->b:Lz0/E1;

    .line 73
    .line 74
    iget-object v0, p0, LZ2/j;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Landroid/content/Context;

    .line 77
    .line 78
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    sget-object v1, LX2/j;->d:Lz0/E1;

    .line 83
    .line 84
    iget-object p0, p0, LZ2/j;->c:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p0, LZ2/l;

    .line 87
    .line 88
    iget-object v2, p0, LZ2/l;->f:LZ2/i;

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    sget-object v2, LZ2/D;->a:Lz0/T;

    .line 95
    .line 96
    iget-object v3, p0, LZ2/l;->k:Lz0/C0;

    .line 97
    .line 98
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    check-cast v3, Landroid/os/Bundle;

    .line 103
    .line 104
    if-nez v3, :cond_4

    .line 105
    .line 106
    sget-object v3, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 107
    .line 108
    :cond_4
    invoke-virtual {v2, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    sget-object v3, LX2/j;->c:Lz0/T;

    .line 113
    .line 114
    iget-object v4, p0, LZ2/l;->j:Lz0/C0;

    .line 115
    .line 116
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v3, v4}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    filled-new-array {p2, v1, v2, v3}, [Lz0/P0;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    new-instance v1, LZ2/k;

    .line 129
    .line 130
    invoke-direct {v1, p0, v0}, LZ2/k;-><init>(LZ2/l;Landroid/content/Context;)V

    .line 131
    .line 132
    .line 133
    const/4 p0, 0x1

    .line 134
    const v0, -0x6bf7d19e

    .line 135
    .line 136
    .line 137
    invoke-static {v0, p0, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    const/16 v0, 0x38

    .line 142
    .line 143
    invoke-static {p2, p0, p1, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 144
    .line 145
    .line 146
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
