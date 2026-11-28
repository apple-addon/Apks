.class public final Lcom/google/protobuf/o$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/o$b$b;,
        Lcom/google/protobuf/o$b$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/ConcurrentHashMap;

.field public b:I

.field public final c:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Lcom/google/protobuf/o$b$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/HashMap;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/protobuf/o$b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/google/protobuf/o$b;->b:I

    .line 13
    .line 14
    new-instance v0, Ljava/util/Stack;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/google/protobuf/o$b;->c:Ljava/util/Stack;

    .line 20
    .line 21
    new-instance v0, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/google/protobuf/o$b;->d:Ljava/util/HashMap;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/o$b$a;
    .locals 9

    .line 1
    new-instance v0, Lcom/google/protobuf/o$b$a;

    .line 2
    .line 3
    iget v1, p0, Lcom/google/protobuf/o$b;->b:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, Lcom/google/protobuf/o$b;->b:I

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, Lcom/google/protobuf/o$b$a;-><init>(Lcom/google/protobuf/q$b;I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/google/protobuf/o$b;->c:Ljava/util/Stack;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lcom/google/protobuf/o$b;->d:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 41
    .line 42
    iget-object v4, v3, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    sget-object v5, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 49
    .line 50
    if-ne v4, v5, :cond_0

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Lcom/google/protobuf/o$b$a;

    .line 61
    .line 62
    if-nez v4, :cond_1

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {p0, v3}, Lcom/google/protobuf/o$b;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/o$b$a;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget v4, v0, Lcom/google/protobuf/o$b$a;->c:I

    .line 73
    .line 74
    iget v3, v3, Lcom/google/protobuf/o$b$a;->c:I

    .line 75
    .line 76
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    iput v3, v0, Lcom/google/protobuf/o$b$a;->c:I

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    iget-object v3, v4, Lcom/google/protobuf/o$b$a;->d:Lcom/google/protobuf/o$b$b;

    .line 84
    .line 85
    if-nez v3, :cond_0

    .line 86
    .line 87
    iget v3, v0, Lcom/google/protobuf/o$b$a;->c:I

    .line 88
    .line 89
    iget v4, v4, Lcom/google/protobuf/o$b$a;->c:I

    .line 90
    .line 91
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    iput v3, v0, Lcom/google/protobuf/o$b$a;->c:I

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    iget p1, v0, Lcom/google/protobuf/o$b$a;->b:I

    .line 99
    .line 100
    iget v3, v0, Lcom/google/protobuf/o$b$a;->c:I

    .line 101
    .line 102
    if-ne p1, v3, :cond_9

    .line 103
    .line 104
    new-instance p1, Lcom/google/protobuf/o$b$b;

    .line 105
    .line 106
    invoke-direct {p1}, Lcom/google/protobuf/o$b$b;-><init>()V

    .line 107
    .line 108
    .line 109
    :cond_3
    invoke-virtual {v1}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Lcom/google/protobuf/o$b$a;

    .line 114
    .line 115
    iput-object p1, v3, Lcom/google/protobuf/o$b$a;->d:Lcom/google/protobuf/o$b$b;

    .line 116
    .line 117
    iget-object v4, p1, Lcom/google/protobuf/o$b$b;->a:Ljava/util/ArrayList;

    .line 118
    .line 119
    iget-object v5, v3, Lcom/google/protobuf/o$b$a;->a:Lcom/google/protobuf/q$b;

    .line 120
    .line 121
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    if-ne v3, v0, :cond_3

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_8

    .line 135
    .line 136
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Lcom/google/protobuf/q$b;

    .line 141
    .line 142
    iget-object v5, v3, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 143
    .line 144
    iget-object v5, v5, Lcom/google/protobuf/p$a;->g:Ljava/util/List;

    .line 145
    .line 146
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    const/4 v6, 0x1

    .line 151
    if-nez v5, :cond_5

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_5
    invoke-virtual {v3}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    :cond_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    if-eqz v5, :cond_4

    .line 167
    .line 168
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, Lcom/google/protobuf/q$g;

    .line 173
    .line 174
    invoke-virtual {v5}, Lcom/google/protobuf/q$g;->v()Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-eqz v7, :cond_7

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_7
    iget-object v7, v5, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 182
    .line 183
    invoke-virtual {v7}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    sget-object v8, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 188
    .line 189
    if-ne v7, v8, :cond_6

    .line 190
    .line 191
    invoke-virtual {v5}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    check-cast v5, Lcom/google/protobuf/o$b$a;

    .line 200
    .line 201
    iget-object v5, v5, Lcom/google/protobuf/o$b$a;->d:Lcom/google/protobuf/o$b$b;

    .line 202
    .line 203
    if-eq v5, p1, :cond_6

    .line 204
    .line 205
    iget-boolean v5, v5, Lcom/google/protobuf/o$b$b;->b:Z

    .line 206
    .line 207
    if-eqz v5, :cond_6

    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_8
    const/4 v6, 0x0

    .line 211
    :goto_1
    iput-boolean v6, p1, Lcom/google/protobuf/o$b$b;->b:Z

    .line 212
    .line 213
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_9

    .line 222
    .line 223
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    check-cast v2, Lcom/google/protobuf/q$b;

    .line 228
    .line 229
    iget-object v3, p0, Lcom/google/protobuf/o$b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 230
    .line 231
    iget-boolean v4, p1, Lcom/google/protobuf/o$b$b;->b:Z

    .line 232
    .line 233
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    invoke-virtual {v3, v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_9
    return-object v0
.end method
