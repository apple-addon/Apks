.class public final synthetic LRb/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRb/r;->a:I

    iput-object p1, p0, LRb/r;->b:Ljava/lang/Object;

    iput-object p3, p0, LRb/r;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Error;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, LRb/r;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRb/r;->c:Ljava/lang/Object;

    iput-object p2, p0, LRb/r;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    iget v0, p0, LRb/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRb/r;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LF/L;

    .line 9
    .line 10
    iget-object v1, v0, LF/X;->b:[Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v0, v0, LF/X;->a:[J

    .line 13
    .line 14
    array-length v2, v0

    .line 15
    add-int/lit8 v2, v2, -0x2

    .line 16
    .line 17
    if-ltz v2, :cond_3

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    move v4, v3

    .line 21
    :goto_0
    aget-wide v5, v0, v4

    .line 22
    .line 23
    not-long v7, v5

    .line 24
    const/4 v9, 0x7

    .line 25
    shl-long/2addr v7, v9

    .line 26
    and-long/2addr v7, v5

    .line 27
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    and-long/2addr v7, v9

    .line 33
    cmp-long v7, v7, v9

    .line 34
    .line 35
    if-eqz v7, :cond_2

    .line 36
    .line 37
    sub-int v7, v4, v2

    .line 38
    .line 39
    not-int v7, v7

    .line 40
    ushr-int/lit8 v7, v7, 0x1f

    .line 41
    .line 42
    const/16 v8, 0x8

    .line 43
    .line 44
    rsub-int/lit8 v7, v7, 0x8

    .line 45
    .line 46
    move v9, v3

    .line 47
    :goto_1
    if-ge v9, v7, :cond_1

    .line 48
    .line 49
    const-wide/16 v10, 0xff

    .line 50
    .line 51
    and-long/2addr v10, v5

    .line 52
    const-wide/16 v12, 0x80

    .line 53
    .line 54
    cmp-long v10, v10, v12

    .line 55
    .line 56
    if-gez v10, :cond_0

    .line 57
    .line 58
    shl-int/lit8 v10, v4, 0x3

    .line 59
    .line 60
    add-int/2addr v10, v9

    .line 61
    aget-object v10, v1, v10

    .line 62
    .line 63
    iget-object v11, p0, LRb/r;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v11, Lz0/L;

    .line 66
    .line 67
    invoke-interface {v11, v10}, Lz0/L;->v(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    shr-long/2addr v5, v8

    .line 71
    add-int/lit8 v9, v9, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    if-ne v7, v8, :cond_3

    .line 75
    .line 76
    :cond_2
    if-eq v4, v2, :cond_3

    .line 77
    .line 78
    add-int/lit8 v4, v4, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    :pswitch_0
    iget-object v0, p0, LRb/r;->c:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Ljava/lang/String;

    .line 87
    .line 88
    iget-object p0, p0, LRb/r;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 91
    .line 92
    invoke-static {v0, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->g(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :pswitch_1
    iget-object v0, p0, LRb/r;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Loi/a;

    .line 100
    .line 101
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, LRb/r;->c:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p0, Lcom/apple/android/music/ui/modal/V;

    .line 107
    .line 108
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/a;->c:Loi/a;

    .line 109
    .line 110
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_2
    iget-object v0, p0, LRb/r;->b:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, LN8/d;

    .line 119
    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    iget-object p0, p0, LRb/r;->c:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p0, Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, p0}, LN8/d;->j(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
