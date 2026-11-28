.class public final synthetic Lcom/apple/android/music/library3/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library3/O;->a:I

    iput-object p3, p0, Lcom/apple/android/music/library3/O;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lmh/F;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lcom/apple/android/music/library3/O;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/O;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/library3/O;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LX0/e;

    .line 7
    .line 8
    check-cast p2, LY0/e;

    .line 9
    .line 10
    const-string v0, "$this$createAndDrawScaledContentLayer"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "layer"

    .line 16
    .line 17
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/library3/O;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lmh/F;

    .line 23
    .line 24
    iget-object v0, p0, Lmh/F;->a:Lmh/k;

    .line 25
    .line 26
    iget-object v1, v0, Lmh/k;->i0:Lmh/q$a;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    iget-object v4, p0, Lmh/F;->a:Lmh/k;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 35
    .line 36
    iget v5, v0, Lmh/k;->h0:F

    .line 37
    .line 38
    const/16 v6, 0x21

    .line 39
    .line 40
    if-lt p0, v6, :cond_0

    .line 41
    .line 42
    const/16 p0, 0x2ff

    .line 43
    .line 44
    invoke-static {v0, v2, v3, v1, p0}, Lmh/m;->c(Lmh/k;FLV0/v;Lmh/q$a;I)LV0/b0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p2, p0}, LY0/e;->j(LV0/b0;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v5}, LY0/e;->h(F)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1, p2}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-static {v1}, Lmh/f;->a(Lmh/q;)LV0/v;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const/16 v0, 0x37f

    .line 63
    .line 64
    invoke-static {v4, v2, p0, v3, v0}, Lmh/m;->c(Lmh/k;FLV0/v;Lmh/q$a;I)LV0/b0;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p2, p0}, LY0/e;->j(LV0/b0;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v5}, LY0/e;->h(F)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1, p2}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    iget-object v1, p0, Lmh/F;->b:LV0/b0;

    .line 79
    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    iget v1, v0, Lmh/k;->Q:I

    .line 83
    .line 84
    const v5, 0x5d6f3

    .line 85
    .line 86
    .line 87
    and-int/2addr v1, v5

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    :cond_2
    const/16 v1, 0x3ff

    .line 91
    .line 92
    invoke-static {v0, v2, v3, v3, v1}, Lmh/m;->c(Lmh/k;FLV0/v;Lmh/q$a;I)LV0/b0;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iput-object v0, p0, Lmh/F;->b:LV0/b0;

    .line 97
    .line 98
    :cond_3
    iget-object p0, p0, Lmh/F;->b:LV0/b0;

    .line 99
    .line 100
    invoke-virtual {p2, p0}, LY0/e;->j(LV0/b0;)V

    .line 101
    .line 102
    .line 103
    iget p0, v4, Lmh/k;->h0:F

    .line 104
    .line 105
    invoke-virtual {p2, p0}, LY0/e;->h(F)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1, p2}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 109
    .line 110
    .line 111
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 115
    .line 116
    check-cast p2, Ljava/lang/Integer;

    .line 117
    .line 118
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    const/4 p2, 0x1

    .line 122
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    iget-object p0, p0, Lcom/apple/android/music/library3/O;->b:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p0, Lla/k2;

    .line 129
    .line 130
    invoke-static {p0, p1, p2}, Lla/f2;->e(Lla/k2;Lz0/n;I)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0

    .line 136
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 137
    .line 138
    check-cast p2, Ljava/lang/Integer;

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    const/4 p2, 0x1

    .line 144
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    iget-object p0, p0, Lcom/apple/android/music/library3/O;->b:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast p0, LO0/i;

    .line 151
    .line 152
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library3/v0;->a(LO0/i;Lz0/n;I)V

    .line 153
    .line 154
    .line 155
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
