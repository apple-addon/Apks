.class public final Lo7/g;
.super Lretrofit2/CallAdapter$Factory;
.source "SourceFile"


# instance fields
.field public final a:Lja/J;


# direct methods
.method public constructor <init>(Lja/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lretrofit2/CallAdapter$Factory;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/g;->a:Lja/J;

    .line 5
    .line 6
    return-void
.end method

.method public static a()Lo7/g;
    .locals 2

    .line 1
    new-instance v0, Lo7/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo7/g;-><init>(Lja/J;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static b(Lja/J;)Lo7/g;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    new-instance v0, Lo7/g;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lo7/g;-><init>(Lja/J;)V

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 10
    .line 11
    const-string v0, "scheduler == null"

    .line 12
    .line 13
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method


# virtual methods
.method public get(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Lretrofit2/Retrofit;",
            ")",
            "Lretrofit2/CallAdapter<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lretrofit2/CallAdapter$Factory;->getRawType(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-class p3, Lja/c;

    .line 6
    .line 7
    if-ne p2, p3, :cond_0

    .line 8
    .line 9
    new-instance p1, Lo7/f;

    .line 10
    .line 11
    iget-object v2, p0, Lo7/g;->a:Lja/J;

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x1

    .line 15
    const-class v1, Ljava/lang/Void;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x1

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v0, p1

    .line 22
    invoke-direct/range {v0 .. v8}, Lo7/f;-><init>(Ljava/lang/reflect/Type;Lja/J;ZZZZZZ)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    const-class p3, Lja/l;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    const/4 v1, 0x0

    .line 30
    if-ne p2, p3, :cond_1

    .line 31
    .line 32
    const/4 v7, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v7, 0x0

    .line 35
    :goto_0
    const-class p3, Lja/K;

    .line 36
    .line 37
    if-ne p2, p3, :cond_2

    .line 38
    .line 39
    const/4 v8, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v8, 0x0

    .line 42
    :goto_1
    const-class p3, Lja/s;

    .line 43
    .line 44
    if-ne p2, p3, :cond_3

    .line 45
    .line 46
    const/4 v9, 0x1

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/4 v9, 0x0

    .line 49
    :goto_2
    const-class p3, Lja/B;

    .line 50
    .line 51
    if-eq p2, p3, :cond_4

    .line 52
    .line 53
    if-nez v7, :cond_4

    .line 54
    .line 55
    if-nez v8, :cond_4

    .line 56
    .line 57
    if-nez v9, :cond_4

    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    return-object p1

    .line 61
    :cond_4
    instance-of p2, p1, Ljava/lang/reflect/ParameterizedType;

    .line 62
    .line 63
    if-nez p2, :cond_7

    .line 64
    .line 65
    if-nez v7, :cond_6

    .line 66
    .line 67
    if-eqz v8, :cond_5

    .line 68
    .line 69
    const-string p1, "Single"

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_5
    const-string p1, "Observable"

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    const-string p1, "Flowable"

    .line 76
    .line 77
    :goto_3
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    new-instance p3, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v0, " return type must be parameterized as "

    .line 88
    .line 89
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, "<Foo> or "

    .line 96
    .line 97
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string p1, "<? extends Foo>"

    .line 104
    .line 105
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p2

    .line 116
    :cond_7
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 117
    .line 118
    invoke-static {v1, p1}, Lretrofit2/CallAdapter$Factory;->getParameterUpperBound(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1}, Lretrofit2/CallAdapter$Factory;->getRawType(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    const-class p3, Lretrofit2/Response;

    .line 127
    .line 128
    if-ne p2, p3, :cond_9

    .line 129
    .line 130
    instance-of p2, p1, Ljava/lang/reflect/ParameterizedType;

    .line 131
    .line 132
    if-eqz p2, :cond_8

    .line 133
    .line 134
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 135
    .line 136
    invoke-static {v1, p1}, Lretrofit2/CallAdapter$Factory;->getParameterUpperBound(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    move-object v3, p1

    .line 141
    const/4 v5, 0x0

    .line 142
    :goto_4
    const/4 v6, 0x0

    .line 143
    goto :goto_5

    .line 144
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string p2, "Response must be parameterized as Response<Foo> or Response<? extends Foo>"

    .line 147
    .line 148
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p1

    .line 152
    :cond_9
    const-class p3, Lo7/d;

    .line 153
    .line 154
    if-ne p2, p3, :cond_b

    .line 155
    .line 156
    instance-of p2, p1, Ljava/lang/reflect/ParameterizedType;

    .line 157
    .line 158
    if-eqz p2, :cond_a

    .line 159
    .line 160
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 161
    .line 162
    invoke-static {v1, p1}, Lretrofit2/CallAdapter$Factory;->getParameterUpperBound(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    move-object v3, p1

    .line 167
    const/4 v5, 0x1

    .line 168
    goto :goto_4

    .line 169
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 170
    .line 171
    const-string p2, "Result must be parameterized as Result<Foo> or Result<? extends Foo>"

    .line 172
    .line 173
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p1

    .line 177
    :cond_b
    move-object v3, p1

    .line 178
    const/4 v5, 0x0

    .line 179
    const/4 v6, 0x1

    .line 180
    :goto_5
    new-instance p1, Lo7/f;

    .line 181
    .line 182
    iget-object v4, p0, Lo7/g;->a:Lja/J;

    .line 183
    .line 184
    const/4 v10, 0x0

    .line 185
    move-object v2, p1

    .line 186
    invoke-direct/range {v2 .. v10}, Lo7/f;-><init>(Ljava/lang/reflect/Type;Lja/J;ZZZZZZ)V

    .line 187
    .line 188
    .line 189
    return-object p1
.end method
