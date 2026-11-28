.class public LG4/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG4/a;->F(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LG4/a;


# direct methods
.method public constructor <init>(LG4/a;Landroid/widget/EditText;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG4/a$d;->c:LG4/a;

    .line 2
    .line 3
    iput-object p2, p0, LG4/a$d;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    iput-object p3, p0, LG4/a$d;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    .line 1
    iget-object p2, p0, LG4/a$d;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 20
    .line 21
    invoke-static {p2}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const v0, 0x7f130333

    .line 26
    .line 27
    .line 28
    invoke-static {p2, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 32
    .line 33
    invoke-static {p2, p1}, LG4/a;->m(LG4/a;Landroid/content/DialogInterface;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/16 v1, 0x7d

    .line 43
    .line 44
    if-le v0, v1, :cond_1

    .line 45
    .line 46
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 47
    .line 48
    invoke-static {p2}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const v0, 0x7f1302c1

    .line 53
    .line 54
    .line 55
    invoke-static {p2, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 59
    .line 60
    invoke-static {p2, p1}, LG4/a;->m(LG4/a;Landroid/content/DialogInterface;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_2

    .line 64
    .line 65
    :cond_1
    const-string v0, "/"

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    const v2, 0x7f1302c0

    .line 72
    .line 73
    .line 74
    if-nez v1, :cond_6

    .line 75
    .line 76
    const-string v1, "\\"

    .line 77
    .line 78
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_6

    .line 83
    .line 84
    const-string v1, "?"

    .line 85
    .line 86
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_6

    .line 91
    .line 92
    const-string v1, "*"

    .line 93
    .line 94
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_6

    .line 99
    .line 100
    const-string v1, "<"

    .line 101
    .line 102
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-nez v1, :cond_6

    .line 107
    .line 108
    const-string v1, ">"

    .line 109
    .line 110
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-nez v1, :cond_6

    .line 115
    .line 116
    const-string v1, "|"

    .line 117
    .line 118
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_6

    .line 123
    .line 124
    const-string v1, "\n"

    .line 125
    .line 126
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-nez v1, :cond_6

    .line 131
    .line 132
    const-string v1, "\r"

    .line 133
    .line 134
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_6

    .line 139
    .line 140
    const-string v1, ","

    .line 141
    .line 142
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_2

    .line 147
    .line 148
    goto/16 :goto_1

    .line 149
    .line 150
    :cond_2
    const-string v1, "."

    .line 151
    .line 152
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_3

    .line 157
    .line 158
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 159
    .line 160
    invoke-static {p2}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-static {p2, v2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 165
    .line 166
    .line 167
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 168
    .line 169
    invoke-static {p2, p1}, LG4/a;->m(LG4/a;Landroid/content/DialogInterface;)V

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_3
    new-instance v1, Ljava/io/File;

    .line 174
    .line 175
    new-instance v2, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    iget-object v3, p0, LG4/a$d;->b:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    invoke-direct {v1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    if-nez p2, :cond_4

    .line 203
    .line 204
    invoke-virtual {v1}, Ljava/io/File;->mkdir()Z

    .line 205
    .line 206
    .line 207
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 208
    .line 209
    invoke-static {p2, p1}, LG4/a;->n(LG4/a;Landroid/content/DialogInterface;)V

    .line 210
    .line 211
    .line 212
    iget-object p1, p0, LG4/a$d;->c:LG4/a;

    .line 213
    .line 214
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    if-eqz p1, :cond_7

    .line 219
    .line 220
    iget-object p1, p0, LG4/a$d;->c:LG4/a;

    .line 221
    .line 222
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-interface {p1}, LG4/a$l;->createFolderFinish()V

    .line 227
    .line 228
    .line 229
    goto :goto_2

    .line 230
    :cond_4
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    if-eqz p2, :cond_5

    .line 235
    .line 236
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 237
    .line 238
    invoke-static {p2}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 239
    .line 240
    .line 241
    move-result-object p2

    .line 242
    const v0, 0x7f1302d2

    .line 243
    .line 244
    .line 245
    invoke-static {p2, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 246
    .line 247
    .line 248
    goto :goto_0

    .line 249
    :cond_5
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 250
    .line 251
    invoke-static {p2}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    const v0, 0x7f1302bb

    .line 256
    .line 257
    .line 258
    invoke-static {p2, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 259
    .line 260
    .line 261
    :goto_0
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 262
    .line 263
    invoke-static {p2, p1}, LG4/a;->m(LG4/a;Landroid/content/DialogInterface;)V

    .line 264
    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_6
    :goto_1
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 268
    .line 269
    invoke-static {p2}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 270
    .line 271
    .line 272
    move-result-object p2

    .line 273
    invoke-static {p2, v2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 274
    .line 275
    .line 276
    iget-object p2, p0, LG4/a$d;->c:LG4/a;

    .line 277
    .line 278
    invoke-static {p2, p1}, LG4/a;->m(LG4/a;Landroid/content/DialogInterface;)V

    .line 279
    .line 280
    .line 281
    :cond_7
    :goto_2
    return-void
.end method
