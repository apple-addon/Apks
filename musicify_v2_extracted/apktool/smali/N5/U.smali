.class public final synthetic LN5/U;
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
    iput p1, p0, LN5/U;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/work/impl/WorkDatabase_Impl;)V
    .locals 0

    .line 2
    const/4 p1, 0x0

    iput p1, p0, LN5/U;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LN5/U;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->c()Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    sget-object p0, Lja/L0;->a:Lja/L0;

    .line 12
    .line 13
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    sget-object v1, Lja/L0;->i:LO2/e$a;

    .line 20
    .line 21
    invoke-virtual {p0, v1, v0}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v0, Lja/L0;->b:LUj/d;

    .line 26
    .line 27
    sget-object v1, LQj/u0$a;->a:LE5/c;

    .line 28
    .line 29
    invoke-static {}, Lja/L0;->f()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {p0, v0, v1, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const v0, 0x7f030018

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const-string v0, "getIntArray(...)"

    .line 60
    .line 61
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const v2, 0x7f030017

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Lcom/apple/android/music/utils/i1;->e:LSb/d3;

    .line 83
    .line 84
    invoke-virtual {v0, p0, v1}, LSb/d3;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Ljava/util/NavigableMap;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_2
    invoke-static {}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->b()Lw9/a;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_3
    new-instance p0, Ljk/y$a;

    .line 97
    .line 98
    invoke-direct {p0}, Ljk/y$a;-><init>()V

    .line 99
    .line 100
    .line 101
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 102
    .line 103
    const-wide/16 v1, 0x1e

    .line 104
    .line 105
    invoke-virtual {p0, v1, v2, v0}, Ljk/y$a;->b(JLjava/util/concurrent/TimeUnit;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1, v2, v0}, Ljk/y$a;->a(JLjava/util/concurrent/TimeUnit;)V

    .line 109
    .line 110
    .line 111
    const-wide/16 v1, 0xf

    .line 112
    .line 113
    invoke-virtual {p0, v1, v2, v0}, Ljk/y$a;->c(JLjava/util/concurrent/TimeUnit;)V

    .line 114
    .line 115
    .line 116
    new-instance v0, LI/k1;

    .line 117
    .line 118
    sget-object v1, Lja/c;->a:Lja/c;

    .line 119
    .line 120
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    sget-object v2, Lja/B;->o:LO2/e$a;

    .line 125
    .line 126
    const-string v3, "5"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v1}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-eqz v1, :cond_0

    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    goto :goto_0

    .line 145
    :cond_0
    const/4 v1, 0x5

    .line 146
    :goto_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 147
    .line 148
    invoke-direct {v0, v1, v2}, LI/k1;-><init>(ILjava/util/concurrent/TimeUnit;)V

    .line 149
    .line 150
    .line 151
    iput-object v0, p0, Ljk/y$a;->b:LI/k1;

    .line 152
    .line 153
    new-instance v0, Ljk/y;

    .line 154
    .line 155
    invoke-direct {v0, p0}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 156
    .line 157
    .line 158
    return-object v0

    .line 159
    :pswitch_4
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 160
    .line 161
    new-instance p0, Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 164
    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_5
    sget-object p0, Lb0/V;->a:Lz0/E1;

    .line 168
    .line 169
    const/4 p0, 0x0

    .line 170
    return-object p0

    .line 171
    :pswitch_6
    new-instance p0, LU5/l;

    .line 172
    .line 173
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    return-object p0

    .line 177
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
