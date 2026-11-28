.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateDialogHandlingKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u00a8\u0006\u0003"
    }
    d2 = {
        "generateDialogHandling",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final generateDialogHandling(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string v1, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "AMSCore::DialogAction"

    .line 7
    .line 8
    filled-new-array {v1}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const-string v1, "std::shared_ptr<AMSCore::DialogAction>"

    .line 20
    .line 21
    filled-new-array {v1}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "@SharedPtr"

    .line 30
    .line 31
    filled-new-array {v2}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "DialogAction"

    .line 40
    .line 41
    filled-new-array {v2}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 46
    .line 47
    .line 48
    const-string v1, "std::optional<DialogAction::DeepLink>"

    .line 49
    .line 50
    const-string v2, "std::optional<DeepLink>"

    .line 51
    .line 52
    const-string v3, "std::optional<AMSCore::DialogAction::DeepLink>"

    .line 53
    .line 54
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "DeepLinkOptional"

    .line 63
    .line 64
    filled-new-array {v2}, [Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 73
    .line 74
    .line 75
    const-string v1, "DialogAction::DeepLink"

    .line 76
    .line 77
    const-string v2, "DeepLink"

    .line 78
    .line 79
    const-string v3, "AMSCore::DialogAction::DeepLink"

    .line 80
    .line 81
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-string v2, "DialogAction.DeepLink"

    .line 90
    .line 91
    filled-new-array {v2}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    const-string v1, "AMSCore::DialogRequest"

    .line 99
    .line 100
    filled-new-array {v1}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 109
    .line 110
    .line 111
    const-string v1, "std::vector<AMSCore::DialogAction>"

    .line 112
    .line 113
    const-string v2, "std::vector<DialogAction>"

    .line 114
    .line 115
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    const-string v2, "DialogActionsVector"

    .line 124
    .line 125
    filled-new-array {v2}, [Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 130
    .line 131
    .line 132
    const-string v1, "std::vector<AMSCore::DialogTextField>"

    .line 133
    .line 134
    const-string v2, "std::vector<DialogTextField>"

    .line 135
    .line 136
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    const-string v2, "DialogTextFieldVector"

    .line 145
    .line 146
    filled-new-array {v2}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 151
    .line 152
    .line 153
    const-string v1, "std::optional<AMSCore::FinanceMetricsEvent>"

    .line 154
    .line 155
    const-string v2, "std::optional<FinanceMetricsEvent>"

    .line 156
    .line 157
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    const-string v2, "FinanceMetricsEventOptional"

    .line 166
    .line 167
    filled-new-array {v2}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 176
    .line 177
    .line 178
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::IHandler::encodeRetryRequest"

    .line 179
    .line 180
    filled-new-array {v1}, [Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 189
    .line 190
    .line 191
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::IHandler::handleResponse"

    .line 192
    .line 193
    filled-new-array {v1}, [Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 202
    .line 203
    .line 204
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::IHandler::handleCompletion"

    .line 205
    .line 206
    filled-new-array {v1}, [Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 215
    .line 216
    .line 217
    const-string v1, "AMSCore::FinanceRequestHandler::handleResponse"

    .line 218
    .line 219
    filled-new-array {v1}, [Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 228
    .line 229
    .line 230
    const-string v1, "AMSCore::FinanceRequestHandler::handleCompletion"

    .line 231
    .line 232
    filled-new-array {v1}, [Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 241
    .line 242
    .line 243
    const-string v1, "AMSCore::FinanceRequestHandler::handleAuthentication"

    .line 244
    .line 245
    filled-new-array {v1}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 254
    .line 255
    .line 256
    const-string v1, "AMSCore::processFinanceCookieHeaders"

    .line 257
    .line 258
    filled-new-array {v1}, [Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 267
    .line 268
    .line 269
    const-string v1, "AMSCore::Task<AMSCore::DialogResult>"

    .line 270
    .line 271
    const-string v2, "AMSCore::Task<DialogResult>"

    .line 272
    .line 273
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    const-string v2, "DialogResultTask"

    .line 282
    .line 283
    filled-new-array {v2}, [Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 288
    .line 289
    .line 290
    const/16 v12, 0x77c

    .line 291
    .line 292
    const/4 v13, 0x0

    .line 293
    const-string v1, "AMSCore::DialogResult"

    .line 294
    .line 295
    const-string v2, "DialogResult"

    .line 296
    .line 297
    const/4 v3, 0x0

    .line 298
    const/4 v4, 0x0

    .line 299
    const/4 v5, 0x0

    .line 300
    const/4 v6, 0x0

    .line 301
    const/4 v7, 0x0

    .line 302
    const/4 v8, 0x1

    .line 303
    const/4 v9, 0x0

    .line 304
    const/4 v10, 0x0

    .line 305
    const/4 v11, 0x0

    .line 306
    move-object v0, p0

    .line 307
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 308
    .line 309
    .line 310
    const-string v1, "AMSCore::AuthenticateResult"

    .line 311
    .line 312
    const-string v2, "AuthenticateResult"

    .line 313
    .line 314
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 315
    .line 316
    .line 317
    return-void
.end method
