.class public final synthetic LNj/z;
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
    const/4 p1, 0x3

    iput p1, p0, LNj/z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IB)V
    .locals 0

    .line 2
    iput p1, p0, LNj/z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget p0, p0, LNj/z;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, Lz1/S;

    .line 9
    .line 10
    iget-object p0, p2, Lz1/S;->a:Lz1/L;

    .line 11
    .line 12
    sget-object v0, Lz1/H;->i:LL0/u;

    .line 13
    .line 14
    invoke-static {p0, v0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-object v1, p2, Lz1/S;->b:Lz1/L;

    .line 19
    .line 20
    invoke-static {v1, v0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p2, Lz1/S;->c:Lz1/L;

    .line 25
    .line 26
    invoke-static {v2, v0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object p2, p2, Lz1/S;->d:Lz1/L;

    .line 31
    .line 32
    invoke-static {p2, v0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    filled-new-array {p0, v1, v2, p1}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    and-int/lit8 p2, p0, 0x3

    .line 54
    .line 55
    const/4 v0, 0x2

    .line 56
    const/4 v1, 0x1

    .line 57
    if-eq p2, v0, :cond_0

    .line 58
    .line 59
    move p2, v1

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 p2, 0x0

    .line 62
    :goto_0
    and-int/2addr p0, v1

    .line 63
    invoke-interface {p1, p0, p2}, Lz0/n;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 71
    .line 72
    .line 73
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 77
    .line 78
    check-cast p2, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    const/4 p0, 0x1

    .line 84
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    invoke-static {p1, p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->g(Lz0/n;I)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_2
    check-cast p1, LZ2/L;

    .line 95
    .line 96
    check-cast p2, LX2/s;

    .line 97
    .line 98
    iput-object p2, p1, LZ2/L;->d:LX2/s;

    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_3
    check-cast p1, LL0/w;

    .line 104
    .line 105
    check-cast p2, LU/L;

    .line 106
    .line 107
    invoke-virtual {p2}, LU/L;->h()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p2}, LU/L;->i()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    filled-new-array {p0, p1}, [Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :pswitch_4
    check-cast p1, Lei/e;

    .line 133
    .line 134
    check-cast p2, Lei/e$a;

    .line 135
    .line 136
    instance-of p0, p2, LNj/w;

    .line 137
    .line 138
    if-eqz p0, :cond_2

    .line 139
    .line 140
    check-cast p2, LNj/w;

    .line 141
    .line 142
    invoke-interface {p2}, LNj/w;->r()LNj/w;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-interface {p1, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    goto :goto_2

    .line 151
    :cond_2
    invoke-interface {p1, p2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    :goto_2
    return-object p0

    .line 156
    nop

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
