.class Lcom/auraudio/music/tools/FileManagementTool$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileManagementTool;->renameDialog(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;

.field final synthetic val$editText:Landroid/widget/EditText;

.field final synthetic val$hastoRenameFilePath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;Landroid/widget/EditText;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->val$editText:Landroid/widget/EditText;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->val$hastoRenameFilePath:Ljava/lang/String;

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
    .locals 5

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->val$editText:Landroid/widget/EditText;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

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
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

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
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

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
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 53
    .line 54
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :cond_1
    const-string v0, "/"

    .line 60
    .line 61
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const v2, 0x7f1302c0

    .line 66
    .line 67
    .line 68
    if-nez v1, :cond_6

    .line 69
    .line 70
    const-string v1, "\\"

    .line 71
    .line 72
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_6

    .line 77
    .line 78
    const-string v1, "?"

    .line 79
    .line 80
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_6

    .line 85
    .line 86
    const-string v1, "*"

    .line 87
    .line 88
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_6

    .line 93
    .line 94
    const-string v1, "<"

    .line 95
    .line 96
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_6

    .line 101
    .line 102
    const-string v1, ">"

    .line 103
    .line 104
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_6

    .line 109
    .line 110
    const-string v1, "|"

    .line 111
    .line 112
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_6

    .line 117
    .line 118
    const-string v1, "\n"

    .line 119
    .line 120
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-nez v1, :cond_6

    .line 125
    .line 126
    const-string v1, "\r"

    .line 127
    .line 128
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-nez v1, :cond_6

    .line 133
    .line 134
    const-string v1, ","

    .line 135
    .line 136
    invoke-virtual {p2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_2

    .line 141
    .line 142
    goto/16 :goto_1

    .line 143
    .line 144
    :cond_2
    const-string v1, "."

    .line 145
    .line 146
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_3

    .line 151
    .line 152
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 153
    .line 154
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 159
    .line 160
    .line 161
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 162
    .line 163
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 164
    .line 165
    .line 166
    goto/16 :goto_2

    .line 167
    .line 168
    :cond_3
    new-instance v1, Ljava/io/File;

    .line 169
    .line 170
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->val$hastoRenameFilePath:Ljava/lang/String;

    .line 171
    .line 172
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    new-instance v2, Ljava/io/File;

    .line 176
    .line 177
    new-instance v3, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-nez v3, :cond_4

    .line 207
    .line 208
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 209
    .line 210
    iget-object v3, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->val$hastoRenameFilePath:Ljava/lang/String;

    .line 211
    .line 212
    new-instance v4, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    invoke-static {v2, v3, p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$2000(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 238
    .line 239
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1900(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_4
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 244
    .line 245
    .line 246
    move-result p2

    .line 247
    if-eqz p2, :cond_5

    .line 248
    .line 249
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 250
    .line 251
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    const v0, 0x7f1302d2

    .line 256
    .line 257
    .line 258
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 259
    .line 260
    .line 261
    goto :goto_0

    .line 262
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 263
    .line 264
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    const v0, 0x7f1302bb

    .line 269
    .line 270
    .line 271
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 272
    .line 273
    .line 274
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 275
    .line 276
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 277
    .line 278
    .line 279
    goto :goto_2

    .line 280
    :cond_6
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 281
    .line 282
    invoke-static {p2}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 287
    .line 288
    .line 289
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 290
    .line 291
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V

    .line 292
    .line 293
    .line 294
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$8;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 295
    .line 296
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    invoke-interface {p1}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->renameFileFinish()V

    .line 301
    .line 302
    .line 303
    return-void
.end method
