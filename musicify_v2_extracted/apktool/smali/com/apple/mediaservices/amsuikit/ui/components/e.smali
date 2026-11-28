.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/e;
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
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->d:Ljava/lang/Object;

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
    .locals 12

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LN/g;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Le0/c;

    .line 11
    .line 12
    iget-object v0, v0, Le0/c;->a:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    move v3, v2

    .line 23
    :goto_0
    if-ge v3, v1, :cond_a

    .line 24
    .line 25
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Le0/b;

    .line 30
    .line 31
    instance-of v5, v4, Le0/d;

    .line 32
    .line 33
    const/4 v6, 0x1

    .line 34
    const/4 v7, 0x6

    .line 35
    const/4 v8, 0x0

    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    new-instance v5, LS/O;

    .line 39
    .line 40
    move-object v9, v4

    .line 41
    check-cast v9, Le0/d;

    .line 42
    .line 43
    const/4 v10, 0x1

    .line 44
    invoke-direct {v5, v9, v10}, LS/O;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    check-cast v4, Le0/d;

    .line 48
    .line 49
    iget v4, v4, Le0/d;->c:I

    .line 50
    .line 51
    if-nez v4, :cond_0

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_0
    new-instance v4, Lg0/o$a;

    .line 55
    .line 56
    invoke-direct {v4, v9}, Lg0/o$a;-><init>(Le0/d;)V

    .line 57
    .line 58
    .line 59
    new-instance v8, LH0/h;

    .line 60
    .line 61
    const v10, -0x731428a5

    .line 62
    .line 63
    .line 64
    invoke-direct {v8, v10, v4, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 65
    .line 66
    .line 67
    :goto_1
    new-instance v4, Lb9/d;

    .line 68
    .line 69
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->d:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v6, Le0/g;

    .line 72
    .line 73
    const/4 v10, 0x2

    .line 74
    invoke-direct {v4, v9, v10, v6}, Lb9/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p1, v5, v8, v4, v7}, LN/g;->b(LN/g;Loi/p;LH0/h;Loi/a;I)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_3

    .line 81
    .line 82
    :cond_1
    instance-of v5, v4, Le0/h;

    .line 83
    .line 84
    if-eqz v5, :cond_8

    .line 85
    .line 86
    check-cast v4, Le0/h;

    .line 87
    .line 88
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->c:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v5, Landroid/content/Context;

    .line 91
    .line 92
    if-nez v5, :cond_2

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_2
    iget v9, v4, Le0/h;->c:I

    .line 96
    .line 97
    iget-object v4, v4, Le0/h;->b:Landroid/view/textclassifier/TextClassification;

    .line 98
    .line 99
    if-gez v9, :cond_4

    .line 100
    .line 101
    new-instance v9, Lcom/apple/android/music/settings2/fragment/a;

    .line 102
    .line 103
    invoke-direct {v9, v4}, Lcom/apple/android/music/settings2/fragment/a;-><init>(Landroid/view/textclassifier/TextClassification;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4}, Landroid/view/textclassifier/TextClassification;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    if-eqz v10, :cond_3

    .line 111
    .line 112
    new-instance v8, Lg0/A;

    .line 113
    .line 114
    invoke-direct {v8, v10}, Lg0/A;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 115
    .line 116
    .line 117
    new-instance v10, LH0/h;

    .line 118
    .line 119
    const v11, -0x42f30a7b

    .line 120
    .line 121
    .line 122
    invoke-direct {v10, v11, v8, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 123
    .line 124
    .line 125
    move-object v8, v10

    .line 126
    :cond_3
    new-instance v6, Lg0/y;

    .line 127
    .line 128
    const/4 v10, 0x0

    .line 129
    invoke-direct {v6, v5, v10, v4}, Lg0/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-static {p1, v9, v8, v6, v7}, LN/g;->b(LN/g;Loi/p;LH0/h;Loi/a;I)V

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    invoke-virtual {v4}, Landroid/view/textclassifier/TextClassification;->getActions()Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    check-cast v4, Landroid/app/RemoteAction;

    .line 145
    .line 146
    if-nez v9, :cond_5

    .line 147
    .line 148
    move v5, v6

    .line 149
    goto :goto_2

    .line 150
    :cond_5
    move v5, v2

    .line 151
    :goto_2
    new-instance v9, LF7/s;

    .line 152
    .line 153
    const/4 v10, 0x2

    .line 154
    invoke-direct {v9, v4, v10}, LF7/s;-><init>(Ljava/lang/Object;I)V

    .line 155
    .line 156
    .line 157
    if-nez v5, :cond_6

    .line 158
    .line 159
    invoke-virtual {v4}, Landroid/app/RemoteAction;->shouldShowIcon()Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_7

    .line 164
    .line 165
    :cond_6
    new-instance v5, LSb/f2;

    .line 166
    .line 167
    const/4 v8, 0x1

    .line 168
    invoke-direct {v5, v4, v8}, LSb/f2;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    new-instance v8, LH0/h;

    .line 172
    .line 173
    const v10, -0x4b2bf918

    .line 174
    .line 175
    .line 176
    invoke-direct {v8, v10, v5, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 177
    .line 178
    .line 179
    :cond_7
    new-instance v5, LO4/B;

    .line 180
    .line 181
    const/16 v6, 0xb

    .line 182
    .line 183
    invoke-direct {v5, v4, v6}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 184
    .line 185
    .line 186
    invoke-static {p1, v9, v8, v5, v7}, LN/g;->b(LN/g;Loi/p;LH0/h;Loi/a;I)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_8
    instance-of v4, v4, Le0/f;

    .line 191
    .line 192
    if-eqz v4, :cond_9

    .line 193
    .line 194
    sget-object v4, LN/c;->b:LH0/h;

    .line 195
    .line 196
    iget-object v5, p1, LN/g;->a:LM0/q;

    .line 197
    .line 198
    invoke-virtual {v5, v4}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    :cond_9
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    return-object p0

    .line 208
    :pswitch_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->d:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 211
    .line 212
    check-cast p1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 213
    .line 214
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->c:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v1, Loi/l;

    .line 217
    .line 218
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/e;->b:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast p0, Ljava/util/List;

    .line 221
    .line 222
    invoke-static {p0, v1, v0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->b(Ljava/util/List;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
