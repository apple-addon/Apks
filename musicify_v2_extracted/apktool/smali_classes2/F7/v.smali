.class public final synthetic LF7/v;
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
    iput p2, p0, LF7/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/v;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget-object v0, p0, LF7/v;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LF7/v;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lz0/q;

    .line 9
    .line 10
    invoke-virtual {v0}, Lz0/q;->V()LN0/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Lq0/j;

    .line 16
    .line 17
    iget-object p0, v0, Lq0/j;->i:Lz0/C0;

    .line 18
    .line 19
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_4

    .line 24
    .line 25
    iget-object p0, v0, Lq0/j;->g:Lz0/z0;

    .line 26
    .line 27
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iget-object v2, v0, Lq0/j;->e:Lz0/C0;

    .line 36
    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0}, Lq0/j;->b()Lq0/J;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0, v1}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    cmpg-float v3, v2, p0

    .line 52
    .line 53
    if-nez v3, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    if-gez v3, :cond_2

    .line 64
    .line 65
    const/4 v2, 0x1

    .line 66
    invoke-interface {v0, p0, v2}, Lq0/J;->a(FZ)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-nez p0, :cond_4

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const/4 v2, 0x0

    .line 74
    invoke-interface {v0, p0, v2}, Lq0/J;->a(FZ)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-nez p0, :cond_4

    .line 79
    .line 80
    :goto_0
    move-object p0, v1

    .line 81
    goto :goto_1

    .line 82
    :cond_3
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :cond_4
    :goto_1
    return-object p0

    .line 87
    :pswitch_1
    check-cast v0, Lm0/q;

    .line 88
    .line 89
    invoke-virtual {v0}, Lm0/q;->d()V

    .line 90
    .line 91
    .line 92
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_2
    check-cast v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 96
    .line 97
    invoke-static {v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getHandle$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    const-string v0, "reload(): failed resolving handle="

    .line 102
    .line 103
    const-string v1, " to a profileId"

    .line 104
    .line 105
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :pswitch_3
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 111
    .line 112
    check-cast v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 113
    .line 114
    new-instance p0, Lcom/apple/android/music/library2/m;

    .line 115
    .line 116
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const-string v2, "requireContext(...)"

    .line 121
    .line 122
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    const-string v3, "getViewLifecycleOwner(...)"

    .line 130
    .line 131
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-direct {p0, v1, v2, v0}, Lcom/apple/android/music/library2/m;-><init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 139
    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_4
    check-cast v0, LW/r0;

    .line 143
    .line 144
    iget-object p0, v0, LW/r0;->M:LW/o0;

    .line 145
    .line 146
    invoke-interface {p0}, LW/o0;->e()I

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    iget-object v0, v0, LW/r0;->M:LW/o0;

    .line 151
    .line 152
    invoke-interface {v0}, LW/o0;->a()I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    sub-int/2addr p0, v0

    .line 157
    int-to-float p0, p0

    .line 158
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :pswitch_5
    check-cast v0, LO4/E;

    .line 164
    .line 165
    iget-object p0, v0, LO4/E;->n:Ljava/lang/String;

    .line 166
    .line 167
    if-eqz p0, :cond_5

    .line 168
    .line 169
    new-instance v0, LGj/n;

    .line 170
    .line 171
    invoke-direct {v0, p0}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_5
    const/4 v0, 0x0

    .line 176
    :goto_2
    return-object v0

    .line 177
    :pswitch_6
    check-cast v0, LF7/x;

    .line 178
    .line 179
    :cond_6
    iget-object p0, v0, LF7/x;->h:LQj/y0;

    .line 180
    .line 181
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    move-object v2, v1

    .line 186
    check-cast v2, LB7/i;

    .line 187
    .line 188
    const/4 v7, 0x0

    .line 189
    const/4 v8, 0x0

    .line 190
    const/4 v3, 0x0

    .line 191
    const/4 v4, 0x0

    .line 192
    const/4 v5, 0x0

    .line 193
    const/4 v6, 0x0

    .line 194
    const/16 v9, 0x1f

    .line 195
    .line 196
    invoke-static/range {v2 .. v9}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {p0, v1, v2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    if-eqz p0, :cond_6

    .line 205
    .line 206
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    .line 208
    return-object p0

    .line 209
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
