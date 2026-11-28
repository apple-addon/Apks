.class public Lcom/sun/jersey/core/spi/component/ComponentInjector;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field protected final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field protected final ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/InjectableProviderContext;",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->c:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method

.method private setFieldValue(Ljava/lang/Object;Ljava/lang/reflect/Field;Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1, p3}, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;-><init>(Lcom/sun/jersey/core/spi/component/ComponentInjector;Ljava/lang/reflect/Field;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private setMethodValue(Ljava/lang/Object;Lcom/sun/jersey/core/reflection/AnnotatedMethod;Ljava/lang/Object;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p2}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getMethod()Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p3, v0, v1

    .line 10
    .line 11
    invoke-virtual {p2, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance p2, Ljava/lang/RuntimeException;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    throw p2
.end method


# virtual methods
.method public inject(Ljava/lang/Object;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v8, Lcom/sun/jersey/core/spi/component/AnnotatedContext;

    .line 6
    .line 7
    invoke-direct {v8}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->c:Ljava/lang/Class;

    .line 11
    .line 12
    move-object v9, v2

    .line 13
    :goto_0
    const-class v2, Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v10, 0x1

    .line 16
    const/4 v11, 0x0

    .line 17
    if-eq v9, v2, :cond_5

    .line 18
    .line 19
    invoke-virtual {v9}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 20
    .line 21
    .line 22
    move-result-object v12

    .line 23
    array-length v13, v12

    .line 24
    const/4 v14, 0x0

    .line 25
    :goto_1
    if-ge v14, v13, :cond_4

    .line 26
    .line 27
    aget-object v15, v12, v14

    .line 28
    .line 29
    invoke-virtual {v8, v15}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->setAccessibleObject(Ljava/lang/reflect/AccessibleObject;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v15}, Ljava/lang/reflect/AccessibleObject;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    invoke-virtual {v8, v7}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->setAnnotations([Ljava/lang/annotation/Annotation;)V

    .line 37
    .line 38
    .line 39
    array-length v6, v7

    .line 40
    const/4 v5, 0x0

    .line 41
    const/16 v16, 0x0

    .line 42
    .line 43
    :goto_2
    if-ge v5, v6, :cond_2

    .line 44
    .line 45
    aget-object v17, v7, v5

    .line 46
    .line 47
    iget-object v2, v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 48
    .line 49
    invoke-interface/range {v17 .. v17}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v15}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    .line 54
    .line 55
    .line 56
    move-result-object v18

    .line 57
    sget-object v19, Lcom/sun/jersey/core/spi/component/ComponentScope;->UNDEFINED_SINGLETON:Ljava/util/List;

    .line 58
    .line 59
    move-object v4, v8

    .line 60
    move/from16 v20, v5

    .line 61
    .line 62
    move-object/from16 v5, v17

    .line 63
    .line 64
    move/from16 v21, v6

    .line 65
    .line 66
    move-object/from16 v6, v18

    .line 67
    .line 68
    move-object/from16 v18, v7

    .line 69
    .line 70
    move-object/from16 v7, v19

    .line 71
    .line 72
    invoke-interface/range {v2 .. v7}, Lcom/sun/jersey/spi/inject/InjectableProviderContext;->getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/Injectable;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_0

    .line 77
    .line 78
    invoke-interface {v2}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-direct {v0, v1, v15, v2}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->setFieldValue(Ljava/lang/Object;Ljava/lang/reflect/Field;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_0
    iget-object v2, v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 87
    .line 88
    invoke-interface/range {v17 .. v17}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v15}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-interface {v2, v3, v4}, Lcom/sun/jersey/spi/inject/InjectableProviderContext;->isAnnotationRegistered(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_1

    .line 105
    .line 106
    const/16 v16, 0x1

    .line 107
    .line 108
    :cond_1
    add-int/lit8 v5, v20, 0x1

    .line 109
    .line 110
    move-object/from16 v7, v18

    .line 111
    .line 112
    move/from16 v6, v21

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_2
    if-eqz v16, :cond_3

    .line 116
    .line 117
    invoke-static {v15}, Lcom/sun/jersey/spi/inject/Errors;->missingDependency(Ljava/lang/reflect/Field;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    :goto_3
    add-int/lit8 v14, v14, 0x1

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    invoke-virtual {v9}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    goto :goto_0

    .line 128
    :cond_5
    new-instance v2, Lcom/sun/jersey/core/reflection/MethodList;

    .line 129
    .line 130
    iget-object v3, v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->c:Ljava/lang/Class;

    .line 131
    .line 132
    invoke-virtual {v3}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-direct {v2, v3}, Lcom/sun/jersey/core/reflection/MethodList;-><init>([Ljava/lang/reflect/Method;)V

    .line 137
    .line 138
    .line 139
    const-class v3, Ljavax/ws/rs/HttpMethod;

    .line 140
    .line 141
    invoke-virtual {v2, v3}, Lcom/sun/jersey/core/reflection/MethodList;->hasNotMetaAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const-class v3, Ljavax/ws/rs/Path;

    .line 146
    .line 147
    invoke-virtual {v2, v3}, Lcom/sun/jersey/core/reflection/MethodList;->hasNotAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v2, v10}, Lcom/sun/jersey/core/reflection/MethodList;->hasNumParams(I)Lcom/sun/jersey/core/reflection/MethodList;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    sget-object v3, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Lcom/sun/jersey/core/reflection/MethodList;->hasReturnType(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    const-string v3, "set"

    .line 162
    .line 163
    invoke-virtual {v2, v3}, Lcom/sun/jersey/core/reflection/MethodList;->nameStartsWith(Ljava/lang/String;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v2}, Lcom/sun/jersey/core/reflection/MethodList;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    const/4 v12, 0x0

    .line 172
    :goto_4
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_a

    .line 177
    .line 178
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    move-object v13, v2

    .line 183
    check-cast v13, Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 184
    .line 185
    invoke-virtual {v13}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    invoke-virtual {v13}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getMethod()Ljava/lang/reflect/Method;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-virtual {v8, v2}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->setAccessibleObject(Ljava/lang/reflect/AccessibleObject;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v8, v14}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->setAnnotations([Ljava/lang/annotation/Annotation;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v13}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    aget-object v15, v2, v11

    .line 204
    .line 205
    array-length v7, v14

    .line 206
    const/4 v6, 0x0

    .line 207
    const/16 v16, 0x0

    .line 208
    .line 209
    :goto_5
    if-ge v6, v7, :cond_8

    .line 210
    .line 211
    aget-object v17, v14, v6

    .line 212
    .line 213
    iget-object v2, v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 214
    .line 215
    invoke-interface/range {v17 .. v17}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    sget-object v18, Lcom/sun/jersey/core/spi/component/ComponentScope;->UNDEFINED_SINGLETON:Ljava/util/List;

    .line 220
    .line 221
    move-object v4, v8

    .line 222
    move-object/from16 v5, v17

    .line 223
    .line 224
    move/from16 v19, v6

    .line 225
    .line 226
    move-object v6, v15

    .line 227
    move/from16 v20, v7

    .line 228
    .line 229
    move-object/from16 v7, v18

    .line 230
    .line 231
    invoke-interface/range {v2 .. v7}, Lcom/sun/jersey/spi/inject/InjectableProviderContext;->getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/Injectable;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    if-eqz v2, :cond_6

    .line 236
    .line 237
    invoke-interface {v2}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-direct {v0, v1, v13, v2}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->setMethodValue(Ljava/lang/Object;Lcom/sun/jersey/core/reflection/AnnotatedMethod;Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    goto :goto_6

    .line 245
    :cond_6
    iget-object v2, v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 246
    .line 247
    invoke-interface/range {v17 .. v17}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    invoke-interface {v2, v3, v4}, Lcom/sun/jersey/spi/inject/InjectableProviderContext;->isAnnotationRegistered(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-eqz v2, :cond_7

    .line 260
    .line 261
    const/16 v16, 0x1

    .line 262
    .line 263
    :cond_7
    add-int/lit8 v6, v19, 0x1

    .line 264
    .line 265
    move/from16 v7, v20

    .line 266
    .line 267
    goto :goto_5

    .line 268
    :cond_8
    if-eqz v16, :cond_9

    .line 269
    .line 270
    invoke-virtual {v13}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getMethod()Ljava/lang/reflect/Method;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-static {v2, v12}, Lcom/sun/jersey/spi/inject/Errors;->missingDependency(Ljava/lang/reflect/Method;I)V

    .line 275
    .line 276
    .line 277
    :cond_9
    :goto_6
    add-int/lit8 v12, v12, 0x1

    .line 278
    .line 279
    goto :goto_4

    .line 280
    :cond_a
    return-void
.end method
