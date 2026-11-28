.class Lcom/auraudio/music/tools/FileManagementTool$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileManagementTool;->createDialog(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;

.field final synthetic val$directoryPath:Ljava/lang/String;

.field final synthetic val$editText:Landroid/widget/EditText;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;Landroid/widget/EditText;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->val$editText:Landroid/widget/EditText;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->val$directoryPath:Ljava/lang/String;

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
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->val$editText:Landroid/widget/EditText;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 12
    .line 13
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1600(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string v0, ""

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const v0, 0x7f130333

    .line 32
    .line 33
    .line 34
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 38
    .line 39
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/16 v1, 0x7d

    .line 49
    .line 50
    if-le v0, v1, :cond_1

    .line 51
    .line 52
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 53
    .line 54
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    const v0, 0x7f1302c1

    .line 59
    .line 60
    .line 61
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 62
    .line 63
    .line 64
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 65
    .line 66
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :cond_1
    const-string v0, "/"

    .line 72
    .line 73
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const v2, 0x7f1302c0

    .line 78
    .line 79
    .line 80
    if-nez v1, :cond_7

    .line 81
    .line 82
    const-string v1, "\\"

    .line 83
    .line 84
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_7

    .line 89
    .line 90
    const-string v1, "?"

    .line 91
    .line 92
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_7

    .line 97
    .line 98
    const-string v1, "*"

    .line 99
    .line 100
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_7

    .line 105
    .line 106
    const-string v1, "<"

    .line 107
    .line 108
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_7

    .line 113
    .line 114
    const-string v1, ">"

    .line 115
    .line 116
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_7

    .line 121
    .line 122
    const-string v1, "|"

    .line 123
    .line 124
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-nez v1, :cond_7

    .line 129
    .line 130
    const-string v1, "\n"

    .line 131
    .line 132
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_7

    .line 137
    .line 138
    const-string v1, "\r"

    .line 139
    .line 140
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-nez v1, :cond_7

    .line 145
    .line 146
    const-string v1, ","

    .line 147
    .line 148
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_2

    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :cond_2
    const-string v1, "."

    .line 157
    .line 158
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_3

    .line 163
    .line 164
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 165
    .line 166
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 171
    .line 172
    .line 173
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 174
    .line 175
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_2

    .line 179
    .line 180
    :cond_3
    new-instance v1, Ljava/io/File;

    .line 181
    .line 182
    new-instance v2, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    iget-object v3, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->val$directoryPath:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-nez v0, :cond_5

    .line 210
    .line 211
    invoke-virtual {v1}, Ljava/io/File;->mkdir()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_4

    .line 216
    .line 217
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 218
    .line 219
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->val$directoryPath:Ljava/lang/String;

    .line 220
    .line 221
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1800(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;Ljava/lang/String;)Z

    .line 222
    .line 223
    .line 224
    move-result p2

    .line 225
    if-nez p2, :cond_4

    .line 226
    .line 227
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 228
    .line 229
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    const v0, 0x7f1301c6

    .line 234
    .line 235
    .line 236
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 237
    .line 238
    .line 239
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 240
    .line 241
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1900(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 242
    .line 243
    .line 244
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 245
    .line 246
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-interface {p1}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->createFolderFinish()V

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_5
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 255
    .line 256
    .line 257
    move-result p2

    .line 258
    if-eqz p2, :cond_6

    .line 259
    .line 260
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 261
    .line 262
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    const v0, 0x7f1302d2

    .line 267
    .line 268
    .line 269
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 270
    .line 271
    .line 272
    goto :goto_0

    .line 273
    :cond_6
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 274
    .line 275
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 276
    .line 277
    .line 278
    move-result-object p2

    .line 279
    const v0, 0x7f1302bb

    .line 280
    .line 281
    .line 282
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 283
    .line 284
    .line 285
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 286
    .line 287
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 288
    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_7
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 292
    .line 293
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 298
    .line 299
    .line 300
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$4;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 301
    .line 302
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 303
    .line 304
    .line 305
    :goto_2
    return-void
.end method
