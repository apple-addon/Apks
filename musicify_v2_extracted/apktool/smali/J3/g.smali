.class public final synthetic LJ3/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements Landroidx/car/app/utils/RemoteUtils$a;
.implements Landroidx/fragment/app/M;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ3/b$a;Lz3/D;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput p1, p0, LJ3/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJ3/g;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LJ3/g;->a:I

    iput-object p1, p0, LJ3/g;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {}, Landroidx/car/app/utils/j;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroidx/car/app/utils/j;->a()V

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    throw p0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 4
    .line 5
    iget-object p0, p0, LJ3/g;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-wide/32 v1, 0x5f5e100

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 33
    .line 34
    invoke-direct {v2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 35
    .line 36
    .line 37
    const v3, 0x7f1407a6

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p0, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v1, 0x7f1407a5

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 71
    .line 72
    .line 73
    :cond_0
    return-void
.end method

.method public b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p0, p0, LJ3/g;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Loi/p;

    .line 4
    .line 5
    const-string v0, "p0"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public f(LJ4/e1;)V
    .locals 14

    .line 1
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    iget-object v0, p1, LJ4/e1;->y:Lz3/F$a;

    .line 10
    .line 11
    iget-object p0, p0, LJ3/g;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lz3/F$a;

    .line 14
    .line 15
    invoke-static {v0, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_1
    iput-object p0, p1, LJ4/e1;->y:Lz3/F$a;

    .line 24
    .line 25
    iget-object v0, p1, LJ4/e1;->z:Lz3/F$a;

    .line 26
    .line 27
    iget-object v1, p1, LJ4/e1;->x:Lz3/F$a;

    .line 28
    .line 29
    invoke-virtual {p1, v1, p0}, LJ4/e1;->e(Lz3/F$a;Lz3/F$a;)Lz3/F$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iput-object p0, p1, LJ4/e1;->z:Lz3/F$a;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lz3/F$a;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    const/4 v0, 0x0

    .line 40
    const/4 v1, 0x1

    .line 41
    if-nez p0, :cond_2

    .line 42
    .line 43
    iget-object p0, p1, LJ4/e1;->u:LUf/l0;

    .line 44
    .line 45
    iget-object v2, p1, LJ4/e1;->v:LUf/l0;

    .line 46
    .line 47
    iget-object v3, p1, LJ4/e1;->t:LUf/E;

    .line 48
    .line 49
    iget-object v4, p1, LJ4/e1;->s:LUf/E;

    .line 50
    .line 51
    iget-object v5, p1, LJ4/e1;->w:LJ4/s4;

    .line 52
    .line 53
    iget-object v6, p1, LJ4/e1;->z:Lz3/F$a;

    .line 54
    .line 55
    iget-object v7, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-static {v3, v4, v5, v6, v7}, LJ4/e1;->L0(Ljava/util/List;Ljava/util/List;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    iput-object v8, p1, LJ4/e1;->u:LUf/l0;

    .line 62
    .line 63
    iget-object v9, p1, LJ4/e1;->s:LUf/E;

    .line 64
    .line 65
    iget-object v10, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 66
    .line 67
    iget-object v11, p1, LJ4/e1;->w:LJ4/s4;

    .line 68
    .line 69
    iget-object v12, p1, LJ4/e1;->z:Lz3/F$a;

    .line 70
    .line 71
    invoke-virtual {p1}, LJ4/e1;->x0()I

    .line 72
    .line 73
    .line 74
    move-result v13

    .line 75
    invoke-static/range {v8 .. v13}, LJ4/e1;->K0(LUf/l0;Ljava/util/List;Landroid/os/Bundle;LJ4/s4;Lz3/F$a;I)LUf/l0;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    iput-object v3, p1, LJ4/e1;->v:LUf/l0;

    .line 80
    .line 81
    iget-object v3, p1, LJ4/e1;->u:LUf/l0;

    .line 82
    .line 83
    invoke-virtual {v3, p0}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    xor-int/2addr p0, v1

    .line 88
    iget-object v3, p1, LJ4/e1;->v:LUf/l0;

    .line 89
    .line 90
    invoke-virtual {v3, v2}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    xor-int/2addr v2, v1

    .line 95
    new-instance v3, LJ4/L;

    .line 96
    .line 97
    invoke-direct {v3, p1}, LJ4/L;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object v4, p1, LJ4/e1;->i:LC3/w;

    .line 101
    .line 102
    const/16 v5, 0xd

    .line 103
    .line 104
    invoke-virtual {v4, v5, v3}, LC3/w;->f(ILC3/w$a;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    move p0, v0

    .line 109
    move v2, p0

    .line 110
    :goto_0
    if-eqz v2, :cond_4

    .line 111
    .line 112
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    iget-object v4, v2, LJ4/B;->e:Landroid/os/Handler;

    .line 124
    .line 125
    invoke-virtual {v4}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-ne v3, v4, :cond_3

    .line 130
    .line 131
    move v3, v1

    .line 132
    goto :goto_1

    .line 133
    :cond_3
    move v3, v0

    .line 134
    :goto_1
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 135
    .line 136
    .line 137
    iget-object v2, v2, LJ4/B;->d:LJ4/B$a;

    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    :cond_4
    if-eqz p0, :cond_6

    .line 143
    .line 144
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object v2, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 156
    .line 157
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    if-ne p1, v2, :cond_5

    .line 162
    .line 163
    move v0, v1

    .line 164
    :cond_5
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 165
    .line 166
    .line 167
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 168
    .line 169
    invoke-interface {p0}, LJ4/B$a;->j()V

    .line 170
    .line 171
    .line 172
    :cond_6
    :goto_2
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ3/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz3/F$c;

    .line 7
    .line 8
    iget-object p0, p0, LJ3/g;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/m4;->m:Lz3/y;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaylistMetadataChanged(Lz3/y;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast p1, LJ3/b;

    .line 19
    .line 20
    iget-object p0, p0, LJ3/g;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lz3/D;

    .line 23
    .line 24
    invoke-interface {p1, p0}, LJ3/b;->onPlayerError(Lz3/D;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
