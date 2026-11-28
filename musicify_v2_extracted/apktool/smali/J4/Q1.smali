.class public final synthetic LJ4/Q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p3, p0, LJ4/Q1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/Q1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ4/Q1;->c:Ljava/io/Serializable;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, v0, LJ4/Q1;->c:Ljava/io/Serializable;

    .line 6
    .line 7
    iget-object v4, v0, LJ4/Q1;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget v0, v0, LJ4/Q1;->a:I

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/b;->n0:I

    .line 15
    .line 16
    check-cast v4, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 17
    .line 18
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    sget-object v8, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->input:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 23
    .line 24
    move-object v7, v3

    .line 25
    check-cast v7, Ljava/lang/String;

    .line 26
    .line 27
    const/4 v9, 0x0

    .line 28
    const-string v6, "Search"

    .line 29
    .line 30
    const/4 v10, 0x0

    .line 31
    const-string v11, "keyboard"

    .line 32
    .line 33
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->J(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    check-cast v4, LJ4/R1$a;

    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move v0, v2

    .line 43
    :goto_0
    move-object v5, v3

    .line 44
    check-cast v5, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-ge v0, v6, :cond_3

    .line 51
    .line 52
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, LJ4/R1$b;

    .line 57
    .line 58
    iget-object v6, v5, LJ4/R1$b;->d:Landroid/os/Bundle;

    .line 59
    .line 60
    iget-object v7, v5, LJ4/R1$b;->e:LK4/i;

    .line 61
    .line 62
    const v8, 0x7fffffff

    .line 63
    .line 64
    .line 65
    iget-object v9, v4, LJ4/R1$a;->d:LJ4/R1;

    .line 66
    .line 67
    if-eqz v6, :cond_0

    .line 68
    .line 69
    :try_start_0
    iget-object v10, v9, LJ4/R1;->x:LJ4/b2;

    .line 70
    .line 71
    iget-object v10, v10, LJ4/G2;->f:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {v10}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    invoke-virtual {v6, v10}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 78
    .line 79
    .line 80
    const-string v10, "android.media.browse.extra.PAGE"

    .line 81
    .line 82
    const/4 v11, -0x1

    .line 83
    invoke-virtual {v6, v10, v11}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    const-string v12, "android.media.browse.extra.PAGE_SIZE"

    .line 88
    .line 89
    invoke-virtual {v6, v12, v11}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 90
    .line 91
    .line 92
    move-result v11
    :try_end_0
    .catch Landroid/os/BadParcelableException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    goto :goto_1

    .line 94
    :catch_0
    const/4 v0, 0x0

    .line 95
    invoke-virtual {v7, v0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_0
    move v10, v2

    .line 100
    move v11, v8

    .line 101
    :goto_1
    if-ltz v10, :cond_2

    .line 102
    .line 103
    if-ge v11, v1, :cond_1

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_1
    move/from16 v16, v11

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_2
    :goto_2
    move/from16 v16, v8

    .line 110
    .line 111
    :goto_3
    iget-object v8, v9, LJ4/R1;->x:LJ4/b2;

    .line 112
    .line 113
    iget-object v8, v8, LJ4/G2;->f:Landroid/content/Context;

    .line 114
    .line 115
    invoke-static {v8, v6}, LJ4/t;->h(Landroid/content/Context;Landroid/os/Bundle;)LJ4/A1$a;

    .line 116
    .line 117
    .line 118
    move-result-object v17

    .line 119
    iget-object v6, v5, LJ4/R1$b;->a:LJ4/q2$e;

    .line 120
    .line 121
    iget-object v8, v9, LJ4/R1;->x:LJ4/b2;

    .line 122
    .line 123
    invoke-virtual {v8, v6}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 124
    .line 125
    .line 126
    move-result-object v14

    .line 127
    iget-object v12, v8, LJ4/b2;->H:LJ4/A1$b$b;

    .line 128
    .line 129
    iget-object v13, v8, LJ4/b2;->G:LJ4/A1$b;

    .line 130
    .line 131
    iget-object v15, v5, LJ4/R1$b;->c:Ljava/lang/String;

    .line 132
    .line 133
    invoke-interface/range {v12 .. v17}, LJ4/A1$b$b;->l(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;ILJ4/A1$a;)LZf/q;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    move/from16 v11, v16

    .line 138
    .line 139
    new-instance v10, LJ4/a2;

    .line 140
    .line 141
    invoke-direct {v10, v8, v5, v6, v11}, LJ4/a2;-><init>(LJ4/b2;LZf/q;LJ4/q2$e;I)V

    .line 142
    .line 143
    .line 144
    new-instance v6, LJ4/U1;

    .line 145
    .line 146
    invoke-direct {v6, v8}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v5, v10, v6}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 150
    .line 151
    .line 152
    new-instance v6, LI3/v;

    .line 153
    .line 154
    const/4 v8, 0x2

    .line 155
    invoke-direct {v6, v9, v8}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 156
    .line 157
    .line 158
    invoke-static {v5, v6}, LC3/d0;->d0(LZf/q;LZf/g;)LZf/v;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    new-instance v6, LJ4/P1;

    .line 163
    .line 164
    invoke-direct {v6, v5, v2, v7}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    sget-object v7, LZf/h;->INSTANCE:LZf/h;

    .line 168
    .line 169
    invoke-virtual {v5, v6, v7}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 170
    .line 171
    .line 172
    add-int/2addr v0, v1

    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_3
    :goto_4
    return-void

    .line 176
    nop

    .line 177
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
