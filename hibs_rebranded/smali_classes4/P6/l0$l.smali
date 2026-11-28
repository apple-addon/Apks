.class public LP6/l0$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->E(Landroid/widget/ListView;LH4/k;LP6/l0$x;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LH4/k;

.field public final synthetic b:I

.field public final synthetic c:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;LH4/k;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$l;->c:LP6/l0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l0$l;->a:LH4/k;

    .line 4
    .line 5
    iput p3, p0, LP6/l0$l;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LP6/l0$l;->a:LH4/k;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    iget p2, p0, LP6/l0$l;->b:I

    .line 6
    .line 7
    const/4 p4, 0x1

    .line 8
    const p5, 0x7f1305a1

    .line 9
    .line 10
    .line 11
    if-ne p2, p4, :cond_1

    .line 12
    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LP6/l0$l;->c:LP6/l0;

    .line 16
    .line 17
    invoke-static {p1}, LP6/l0;->j(LP6/l0;)LP6/n0;

    .line 18
    .line 19
    .line 20
    invoke-static {}, LP6/n0;->b()LP6/n0;

    .line 21
    .line 22
    .line 23
    invoke-static {}, LP6/n0;->a()LP6/n0$a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    iget-object p1, p0, LP6/l0$l;->c:LP6/l0;

    .line 30
    .line 31
    invoke-static {p1}, LP6/l0;->j(LP6/l0;)LP6/n0;

    .line 32
    .line 33
    .line 34
    invoke-static {}, LP6/n0;->b()LP6/n0;

    .line 35
    .line 36
    .line 37
    invoke-static {}, LP6/n0;->a()LP6/n0$a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 42
    .line 43
    invoke-static {p2}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-interface {p1, p2}, LP6/n0$a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    goto/16 :goto_0

    .line 59
    .line 60
    :cond_0
    invoke-virtual {p1}, LH4/k;->a()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 75
    .line 76
    invoke-static {p2}, LP6/l0;->j(LP6/l0;)LP6/n0;

    .line 77
    .line 78
    .line 79
    invoke-static {}, LP6/n0;->b()LP6/n0;

    .line 80
    .line 81
    .line 82
    invoke-static {}, LP6/n0;->a()LP6/n0$a;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-eqz p2, :cond_3

    .line 87
    .line 88
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 89
    .line 90
    invoke-static {p2}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    iget-object p3, p0, LP6/l0$l;->c:LP6/l0;

    .line 99
    .line 100
    invoke-static {p3}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    const p4, 0x7f13032b

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 119
    .line 120
    invoke-static {p2}, LP6/l0;->j(LP6/l0;)LP6/n0;

    .line 121
    .line 122
    .line 123
    invoke-static {}, LP6/n0;->b()LP6/n0;

    .line 124
    .line 125
    .line 126
    invoke-static {}, LP6/n0;->a()LP6/n0$a;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-interface {p2, p1}, LP6/n0$a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :cond_1
    if-nez p2, :cond_3

    .line 136
    .line 137
    if-nez p3, :cond_2

    .line 138
    .line 139
    iget-object p1, p0, LP6/l0$l;->c:LP6/l0;

    .line 140
    .line 141
    invoke-static {p1}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 142
    .line 143
    .line 144
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1}, LP6/Q0;->b()LP6/Q0$a;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-eqz p1, :cond_3

    .line 153
    .line 154
    iget-object p1, p0, LP6/l0$l;->c:LP6/l0;

    .line 155
    .line 156
    invoke-static {p1}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 157
    .line 158
    .line 159
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {p1}, LP6/Q0;->b()LP6/Q0$a;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 168
    .line 169
    invoke-static {p2}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    invoke-interface {p1, p2}, LP6/Q0$a;->importCallback(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_2
    invoke-virtual {p1}, LH4/k;->a()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    check-cast p1, Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 200
    .line 201
    invoke-static {p2}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 202
    .line 203
    .line 204
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p2}, LP6/Q0;->b()LP6/Q0$a;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    if-eqz p2, :cond_3

    .line 213
    .line 214
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 215
    .line 216
    invoke-static {p2}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    iget-object p3, p0, LP6/l0$l;->c:LP6/l0;

    .line 225
    .line 226
    invoke-static {p3}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object p3

    .line 230
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 231
    .line 232
    .line 233
    move-result-object p3

    .line 234
    const p4, 0x7f1301ab

    .line 235
    .line 236
    .line 237
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p3

    .line 241
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    iget-object p2, p0, LP6/l0$l;->c:LP6/l0;

    .line 245
    .line 246
    invoke-static {p2}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 247
    .line 248
    .line 249
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-virtual {p2}, LP6/Q0;->b()LP6/Q0$a;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    invoke-interface {p2, p1}, LP6/Q0$a;->importCallback(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    :cond_3
    :goto_0
    return-void
.end method
