.class public final Lcom/apple/android/music/ui/modal/l1;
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
    iput p2, p0, Lcom/apple/android/music/ui/modal/l1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/l1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/l1;->c:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget v0, p0, Lcom/apple/android/music/ui/modal/l1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 p2, p1, 0x3

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq p2, v0, :cond_0

    .line 20
    .line 21
    move p2, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p2, 0x0

    .line 24
    :goto_0
    and-int/2addr p1, v1

    .line 25
    invoke-interface {v6, p1, p2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const-wide/16 v4, 0x0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/l1;->b:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v1, p1

    .line 37
    check-cast v1, Lb1/d;

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/l1;->c:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v2, p0

    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    const/16 v8, 0xc

    .line 46
    .line 47
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-interface {v6}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    move-object v7, p1

    .line 58
    check-cast v7, Lz0/n;

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Number;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    and-int/lit8 p1, p1, 0x3

    .line 67
    .line 68
    const/4 p2, 0x2

    .line 69
    if-ne p1, p2, :cond_3

    .line 70
    .line 71
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-nez p1, :cond_2

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    invoke-interface {v7}, Lz0/n;->I()V

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_3
    :goto_2
    const p1, -0x100954bb

    .line 83
    .line 84
    .line 85
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/l1;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Loi/l;

    .line 91
    .line 92
    invoke-interface {v7, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/l1;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, Lz0/t0;

    .line 99
    .line 100
    invoke-interface {v7, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    or-int/2addr p2, v0

    .line 105
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-nez p2, :cond_4

    .line 110
    .line 111
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 112
    .line 113
    if-ne v0, p2, :cond_5

    .line 114
    .line 115
    :cond_4
    new-instance v0, LK/x;

    .line 116
    .line 117
    const/4 p2, 0x2

    .line 118
    invoke-direct {v0, p1, p2, p0}, LK/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_5
    check-cast v0, Loi/a;

    .line 125
    .line 126
    invoke-interface {v7}, Lz0/n;->J()V

    .line 127
    .line 128
    .line 129
    new-instance p0, Lcom/apple/android/music/ui/modal/k1;

    .line 130
    .line 131
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 132
    .line 133
    .line 134
    const p1, 0x6c0e72e9

    .line 135
    .line 136
    .line 137
    const/4 p2, 0x1

    .line 138
    invoke-static {p1, p2, p0, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    const/high16 v8, 0x30000000

    .line 143
    .line 144
    const/16 v9, 0x1fe

    .line 145
    .line 146
    const/4 v1, 0x0

    .line 147
    const/4 v2, 0x0

    .line 148
    const/4 v3, 0x0

    .line 149
    const/4 v4, 0x0

    .line 150
    const/4 v5, 0x0

    .line 151
    invoke-static/range {v0 .. v9}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 152
    .line 153
    .line 154
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
