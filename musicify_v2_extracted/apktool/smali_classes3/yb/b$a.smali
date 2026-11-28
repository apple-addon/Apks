.class public final Lyb/b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyb/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Ljava/lang/String;Ljava/util/Map;)Lyb/b;
    .locals 4

    .line 1
    new-instance v0, Lyb/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lyb/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p0, v0, Lyb/b;->a:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const-string v1, "kind"

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    instance-of v2, v1, Ljava/lang/String;

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    move-object v1, p0

    .line 22
    :cond_0
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    if-nez v1, :cond_4

    .line 25
    .line 26
    :cond_1
    if-eqz p1, :cond_3

    .line 27
    .line 28
    const-string v1, "action"

    .line 29
    .line 30
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    instance-of v2, v1, Ljava/lang/String;

    .line 35
    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    move-object v1, p0

    .line 39
    :cond_2
    check-cast v1, Ljava/lang/String;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    move-object v1, p0

    .line 43
    :cond_4
    :goto_0
    if-eqz v1, :cond_15

    .line 44
    .line 45
    if-eqz p1, :cond_5

    .line 46
    .line 47
    const-string v2, "subtarget"

    .line 48
    .line 49
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    instance-of v2, v2, Ljava/lang/String;

    .line 54
    .line 55
    :cond_5
    if-eqz p1, :cond_7

    .line 56
    .line 57
    const-string v2, "url"

    .line 58
    .line 59
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    instance-of v3, v2, Ljava/lang/String;

    .line 64
    .line 65
    if-nez v3, :cond_6

    .line 66
    .line 67
    move-object v2, p0

    .line 68
    :cond_6
    check-cast v2, Ljava/lang/String;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_7
    move-object v2, p0

    .line 72
    :goto_1
    if-eqz p1, :cond_8

    .line 73
    .line 74
    const-string v3, "actionType"

    .line 75
    .line 76
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    instance-of v3, v3, Ljava/lang/String;

    .line 81
    .line 82
    :cond_8
    const-string v3, "buy"

    .line 83
    .line 84
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_e

    .line 89
    .line 90
    if-eqz p1, :cond_b

    .line 91
    .line 92
    const-string v1, "buyParams"

    .line 93
    .line 94
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    instance-of v2, v1, Ljava/lang/String;

    .line 99
    .line 100
    if-nez v2, :cond_9

    .line 101
    .line 102
    move-object v1, p0

    .line 103
    :cond_9
    check-cast v1, Ljava/lang/String;

    .line 104
    .line 105
    if-nez v1, :cond_a

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_a
    move-object p0, v1

    .line 109
    goto :goto_4

    .line 110
    :cond_b
    :goto_2
    if-eqz p1, :cond_d

    .line 111
    .line 112
    const-string v1, "buy-params"

    .line 113
    .line 114
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    instance-of v1, p1, Ljava/lang/String;

    .line 119
    .line 120
    if-nez v1, :cond_c

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_c
    move-object p0, p1

    .line 124
    :goto_3
    check-cast p0, Ljava/lang/String;

    .line 125
    .line 126
    :cond_d
    :goto_4
    if-eqz p0, :cond_15

    .line 127
    .line 128
    new-instance p1, Lwb/u;

    .line 129
    .line 130
    invoke-direct {p1, p0}, Lwb/u;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iput-object p1, v0, Lyb/b;->b:Lxb/d;

    .line 134
    .line 135
    return-object v0

    .line 136
    :cond_e
    const-string v3, "goto"

    .line 137
    .line 138
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_11

    .line 143
    .line 144
    if-eqz v2, :cond_10

    .line 145
    .line 146
    const-string p0, "DirectAction"

    .line 147
    .line 148
    const/4 p1, 0x1

    .line 149
    invoke-static {v2, p0, p1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-eqz p0, :cond_f

    .line 154
    .line 155
    new-instance p0, Lwb/r;

    .line 156
    .line 157
    invoke-direct {p0, v2}, Lwb/r;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_f
    new-instance p0, Lwb/n;

    .line 162
    .line 163
    invoke-direct {p0, v2}, Lwb/n;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :cond_10
    :goto_5
    iput-object p0, v0, Lyb/b;->b:Lxb/d;

    .line 167
    .line 168
    return-object v0

    .line 169
    :cond_11
    const-string v3, "familypermissionaction"

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-nez v3, :cond_15

    .line 176
    .line 177
    const-string v3, "openurl"

    .line 178
    .line 179
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-eqz v3, :cond_13

    .line 184
    .line 185
    if-eqz v2, :cond_12

    .line 186
    .line 187
    new-instance p0, Lwb/s;

    .line 188
    .line 189
    invoke-direct {p0, v2}, Lwb/s;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    :cond_12
    iput-object p0, v0, Lyb/b;->b:Lxb/d;

    .line 193
    .line 194
    return-object v0

    .line 195
    :cond_13
    const-string p0, "redeem"

    .line 196
    .line 197
    invoke-virtual {v1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eqz v2, :cond_14

    .line 202
    .line 203
    if-eqz p1, :cond_15

    .line 204
    .line 205
    const-string p0, "code"

    .line 206
    .line 207
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    instance-of p0, p0, Ljava/lang/String;

    .line 212
    .line 213
    return-object v0

    .line 214
    :cond_14
    invoke-virtual {v1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 215
    .line 216
    .line 217
    :cond_15
    return-object v0
.end method
