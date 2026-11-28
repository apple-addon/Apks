.class public final synthetic LRb/k;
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
    iput p1, p0, LRb/k;->a:I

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
    iget p0, p0, LRb/k;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    int-to-float p0, p0

    .line 8
    new-instance v0, LO1/f;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :pswitch_0
    sget-object p0, Lbc/i;->a:Lbc/a;

    .line 15
    .line 16
    iget-wide v0, p0, Lbc/a;->z:J

    .line 17
    .line 18
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    iget-wide v0, p0, Lbc/a;->A:J

    .line 23
    .line 24
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    iget-wide v0, p0, Lbc/a;->B:J

    .line 29
    .line 30
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    iget-wide v0, p0, Lbc/a;->D:J

    .line 35
    .line 36
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    iget-wide v0, p0, Lbc/a;->F:J

    .line 41
    .line 42
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    iget-wide v0, p0, Lbc/a;->x:J

    .line 47
    .line 48
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    iget-wide v0, p0, Lbc/a;->C:J

    .line 53
    .line 54
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    iget-wide v0, p0, Lbc/a;->y:J

    .line 59
    .line 60
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    iget-wide v0, p0, Lbc/a;->J:J

    .line 65
    .line 66
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 67
    .line 68
    .line 69
    move-result v11

    .line 70
    iget-wide v0, p0, Lbc/a;->G:J

    .line 71
    .line 72
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    iget-wide v0, p0, Lbc/a;->H:J

    .line 77
    .line 78
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 79
    .line 80
    .line 81
    move-result v13

    .line 82
    new-instance v2, Lm7/d;

    .line 83
    .line 84
    invoke-direct/range {v2 .. v13}, Lm7/d;-><init>(IIIIIIIIIII)V

    .line 85
    .line 86
    .line 87
    return-object v2

    .line 88
    :pswitch_1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;->j()Lkotlin/Unit;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :pswitch_2
    const-string p0, ""

    .line 94
    .line 95
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :pswitch_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->a()Lkotlin/Unit;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :pswitch_6
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->o()Lkotlin/Unit;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0

    .line 116
    :pswitch_7
    new-instance p0, LRb/h;

    .line 117
    .line 118
    const/4 v0, 0x0

    .line 119
    invoke-direct {p0, v0}, LRb/h;-><init>(I)V

    .line 120
    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
