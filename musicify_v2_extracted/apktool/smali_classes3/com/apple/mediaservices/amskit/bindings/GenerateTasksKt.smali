.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aq\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u000c2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\u0008\u0002\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\u0010\u0011\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00162\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u000e\u0008\u0002\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\u0010\u0017\u001aN\u0010\u0018\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0016\u001a\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001aD\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0001H\u0002\u001aJ\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020 H\u0002\u001a0\u0010!\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016H\u0002\u001a\u0014\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0002\u00a8\u0006&"
    }
    d2 = {
        "templateKey",
        "",
        "outer",
        "cppName",
        "makeExpectedInfo",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "javaName",
        "baseName",
        "inheritedType",
        "expectedName",
        "storageType",
        "Lcom/apple/mediaservices/amskit/bindings/StorageType;",
        "customCppErrorType",
        "customJavaErrorType",
        "extraNames",
        "",
        "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V",
        "makeTaskAndExpectedInfo",
        "Lorg/bytedeco/javacpp/tools/Info;",
        "taskName",
        "allowCompletable",
        "",
        "(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;",
        "makeGuaranteedTaskInfo",
        "getLastNamespace",
        "buildExpectedClass",
        "errorType",
        "javaErrorType",
        "buildTaskBase",
        "returnType",
        "externReturnType",
        "Lcom/apple/mediaservices/amskit/bindings/ErrorType;",
        "generateCompletableSection",
        "isGuaranteedSharedPtr",
        "fixSubsequentIndent",
        "i",
        "",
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
.method public static synthetic a(I)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->fixSubsequentIndent$lambda$1(I)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final buildExpectedClass(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sparse-switch v0, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    const-string v0, "Double"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v0, "double"

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :sswitch_1
    const-string v0, "Boolean"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "boolean"

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :sswitch_2
    const-string v0, "Long"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string v0, "long"

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :sswitch_3
    const-string v0, "Byte"

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const-string v0, "byte"

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :sswitch_4
    const-string v0, "Integer"

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_4

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    const-string v0, "int"

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :sswitch_5
    const-string v0, "String"

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    :goto_0
    move-object v0, p1

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    const-string v0, "@StdString String"

    .line 80
    .line 81
    :goto_1
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/StorageType;->getAnnotation()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v2, "void"

    .line 86
    .line 87
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    const-string v4, ", "

    .line 92
    .line 93
    if-eqz v3, :cond_6

    .line 94
    .line 95
    new-instance v3, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    const-string v5, "\n            private native void allocate();\n            public "

    .line 98
    .line 99
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v5, "() { allocate(); }\n            public "

    .line 106
    .line 107
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v5, "(Unit unit) { allocate(); }\n            "

    .line 114
    .line 115
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-static {v3}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_2

    .line 127
    :cond_6
    const-string v3, "\n            @Name(\"AMSCore::createSharedExpected<"

    .line 128
    .line 129
    const-string v5, ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) "

    .line 130
    .line 131
    invoke-static {v3, p0, v4, p5, v5}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const/16 v5, 0x20

    .line 139
    .line 140
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v5, " value);\n\n\n            public "

    .line 147
    .line 148
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const/16 v5, 0x28

    .line 155
    .line 156
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v5, " value) {\n                allocate(value);\n            }\n            "

    .line 163
    .line 164
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-static {v3}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    :goto_2
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/StorageType;->isPointer()Z

    .line 176
    .line 177
    .line 178
    move-result p4

    .line 179
    if-eqz p4, :cond_7

    .line 180
    .line 181
    invoke-static {v3}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    move-result-object p4

    .line 185
    new-instance v3, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    const-string v5, "\n\n            private native void allocate();\n            public "

    .line 188
    .line 189
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v5, "() { allocate(); }\n        "

    .line 196
    .line 197
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-static {v3}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    :cond_7
    new-instance p4, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    const-string v5, "\n        "

    .line 218
    .line 219
    invoke-direct {p4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_8

    .line 227
    .line 228
    const-string v2, "import kotlin.Unit;"

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    const-string v2, ""

    .line 232
    .line 233
    :goto_3
    const-string v5, "\n\n        @Name(\"AMSCore::Expected<"

    .line 234
    .line 235
    invoke-static {p4, v2, v5, p0, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    const-string v2, ">\")\n        @NoOffset\n        @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n        public class "

    .line 239
    .line 240
    const-string v5, " extends NativeExpected<"

    .line 241
    .line 242
    invoke-static {p4, p5, v2, p3, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string p2, "> {\n            "

    .line 249
    .line 250
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    const/4 p2, 0x3

    .line 254
    invoke-static {v3, p2}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->fixSubsequentIndent(Ljava/lang/String;I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    const-string v2, "\n\n            @Name(\"AMSCore::createSharedExpectedError<"

    .line 259
    .line 260
    invoke-static {p4, p2, v2, p0, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    const-string p2, ">\")\n            @SharedPtr\n            private native void allocate(@ByRef(true) Error error);\n\n            public "

    .line 264
    .line 265
    const-string v2, "(Error error) {\n                allocate(error);\n            }\n\n            @Override\n            @Name(\"has_value\")\n            public native boolean hasValue();\n\n            @Override\n            protected "

    .line 266
    .line 267
    invoke-static {p4, p5, p2, p3, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    const-string p2, " value() {\n                return takeValue(this);\n            }\n\n            @Namespace(\"\")\n            @Name(\"AMSCore::moveValue<"

    .line 271
    .line 272
    invoke-static {p4, p1, p2, p0, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    const-string p0, ">\")\n            "

    .line 276
    .line 277
    const-string p1, "\n            static protected native\n            @ByVal()\n            "

    .line 278
    .line 279
    invoke-static {p4, p5, p0, v1, p1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    const-string p0, " takeValue(@ByRef(true) "

    .line 283
    .line 284
    const-string p1, " expected);\n\n            @Override\n            protected native @ByVal "

    .line 285
    .line 286
    invoke-static {p4, v0, p0, p3, p1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p4, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    const-string p0, " error();\n        }\n    "

    .line 293
    .line 294
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    invoke-static {p0}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    return-object p0

    .line 306
    nop

    .line 307
    :sswitch_data_0
    .sparse-switch
        -0x6bc5b3cf -> :sswitch_5
        -0x2811e6e2 -> :sswitch_4
        0x1fd528 -> :sswitch_3
        0x243a9c -> :sswitch_2
        0x67140408 -> :sswitch_1
        0x7a5c67f1 -> :sswitch_0
    .end sparse-switch
.end method

.method public static synthetic buildExpectedClass$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x20

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    const-string p5, "AMSCore::Error"

    .line 6
    .line 7
    :cond_0
    move-object v5, p5

    .line 8
    and-int/lit8 p5, p7, 0x40

    .line 9
    .line 10
    if-eqz p5, :cond_1

    .line 11
    .line 12
    const-string p6, "Error"

    .line 13
    .line 14
    :cond_1
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move-object v2, p2

    .line 17
    move-object v3, p3

    .line 18
    move-object v4, p4

    .line 19
    move-object v6, p6

    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->buildExpectedClass(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method private static final buildTaskBase(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/bindings/ErrorType;)Ljava/lang/String;
    .locals 8

    .line 1
    instance-of v0, p7, Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of p3, p3, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    move p3, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p3, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string v3, "void"

    .line 17
    .line 18
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    move v1, v2

    .line 25
    :cond_1
    if-eqz p3, :cond_2

    .line 26
    .line 27
    const-string v3, "@SharedPtr"

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const-string v3, "@ByVal"

    .line 31
    .line 32
    :goto_1
    const/16 v4, 0x3e

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    const-string v0, "GuaranteedTask<"

    .line 37
    .line 38
    invoke-static {v4, v0, p2}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    goto :goto_2

    .line 43
    :cond_3
    const-string v0, "Task<"

    .line 44
    .line 45
    invoke-static {v4, v0, p2}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    :goto_2
    instance-of v0, p7, Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;

    .line 50
    .line 51
    const-string v5, ", "

    .line 52
    .line 53
    const-string v6, "AMSCore::Task<"

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    invoke-static {v6, p1, v5}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p7}, Lcom/apple/mediaservices/amskit/bindings/ErrorType;->getErrorString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-static {v0, v6, v4}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;

    .line 71
    .line 72
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    const-string v0, ", AMSCore::Error>"

    .line 79
    .line 80
    invoke-static {v6, p1, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    goto :goto_3

    .line 85
    :cond_5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;

    .line 86
    .line 87
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_8

    .line 92
    .line 93
    const-string v0, "AMSCore::GuaranteedTask<"

    .line 94
    .line 95
    invoke-static {v4, v0, p1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :goto_3
    const-string v4, "\n    import kotlin.coroutines.Continuation;\n    import kotlin.Unit;\n    import android.util.Log;\n\n    @Name(\""

    .line 100
    .line 101
    const-string v6, "\")\n    @Properties(inherit = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class)\n    @Platform(include = {\n        \"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp\",\n        \"AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp\"})\n    public class "

    .line 102
    .line 103
    const-string v7, " extends "

    .line 104
    .line 105
    invoke-static {v4, v0, v6, p0, v7}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v4, " {\n        @Name(\"::AMSCore::TaskCallbackAdaptor<"

    .line 110
    .line 111
    invoke-static {v0, p2, v4, p1, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p7}, Lcom/apple/mediaservices/amskit/bindings/ErrorType;->getErrorString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    const-string v4, ">\")\n        static class TaskCallbackAdaptor extends Pointer {\n            @SharedPtr\n            static native TaskCallbackAdaptor make();\n\n            native void then(\n                @Raw NativeCallback callback,\n                @Raw(withEnv = true) Class<NativeCallback> clazz,\n                @ByRef(true) "

    .line 119
    .line 120
    const-string v5, " task);\n\n            "

    .line 121
    .line 122
    invoke-static {v0, p2, v4, p0, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const-string p2, " native "

    .line 126
    .line 127
    const-string v4, " get();\n        }\n\n        @Override\n        protected void fromContinuation(Continuation<? super "

    .line 128
    .line 129
    invoke-static {v0, v3, p2, p5, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const-string p2, "> continuation) {\n            TaskCallbackAdaptor taskCallbackAdaptor = TaskCallbackAdaptor.make();\n            "

    .line 133
    .line 134
    const-string v3, " self = this;\n            NativeCallback nativeCallback = new NativeCallback() {\n                @Override\n                public void call() {\n                    try {\n                        "

    .line 135
    .line 136
    invoke-static {v0, p4, p2, p0, v3}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    if-eqz v1, :cond_6

    .line 140
    .line 141
    const-string p2, "taskCallbackAdaptor.get(); continuation.resumeWith(Unit.INSTANCE);"

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_6
    const-string p2, "continuation.resumeWith(taskCallbackAdaptor.get());"

    .line 145
    .line 146
    :goto_4
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string p2, "\n                    } finally {\n                        taskCallbackAdaptor.close();\n                        self.close();\n                    }\n                }\n            };\n\n            taskCallbackAdaptor.then(nativeCallback, NativeCallback.class, this);\n        }\n\n        "

    .line 150
    .line 151
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    if-ne p6, v2, :cond_7

    .line 155
    .line 156
    invoke-static {p1, p5, p0, p7, p3}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->generateCompletableSection(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/ErrorType;Z)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    const/4 p1, 0x2

    .line 161
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->fixSubsequentIndent(Ljava/lang/String;I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    goto :goto_5

    .line 166
    :cond_7
    const-string p0, ""

    .line 167
    .line 168
    :goto_5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string p0, "\n    }\n    "

    .line 172
    .line 173
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-static {p0}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :cond_8
    new-instance p0, Lai/n;

    .line 186
    .line 187
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 188
    .line 189
    .line 190
    throw p0
.end method

.method public static synthetic buildTaskBase$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/bindings/ErrorType;ILjava/lang/Object;)Ljava/lang/String;
    .locals 8

    .line 1
    and-int/lit8 v0, p8, 0x40

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p6, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move v6, p6

    .line 13
    move-object v7, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->buildTaskBase(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/bindings/ErrorType;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static final fixSubsequentIndent(Ljava/lang/String;I)Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Lui/j;->n(II)Lui/f;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    new-instance v5, LK/y0;

    .line 7
    .line 8
    const/4 p1, 0x5

    .line 9
    invoke-direct {v5, p1}, LK/y0;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const-string v3, "\n"

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const-string v2, ""

    .line 16
    .line 17
    const/16 v6, 0x1c

    .line 18
    .line 19
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "<this>"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, LGj/z;

    .line 29
    .line 30
    invoke-direct {v0, p0}, LGj/z;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/16 p0, 0x3e

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-static {v0, p1, v1, p0}, LFj/t;->F(LFj/i;Ljava/lang/String;Lcom/apple/android/music/data/emoji/db/dao/d;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method private static final fixSubsequentIndent$lambda$1(I)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    const-string p0, "    "

    .line 2
    .line 3
    return-object p0
.end method

.method private static final generateCompletableSection(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/ErrorType;Z)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "void"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, ""

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object p4, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-eqz p4, :cond_1

    .line 14
    .line 15
    const-string p4, "@SharedPtr "

    .line 16
    .line 17
    const-string v0, " value"

    .line 18
    .line 19
    invoke-static {p4, p1, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const-string p4, "@ByRef(true) "

    .line 25
    .line 26
    const-string v0, " value "

    .line 27
    .line 28
    invoke-static {p4, p1, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    :goto_0
    const-string v0, "\n    @Namespace(\"\")\n    @Name(\"::AMSCore::CompletableTaskAdaptor<"

    .line 33
    .line 34
    const-string v2, ", "

    .line 35
    .line 36
    invoke-static {v0, p0, v2}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/ErrorType;->getErrorString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v2, ">\")\n    public static class Completable extends Pointer implements ICompletable {\n        @SharedPtr\n        public static native Completable make();\n\n        public native void complete("

    .line 45
    .line 46
    const-string v3, ");\n\n        "

    .line 47
    .line 48
    invoke-static {p0, v0, v2, p4, v3}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    instance-of p3, p3, Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;

    .line 52
    .line 53
    if-nez p3, :cond_2

    .line 54
    .line 55
    const-string p3, "\n        @Override\n        public void completeError(Error error) {\n            complete(new "

    .line 56
    .line 57
    const-string p4, "(error));\n        }\n        "

    .line 58
    .line 59
    invoke-static {p3, p1, p4}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_2
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p1, "\n\n        @ByVal\n        public native "

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p1, " takeTask();\n    }\n    "

    .line 75
    .line 76
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0
.end method

.method private static final getLastNamespace(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, LGj/n;

    .line 2
    .line 3
    const-string v1, "::"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p0}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    invoke-static {p0, v0}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 58
    .line 59
    :goto_1
    new-array v0, v1, [Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, [Ljava/lang/String;

    .line 66
    .line 67
    array-length v0, p0

    .line 68
    add-int/lit8 v0, v0, -0x1

    .line 69
    .line 70
    aget-object p0, p0, v0

    .line 71
    .line 72
    return-object p0
.end method

.method public static final makeExpectedInfo(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 8

    .line 1
    move-object/from16 v0, p9

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "cppName"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "javaName"

    .line 14
    .line 15
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "baseName"

    .line 19
    .line 20
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string p3, "inheritedType"

    .line 24
    .line 25
    invoke-static {p4, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p3, "expectedName"

    .line 29
    .line 30
    invoke-static {p5, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p3, "storageType"

    .line 34
    .line 35
    invoke-static {p6, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string p3, "extraNames"

    .line 39
    .line 40
    invoke-static {v0, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    if-nez p7, :cond_0

    .line 44
    .line 45
    const-string p3, "AMSCore::Error"

    .line 46
    .line 47
    move-object v6, p3

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object v6, p7

    .line 50
    :goto_0
    if-nez p8, :cond_1

    .line 51
    .line 52
    const-string p3, "Error"

    .line 53
    .line 54
    move-object v7, p3

    .line 55
    :goto_1
    move-object v1, p1

    .line 56
    move-object v2, p2

    .line 57
    move-object v3, p4

    .line 58
    move-object v4, p5

    .line 59
    move-object v5, p6

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    move-object/from16 v7, p8

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :goto_2
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->buildExpectedClass(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    new-instance p3, Li6/q;

    .line 69
    .line 70
    const/4 p4, 0x2

    .line 71
    invoke-direct {p3, p4}, Li6/q;-><init>(I)V

    .line 72
    .line 73
    .line 74
    const-string p4, "AMSCore::Expected"

    .line 75
    .line 76
    invoke-static {p4, p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->templateKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p3, p1}, Li6/q;->a(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3, v0}, Li6/q;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p3, Li6/q;->a:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p1, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    new-array p3, p3, [Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, [Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    filled-new-array {p5}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const/4 p1, 0x0

    .line 115
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0, p2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public static synthetic makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V
    .locals 9

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->getLastNamespace(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v1, p2

    .line 13
    :goto_0
    and-int/lit8 v2, v0, 0x4

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    move-object v2, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v2, p3

    .line 20
    :goto_1
    and-int/lit8 v3, v0, 0x8

    .line 21
    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    move-object v3, v2

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move-object v3, p4

    .line 27
    :goto_2
    and-int/lit8 v4, v0, 0x10

    .line 28
    .line 29
    if-eqz v4, :cond_3

    .line 30
    .line 31
    const-string v4, "Expected"

    .line 32
    .line 33
    invoke-static {v4, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move-object v4, p5

    .line 39
    :goto_3
    and-int/lit8 v5, v0, 0x20

    .line 40
    .line 41
    if-eqz v5, :cond_4

    .line 42
    .line 43
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;

    .line 44
    .line 45
    goto :goto_4

    .line 46
    :cond_4
    move-object v5, p6

    .line 47
    :goto_4
    and-int/lit8 v6, v0, 0x40

    .line 48
    .line 49
    const/4 v7, 0x0

    .line 50
    if-eqz v6, :cond_5

    .line 51
    .line 52
    move-object v6, v7

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move-object/from16 v6, p7

    .line 55
    .line 56
    :goto_5
    and-int/lit16 v8, v0, 0x80

    .line 57
    .line 58
    if-eqz v8, :cond_6

    .line 59
    .line 60
    goto :goto_6

    .line 61
    :cond_6
    move-object/from16 v7, p8

    .line 62
    .line 63
    :goto_6
    and-int/lit16 v0, v0, 0x100

    .line 64
    .line 65
    if-eqz v0, :cond_7

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    new-array v0, v0, [Ljava/lang/String;

    .line 69
    .line 70
    move-object/from16 p11, v0

    .line 71
    .line 72
    :goto_7
    move-object p2, p0

    .line 73
    move-object p3, p1

    .line 74
    move-object p4, v1

    .line 75
    move-object p5, v2

    .line 76
    move-object p6, v3

    .line 77
    move-object/from16 p7, v4

    .line 78
    .line 79
    move-object/from16 p8, v5

    .line 80
    .line 81
    move-object/from16 p9, v6

    .line 82
    .line 83
    move-object/from16 p10, v7

    .line 84
    .line 85
    goto :goto_8

    .line 86
    :cond_7
    move-object/from16 p11, p9

    .line 87
    .line 88
    goto :goto_7

    .line 89
    :goto_8
    invoke-static/range {p2 .. p11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public static final makeGuaranteedTaskInfo(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cppName"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "javaName"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "baseName"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p3, "inheritedType"

    .line 22
    .line 23
    invoke-static {p4, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p3, "storageType"

    .line 27
    .line 28
    invoke-static {p5, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p3, "taskName"

    .line 32
    .line 33
    invoke-static {p6, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p3, "void"

    .line 37
    .line 38
    invoke-virtual {p1, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    move-object v5, p3

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v5, p2

    .line 47
    :goto_0
    sget-object v7, Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ErrorType$GuaranteedTask;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    move-object v4, p2

    .line 51
    move-object v2, p4

    .line 52
    move-object v3, p5

    .line 53
    move-object v0, p6

    .line 54
    move v6, p7

    .line 55
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->buildTaskBase(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/bindings/ErrorType;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p1, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    const/4 p4, 0x0

    .line 64
    if-eqz p3, :cond_1

    .line 65
    .line 66
    const/4 p3, 0x1

    .line 67
    new-array p3, p3, [Ljava/lang/String;

    .line 68
    .line 69
    const-string p5, "AMSCore::GuaranteedTask<>"

    .line 70
    .line 71
    aput-object p5, p3, p4

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    new-array p3, p4, [Ljava/lang/String;

    .line 75
    .line 76
    :goto_1
    new-instance p5, Li6/q;

    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    invoke-direct {p5, v0}, Li6/q;-><init>(I)V

    .line 80
    .line 81
    .line 82
    const-string v0, ", void"

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v2, "AMSCore::Task"

    .line 89
    .line 90
    invoke-static {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->templateKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p5, v0}, Li6/q;->a(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    const-string v0, "AMSCore::GuaranteedTask"

    .line 98
    .line 99
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->templateKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p5, p1}, Li6/q;->a(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p5, p3}, Li6/q;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p5, Li6/q;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    new-array p3, p3, [Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, [Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    filled-new-array {p6}, [Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0, p4}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0, p2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    const-string p1, "javaText(...)"

    .line 146
    .line 147
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    return-object p0
.end method

.method public static synthetic makeGuaranteedTaskInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;ZILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 6

    .line 1
    and-int/lit8 v0, p8, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->getLastNamespace(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, p2

    .line 11
    :goto_0
    and-int/lit8 v1, p8, 0x4

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    move-object v1, v0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object v1, p3

    .line 18
    :goto_1
    and-int/lit8 v2, p8, 0x8

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    move-object v2, v1

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    move-object v2, p4

    .line 25
    :goto_2
    and-int/lit8 v3, p8, 0x10

    .line 26
    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_3
    move-object v3, p5

    .line 33
    :goto_3
    and-int/lit8 v4, p8, 0x20

    .line 34
    .line 35
    if-eqz v4, :cond_4

    .line 36
    .line 37
    const-string v4, "GuaranteedTask"

    .line 38
    .line 39
    invoke-static {v1, v4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    goto :goto_4

    .line 44
    :cond_4
    move-object v4, p6

    .line 45
    :goto_4
    and-int/lit8 v5, p8, 0x40

    .line 46
    .line 47
    if-eqz v5, :cond_5

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    move p9, v5

    .line 51
    :goto_5
    move-object p2, p0

    .line 52
    move-object p3, p1

    .line 53
    move-object p4, v0

    .line 54
    move-object p5, v1

    .line 55
    move-object p6, v2

    .line 56
    move-object p7, v3

    .line 57
    move-object p8, v4

    .line 58
    goto :goto_6

    .line 59
    :cond_5
    move p9, p7

    .line 60
    goto :goto_5

    .line 61
    :goto_6
    invoke-static/range {p2 .. p9}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeGuaranteedTaskInfo(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method

.method public static final makeTaskAndExpectedInfo(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 14

    .line 1
    move-object/from16 v4, p4

    .line 2
    .line 3
    move-object/from16 v12, p11

    .line 4
    .line 5
    const-string v0, "<this>"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "cppName"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "javaName"

    .line 16
    .line 17
    move-object/from16 v2, p2

    .line 18
    .line 19
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "baseName"

    .line 23
    .line 24
    move-object/from16 v3, p3

    .line 25
    .line 26
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "inheritedType"

    .line 30
    .line 31
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "storageType"

    .line 35
    .line 36
    move-object/from16 v6, p5

    .line 37
    .line 38
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "expectedName"

    .line 42
    .line 43
    move-object/from16 v5, p6

    .line 44
    .line 45
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v0, "taskName"

    .line 49
    .line 50
    move-object/from16 v13, p7

    .line 51
    .line 52
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v0, "extraNames"

    .line 56
    .line 57
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/16 v10, 0x100

    .line 61
    .line 62
    const/4 v11, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    move-object v0, p0

    .line 65
    move-object v1, p1

    .line 66
    move-object/from16 v7, p9

    .line 67
    .line 68
    move-object/from16 v8, p10

    .line 69
    .line 70
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    if-nez v7, :cond_0

    .line 74
    .line 75
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ErrorType$DefaultError;

    .line 76
    .line 77
    :goto_0
    move-object v7, v0

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;

    .line 80
    .line 81
    invoke-direct {v0, v7}, Lcom/apple/mediaservices/amskit/bindings/ErrorType$CustomErrorType;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :goto_1
    const-string v0, "NativeExpected<"

    .line 86
    .line 87
    const/16 v1, 0x3e

    .line 88
    .line 89
    invoke-static {v1, v0, v4}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    move-object v1, p1

    .line 94
    move-object/from16 v3, p5

    .line 95
    .line 96
    move-object/from16 v5, p6

    .line 97
    .line 98
    move/from16 v6, p8

    .line 99
    .line 100
    move-object v2, v4

    .line 101
    move-object v4, v0

    .line 102
    move-object v0, v13

    .line 103
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->buildTaskBase(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/bindings/ErrorType;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    const-string v0, "void"

    .line 108
    .line 109
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    const/4 v3, 0x2

    .line 114
    if-eqz v0, :cond_1

    .line 115
    .line 116
    new-instance v0, Li6/q;

    .line 117
    .line 118
    invoke-direct {v0, v3}, Li6/q;-><init>(I)V

    .line 119
    .line 120
    .line 121
    const-string v4, "AMSCore::Task<>"

    .line 122
    .line 123
    invoke-virtual {v0, v4}, Li6/q;->a(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v12}, Li6/q;->b(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, v0, Li6/q;->a:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v0, Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    new-array v4, v4, [Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, [Ljava/lang/String;

    .line 144
    .line 145
    move-object v12, v0

    .line 146
    :cond_1
    new-instance v0, Li6/q;

    .line 147
    .line 148
    invoke-direct {v0, v3}, Li6/q;-><init>(I)V

    .line 149
    .line 150
    .line 151
    const-string v3, "AMSCore::Task"

    .line 152
    .line 153
    invoke-static {v3, p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->templateKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {v0, p1}, Li6/q;->a(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v12}, Li6/q;->b(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    iget-object p1, v0, Li6/q;->a:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast p1, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    new-array v0, v0, [Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    check-cast p1, [Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    filled-new-array/range {p7 .. p7}, [Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    const/4 p1, 0x0

    .line 192
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    const-string p1, "javaText(...)"

    .line 201
    .line 202
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    return-object p0
.end method

.method public static synthetic makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 12

    .line 1
    move/from16 v0, p12

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->getLastNamespace(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    move-object v2, p2

    .line 12
    and-int/lit8 p2, v0, 0x4

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    move-object v3, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move-object v3, p3

    .line 19
    :goto_0
    and-int/lit8 p2, v0, 0x8

    .line 20
    .line 21
    if-eqz p2, :cond_2

    .line 22
    .line 23
    move-object v4, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    move-object/from16 v4, p4

    .line 26
    .line 27
    :goto_1
    and-int/lit8 p2, v0, 0x10

    .line 28
    .line 29
    if-eqz p2, :cond_3

    .line 30
    .line 31
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;

    .line 32
    .line 33
    move-object v5, p2

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    move-object/from16 v5, p5

    .line 36
    .line 37
    :goto_2
    and-int/lit8 p2, v0, 0x20

    .line 38
    .line 39
    if-eqz p2, :cond_4

    .line 40
    .line 41
    const-string p2, "Expected"

    .line 42
    .line 43
    invoke-static {p2, v3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    move-object v6, p2

    .line 48
    goto :goto_3

    .line 49
    :cond_4
    move-object/from16 v6, p6

    .line 50
    .line 51
    :goto_3
    and-int/lit8 p2, v0, 0x40

    .line 52
    .line 53
    if-eqz p2, :cond_5

    .line 54
    .line 55
    const-string p2, "Task"

    .line 56
    .line 57
    invoke-static {v3, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    move-object v7, p2

    .line 62
    goto :goto_4

    .line 63
    :cond_5
    move-object/from16 v7, p7

    .line 64
    .line 65
    :goto_4
    and-int/lit16 p2, v0, 0x80

    .line 66
    .line 67
    const/4 p3, 0x0

    .line 68
    if-eqz p2, :cond_6

    .line 69
    .line 70
    move v8, p3

    .line 71
    goto :goto_5

    .line 72
    :cond_6
    move/from16 v8, p8

    .line 73
    .line 74
    :goto_5
    and-int/lit16 p2, v0, 0x100

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    if-eqz p2, :cond_7

    .line 78
    .line 79
    move-object v9, v1

    .line 80
    goto :goto_6

    .line 81
    :cond_7
    move-object/from16 v9, p9

    .line 82
    .line 83
    :goto_6
    and-int/lit16 p2, v0, 0x200

    .line 84
    .line 85
    if-eqz p2, :cond_8

    .line 86
    .line 87
    move-object v10, v1

    .line 88
    goto :goto_7

    .line 89
    :cond_8
    move-object/from16 v10, p10

    .line 90
    .line 91
    :goto_7
    and-int/lit16 p2, v0, 0x400

    .line 92
    .line 93
    if-eqz p2, :cond_9

    .line 94
    .line 95
    new-array p2, p3, [Ljava/lang/String;

    .line 96
    .line 97
    move-object v11, p2

    .line 98
    :goto_8
    move-object v0, p0

    .line 99
    move-object v1, p1

    .line 100
    goto :goto_9

    .line 101
    :cond_9
    move-object/from16 v11, p11

    .line 102
    .line 103
    goto :goto_8

    .line 104
    :goto_9
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method private static final templateKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, ">"

    .line 3
    .line 4
    invoke-static {p1, v1, v0}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x3c

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p0, " >"

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 p0, 0x3e

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    goto :goto_0
.end method
