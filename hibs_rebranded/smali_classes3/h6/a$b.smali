.class public Lh6/a$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public final synthetic c:Lh6/a;


# direct methods
.method public constructor <init>(Lh6/a;Ljava/util/List;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lh6/a$b;->b:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0620

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :pswitch_0
    iget-object p1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x5

    .line 22
    if-le p1, v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 25
    .line 26
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 33
    .line 34
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 45
    .line 46
    iget v1, p0, Lh6/a$b;->b:I

    .line 47
    .line 48
    invoke-interface {p1, v0, v1}, Lh6/a$a;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :pswitch_1
    iget-object p1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const/4 v0, 0x4

    .line 60
    if-le p1, v0, :cond_1

    .line 61
    .line 62
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 63
    .line 64
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 71
    .line 72
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object v1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 83
    .line 84
    iget v1, p0, Lh6/a$b;->b:I

    .line 85
    .line 86
    invoke-interface {p1, v0, v1}, Lh6/a$a;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_0

    .line 90
    .line 91
    :pswitch_2
    iget-object p1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    const/4 v0, 0x3

    .line 98
    if-le p1, v0, :cond_1

    .line 99
    .line 100
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 101
    .line 102
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-eqz p1, :cond_1

    .line 107
    .line 108
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 109
    .line 110
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iget-object v1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 121
    .line 122
    iget v1, p0, Lh6/a$b;->b:I

    .line 123
    .line 124
    invoke-interface {p1, v0, v1}, Lh6/a$a;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_0

    .line 128
    .line 129
    :pswitch_3
    iget-object p1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    const/4 v0, 0x2

    .line 136
    if-le p1, v0, :cond_1

    .line 137
    .line 138
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 139
    .line 140
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-eqz p1, :cond_1

    .line 145
    .line 146
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 147
    .line 148
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iget-object v1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 153
    .line 154
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 159
    .line 160
    iget v1, p0, Lh6/a$b;->b:I

    .line 161
    .line 162
    invoke-interface {p1, v0, v1}, Lh6/a$a;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :pswitch_4
    iget-object p1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 167
    .line 168
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    const/4 v0, 0x1

    .line 173
    if-le p1, v0, :cond_1

    .line 174
    .line 175
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 176
    .line 177
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    if-eqz p1, :cond_1

    .line 182
    .line 183
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 184
    .line 185
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iget-object v1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 190
    .line 191
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 196
    .line 197
    iget v1, p0, Lh6/a$b;->b:I

    .line 198
    .line 199
    invoke-interface {p1, v0, v1}, Lh6/a$a;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 200
    .line 201
    .line 202
    goto :goto_0

    .line 203
    :pswitch_5
    iget-object p1, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 204
    .line 205
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-lez p1, :cond_1

    .line 210
    .line 211
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 212
    .line 213
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    if-eqz p1, :cond_1

    .line 218
    .line 219
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 220
    .line 221
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    iget-object v0, p0, Lh6/a$b;->a:Ljava/util/List;

    .line 226
    .line 227
    const/4 v1, 0x0

    .line 228
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 233
    .line 234
    iget v1, p0, Lh6/a$b;->b:I

    .line 235
    .line 236
    invoke-interface {p1, v0, v1}, Lh6/a$a;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 237
    .line 238
    .line 239
    goto :goto_0

    .line 240
    :cond_0
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 241
    .line 242
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    if-eqz p1, :cond_1

    .line 247
    .line 248
    iget-object p1, p0, Lh6/a$b;->c:Lh6/a;

    .line 249
    .line 250
    invoke-static {p1}, Lh6/a;->a(Lh6/a;)Lh6/a$a;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    iget-object v0, p0, Lh6/a$b;->c:Lh6/a;

    .line 255
    .line 256
    invoke-static {v0}, Lh6/a;->b(Lh6/a;)Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    iget v1, p0, Lh6/a$b;->b:I

    .line 261
    .line 262
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 267
    .line 268
    invoke-interface {p1, v0}, Lh6/a$a;->a(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 269
    .line 270
    .line 271
    :cond_1
    :goto_0
    return-void

    .line 272
    nop

    .line 273
    :pswitch_data_0
    .packed-switch 0x7f0a0608
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
