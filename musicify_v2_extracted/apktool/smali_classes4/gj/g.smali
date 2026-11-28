.class public final Lgj/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lgj/g$a;
    }
.end annotation


# direct methods
.method public static synthetic a(I)V
    .locals 11

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/16 v2, 0xc

    .line 6
    .line 7
    if-eq p0, v2, :cond_0

    .line 8
    .line 9
    if-eq p0, v1, :cond_0

    .line 10
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const-string v3, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v3, "@NotNull method %s.%s must not return null"

    .line 17
    .line 18
    :goto_0
    const/4 v4, 0x2

    .line 19
    if-eq p0, v2, :cond_1

    .line 20
    .line 21
    if-eq p0, v1, :cond_1

    .line 22
    .line 23
    if-eq p0, v0, :cond_1

    .line 24
    .line 25
    const/4 v5, 0x3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v5, v4

    .line 28
    :goto_1
    new-array v5, v5, [Ljava/lang/Object;

    .line 29
    .line 30
    const-string v6, "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory"

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    packed-switch p0, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    :pswitch_0
    const-string v8, "propertyDescriptor"

    .line 37
    .line 38
    aput-object v8, v5, v7

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :pswitch_1
    const-string v8, "owner"

    .line 42
    .line 43
    aput-object v8, v5, v7

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :pswitch_2
    const-string v8, "descriptor"

    .line 47
    .line 48
    aput-object v8, v5, v7

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :pswitch_3
    const-string v8, "enumClass"

    .line 52
    .line 53
    aput-object v8, v5, v7

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :pswitch_4
    const-string v8, "source"

    .line 57
    .line 58
    aput-object v8, v5, v7

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :pswitch_5
    const-string v8, "containingClass"

    .line 62
    .line 63
    aput-object v8, v5, v7

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :pswitch_6
    aput-object v6, v5, v7

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :pswitch_7
    const-string v8, "visibility"

    .line 70
    .line 71
    aput-object v8, v5, v7

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :pswitch_8
    const-string v8, "sourceElement"

    .line 75
    .line 76
    aput-object v8, v5, v7

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :pswitch_9
    const-string v8, "parameterAnnotations"

    .line 80
    .line 81
    aput-object v8, v5, v7

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :pswitch_a
    const-string v8, "annotations"

    .line 85
    .line 86
    aput-object v8, v5, v7

    .line 87
    .line 88
    :goto_2
    const-string v7, "createSetter"

    .line 89
    .line 90
    const-string v8, "createEnumValuesMethod"

    .line 91
    .line 92
    const-string v9, "createEnumValueOfMethod"

    .line 93
    .line 94
    const/4 v10, 0x1

    .line 95
    if-eq p0, v2, :cond_4

    .line 96
    .line 97
    if-eq p0, v1, :cond_3

    .line 98
    .line 99
    if-eq p0, v0, :cond_2

    .line 100
    .line 101
    aput-object v6, v5, v10

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_2
    aput-object v9, v5, v10

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_3
    aput-object v8, v5, v10

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    aput-object v7, v5, v10

    .line 111
    .line 112
    :goto_3
    packed-switch p0, :pswitch_data_1

    .line 113
    .line 114
    .line 115
    const-string v6, "createDefaultSetter"

    .line 116
    .line 117
    aput-object v6, v5, v4

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :pswitch_b
    const-string v6, "createContextReceiverParameterForClass"

    .line 121
    .line 122
    aput-object v6, v5, v4

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :pswitch_c
    const-string v6, "createContextReceiverParameterForCallable"

    .line 126
    .line 127
    aput-object v6, v5, v4

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :pswitch_d
    const-string v6, "createExtensionReceiverParameterForCallable"

    .line 131
    .line 132
    aput-object v6, v5, v4

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :pswitch_e
    const-string v6, "isEnumSpecialMethod"

    .line 136
    .line 137
    aput-object v6, v5, v4

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :pswitch_f
    const-string v6, "isEnumValueOfMethod"

    .line 141
    .line 142
    aput-object v6, v5, v4

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :pswitch_10
    const-string v6, "isEnumValuesMethod"

    .line 146
    .line 147
    aput-object v6, v5, v4

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :pswitch_11
    const-string v6, "createEnumEntriesProperty"

    .line 151
    .line 152
    aput-object v6, v5, v4

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :pswitch_12
    aput-object v9, v5, v4

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :pswitch_13
    aput-object v8, v5, v4

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :pswitch_14
    const-string v6, "createPrimaryConstructorForObject"

    .line 162
    .line 163
    aput-object v6, v5, v4

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :pswitch_15
    const-string v6, "createGetter"

    .line 167
    .line 168
    aput-object v6, v5, v4

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :pswitch_16
    const-string v6, "createDefaultGetter"

    .line 172
    .line 173
    aput-object v6, v5, v4

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :pswitch_17
    aput-object v7, v5, v4

    .line 177
    .line 178
    :goto_4
    :pswitch_18
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    if-eq p0, v2, :cond_5

    .line 183
    .line 184
    if-eq p0, v1, :cond_5

    .line 185
    .line 186
    if-eq p0, v0, :cond_5

    .line 187
    .line 188
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 189
    .line 190
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 195
    .line 196
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    :goto_5
    throw p0

    .line 200
    nop

    .line 201
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_7
        :pswitch_8
        :pswitch_6
        :pswitch_0
        :pswitch_a
        :pswitch_0
        :pswitch_a
        :pswitch_0
        :pswitch_a
        :pswitch_8
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_6
        :pswitch_3
        :pswitch_6
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_a
        :pswitch_1
        :pswitch_a
        :pswitch_1
        :pswitch_a
    .end packed-switch

    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    :pswitch_data_1
    .packed-switch 0x3
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_18
        :pswitch_16
        :pswitch_16
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_15
        :pswitch_14
        :pswitch_14
        :pswitch_13
        :pswitch_18
        :pswitch_12
        :pswitch_18
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_d
        :pswitch_c
        :pswitch_c
        :pswitch_b
        :pswitch_b
    .end packed-switch
.end method

.method public static b(LEi/a;Luj/z;Ldj/f;LFi/g;I)LHi/W;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_1

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    new-instance v1, LHi/W;

    .line 8
    .line 9
    new-instance v2, Loj/b;

    .line 10
    .line 11
    invoke-direct {v2, p0, p1, p2, v0}, Loj/b;-><init>(LEi/a;Luj/z;Ldj/f;Loj/f;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Ldj/g;->a:LGj/n;

    .line 15
    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object p2, Ldj/g;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 p2, 0x5f

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v1, p0, v2, p3, p1}, LHi/W;-><init>(LEi/k;LAj/C;LFi/g;Ldj/f;)V

    .line 43
    .line 44
    .line 45
    return-object v1

    .line 46
    :cond_1
    const/16 p0, 0x21

    .line 47
    .line 48
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

.method public static c(LEi/U;LFi/g;)LHi/U;
    .locals 2

    .line 1
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p0, p1, v1, v0}, Lgj/g;->i(LEi/U;LFi/g;ZLEi/b0;)LHi/U;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static d(LEi/U;LFi/g;)LHi/V;
    .locals 6

    .line 1
    sget-object v2, LFi/g$a;->a:LFi/g$a$a;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v5

    .line 7
    if-eqz v5, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, LEi/A;->getVisibility()LEi/r;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    const/4 v3, 0x1

    .line 14
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    invoke-static/range {v0 .. v5}, Lgj/g;->j(LEi/U;LFi/g;LFi/g;ZLEi/r;LEi/b0;)LHi/V;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    const/4 p0, 0x6

    .line 22
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0
.end method

.method public static e(LHi/d;)LHi/T;
    .locals 18

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 3
    .line 4
    invoke-static/range {p0 .. p0}, Lgj/h;->d(LEi/k;)LEi/D;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "<this>"

    .line 9
    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lgj/t;->a:LEi/C;

    .line 14
    .line 15
    invoke-interface {v1, v2}, LEi/D;->i0(LEi/C;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lgj/s;

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    sget-object v2, Lgj/c;->a:Lgj/c;

    .line 24
    .line 25
    :cond_0
    invoke-interface {v2, v1}, Lgj/s;->a(LEi/D;)LEi/e;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 33
    .line 34
    sget-object v5, LEi/B;->FINAL:LEi/B;

    .line 35
    .line 36
    sget-object v6, LEi/q;->e:LEi/q$h;

    .line 37
    .line 38
    sget-object v9, LBi/s;->b:Ldj/f;

    .line 39
    .line 40
    sget-object v10, LEi/b$a;->SYNTHESIZED:LEi/b$a;

    .line 41
    .line 42
    invoke-interface/range {p0 .. p0}, LEi/n;->h()LEi/b0;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    const/4 v8, 0x0

    .line 47
    move-object v7, v6

    .line 48
    move-object v6, v5

    .line 49
    move-object/from16 v5, p0

    .line 50
    .line 51
    invoke-static/range {v5 .. v11}, LHi/T;->O0(LEi/e;LEi/B;LEi/q$h;ZLdj/f;LEi/b$a;LEi/b0;)LHi/T;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    move-object v5, v6

    .line 56
    move-object v6, v7

    .line 57
    new-instance v2, LHi/U;

    .line 58
    .line 59
    invoke-interface/range {p0 .. p0}, LEi/n;->h()LEi/b0;

    .line 60
    .line 61
    .line 62
    move-result-object v12

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    invoke-direct/range {v2 .. v12}, LHi/U;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/V;LEi/b0;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v2, v0, v0, v0}, LHi/T;->Q0(LHi/U;LHi/V;LHi/A;LHi/A;)V

    .line 70
    .line 71
    .line 72
    sget-object v4, Luj/W;->b:Luj/W$a;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    sget-object v4, Luj/W;->c:Luj/W;

    .line 78
    .line 79
    invoke-interface {v1}, LEi/h;->i()Luj/Y;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v5, Luj/f0;

    .line 84
    .line 85
    invoke-virtual/range {p0 .. p0}, LHi/d;->m()Luj/H;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-direct {v5, v6}, Luj/f0;-><init>(Luj/z;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v5}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const-string v6, "attributes"

    .line 97
    .line 98
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v6, "constructor"

    .line 102
    .line 103
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string v6, "arguments"

    .line 107
    .line 108
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    invoke-static {v4, v1, v5, v6, v0}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 113
    .line 114
    .line 115
    move-result-object v13

    .line 116
    sget-object v14, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 117
    .line 118
    const/4 v15, 0x0

    .line 119
    const/16 v16, 0x0

    .line 120
    .line 121
    move-object/from16 v17, v14

    .line 122
    .line 123
    move-object v12, v3

    .line 124
    invoke-virtual/range {v12 .. v17}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3}, LHi/T;->getReturnType()Luj/z;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v2, v0}, LHi/U;->P0(Luj/z;)V

    .line 132
    .line 133
    .line 134
    return-object v3

    .line 135
    :cond_2
    const/16 v1, 0x1a

    .line 136
    .line 137
    invoke-static {v1}, Lgj/g;->a(I)V

    .line 138
    .line 139
    .line 140
    throw v0
.end method

.method public static f(LHi/d;)LHi/X;
    .locals 14

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 4
    .line 5
    sget-object v0, LBi/s;->c:Ldj/f;

    .line 6
    .line 7
    sget-object v1, LEi/b$a;->SYNTHESIZED:LEi/b$a;

    .line 8
    .line 9
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {p0, v0, v1, v2}, LHi/X;->X0(LEi/e;Ldj/f;LEi/b$a;LEi/b0;)LHi/X;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v0, LHi/e0;

    .line 18
    .line 19
    const-string v2, "value"

    .line 20
    .line 21
    invoke-static {v2}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-static {p0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, LBi/m;->v()Luj/H;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v9, 0x0

    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    invoke-direct/range {v0 .. v11}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 44
    .line 45
    .line 46
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 47
    .line 48
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    invoke-virtual {p0}, LHi/d;->m()Luj/H;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    sget-object v12, LEi/B;->FINAL:LEi/B;

    .line 57
    .line 58
    sget-object v13, LEi/q;->e:LEi/q$h;

    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v7, 0x0

    .line 62
    move-object v9, v8

    .line 63
    move-object v5, v1

    .line 64
    invoke-virtual/range {v5 .. v13}, LHi/X;->Z0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)LHi/X;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_0
    const/16 p0, 0x18

    .line 70
    .line 71
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x0

    .line 75
    throw p0
.end method

.method public static g(LHi/d;)LHi/X;
    .locals 12

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, LBi/s;->a:Ldj/f;

    .line 4
    .line 5
    sget-object v1, LEi/b$a;->SYNTHESIZED:LEi/b$a;

    .line 6
    .line 7
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {p0, v0, v1, v2}, LHi/X;->X0(LEi/e;Ldj/f;LEi/b$a;LEi/b0;)LHi/X;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {p0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Luj/p0;->INVARIANT:Luj/p0;

    .line 22
    .line 23
    invoke-virtual {p0}, LHi/d;->m()Luj/H;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, v1, p0}, LBi/m;->i(Luj/p0;Luj/o0;)Luj/H;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    sget-object v10, LEi/B;->FINAL:LEi/B;

    .line 32
    .line 33
    sget-object v11, LEi/q;->e:LEi/q$h;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    move-object v7, v6

    .line 38
    move-object v8, v6

    .line 39
    invoke-virtual/range {v3 .. v11}, LHi/X;->Z0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)LHi/X;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_0
    const/16 p0, 0x16

    .line 45
    .line 46
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x0

    .line 50
    throw p0
.end method

.method public static h(LEi/a;Luj/z;LFi/g;)LHi/W;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    new-instance v1, LHi/W;

    .line 6
    .line 7
    new-instance v2, Loj/c;

    .line 8
    .line 9
    invoke-direct {v2, p0, p1, v0}, Loj/c;-><init>(LEi/a;Luj/z;Loj/f;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, p0, v2, p2}, LHi/W;-><init>(LEi/k;LAj/C;LFi/g;)V

    .line 13
    .line 14
    .line 15
    return-object v1
.end method

.method public static i(LEi/U;LFi/g;ZLEi/b0;)LHi/U;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    new-instance v1, LHi/U;

    .line 7
    .line 8
    invoke-interface {p0}, LEi/A;->p()LEi/B;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    invoke-interface {p0}, LEi/A;->getVisibility()LEi/r;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    sget-object v9, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 17
    .line 18
    const/4 v10, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    move-object v2, p0

    .line 22
    move-object v3, p1

    .line 23
    move v6, p2

    .line 24
    move-object v11, p3

    .line 25
    invoke-direct/range {v1 .. v11}, LHi/U;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/V;LEi/b0;)V

    .line 26
    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_0
    const/16 p0, 0x13

    .line 30
    .line 31
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    const/16 p0, 0x12

    .line 36
    .line 37
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public static j(LEi/U;LFi/g;LFi/g;ZLEi/r;LEi/b0;)LHi/V;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    if-eqz p4, :cond_1

    .line 7
    .line 8
    if-eqz p5, :cond_0

    .line 9
    .line 10
    new-instance v1, LHi/V;

    .line 11
    .line 12
    invoke-interface {p0}, LEi/A;->p()LEi/B;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    sget-object v9, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 17
    .line 18
    const/4 v10, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    move-object v2, p0

    .line 22
    move-object v3, p1

    .line 23
    move v6, p3

    .line 24
    move-object/from16 v5, p4

    .line 25
    .line 26
    move-object/from16 v11, p5

    .line 27
    .line 28
    invoke-direct/range {v1 .. v11}, LHi/V;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/W;LEi/b0;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {v1, p0, p2}, LHi/V;->O0(LHi/V;Luj/z;LFi/g;)LHi/e0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iput-object p0, v1, LHi/V;->y:LEi/n0;

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_0
    const/16 p0, 0xb

    .line 43
    .line 44
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_1
    const/16 p0, 0xa

    .line 49
    .line 50
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_2
    const/16 p0, 0x9

    .line 55
    .line 56
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_3
    const/16 p0, 0x8

    .line 61
    .line 62
    invoke-static {p0}, Lgj/g;->a(I)V

    .line 63
    .line 64
    .line 65
    throw v0
.end method

.method public static k(LEi/v;)Z
    .locals 2

    .line 1
    invoke-interface {p0}, LEi/b;->getKind()LEi/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LEi/b$a;->SYNTHESIZED:LEi/b$a;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget v0, Lgj/h;->a:I

    .line 14
    .line 15
    sget-object v0, LEi/f;->ENUM_CLASS:LEi/f;

    .line 16
    .line 17
    invoke-static {p0, v0}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method
