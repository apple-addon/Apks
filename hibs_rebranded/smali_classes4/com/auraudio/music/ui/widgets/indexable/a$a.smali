.class public Lcom/auraudio/music/ui/widgets/indexable/a$a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/indexable/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/indexable/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/indexable/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 9

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->c(Lcom/auraudio/music/ui/widgets/indexable/a;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v0, 0x1

    .line 11
    const-wide/16 v1, 0xa

    .line 12
    .line 13
    const-wide v3, 0x3fc999999999999aL    # 0.2

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const/4 v5, 0x2

    .line 19
    if-eq p1, v0, :cond_6

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v5, :cond_5

    .line 23
    .line 24
    if-eq p1, v0, :cond_0

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->d(Lcom/auraudio/music/ui/widgets/indexable/a;)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    float-to-double v5, v0

    .line 35
    mul-double v5, v5, v3

    .line 36
    .line 37
    invoke-static {p1, v5, v6}, Lcom/auraudio/music/ui/widgets/indexable/a;->g(Lcom/auraudio/music/ui/widgets/indexable/a;D)F

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->d(Lcom/auraudio/music/ui/widgets/indexable/a;)F

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    float-to-double v3, p1

    .line 47
    const-wide v5, 0x3fb999999999999aL    # 0.1

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    cmpg-double p1, v3, v5

    .line 53
    .line 54
    if-gez p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->e(Lcom/auraudio/music/ui/widgets/indexable/a;F)F

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->h(Lcom/auraudio/music/ui/widgets/indexable/a;I)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->i(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/ListView;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->i(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/ListView;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 83
    .line 84
    .line 85
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->j(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/GridView;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_3

    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->j(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/GridView;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->k(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroidx/recyclerview/widget/RecyclerView;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_4

    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 111
    .line 112
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->k(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroidx/recyclerview/widget/RecyclerView;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 117
    .line 118
    .line 119
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 120
    .line 121
    invoke-static {p1, v1, v2}, Lcom/auraudio/music/ui/widgets/indexable/a;->b(Lcom/auraudio/music/ui/widgets/indexable/a;J)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 126
    .line 127
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->h(Lcom/auraudio/music/ui/widgets/indexable/a;I)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 132
    .line 133
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->d(Lcom/auraudio/music/ui/widgets/indexable/a;)F

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    const/high16 v6, 0x3f800000    # 1.0f

    .line 138
    .line 139
    sub-float v0, v6, v0

    .line 140
    .line 141
    float-to-double v7, v0

    .line 142
    mul-double v7, v7, v3

    .line 143
    .line 144
    invoke-static {p1, v7, v8}, Lcom/auraudio/music/ui/widgets/indexable/a;->f(Lcom/auraudio/music/ui/widgets/indexable/a;D)F

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->d(Lcom/auraudio/music/ui/widgets/indexable/a;)F

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    float-to-double v3, p1

    .line 154
    const-wide v7, 0x3feccccccccccccdL    # 0.9

    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    cmpl-double p1, v3, v7

    .line 160
    .line 161
    if-lez p1, :cond_7

    .line 162
    .line 163
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 164
    .line 165
    invoke-static {p1, v6}, Lcom/auraudio/music/ui/widgets/indexable/a;->e(Lcom/auraudio/music/ui/widgets/indexable/a;F)F

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 169
    .line 170
    invoke-static {p1, v5}, Lcom/auraudio/music/ui/widgets/indexable/a;->h(Lcom/auraudio/music/ui/widgets/indexable/a;I)V

    .line 171
    .line 172
    .line 173
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 174
    .line 175
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->i(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/ListView;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-eqz p1, :cond_8

    .line 180
    .line 181
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 182
    .line 183
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->i(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/ListView;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 188
    .line 189
    .line 190
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 191
    .line 192
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->j(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/GridView;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    if-eqz p1, :cond_9

    .line 197
    .line 198
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 199
    .line 200
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->j(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroid/widget/GridView;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 205
    .line 206
    .line 207
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 208
    .line 209
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->k(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroidx/recyclerview/widget/RecyclerView;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    if-eqz p1, :cond_a

    .line 214
    .line 215
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 216
    .line 217
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->k(Lcom/auraudio/music/ui/widgets/indexable/a;)Landroidx/recyclerview/widget/RecyclerView;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 222
    .line 223
    .line 224
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$a;->a:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 225
    .line 226
    invoke-static {p1, v1, v2}, Lcom/auraudio/music/ui/widgets/indexable/a;->b(Lcom/auraudio/music/ui/widgets/indexable/a;J)V

    .line 227
    .line 228
    .line 229
    :goto_0
    return-void
.end method
