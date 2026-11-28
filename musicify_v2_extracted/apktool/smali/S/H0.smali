.class public final synthetic LS/H0;
.super Ljava/lang/Object;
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
    iput p2, p0, LS/H0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/H0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LS/H0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LS/H0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS/H0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    iget-object p0, p0, LS/H0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 15
    .line 16
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->b(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    move-object v0, p1

    .line 22
    check-cast v0, LX0/c;

    .line 23
    .line 24
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LS/H0;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lb0/U0;

    .line 30
    .line 31
    iget-object v1, p1, Lb0/U0;->s:Lz0/C0;

    .line 32
    .line 33
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    iget-object p1, p1, Lb0/U0;->t:Lz0/C0;

    .line 46
    .line 47
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    :cond_0
    const/4 v8, 0x0

    .line 60
    const/4 v9, 0x0

    .line 61
    iget-object p0, p0, LS/H0;->c:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v1, p0

    .line 64
    check-cast v1, LV0/v;

    .line 65
    .line 66
    const-wide/16 v2, 0x0

    .line 67
    .line 68
    const-wide/16 v4, 0x0

    .line 69
    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v7, 0x0

    .line 72
    const/16 v10, 0x7e

    .line 73
    .line 74
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 75
    .line 76
    .line 77
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_1
    move-object v0, p1

    .line 81
    check-cast v0, Lm1/y0$a;

    .line 82
    .line 83
    iget-object p1, p0, LS/H0;->b:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p1, LS/I0;

    .line 86
    .line 87
    iget-object v1, p1, LS/I0;->L:Loi/l;

    .line 88
    .line 89
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, LO1/j;

    .line 94
    .line 95
    iget-wide v1, v1, LO1/j;->a:J

    .line 96
    .line 97
    iget-boolean p1, p1, LS/I0;->M:Z

    .line 98
    .line 99
    iget-object p0, p0, LS/H0;->c:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p0, Lm1/y0;

    .line 102
    .line 103
    const-wide v3, 0xffffffffL

    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    const/16 v5, 0x20

    .line 109
    .line 110
    if-eqz p1, :cond_2

    .line 111
    .line 112
    shr-long v5, v1, v5

    .line 113
    .line 114
    long-to-int p1, v5

    .line 115
    and-long/2addr v1, v3

    .line 116
    long-to-int v1, v1

    .line 117
    invoke-static {v0, p0, p1, v1}, Lm1/y0$a;->l(Lm1/y0$a;Lm1/y0;II)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    shr-long v5, v1, v5

    .line 122
    .line 123
    long-to-int p1, v5

    .line 124
    and-long/2addr v1, v3

    .line 125
    long-to-int v3, v1

    .line 126
    const/16 v5, 0xc

    .line 127
    .line 128
    const/4 v4, 0x0

    .line 129
    move-object v1, p0

    .line 130
    move v2, p1

    .line 131
    invoke-static/range {v0 .. v5}, Lm1/y0$a;->p(Lm1/y0$a;Lm1/y0;IILoi/l;I)V

    .line 132
    .line 133
    .line 134
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
