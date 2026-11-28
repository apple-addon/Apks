.class public Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/FloatingPlayBarView;->r(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/model/ItemModel;

.field public final synthetic b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->a:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->a(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageButton;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const p1, 0x7f0801d9

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const p1, 0x7f0801da

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->b(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Lcom/bumptech/glide/request/target/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$a;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 40
    .line 41
    invoke-static {v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageView;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$a;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;Landroid/widget/ImageView;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Lcom/bumptech/glide/request/target/c;)Lcom/bumptech/glide/request/target/c;

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->a:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 52
    .line 53
    const/16 v0, 0x96

    .line 54
    .line 55
    if-nez p1, :cond_2

    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const v1, 0x7f08008a

    .line 68
    .line 69
    .line 70
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1, v1}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 87
    .line 88
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->b(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Lcom/bumptech/glide/request/target/c;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->h(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/TextView;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const v0, 0x7f13019f

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_2
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 111
    .line 112
    invoke-static {v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->h(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/TextView;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-nez v1, :cond_3

    .line 129
    .line 130
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 131
    .line 132
    invoke-static {v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->h(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/TextView;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->a:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 140
    .line 141
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_4

    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/content/Context;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->a:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 158
    .line 159
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {p1, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$b;

    .line 174
    .line 175
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$b;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v0}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 183
    .line 184
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageView;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {p1, v0}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->a:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 193
    .line 194
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 199
    .line 200
    invoke-static {v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/content/Context;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    const-class v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 209
    .line 210
    invoke-virtual {v1, v2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v1}, LI2/g;->K0()LI2/c;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    sget-object v1, LO2/c;->e:LO2/c;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v0, p1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;

    .line 233
    .line 234
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, v0}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 242
    .line 243
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageView;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {p1, v0}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 248
    .line 249
    .line 250
    return-void
.end method
