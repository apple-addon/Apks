.class public final LM9/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static a:LM9/i;


# direct methods
.method public static a()LM9/i;
    .locals 1

    .line 1
    sget-object v0, LM9/i;->a:LM9/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LM9/i;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LM9/i;->a:LM9/i;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LM9/i;->a:LM9/i;

    .line 13
    .line 14
    return-object v0
.end method

.method public static b(Landroid/content/Context;Landroidx/fragment/app/o;Landroid/os/Bundle;LM9/q;)V
    .locals 8

    .line 1
    invoke-static {p0}, LD1/v;->j(Landroid/content/Context;)Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    move-object v0, v1

    .line 9
    :cond_0
    if-nez v0, :cond_1

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    iget-boolean v2, p3, LM9/q;->a:Z

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_2
    invoke-static {p0}, LD1/v;->j(Landroid/content/Context;)Lcom/apple/android/music/common/activity/BaseActivity;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-nez p0, :cond_3

    .line 34
    .line 35
    move-object p0, v1

    .line 36
    :cond_3
    if-nez p0, :cond_4

    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_4
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_5

    .line 45
    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :cond_5
    invoke-virtual {p1, p2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    const-string v2, "startEnterTransition"

    .line 52
    .line 53
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const-string v3, "startExitTransition"

    .line 58
    .line 59
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const-string v4, "finishEnterTransition"

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-virtual {p2, v4, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    const-string v6, "finishExitTransition"

    .line 71
    .line 72
    invoke-virtual {p2, v6, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez v2, :cond_6

    .line 77
    .line 78
    const v2, 0x7f01000c

    .line 79
    .line 80
    .line 81
    :cond_6
    const v5, 0x7f01000e

    .line 82
    .line 83
    .line 84
    if-nez v3, :cond_7

    .line 85
    .line 86
    move v3, v5

    .line 87
    :cond_7
    if-nez v4, :cond_8

    .line 88
    .line 89
    move v4, v5

    .line 90
    :cond_8
    if-nez p2, :cond_9

    .line 91
    .line 92
    const p2, 0x7f01000d

    .line 93
    .line 94
    .line 95
    :cond_9
    new-instance v5, Landroidx/fragment/app/a;

    .line 96
    .line 97
    invoke-direct {v5, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 98
    .line 99
    .line 100
    iget-boolean p3, p3, LM9/q;->a:Z

    .line 101
    .line 102
    const v6, 0x7f0a02fe

    .line 103
    .line 104
    .line 105
    if-eqz p3, :cond_b

    .line 106
    .line 107
    new-instance p3, Landroidx/fragment/app/a;

    .line 108
    .line 109
    invoke-direct {p3, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    iget-object p0, p0, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-eqz v7, :cond_a

    .line 131
    .line 132
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    check-cast v7, Landroidx/fragment/app/o;

    .line 137
    .line 138
    invoke-virtual {p3, v7}, Landroidx/fragment/app/a;->m(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Landroidx/fragment/app/G;->T()V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_a
    :try_start_0
    invoke-virtual {p3}, Landroidx/fragment/app/a;->j()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_b
    invoke-virtual {v0, v6}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-eqz p0, :cond_c

    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isRemoving()Z

    .line 156
    .line 157
    .line 158
    move-result p3

    .line 159
    if-nez p3, :cond_c

    .line 160
    .line 161
    iput v2, v5, Landroidx/fragment/app/S;->b:I

    .line 162
    .line 163
    iput v3, v5, Landroidx/fragment/app/S;->c:I

    .line 164
    .line 165
    iput v4, v5, Landroidx/fragment/app/S;->d:I

    .line 166
    .line 167
    iput p2, v5, Landroidx/fragment/app/S;->e:I

    .line 168
    .line 169
    invoke-virtual {v5, p0}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 170
    .line 171
    .line 172
    :catch_0
    :cond_c
    :goto_1
    iput v2, v5, Landroidx/fragment/app/S;->b:I

    .line 173
    .line 174
    iput v3, v5, Landroidx/fragment/app/S;->c:I

    .line 175
    .line 176
    iput v4, v5, Landroidx/fragment/app/S;->d:I

    .line 177
    .line 178
    iput p2, v5, Landroidx/fragment/app/S;->e:I

    .line 179
    .line 180
    const/4 p0, 0x1

    .line 181
    invoke-virtual {v5, v6, p1, v1, p0}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v5, v1}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5, p1}, Landroidx/fragment/app/a;->o(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 188
    .line 189
    .line 190
    :try_start_1
    invoke-virtual {v5, p0}, Landroidx/fragment/app/a;->h(Z)I
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 191
    .line 192
    .line 193
    :catch_1
    :goto_2
    return-void
.end method
