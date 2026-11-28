.class public final synthetic Lb0/Q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb0/Q1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/Q1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb0/Q1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lb0/Q1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lb0/Q1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb0/Q1;->d:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;

    .line 9
    .line 10
    check-cast p1, Lo5/a;

    .line 11
    .line 12
    iget-object v1, p0, Lb0/Q1;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Ljava/lang/String;

    .line 15
    .line 16
    iget-object p0, p0, Lb0/Q1;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Landroidx/room/z;

    .line 19
    .line 20
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->m(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lo5/a;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 26
    .line 27
    iget-object v0, p0, Lb0/Q1;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->updateEmojiKeySelected(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lb0/Q1;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lq8/u3;

    .line 44
    .line 45
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 46
    .line 47
    const-string v0, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 48
    .line 49
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast p1, Landroid/view/ViewGroup;

    .line 53
    .line 54
    iget-object p0, p0, Lb0/Q1;->d:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p0, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_1
    check-cast p1, Lb0/h1;

    .line 65
    .line 66
    iget-object v0, p0, Lb0/Q1;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lz1/c$d;

    .line 69
    .line 70
    iget-object v1, v0, Lz1/c$d;->a:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v2, v1

    .line 73
    check-cast v2, Lz1/o;

    .line 74
    .line 75
    invoke-virtual {v2}, Lz1/o;->b()Lz1/S;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const/4 v3, 0x0

    .line 80
    if-eqz v2, :cond_0

    .line 81
    .line 82
    iget-object v2, v2, Lz1/S;->a:Lz1/L;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    move-object v2, v3

    .line 86
    :goto_0
    iget-object v4, p0, Lb0/Q1;->d:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v4, Lb0/W0;

    .line 89
    .line 90
    iget-object v4, v4, Lb0/W0;->b:Lz0/A0;

    .line 91
    .line 92
    invoke-virtual {v4}, Lz0/q1;->p()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    const/4 v6, 0x1

    .line 97
    and-int/2addr v5, v6

    .line 98
    if-eqz v5, :cond_1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    const/4 v6, 0x0

    .line 102
    :goto_1
    if-eqz v6, :cond_2

    .line 103
    .line 104
    move-object v5, v1

    .line 105
    check-cast v5, Lz1/o;

    .line 106
    .line 107
    invoke-virtual {v5}, Lz1/o;->b()Lz1/S;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    if-eqz v5, :cond_2

    .line 112
    .line 113
    iget-object v5, v5, Lz1/S;->b:Lz1/L;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_2
    move-object v5, v3

    .line 117
    :goto_2
    iget-object p0, p0, Lb0/Q1;->b:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p0, Lb0/T1;

    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    if-eqz v2, :cond_3

    .line 125
    .line 126
    invoke-virtual {v2, v5}, Lz1/L;->c(Lz1/L;)Lz1/L;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    :cond_3
    invoke-virtual {v4}, Lz0/q1;->p()I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    and-int/lit8 p0, p0, 0x2

    .line 135
    .line 136
    if-eqz p0, :cond_4

    .line 137
    .line 138
    move-object p0, v1

    .line 139
    check-cast p0, Lz1/o;

    .line 140
    .line 141
    invoke-virtual {p0}, Lz1/o;->b()Lz1/S;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    if-eqz p0, :cond_4

    .line 146
    .line 147
    iget-object p0, p0, Lz1/S;->c:Lz1/L;

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_4
    move-object p0, v3

    .line 151
    :goto_3
    if-eqz v5, :cond_5

    .line 152
    .line 153
    invoke-virtual {v5, p0}, Lz1/L;->c(Lz1/L;)Lz1/L;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    :cond_5
    invoke-virtual {v4}, Lz0/q1;->p()I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    and-int/lit8 v2, v2, 0x4

    .line 162
    .line 163
    if-eqz v2, :cond_6

    .line 164
    .line 165
    check-cast v1, Lz1/o;

    .line 166
    .line 167
    invoke-virtual {v1}, Lz1/o;->b()Lz1/S;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-eqz v1, :cond_6

    .line 172
    .line 173
    iget-object v3, v1, Lz1/S;->d:Lz1/L;

    .line 174
    .line 175
    :cond_6
    if-eqz p0, :cond_7

    .line 176
    .line 177
    invoke-virtual {p0, v3}, Lz1/L;->c(Lz1/L;)Lz1/L;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    new-instance p0, Lkotlin/jvm/internal/B;

    .line 185
    .line 186
    invoke-direct {p0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 187
    .line 188
    .line 189
    new-instance v1, Lb0/g1;

    .line 190
    .line 191
    const/4 v2, 0x0

    .line 192
    invoke-direct {v1, p0, v0, v3, v2}, Lb0/g1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 193
    .line 194
    .line 195
    iget-object p0, p1, Lb0/h1;->a:Lz1/c;

    .line 196
    .line 197
    invoke-virtual {p0, v1}, Lz1/c;->c(Loi/l;)Lz1/c;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    iput-object p0, p1, Lb0/h1;->b:Lz1/c;

    .line 202
    .line 203
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object p0

    .line 206
    nop

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
