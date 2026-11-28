.class public final synthetic Lb9/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/p;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/p;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lb9/p;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    sget v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->f:I

    .line 3
    .line 4
    iget-object v1, p0, Lb9/p;->b:Lz0/t0;

    .line 5
    .line 6
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, p0, Lb9/p;->c:Lz0/t0;

    .line 13
    .line 14
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ljava/lang/String;

    .line 19
    .line 20
    iget-object p0, p0, Lb9/p;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->e:Lz0/C0;

    .line 23
    .line 24
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :cond_0
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    const v1, 0x7f1404e1

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const v2, 0x7f1404e0

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    new-instance v3, LBa/k0;

    .line 59
    .line 60
    invoke-direct {v3, v0}, LBa/k0;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1, v2, v3}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :cond_1
    new-instance v2, LZ8/a;

    .line 69
    .line 70
    sget-object v3, LZ8/a$c;->ICLOUD_PASSWORD:LZ8/a$c;

    .line 71
    .line 72
    invoke-direct {v2, v3}, LZ8/a;-><init>(LZ8/a$c;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v1}, LZ8/a;->a(Ljava/lang/String;)LZ8/a$b;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-nez v2, :cond_2

    .line 80
    .line 81
    const/4 v2, -0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    sget-object v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment$b;->a:[I

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    aget v2, v3, v2

    .line 90
    .line 91
    :goto_0
    const/4 v3, 0x0

    .line 92
    const v4, 0x7f1404e5

    .line 93
    .line 94
    .line 95
    packed-switch v2, :pswitch_data_0

    .line 96
    .line 97
    .line 98
    new-instance p0, Lai/n;

    .line 99
    .line 100
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p0

    .line 104
    :pswitch_0
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    goto :goto_1

    .line 109
    :pswitch_1
    const v2, 0x7f1404e3

    .line 110
    .line 111
    .line 112
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    goto :goto_1

    .line 117
    :pswitch_2
    const v2, 0x7f1404e4

    .line 118
    .line 119
    .line 120
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    goto :goto_1

    .line 125
    :pswitch_3
    const v2, 0x7f1404e2

    .line 126
    .line 127
    .line 128
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    goto :goto_1

    .line 133
    :pswitch_4
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    goto :goto_1

    .line 138
    :pswitch_5
    move-object v2, v3

    .line 139
    :goto_1
    if-eqz v2, :cond_3

    .line 140
    .line 141
    const v1, 0x7f1404e6

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    new-instance v3, LBa/k0;

    .line 157
    .line 158
    invoke-direct {v3, v0}, LBa/k0;-><init>(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v1, v2, v3}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    if-eqz v0, :cond_4

    .line 170
    .line 171
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

    .line 172
    .line 173
    :cond_4
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    if-nez v0, :cond_5

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 181
    .line 182
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->e:Lz0/C0;

    .line 183
    .line 184
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    const-string v2, "getViewLifecycleOwner(...)"

    .line 192
    .line 193
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    new-instance v2, Lb9/r;

    .line 201
    .line 202
    invoke-direct {v2, p0, v0, v3}, Lb9/r;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V

    .line 203
    .line 204
    .line 205
    const/4 p0, 0x3

    .line 206
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 207
    .line 208
    .line 209
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0

    .line 212
    nop

    .line 213
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
