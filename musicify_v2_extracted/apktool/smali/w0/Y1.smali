.class public final Lw0/Y1;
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
    iput p2, p0, Lw0/Y1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lw0/Y1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lw0/Y1;->c:Ljava/lang/Object;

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
    .locals 9

    .line 1
    iget v0, p0, Lw0/Y1;->a:I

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
    and-int/lit8 p1, p1, 0x3

    .line 16
    .line 17
    const/4 p2, 0x2

    .line 18
    if-ne p1, p2, :cond_1

    .line 19
    .line 20
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    const p1, 0x7f0805f6

    .line 32
    .line 33
    .line 34
    const/4 p2, 0x6

    .line 35
    invoke-static {p1, v6, p2}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 40
    .line 41
    invoke-interface {v6, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lbc/a;

    .line 46
    .line 47
    iget-wide v4, p1, Lbc/a;->F:J

    .line 48
    .line 49
    iget-object p1, p0, Lw0/Y1;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object p0, p0, Lw0/Y1;->b:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Landroid/content/Context;

    .line 64
    .line 65
    const p2, 0x7f14023a

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p2, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const/4 v3, 0x0

    .line 73
    const/16 v7, 0x8

    .line 74
    .line 75
    const/4 v8, 0x4

    .line 76
    invoke-static/range {v1 .. v8}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 77
    .line 78
    .line 79
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 83
    .line 84
    check-cast p2, Ljava/lang/Number;

    .line 85
    .line 86
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    and-int/lit8 v0, p2, 0x3

    .line 91
    .line 92
    const/4 v1, 0x2

    .line 93
    const/4 v2, 0x0

    .line 94
    const/4 v3, 0x1

    .line 95
    if-eq v0, v1, :cond_2

    .line 96
    .line 97
    move v0, v3

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    move v0, v2

    .line 100
    :goto_2
    and-int/2addr p2, v3

    .line 101
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    if-eqz p2, :cond_3

    .line 106
    .line 107
    iget-object p2, p0, Lw0/Y1;->b:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p2, Lw0/n6;

    .line 110
    .line 111
    iget-object p2, p2, Lw0/n6;->j:Lz1/X;

    .line 112
    .line 113
    iget-object p0, p0, Lw0/Y1;->c:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p0, LH0/h;

    .line 116
    .line 117
    invoke-static {p2, p0, p1, v2}, Lw0/S5;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_3
    invoke-interface {p1}, Lz0/n;->I()V

    .line 122
    .line 123
    .line 124
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
