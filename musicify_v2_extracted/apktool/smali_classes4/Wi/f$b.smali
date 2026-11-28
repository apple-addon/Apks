.class public final LWi/f$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LWi/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method public static a(Lqj/H;ZZLjava/lang/Boolean;ZLJi/g;Lcj/e;)LWi/u;
    .locals 4

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jvmMetadataVersion"

    .line 7
    .line 8
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lqj/H;->c:LEi/b0;

    .line 13
    .line 14
    if-eqz p1, :cond_4

    .line 15
    .line 16
    if-eqz p3, :cond_3

    .line 17
    .line 18
    instance-of p1, p0, Lqj/H$a;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    move-object p1, p0

    .line 23
    check-cast p1, Lqj/H$a;

    .line 24
    .line 25
    sget-object v2, LYi/b$c;->INTERFACE:LYi/b$c;

    .line 26
    .line 27
    iget-object v3, p1, Lqj/H$a;->g:LYi/b$c;

    .line 28
    .line 29
    if-ne v3, v2, :cond_0

    .line 30
    .line 31
    const-string p0, "DefaultImpls"

    .line 32
    .line 33
    invoke-static {p0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object p1, p1, Lqj/H$a;->f:Ldj/b;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Ldj/b;->d(Ldj/f;)Ldj/b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p5, p0, p6}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_0
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    instance-of p1, p0, Lqj/H$b;

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    instance-of p1, v1, LWi/p;

    .line 59
    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    move-object p1, v1

    .line 63
    check-cast p1, LWi/p;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move-object p1, v0

    .line 67
    :goto_0
    if-eqz p1, :cond_2

    .line 68
    .line 69
    iget-object p1, p1, LWi/p;->c:Llj/b;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    move-object p1, v0

    .line 73
    :goto_1
    if-eqz p1, :cond_4

    .line 74
    .line 75
    new-instance p0, Ldj/c;

    .line 76
    .line 77
    invoke-virtual {p1}, Llj/b;->d()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string p2, "getInternalName(...)"

    .line 82
    .line 83
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const/16 p2, 0x2f

    .line 87
    .line 88
    const/16 p3, 0x2e

    .line 89
    .line 90
    invoke-static {p1, p2, p3}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-direct {p0, p1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance p1, Ldj/b;

    .line 98
    .line 99
    invoke-virtual {p0}, Ldj/c;->b()Ldj/c;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 104
    .line 105
    invoke-virtual {p0}, Ldj/d;->f()Ldj/f;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-direct {p1, p2, p0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p5, p1, p6}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    const-string p2, "isConst should not be null for property (container="

    .line 120
    .line 121
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const/16 p0, 0x29

    .line 128
    .line 129
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 137
    .line 138
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p1

    .line 146
    :cond_4
    if-eqz p2, :cond_7

    .line 147
    .line 148
    instance-of p1, p0, Lqj/H$a;

    .line 149
    .line 150
    if-eqz p1, :cond_7

    .line 151
    .line 152
    move-object p1, p0

    .line 153
    check-cast p1, Lqj/H$a;

    .line 154
    .line 155
    sget-object p2, LYi/b$c;->COMPANION_OBJECT:LYi/b$c;

    .line 156
    .line 157
    iget-object p3, p1, Lqj/H$a;->g:LYi/b$c;

    .line 158
    .line 159
    if-ne p3, p2, :cond_7

    .line 160
    .line 161
    iget-object p1, p1, Lqj/H$a;->e:Lqj/H$a;

    .line 162
    .line 163
    if-eqz p1, :cond_7

    .line 164
    .line 165
    sget-object p2, LYi/b$c;->CLASS:LYi/b$c;

    .line 166
    .line 167
    iget-object p3, p1, Lqj/H$a;->g:LYi/b$c;

    .line 168
    .line 169
    if-eq p3, p2, :cond_5

    .line 170
    .line 171
    sget-object p2, LYi/b$c;->ENUM_CLASS:LYi/b$c;

    .line 172
    .line 173
    if-eq p3, p2, :cond_5

    .line 174
    .line 175
    if-eqz p4, :cond_7

    .line 176
    .line 177
    sget-object p2, LYi/b$c;->INTERFACE:LYi/b$c;

    .line 178
    .line 179
    if-eq p3, p2, :cond_5

    .line 180
    .line 181
    sget-object p2, LYi/b$c;->ANNOTATION_CLASS:LYi/b$c;

    .line 182
    .line 183
    if-ne p3, p2, :cond_7

    .line 184
    .line 185
    :cond_5
    iget-object p0, p1, Lqj/H;->c:LEi/b0;

    .line 186
    .line 187
    instance-of p1, p0, LWi/w;

    .line 188
    .line 189
    if-eqz p1, :cond_6

    .line 190
    .line 191
    check-cast p0, LWi/w;

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_6
    move-object p0, v0

    .line 195
    :goto_2
    if-eqz p0, :cond_9

    .line 196
    .line 197
    iget-object p0, p0, LWi/w;->b:LWi/u;

    .line 198
    .line 199
    return-object p0

    .line 200
    :cond_7
    instance-of p0, p0, Lqj/H$b;

    .line 201
    .line 202
    if-eqz p0, :cond_9

    .line 203
    .line 204
    instance-of p0, v1, LWi/p;

    .line 205
    .line 206
    if-eqz p0, :cond_9

    .line 207
    .line 208
    const-string p0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource"

    .line 209
    .line 210
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    check-cast v1, LWi/p;

    .line 214
    .line 215
    iget-object p0, v1, LWi/p;->d:LWi/u;

    .line 216
    .line 217
    if-nez p0, :cond_8

    .line 218
    .line 219
    invoke-virtual {v1}, LWi/p;->b()Ldj/b;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    invoke-static {p5, p0, p6}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    :cond_8
    return-object p0

    .line 228
    :cond_9
    return-object v0
.end method
