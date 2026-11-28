.class public final synthetic LRb/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LRb/l;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, LRb/l;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->a()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :pswitch_0
    sget-object p0, Lbc/t;->a:Lbc/a;

    .line 13
    .line 14
    iget-wide v0, p0, Lbc/a;->z:J

    .line 15
    .line 16
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iget-wide v0, p0, Lbc/a;->A:J

    .line 21
    .line 22
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    iget-wide v0, p0, Lbc/a;->B:J

    .line 27
    .line 28
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    iget-wide v0, p0, Lbc/a;->D:J

    .line 33
    .line 34
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    iget-wide v0, p0, Lbc/a;->F:J

    .line 39
    .line 40
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    iget-wide v0, p0, Lbc/a;->x:J

    .line 45
    .line 46
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    iget-wide v0, p0, Lbc/a;->C:J

    .line 51
    .line 52
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    iget-wide v0, p0, Lbc/a;->y:J

    .line 57
    .line 58
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    iget-wide v0, p0, Lbc/a;->J:J

    .line 63
    .line 64
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    iget-wide v0, p0, Lbc/a;->G:J

    .line 69
    .line 70
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    iget-wide v0, p0, Lbc/a;->H:J

    .line 75
    .line 76
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 77
    .line 78
    .line 79
    move-result v13

    .line 80
    new-instance v2, Lm7/d;

    .line 81
    .line 82
    invoke-direct/range {v2 .. v13}, Lm7/d;-><init>(IIIIIIIIIII)V

    .line 83
    .line 84
    .line 85
    return-object v2

    .line 86
    :pswitch_1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->d()Lz0/t0;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_2
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_3
    invoke-static {}, LYb/f;->r1()Lkotlin/Unit;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :pswitch_4
    sget p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->j:I

    .line 102
    .line 103
    new-instance p0, Lh8/a;

    .line 104
    .line 105
    const v0, 0x7f0a063c

    .line 106
    .line 107
    .line 108
    const v1, 0x7f0a00d2

    .line 109
    .line 110
    .line 111
    const v2, 0x7f0a063b

    .line 112
    .line 113
    .line 114
    invoke-direct {p0, v2, v0, v1}, Lh8/a;-><init>(III)V

    .line 115
    .line 116
    .line 117
    filled-new-array {p0}, [Lh8/a;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->d()Lkotlin/Unit;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :pswitch_6
    new-instance p0, LRb/A;

    .line 132
    .line 133
    const/4 v1, 0x3

    .line 134
    invoke-direct {p0, v0, v1}, LRb/A;-><init>(Ljava/lang/String;I)V

    .line 135
    .line 136
    .line 137
    return-object p0

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
