.class public final synthetic LN5/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LN5/Y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LN5/Y;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LN5/Y;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lmc/H;

    .line 9
    .line 10
    iget-object p0, v0, Lmc/H;->b:Ljava/lang/String;

    .line 11
    .line 12
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 13
    .line 14
    iget-object v0, v0, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x6

    .line 18
    invoke-static {p0, v0, v1, v1, v2}, Lmc/O;->k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast v0, Lla/d;

    .line 25
    .line 26
    iget-object p0, v0, Lla/d;->a:LN5/B;

    .line 27
    .line 28
    invoke-virtual {p0}, LN5/B;->invoke()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_1
    check-cast v0, Ll0/b1;

    .line 35
    .line 36
    iget-object p0, v0, Ll0/b1;->Q:Ll0/m1;

    .line 37
    .line 38
    iget-object p0, p0, Ll0/m1;->a:Lk0/e;

    .line 39
    .line 40
    invoke-virtual {p0}, Lk0/e;->b()Lk0/b;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    iget-object p0, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :pswitch_2
    check-cast v0, Loi/a;

    .line 52
    .line 53
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_3
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :pswitch_4
    check-cast v0, Ljava/util/Map;

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v1, "saveEditProfile(): profile attributes rejected for "

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :pswitch_5
    check-cast v0, Loi/l;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->h(Loi/l;)Lkotlin/Unit;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :pswitch_6
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 93
    .line 94
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 95
    .line 96
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v4, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    const v2, 0x7f0a0a08

    .line 104
    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    const/16 v6, 0xa

    .line 108
    .line 109
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 110
    .line 111
    .line 112
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_7
    check-cast v0, LI/A0;

    .line 116
    .line 117
    invoke-virtual {v0}, LI/A0;->invoke()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_8
    check-cast v0, Landroid/graphics/Bitmap;

    .line 124
    .line 125
    return-object v0

    .line 126
    :pswitch_9
    check-cast v0, LN5/Z;

    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    sget p0, LP5/c;->f:I

    .line 132
    .line 133
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 134
    .line 135
    iget-object v1, v0, LN5/Z;->a:Landroid/content/Context;

    .line 136
    .line 137
    const/16 v2, 0x22

    .line 138
    .line 139
    if-lt p0, v2, :cond_0

    .line 140
    .line 141
    invoke-static {v1}, LP5/a;->a(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0}, Landroid/app/job/JobScheduler;->cancelAll()V

    .line 146
    .line 147
    .line 148
    :cond_0
    const-string p0, "jobscheduler"

    .line 149
    .line 150
    invoke-virtual {v1, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    check-cast p0, Landroid/app/job/JobScheduler;

    .line 155
    .line 156
    invoke-static {v1, p0}, LP5/c;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    if-eqz v1, :cond_1

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-nez v2, :cond_1

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_1

    .line 177
    .line 178
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    check-cast v2, Landroid/app/job/JobInfo;

    .line 183
    .line 184
    invoke-virtual {v2}, Landroid/app/job/JobInfo;->getId()I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-static {p0, v2}, LP5/c;->c(Landroid/app/job/JobScheduler;I)V

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_1
    iget-object p0, v0, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 193
    .line 194
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-interface {v1}, LU5/A;->n()I

    .line 199
    .line 200
    .line 201
    iget-object v1, v0, LN5/Z;->b:Landroidx/work/a;

    .line 202
    .line 203
    iget-object v0, v0, LN5/Z;->e:Ljava/util/List;

    .line 204
    .line 205
    invoke-static {v1, p0, v0}, LN5/u;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 206
    .line 207
    .line 208
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0

    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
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
