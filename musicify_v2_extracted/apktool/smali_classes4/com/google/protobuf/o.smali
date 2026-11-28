.class public final Lcom/google/protobuf/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/f0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/o$c;,
        Lcom/google/protobuf/o$b;
    }
.end annotation


# static fields
.field public static final a:Ljava/util/HashSet;

.field public static final b:Lcom/google/protobuf/o$b;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lcom/google/protobuf/o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/protobuf/o;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/HashSet;

    .line 7
    .line 8
    const-string v6, "DescriptorForType"

    .line 9
    .line 10
    const-string v7, "InitializationErrorString"

    .line 11
    .line 12
    const-string v1, "Class"

    .line 13
    .line 14
    const-string v2, "DefaultInstanceForType"

    .line 15
    .line 16
    const-string v3, "ParserForType"

    .line 17
    .line 18
    const-string v4, "SerializedSize"

    .line 19
    .line 20
    const-string v5, "AllFields"

    .line 21
    .line 22
    const-string v8, "UnknownFields"

    .line 23
    .line 24
    const-string v9, "CachedSize"

    .line 25
    .line 26
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lcom/google/protobuf/o;->a:Ljava/util/HashSet;

    .line 38
    .line 39
    new-instance v0, Lcom/google/protobuf/o$b;

    .line 40
    .line 41
    invoke-direct {v0}, Lcom/google/protobuf/o$b;-><init>()V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lcom/google/protobuf/o;->b:Lcom/google/protobuf/o$b;

    .line 45
    .line 46
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c(Ljava/lang/Class;Lcom/google/protobuf/q$g;Lcom/google/protobuf/o$c;ZLcom/google/protobuf/m;)Lcom/google/protobuf/C;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 8
    .line 9
    iget v4, v3, Lcom/google/protobuf/q$k;->a:I

    .line 10
    .line 11
    iget-object v5, v2, Lcom/google/protobuf/o$c;->a:[Lcom/google/protobuf/r0;

    .line 12
    .line 13
    array-length v6, v5

    .line 14
    if-lt v4, v6, :cond_0

    .line 15
    .line 16
    mul-int/lit8 v6, v4, 0x2

    .line 17
    .line 18
    invoke-static {v5, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    check-cast v5, [Lcom/google/protobuf/r0;

    .line 23
    .line 24
    iput-object v5, v2, Lcom/google/protobuf/o$c;->a:[Lcom/google/protobuf/r0;

    .line 25
    .line 26
    :cond_0
    iget-object v5, v2, Lcom/google/protobuf/o$c;->a:[Lcom/google/protobuf/r0;

    .line 27
    .line 28
    aget-object v5, v5, v4

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    iget-object v3, v3, Lcom/google/protobuf/q$k;->b:Lcom/google/protobuf/p$n;

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/google/protobuf/p$n;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3, v6}, Lcom/google/protobuf/o;->k(Ljava/lang/String;Z)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-string v5, "_"

    .line 44
    .line 45
    invoke-static {v3, v5}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v7, "Case_"

    .line 50
    .line 51
    invoke-static {v3, v7}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    new-instance v7, Lcom/google/protobuf/r0;

    .line 56
    .line 57
    invoke-static {v0, v3}, Lcom/google/protobuf/o;->f(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-static {v0, v5}, Lcom/google/protobuf/o;->f(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-direct {v7, v3, v5}, Lcom/google/protobuf/r0;-><init>(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, v2, Lcom/google/protobuf/o$c;->a:[Lcom/google/protobuf/r0;

    .line 69
    .line 70
    aput-object v7, v2, v4

    .line 71
    .line 72
    move-object/from16 v17, v7

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    move-object/from16 v17, v5

    .line 76
    .line 77
    :goto_0
    invoke-static {v1}, Lcom/google/protobuf/o;->h(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/E;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    sget-object v2, Lcom/google/protobuf/o$a;->b:[I

    .line 82
    .line 83
    invoke-virtual {v11}, Lcom/google/protobuf/E;->a()Lcom/google/protobuf/M;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    aget v2, v2, v3

    .line 92
    .line 93
    iget-object v3, v1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 94
    .line 95
    packed-switch v2, :pswitch_data_0

    .line 96
    .line 97
    .line 98
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 99
    .line 100
    new-instance v1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    const-string v2, "Invalid type for oneof: "

    .line 103
    .line 104
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :pswitch_0
    :try_start_0
    iget-object v2, v1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 119
    .line 120
    sget-object v4, Lcom/google/protobuf/q$g$c;->GROUP:Lcom/google/protobuf/q$g$c;

    .line 121
    .line 122
    if-ne v2, v4, :cond_2

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iget-object v1, v1, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    goto :goto_1

    .line 135
    :cond_2
    invoke-virtual {v3}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    :goto_1
    invoke-static {v1}, Lcom/google/protobuf/o;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    new-array v2, v6, [Ljava/lang/Class;

    .line 144
    .line 145
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    goto :goto_2

    .line 154
    :catch_0
    move-exception v0

    .line 155
    new-instance v1, Ljava/lang/RuntimeException;

    .line 156
    .line 157
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    throw v1

    .line 161
    :pswitch_1
    const-class v0, Ljava/lang/String;

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :pswitch_2
    const-class v0, Ljava/lang/Long;

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :pswitch_3
    const-class v0, Ljava/lang/Integer;

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :pswitch_4
    const-class v0, Ljava/lang/Float;

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :pswitch_5
    const-class v0, Ljava/lang/Double;

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :pswitch_6
    const-class v0, Lcom/google/protobuf/h;

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :pswitch_7
    const-class v0, Ljava/lang/Boolean;

    .line 180
    .line 181
    :goto_2
    iget v10, v3, Lcom/google/protobuf/p$g;->c:I

    .line 182
    .line 183
    invoke-static {v10}, Lcom/google/protobuf/C;->a(I)V

    .line 184
    .line 185
    .line 186
    const-string v1, "oneofStoredType"

    .line 187
    .line 188
    invoke-static {v0, v1}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v11}, Lcom/google/protobuf/E;->o()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_3

    .line 196
    .line 197
    new-instance v8, Lcom/google/protobuf/C;

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    const/16 v21, 0x0

    .line 202
    .line 203
    const/4 v9, 0x0

    .line 204
    const/4 v12, 0x0

    .line 205
    const/4 v13, 0x0

    .line 206
    const/4 v14, 0x0

    .line 207
    const/4 v15, 0x0

    .line 208
    move/from16 v16, p3

    .line 209
    .line 210
    move-object/from16 v20, p4

    .line 211
    .line 212
    move-object/from16 v18, v0

    .line 213
    .line 214
    invoke-direct/range {v8 .. v21}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 215
    .line 216
    .line 217
    return-object v8

    .line 218
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 219
    .line 220
    new-instance v1, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    const-string v2, "Oneof is only supported for scalar fields. Field "

    .line 223
    .line 224
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v2, " is of type "

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw v0

    .line 246
    nop

    .line 247
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p0, v1}, Lcom/google/protobuf/o;->k(Ljava/lang/String;Z)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p0, "MemoizedSerializedSize"

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p1, p0}, Lcom/google/protobuf/o;->f(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static e(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/q$g$c;->GROUP:Lcom/google/protobuf/q$g$c;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    const/4 v0, 0x1

    .line 25
    invoke-static {p0, v0}, Lcom/google/protobuf/o;->k(Ljava/lang/String;Z)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Lcom/google/protobuf/o;->a:Ljava/util/HashSet;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const-string v0, "__"

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-string v0, "_"

    .line 41
    .line 42
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-static {p0, v2}, Lcom/google/protobuf/o;->k(Ljava/lang/String;Z)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p1, p0}, Lcom/google/protobuf/o;->f(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public static f(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Field;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v1, "Unable to find field "

    .line 9
    .line 10
    const-string v2, " in message class "

    .line 11
    .line 12
    invoke-static {v1, p1, v2}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public static g(Ljava/lang/Class;)Lcom/google/protobuf/d0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/google/protobuf/d0;"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "getDefaultInstance"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Class;

    .line 5
    .line 6
    invoke-virtual {p0, v0, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-array v1, v1, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/google/protobuf/d0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    return-object v0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v2, "Unable to get default instance for message class "

    .line 28
    .line 29
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v1, p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v1
.end method

.method public static h(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/E;
    .locals 3

    .line 1
    sget-object v0, Lcom/google/protobuf/o$a;->c:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "Unsupported field type: "

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :pswitch_0
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    sget-object p0, Lcom/google/protobuf/E;->UINT64:Lcom/google/protobuf/E;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    sget-object p0, Lcom/google/protobuf/E;->UINT64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_1
    sget-object p0, Lcom/google/protobuf/E;->UINT64_LIST:Lcom/google/protobuf/E;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_1
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    sget-object p0, Lcom/google/protobuf/E;->UINT32:Lcom/google/protobuf/E;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_3

    .line 71
    .line 72
    sget-object p0, Lcom/google/protobuf/E;->UINT32_LIST_PACKED:Lcom/google/protobuf/E;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_3
    sget-object p0, Lcom/google/protobuf/E;->UINT32_LIST:Lcom/google/protobuf/E;

    .line 76
    .line 77
    return-object p0

    .line 78
    :pswitch_2
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_4

    .line 83
    .line 84
    sget-object p0, Lcom/google/protobuf/E;->STRING_LIST:Lcom/google/protobuf/E;

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_4
    sget-object p0, Lcom/google/protobuf/E;->STRING:Lcom/google/protobuf/E;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_3
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_5

    .line 95
    .line 96
    sget-object p0, Lcom/google/protobuf/E;->SINT64:Lcom/google/protobuf/E;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_6

    .line 104
    .line 105
    sget-object p0, Lcom/google/protobuf/E;->SINT64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 106
    .line 107
    return-object p0

    .line 108
    :cond_6
    sget-object p0, Lcom/google/protobuf/E;->SINT64_LIST:Lcom/google/protobuf/E;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_4
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-nez v0, :cond_7

    .line 116
    .line 117
    sget-object p0, Lcom/google/protobuf/E;->SINT32:Lcom/google/protobuf/E;

    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-eqz p0, :cond_8

    .line 125
    .line 126
    sget-object p0, Lcom/google/protobuf/E;->SINT32_LIST_PACKED:Lcom/google/protobuf/E;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_8
    sget-object p0, Lcom/google/protobuf/E;->SINT32_LIST:Lcom/google/protobuf/E;

    .line 130
    .line 131
    return-object p0

    .line 132
    :pswitch_5
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_9

    .line 137
    .line 138
    sget-object p0, Lcom/google/protobuf/E;->SFIXED64:Lcom/google/protobuf/E;

    .line 139
    .line 140
    return-object p0

    .line 141
    :cond_9
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    if-eqz p0, :cond_a

    .line 146
    .line 147
    sget-object p0, Lcom/google/protobuf/E;->SFIXED64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 148
    .line 149
    return-object p0

    .line 150
    :cond_a
    sget-object p0, Lcom/google/protobuf/E;->SFIXED64_LIST:Lcom/google/protobuf/E;

    .line 151
    .line 152
    return-object p0

    .line 153
    :pswitch_6
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_b

    .line 158
    .line 159
    sget-object p0, Lcom/google/protobuf/E;->SFIXED32:Lcom/google/protobuf/E;

    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_c

    .line 167
    .line 168
    sget-object p0, Lcom/google/protobuf/E;->SFIXED32_LIST_PACKED:Lcom/google/protobuf/E;

    .line 169
    .line 170
    return-object p0

    .line 171
    :cond_c
    sget-object p0, Lcom/google/protobuf/E;->SFIXED32_LIST:Lcom/google/protobuf/E;

    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->s()Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_d

    .line 179
    .line 180
    sget-object p0, Lcom/google/protobuf/E;->MAP:Lcom/google/protobuf/E;

    .line 181
    .line 182
    return-object p0

    .line 183
    :cond_d
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 184
    .line 185
    .line 186
    move-result p0

    .line 187
    if-eqz p0, :cond_e

    .line 188
    .line 189
    sget-object p0, Lcom/google/protobuf/E;->MESSAGE_LIST:Lcom/google/protobuf/E;

    .line 190
    .line 191
    return-object p0

    .line 192
    :cond_e
    sget-object p0, Lcom/google/protobuf/E;->MESSAGE:Lcom/google/protobuf/E;

    .line 193
    .line 194
    return-object p0

    .line 195
    :pswitch_8
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-nez v0, :cond_f

    .line 200
    .line 201
    sget-object p0, Lcom/google/protobuf/E;->INT64:Lcom/google/protobuf/E;

    .line 202
    .line 203
    return-object p0

    .line 204
    :cond_f
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 205
    .line 206
    .line 207
    move-result p0

    .line 208
    if-eqz p0, :cond_10

    .line 209
    .line 210
    sget-object p0, Lcom/google/protobuf/E;->INT64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 211
    .line 212
    return-object p0

    .line 213
    :cond_10
    sget-object p0, Lcom/google/protobuf/E;->INT64_LIST:Lcom/google/protobuf/E;

    .line 214
    .line 215
    return-object p0

    .line 216
    :pswitch_9
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-nez v0, :cond_11

    .line 221
    .line 222
    sget-object p0, Lcom/google/protobuf/E;->INT32:Lcom/google/protobuf/E;

    .line 223
    .line 224
    return-object p0

    .line 225
    :cond_11
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 226
    .line 227
    .line 228
    move-result p0

    .line 229
    if-eqz p0, :cond_12

    .line 230
    .line 231
    sget-object p0, Lcom/google/protobuf/E;->INT32_LIST_PACKED:Lcom/google/protobuf/E;

    .line 232
    .line 233
    return-object p0

    .line 234
    :cond_12
    sget-object p0, Lcom/google/protobuf/E;->INT32_LIST:Lcom/google/protobuf/E;

    .line 235
    .line 236
    return-object p0

    .line 237
    :pswitch_a
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    if-eqz p0, :cond_13

    .line 242
    .line 243
    sget-object p0, Lcom/google/protobuf/E;->GROUP_LIST:Lcom/google/protobuf/E;

    .line 244
    .line 245
    return-object p0

    .line 246
    :cond_13
    sget-object p0, Lcom/google/protobuf/E;->GROUP:Lcom/google/protobuf/E;

    .line 247
    .line 248
    return-object p0

    .line 249
    :pswitch_b
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-nez v0, :cond_14

    .line 254
    .line 255
    sget-object p0, Lcom/google/protobuf/E;->FLOAT:Lcom/google/protobuf/E;

    .line 256
    .line 257
    return-object p0

    .line 258
    :cond_14
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 259
    .line 260
    .line 261
    move-result p0

    .line 262
    if-eqz p0, :cond_15

    .line 263
    .line 264
    sget-object p0, Lcom/google/protobuf/E;->FLOAT_LIST_PACKED:Lcom/google/protobuf/E;

    .line 265
    .line 266
    return-object p0

    .line 267
    :cond_15
    sget-object p0, Lcom/google/protobuf/E;->FLOAT_LIST:Lcom/google/protobuf/E;

    .line 268
    .line 269
    return-object p0

    .line 270
    :pswitch_c
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-nez v0, :cond_16

    .line 275
    .line 276
    sget-object p0, Lcom/google/protobuf/E;->FIXED64:Lcom/google/protobuf/E;

    .line 277
    .line 278
    return-object p0

    .line 279
    :cond_16
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 280
    .line 281
    .line 282
    move-result p0

    .line 283
    if-eqz p0, :cond_17

    .line 284
    .line 285
    sget-object p0, Lcom/google/protobuf/E;->FIXED64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 286
    .line 287
    return-object p0

    .line 288
    :cond_17
    sget-object p0, Lcom/google/protobuf/E;->FIXED64_LIST:Lcom/google/protobuf/E;

    .line 289
    .line 290
    return-object p0

    .line 291
    :pswitch_d
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-nez v0, :cond_18

    .line 296
    .line 297
    sget-object p0, Lcom/google/protobuf/E;->FIXED32:Lcom/google/protobuf/E;

    .line 298
    .line 299
    return-object p0

    .line 300
    :cond_18
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 301
    .line 302
    .line 303
    move-result p0

    .line 304
    if-eqz p0, :cond_19

    .line 305
    .line 306
    sget-object p0, Lcom/google/protobuf/E;->FIXED32_LIST_PACKED:Lcom/google/protobuf/E;

    .line 307
    .line 308
    return-object p0

    .line 309
    :cond_19
    sget-object p0, Lcom/google/protobuf/E;->FIXED32_LIST:Lcom/google/protobuf/E;

    .line 310
    .line 311
    return-object p0

    .line 312
    :pswitch_e
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    if-nez v0, :cond_1a

    .line 317
    .line 318
    sget-object p0, Lcom/google/protobuf/E;->ENUM:Lcom/google/protobuf/E;

    .line 319
    .line 320
    return-object p0

    .line 321
    :cond_1a
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 322
    .line 323
    .line 324
    move-result p0

    .line 325
    if-eqz p0, :cond_1b

    .line 326
    .line 327
    sget-object p0, Lcom/google/protobuf/E;->ENUM_LIST_PACKED:Lcom/google/protobuf/E;

    .line 328
    .line 329
    return-object p0

    .line 330
    :cond_1b
    sget-object p0, Lcom/google/protobuf/E;->ENUM_LIST:Lcom/google/protobuf/E;

    .line 331
    .line 332
    return-object p0

    .line 333
    :pswitch_f
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-nez v0, :cond_1c

    .line 338
    .line 339
    sget-object p0, Lcom/google/protobuf/E;->DOUBLE:Lcom/google/protobuf/E;

    .line 340
    .line 341
    return-object p0

    .line 342
    :cond_1c
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 343
    .line 344
    .line 345
    move-result p0

    .line 346
    if-eqz p0, :cond_1d

    .line 347
    .line 348
    sget-object p0, Lcom/google/protobuf/E;->DOUBLE_LIST_PACKED:Lcom/google/protobuf/E;

    .line 349
    .line 350
    return-object p0

    .line 351
    :cond_1d
    sget-object p0, Lcom/google/protobuf/E;->DOUBLE_LIST:Lcom/google/protobuf/E;

    .line 352
    .line 353
    return-object p0

    .line 354
    :pswitch_10
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 355
    .line 356
    .line 357
    move-result p0

    .line 358
    if-eqz p0, :cond_1e

    .line 359
    .line 360
    sget-object p0, Lcom/google/protobuf/E;->BYTES_LIST:Lcom/google/protobuf/E;

    .line 361
    .line 362
    return-object p0

    .line 363
    :cond_1e
    sget-object p0, Lcom/google/protobuf/E;->BYTES:Lcom/google/protobuf/E;

    .line 364
    .line 365
    return-object p0

    .line 366
    :pswitch_11
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-nez v0, :cond_1f

    .line 371
    .line 372
    sget-object p0, Lcom/google/protobuf/E;->BOOL:Lcom/google/protobuf/E;

    .line 373
    .line 374
    return-object p0

    .line 375
    :cond_1f
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 376
    .line 377
    .line 378
    move-result p0

    .line 379
    if-eqz p0, :cond_20

    .line 380
    .line 381
    sget-object p0, Lcom/google/protobuf/E;->BOOL_LIST_PACKED:Lcom/google/protobuf/E;

    .line 382
    .line 383
    return-object p0

    .line 384
    :cond_20
    sget-object p0, Lcom/google/protobuf/E;->BOOL_LIST:Lcom/google/protobuf/E;

    .line 385
    .line 386
    return-object p0

    .line 387
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static i(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/Class;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/q$g$c;->GROUP:Lcom/google/protobuf/q$g$c;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-static {p0}, Lcom/google/protobuf/o;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 29
    .line 30
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, p0, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    return-object p0

    .line 43
    :catch_0
    move-exception p0

    .line 44
    new-instance p1, Ljava/lang/RuntimeException;

    .line 45
    .line 46
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public static j(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/google/protobuf/o;->k(Ljava/lang/String;Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v2, "get"

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Character;->toUpperCase(C)C

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static k(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    add-int/2addr v1, v2

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    move v3, v1

    .line 14
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-ge v3, v4, :cond_4

    .line 19
    .line 20
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const/16 v5, 0x5f

    .line 25
    .line 26
    if-ne v4, v5, :cond_0

    .line 27
    .line 28
    :goto_1
    move p1, v2

    .line 29
    goto :goto_2

    .line 30
    :cond_0
    invoke-static {v4}, Ljava/lang/Character;->isDigit(C)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-static {v4}, Ljava/lang/Character;->toUpperCase(C)C

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    move p1, v1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    if-nez v3, :cond_3

    .line 52
    .line 53
    invoke-static {v4}, Ljava/lang/Character;->toLowerCase(C)C

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lcom/google/protobuf/e0;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/google/protobuf/e0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-class v1, Lcom/google/protobuf/I;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1c

    .line 10
    .line 11
    invoke-static {v0}, Lcom/google/protobuf/o;->g(Ljava/lang/Class;)Lcom/google/protobuf/d0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/google/protobuf/o$a;->a:[I

    .line 20
    .line 21
    iget-object v3, v1, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    aget v2, v2, v3

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x2

    .line 36
    if-eq v2, v3, :cond_6

    .line 37
    .line 38
    if-ne v2, v6, :cond_5

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    new-instance v6, Lcom/google/protobuf/F0$a;

    .line 49
    .line 50
    invoke-direct {v6, v2}, Lcom/google/protobuf/F0$a;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lcom/google/protobuf/o;->g(Ljava/lang/Class;)Lcom/google/protobuf/d0;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iput-object v2, v6, Lcom/google/protobuf/F0$a;->f:Lcom/google/protobuf/d0;

    .line 58
    .line 59
    sget-object v2, Lcom/google/protobuf/u0;->PROTO3:Lcom/google/protobuf/u0;

    .line 60
    .line 61
    const-string v7, "syntax"

    .line 62
    .line 63
    invoke-static {v2, v7}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iput-object v2, v6, Lcom/google/protobuf/F0$a;->b:Lcom/google/protobuf/u0;

    .line 67
    .line 68
    new-instance v2, Lcom/google/protobuf/o$c;

    .line 69
    .line 70
    invoke-direct {v2}, Lcom/google/protobuf/o$c;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-ge v4, v7, :cond_4

    .line 79
    .line 80
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    check-cast v7, Lcom/google/protobuf/q$g;

    .line 85
    .line 86
    iget-object v8, v7, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 87
    .line 88
    if-eqz v8, :cond_0

    .line 89
    .line 90
    invoke-virtual {v8}, Lcom/google/protobuf/q$k;->o()Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-nez v8, :cond_0

    .line 95
    .line 96
    invoke-static {v0, v7, v2, v3, v5}, Lcom/google/protobuf/o;->c(Ljava/lang/Class;Lcom/google/protobuf/q$g;Lcom/google/protobuf/o$c;ZLcom/google/protobuf/m;)Lcom/google/protobuf/C;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v6, v7}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_0
    invoke-virtual {v7}, Lcom/google/protobuf/q$g;->s()Z

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    iget-object v9, v7, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 109
    .line 110
    if-eqz v8, :cond_1

    .line 111
    .line 112
    invoke-static {v7, v0}, Lcom/google/protobuf/o;->e(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    iget v8, v9, Lcom/google/protobuf/p$g;->c:I

    .line 117
    .line 118
    invoke-virtual {v9}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    invoke-static {v0, v9}, Lcom/google/protobuf/B0;->x(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-static {v7, v8, v9, v5}, Lcom/google/protobuf/C;->g(Ljava/lang/reflect/Field;ILjava/lang/Object;Lcom/google/protobuf/K$e;)Lcom/google/protobuf/C;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {v6, v7}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    invoke-virtual {v7}, Lcom/google/protobuf/q$g;->i()Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_2

    .line 139
    .line 140
    iget-object v8, v7, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 141
    .line 142
    invoke-virtual {v8}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    sget-object v10, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 147
    .line 148
    if-ne v8, v10, :cond_2

    .line 149
    .line 150
    invoke-static {v7, v0}, Lcom/google/protobuf/o;->e(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    iget v9, v9, Lcom/google/protobuf/p$g;->c:I

    .line 155
    .line 156
    invoke-static {v7}, Lcom/google/protobuf/o;->h(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/E;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-static {v7, v0}, Lcom/google/protobuf/o;->i(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-static {v8, v9, v10, v7}, Lcom/google/protobuf/C;->o(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;)Lcom/google/protobuf/C;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {v6, v7}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 169
    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_2
    invoke-virtual {v7}, Lcom/google/protobuf/q$g;->k()Z

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    if-eqz v8, :cond_3

    .line 177
    .line 178
    invoke-static {v7, v0}, Lcom/google/protobuf/o;->e(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    iget v9, v9, Lcom/google/protobuf/p$g;->c:I

    .line 183
    .line 184
    invoke-static {v7}, Lcom/google/protobuf/o;->h(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/E;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    invoke-static {v7, v0}, Lcom/google/protobuf/o;->d(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    invoke-static {v8, v9, v10, v7}, Lcom/google/protobuf/C;->n(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/reflect/Field;)Lcom/google/protobuf/C;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    invoke-virtual {v6, v7}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 197
    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_3
    invoke-static {v7, v0}, Lcom/google/protobuf/o;->e(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    iget v9, v9, Lcom/google/protobuf/p$g;->c:I

    .line 205
    .line 206
    invoke-static {v7}, Lcom/google/protobuf/o;->h(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/E;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    invoke-static {v8, v9, v7, v3}, Lcom/google/protobuf/C;->e(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Z)Lcom/google/protobuf/C;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-virtual {v6, v7}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 215
    .line 216
    .line 217
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 218
    .line 219
    goto/16 :goto_0

    .line 220
    .line 221
    :cond_4
    invoke-virtual {v6}, Lcom/google/protobuf/F0$a;->a()Lcom/google/protobuf/F0;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    return-object v0

    .line 226
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 227
    .line 228
    new-instance v2, Ljava/lang/StringBuilder;

    .line 229
    .line 230
    const-string v3, "Unsupported syntax: "

    .line 231
    .line 232
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-object v1, v1, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 236
    .line 237
    invoke-virtual {v1}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw v0

    .line 252
    :cond_6
    invoke-virtual {v1}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    new-instance v8, Lcom/google/protobuf/F0$a;

    .line 261
    .line 262
    invoke-direct {v8, v7}, Lcom/google/protobuf/F0$a;-><init>(I)V

    .line 263
    .line 264
    .line 265
    invoke-static {v0}, Lcom/google/protobuf/o;->g(Ljava/lang/Class;)Lcom/google/protobuf/d0;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    iput-object v7, v8, Lcom/google/protobuf/F0$a;->f:Lcom/google/protobuf/d0;

    .line 270
    .line 271
    sget-object v7, Lcom/google/protobuf/u0;->PROTO2:Lcom/google/protobuf/u0;

    .line 272
    .line 273
    const-string v9, "syntax"

    .line 274
    .line 275
    invoke-static {v7, v9}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    iput-object v7, v8, Lcom/google/protobuf/F0$a;->b:Lcom/google/protobuf/u0;

    .line 279
    .line 280
    iget-object v1, v1, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 281
    .line 282
    invoke-virtual {v1}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    iget-boolean v1, v1, Lcom/google/protobuf/p$k;->c:Z

    .line 287
    .line 288
    iput-boolean v1, v8, Lcom/google/protobuf/F0$a;->d:Z

    .line 289
    .line 290
    new-instance v1, Lcom/google/protobuf/o$c;

    .line 291
    .line 292
    invoke-direct {v1}, Lcom/google/protobuf/o$c;-><init>()V

    .line 293
    .line 294
    .line 295
    move/from16 v17, v3

    .line 296
    .line 297
    move-object v9, v5

    .line 298
    const/4 v7, 0x0

    .line 299
    const/4 v10, 0x0

    .line 300
    :goto_2
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 301
    .line 302
    .line 303
    move-result v11

    .line 304
    if-ge v7, v11, :cond_15

    .line 305
    .line 306
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v11

    .line 310
    check-cast v11, Lcom/google/protobuf/q$g;

    .line 311
    .line 312
    iget-object v12, v11, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 313
    .line 314
    iget-object v12, v12, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 315
    .line 316
    invoke-virtual {v12}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 317
    .line 318
    .line 319
    move-result-object v12

    .line 320
    iget-boolean v12, v12, Lcom/google/protobuf/p$j;->g:Z

    .line 321
    .line 322
    iget-object v13, v11, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 323
    .line 324
    invoke-virtual {v13}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 325
    .line 326
    .line 327
    move-result-object v13

    .line 328
    sget-object v14, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 329
    .line 330
    if-ne v13, v14, :cond_7

    .line 331
    .line 332
    new-instance v13, Lcom/google/protobuf/m;

    .line 333
    .line 334
    invoke-direct {v13, v11}, Lcom/google/protobuf/m;-><init>(Lcom/google/protobuf/q$g;)V

    .line 335
    .line 336
    .line 337
    goto :goto_3

    .line 338
    :cond_7
    move-object v13, v5

    .line 339
    :goto_3
    iget-object v15, v11, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 340
    .line 341
    if-eqz v15, :cond_8

    .line 342
    .line 343
    invoke-static {v0, v11, v1, v12, v13}, Lcom/google/protobuf/o;->c(Ljava/lang/Class;Lcom/google/protobuf/q$g;Lcom/google/protobuf/o$c;ZLcom/google/protobuf/m;)Lcom/google/protobuf/C;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    invoke-virtual {v8, v11}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 348
    .line 349
    .line 350
    move/from16 v3, v17

    .line 351
    .line 352
    goto/16 :goto_5

    .line 353
    .line 354
    :cond_8
    invoke-static {v11, v0}, Lcom/google/protobuf/o;->e(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 355
    .line 356
    .line 357
    move-result-object v15

    .line 358
    iget-object v3, v11, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 359
    .line 360
    iget v3, v3, Lcom/google/protobuf/p$g;->c:I

    .line 361
    .line 362
    invoke-static {v11}, Lcom/google/protobuf/o;->h(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/E;

    .line 363
    .line 364
    .line 365
    move-result-object v21

    .line 366
    invoke-virtual {v11}, Lcom/google/protobuf/q$g;->s()Z

    .line 367
    .line 368
    .line 369
    move-result v16

    .line 370
    if-eqz v16, :cond_a

    .line 371
    .line 372
    invoke-virtual {v11}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 373
    .line 374
    .line 375
    move-result-object v12

    .line 376
    invoke-virtual {v12, v6}, Lcom/google/protobuf/q$b;->q(I)Lcom/google/protobuf/q$g;

    .line 377
    .line 378
    .line 379
    move-result-object v12

    .line 380
    iget-object v4, v12, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 381
    .line 382
    invoke-virtual {v4}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    if-ne v4, v14, :cond_9

    .line 387
    .line 388
    new-instance v13, Lcom/google/protobuf/n;

    .line 389
    .line 390
    invoke-direct {v13, v12}, Lcom/google/protobuf/n;-><init>(Lcom/google/protobuf/q$g;)V

    .line 391
    .line 392
    .line 393
    :cond_9
    iget-object v4, v11, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 394
    .line 395
    invoke-virtual {v4}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v4

    .line 399
    invoke-static {v0, v4}, Lcom/google/protobuf/B0;->x(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    invoke-static {v15, v3, v4, v13}, Lcom/google/protobuf/C;->g(Ljava/lang/reflect/Field;ILjava/lang/Object;Lcom/google/protobuf/K$e;)Lcom/google/protobuf/C;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    invoke-virtual {v8, v3}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_6

    .line 411
    .line 412
    :cond_a
    invoke-virtual {v11}, Lcom/google/protobuf/q$g;->i()Z

    .line 413
    .line 414
    .line 415
    move-result v4

    .line 416
    if-eqz v4, :cond_f

    .line 417
    .line 418
    if-eqz v13, :cond_c

    .line 419
    .line 420
    invoke-virtual {v11}, Lcom/google/protobuf/q$g;->k()Z

    .line 421
    .line 422
    .line 423
    move-result v4

    .line 424
    if-eqz v4, :cond_b

    .line 425
    .line 426
    invoke-static {v11, v0}, Lcom/google/protobuf/o;->d(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 427
    .line 428
    .line 429
    move-result-object v31

    .line 430
    invoke-static {v3}, Lcom/google/protobuf/C;->a(I)V

    .line 431
    .line 432
    .line 433
    const-string v4, "field"

    .line 434
    .line 435
    invoke-static {v15, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    new-instance v18, Lcom/google/protobuf/C;

    .line 439
    .line 440
    const/16 v28, 0x0

    .line 441
    .line 442
    const/16 v29, 0x0

    .line 443
    .line 444
    const/16 v22, 0x0

    .line 445
    .line 446
    const/16 v23, 0x0

    .line 447
    .line 448
    const/16 v24, 0x0

    .line 449
    .line 450
    const/16 v25, 0x0

    .line 451
    .line 452
    const/16 v26, 0x0

    .line 453
    .line 454
    const/16 v27, 0x0

    .line 455
    .line 456
    move/from16 v20, v3

    .line 457
    .line 458
    move-object/from16 v30, v13

    .line 459
    .line 460
    move-object/from16 v19, v15

    .line 461
    .line 462
    invoke-direct/range {v18 .. v31}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 463
    .line 464
    .line 465
    move-object/from16 v3, v18

    .line 466
    .line 467
    invoke-virtual {v8, v3}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 468
    .line 469
    .line 470
    goto/16 :goto_6

    .line 471
    .line 472
    :cond_b
    move/from16 v20, v3

    .line 473
    .line 474
    move-object/from16 v30, v13

    .line 475
    .line 476
    move-object v12, v15

    .line 477
    move-object/from16 v14, v21

    .line 478
    .line 479
    invoke-static/range {v20 .. v20}, Lcom/google/protobuf/C;->a(I)V

    .line 480
    .line 481
    .line 482
    const-string v3, "field"

    .line 483
    .line 484
    invoke-static {v12, v3}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    new-instance v18, Lcom/google/protobuf/C;

    .line 488
    .line 489
    const/16 v29, 0x0

    .line 490
    .line 491
    const/16 v31, 0x0

    .line 492
    .line 493
    const/16 v22, 0x0

    .line 494
    .line 495
    const/16 v23, 0x0

    .line 496
    .line 497
    const/16 v24, 0x0

    .line 498
    .line 499
    const/16 v25, 0x0

    .line 500
    .line 501
    const/16 v26, 0x0

    .line 502
    .line 503
    const/16 v27, 0x0

    .line 504
    .line 505
    const/16 v28, 0x0

    .line 506
    .line 507
    move-object/from16 v19, v12

    .line 508
    .line 509
    invoke-direct/range {v18 .. v31}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 510
    .line 511
    .line 512
    move-object/from16 v3, v18

    .line 513
    .line 514
    invoke-virtual {v8, v3}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 515
    .line 516
    .line 517
    goto/16 :goto_6

    .line 518
    .line 519
    :cond_c
    move v13, v3

    .line 520
    move-object v3, v15

    .line 521
    move-object/from16 v14, v21

    .line 522
    .line 523
    iget-object v4, v11, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 524
    .line 525
    invoke-virtual {v4}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    sget-object v15, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 530
    .line 531
    if-ne v4, v15, :cond_d

    .line 532
    .line 533
    invoke-static {v11, v0}, Lcom/google/protobuf/o;->i(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/Class;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    invoke-static {v3, v13, v14, v4}, Lcom/google/protobuf/C;->o(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;)Lcom/google/protobuf/C;

    .line 538
    .line 539
    .line 540
    move-result-object v3

    .line 541
    invoke-virtual {v8, v3}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 542
    .line 543
    .line 544
    goto/16 :goto_6

    .line 545
    .line 546
    :cond_d
    invoke-virtual {v11}, Lcom/google/protobuf/q$g;->k()Z

    .line 547
    .line 548
    .line 549
    move-result v4

    .line 550
    if-eqz v4, :cond_e

    .line 551
    .line 552
    invoke-static {v11, v0}, Lcom/google/protobuf/o;->d(Lcom/google/protobuf/q$g;Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 553
    .line 554
    .line 555
    move-result-object v4

    .line 556
    invoke-static {v3, v13, v14, v4}, Lcom/google/protobuf/C;->n(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/reflect/Field;)Lcom/google/protobuf/C;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    invoke-virtual {v8, v3}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_6

    .line 564
    .line 565
    :cond_e
    invoke-static {v3, v13, v14, v12}, Lcom/google/protobuf/C;->e(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Z)Lcom/google/protobuf/C;

    .line 566
    .line 567
    .line 568
    move-result-object v3

    .line 569
    invoke-virtual {v8, v3}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 570
    .line 571
    .line 572
    goto/16 :goto_6

    .line 573
    .line 574
    :cond_f
    move-object/from16 v30, v13

    .line 575
    .line 576
    move-object/from16 v14, v21

    .line 577
    .line 578
    move v13, v3

    .line 579
    move-object v3, v15

    .line 580
    if-nez v9, :cond_10

    .line 581
    .line 582
    new-instance v4, Ljava/lang/StringBuilder;

    .line 583
    .line 584
    const-string v9, "bitField"

    .line 585
    .line 586
    invoke-direct {v4, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    const-string v9, "_"

    .line 593
    .line 594
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    invoke-static {v0, v4}, Lcom/google/protobuf/o;->f(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 602
    .line 603
    .line 604
    move-result-object v9

    .line 605
    :cond_10
    invoke-virtual {v11}, Lcom/google/protobuf/q$g;->v()Z

    .line 606
    .line 607
    .line 608
    move-result v4

    .line 609
    if-eqz v4, :cond_12

    .line 610
    .line 611
    invoke-static {v13}, Lcom/google/protobuf/C;->a(I)V

    .line 612
    .line 613
    .line 614
    const-string v4, "field"

    .line 615
    .line 616
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    const-string v4, "fieldType"

    .line 620
    .line 621
    invoke-static {v14, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    const-string v4, "presenceField"

    .line 625
    .line 626
    invoke-static {v9, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    if-eqz v17, :cond_11

    .line 630
    .line 631
    add-int/lit8 v4, v17, -0x1

    .line 632
    .line 633
    and-int v4, v17, v4

    .line 634
    .line 635
    if-nez v4, :cond_11

    .line 636
    .line 637
    new-instance v11, Lcom/google/protobuf/C;

    .line 638
    .line 639
    const/16 v22, 0x0

    .line 640
    .line 641
    const/16 v24, 0x0

    .line 642
    .line 643
    const/4 v15, 0x0

    .line 644
    const/16 v18, 0x1

    .line 645
    .line 646
    const/16 v20, 0x0

    .line 647
    .line 648
    const/16 v21, 0x0

    .line 649
    .line 650
    move-object/from16 v16, v9

    .line 651
    .line 652
    move/from16 v19, v12

    .line 653
    .line 654
    move-object/from16 v23, v30

    .line 655
    .line 656
    move-object v12, v3

    .line 657
    invoke-direct/range {v11 .. v24}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 658
    .line 659
    .line 660
    move/from16 v3, v17

    .line 661
    .line 662
    invoke-virtual {v8, v11}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 663
    .line 664
    .line 665
    move-object/from16 v16, v9

    .line 666
    .line 667
    goto :goto_4

    .line 668
    :cond_11
    move/from16 v3, v17

    .line 669
    .line 670
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 671
    .line 672
    const-string v1, "presenceMask must have exactly one bit set: "

    .line 673
    .line 674
    invoke-static {v3, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v1

    .line 678
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    throw v0

    .line 682
    :cond_12
    move/from16 v19, v12

    .line 683
    .line 684
    move/from16 v20, v13

    .line 685
    .line 686
    move-object v12, v3

    .line 687
    move/from16 v3, v17

    .line 688
    .line 689
    invoke-static/range {v20 .. v20}, Lcom/google/protobuf/C;->a(I)V

    .line 690
    .line 691
    .line 692
    const-string v4, "field"

    .line 693
    .line 694
    invoke-static {v12, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    const-string v4, "fieldType"

    .line 698
    .line 699
    invoke-static {v14, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    const-string v4, "presenceField"

    .line 703
    .line 704
    invoke-static {v9, v4}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    if-eqz v3, :cond_14

    .line 708
    .line 709
    add-int/lit8 v17, v3, -0x1

    .line 710
    .line 711
    and-int v4, v3, v17

    .line 712
    .line 713
    if-nez v4, :cond_14

    .line 714
    .line 715
    new-instance v11, Lcom/google/protobuf/C;

    .line 716
    .line 717
    const/16 v22, 0x0

    .line 718
    .line 719
    const/16 v24, 0x0

    .line 720
    .line 721
    const/4 v15, 0x0

    .line 722
    const/16 v18, 0x0

    .line 723
    .line 724
    move/from16 v13, v20

    .line 725
    .line 726
    const/16 v20, 0x0

    .line 727
    .line 728
    const/16 v21, 0x0

    .line 729
    .line 730
    move/from16 v17, v3

    .line 731
    .line 732
    move-object/from16 v16, v9

    .line 733
    .line 734
    move-object/from16 v23, v30

    .line 735
    .line 736
    invoke-direct/range {v11 .. v24}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v8, v11}, Lcom/google/protobuf/F0$a;->b(Lcom/google/protobuf/C;)V

    .line 740
    .line 741
    .line 742
    :goto_4
    move-object/from16 v9, v16

    .line 743
    .line 744
    :goto_5
    shl-int/lit8 v17, v3, 0x1

    .line 745
    .line 746
    if-nez v17, :cond_13

    .line 747
    .line 748
    add-int/lit8 v10, v10, 0x1

    .line 749
    .line 750
    move-object v9, v5

    .line 751
    const/16 v17, 0x1

    .line 752
    .line 753
    :cond_13
    :goto_6
    add-int/lit8 v7, v7, 0x1

    .line 754
    .line 755
    const/4 v3, 0x1

    .line 756
    goto/16 :goto_2

    .line 757
    .line 758
    :cond_14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 759
    .line 760
    const-string v1, "presenceMask must have exactly one bit set: "

    .line 761
    .line 762
    invoke-static {v3, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v1

    .line 766
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 767
    .line 768
    .line 769
    throw v0

    .line 770
    :cond_15
    new-instance v0, Ljava/util/ArrayList;

    .line 771
    .line 772
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 773
    .line 774
    .line 775
    const/4 v1, 0x0

    .line 776
    :goto_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 777
    .line 778
    .line 779
    move-result v3

    .line 780
    if-ge v1, v3, :cond_1a

    .line 781
    .line 782
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object v3

    .line 786
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 787
    .line 788
    invoke-virtual {v3}, Lcom/google/protobuf/q$g;->v()Z

    .line 789
    .line 790
    .line 791
    move-result v4

    .line 792
    if-nez v4, :cond_18

    .line 793
    .line 794
    iget-object v4, v3, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 795
    .line 796
    invoke-virtual {v4}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 797
    .line 798
    .line 799
    move-result-object v4

    .line 800
    sget-object v5, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 801
    .line 802
    if-ne v4, v5, :cond_19

    .line 803
    .line 804
    invoke-virtual {v3}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 805
    .line 806
    .line 807
    move-result-object v4

    .line 808
    sget-object v5, Lcom/google/protobuf/o;->b:Lcom/google/protobuf/o$b;

    .line 809
    .line 810
    iget-object v6, v5, Lcom/google/protobuf/o$b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 811
    .line 812
    invoke-virtual {v6, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v6

    .line 816
    check-cast v6, Ljava/lang/Boolean;

    .line 817
    .line 818
    if-eqz v6, :cond_16

    .line 819
    .line 820
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 821
    .line 822
    .line 823
    move-result v4

    .line 824
    goto :goto_8

    .line 825
    :cond_16
    monitor-enter v5

    .line 826
    :try_start_0
    iget-object v6, v5, Lcom/google/protobuf/o$b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 827
    .line 828
    invoke-virtual {v6, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v6

    .line 832
    check-cast v6, Ljava/lang/Boolean;

    .line 833
    .line 834
    if-eqz v6, :cond_17

    .line 835
    .line 836
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    monitor-exit v5

    .line 841
    goto :goto_8

    .line 842
    :catchall_0
    move-exception v0

    .line 843
    goto :goto_9

    .line 844
    :cond_17
    invoke-virtual {v5, v4}, Lcom/google/protobuf/o$b;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/o$b$a;

    .line 845
    .line 846
    .line 847
    move-result-object v4

    .line 848
    iget-object v4, v4, Lcom/google/protobuf/o$b$a;->d:Lcom/google/protobuf/o$b$b;

    .line 849
    .line 850
    iget-boolean v4, v4, Lcom/google/protobuf/o$b$b;->b:Z

    .line 851
    .line 852
    monitor-exit v5

    .line 853
    :goto_8
    if-eqz v4, :cond_19

    .line 854
    .line 855
    goto :goto_a

    .line 856
    :goto_9
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 857
    throw v0

    .line 858
    :cond_18
    :goto_a
    iget-object v3, v3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 859
    .line 860
    iget v3, v3, Lcom/google/protobuf/p$g;->c:I

    .line 861
    .line 862
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 863
    .line 864
    .line 865
    move-result-object v3

    .line 866
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    :cond_19
    add-int/lit8 v1, v1, 0x1

    .line 870
    .line 871
    goto :goto_7

    .line 872
    :cond_1a
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 873
    .line 874
    .line 875
    move-result v1

    .line 876
    new-array v1, v1, [I

    .line 877
    .line 878
    const/4 v4, 0x0

    .line 879
    :goto_b
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 880
    .line 881
    .line 882
    move-result v2

    .line 883
    if-ge v4, v2, :cond_1b

    .line 884
    .line 885
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v2

    .line 889
    check-cast v2, Ljava/lang/Integer;

    .line 890
    .line 891
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 892
    .line 893
    .line 894
    move-result v2

    .line 895
    aput v2, v1, v4

    .line 896
    .line 897
    add-int/lit8 v4, v4, 0x1

    .line 898
    .line 899
    goto :goto_b

    .line 900
    :cond_1b
    iput-object v1, v8, Lcom/google/protobuf/F0$a;->e:[I

    .line 901
    .line 902
    invoke-virtual {v8}, Lcom/google/protobuf/F0$a;->a()Lcom/google/protobuf/F0;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    return-object v0

    .line 907
    :cond_1c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 908
    .line 909
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v0

    .line 913
    const-string v2, "Unsupported message type: "

    .line 914
    .line 915
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    throw v1
.end method

.method public final b(Ljava/lang/Class;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/google/protobuf/I;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
