.class public final Lcom/apple/android/music/utils/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/f;->b()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/f$a;->a:Lcom/apple/android/music/utils/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/utils/f$a;->a:Lcom/apple/android/music/utils/f;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/update/SoftwareUpdatesResponse;->getAppleApps()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "AppleMusic_2"

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/google/gson/internal/LinkedTreeMap;

    .line 16
    .line 17
    const-string v1, "AppleMusic_Beta"

    .line 18
    .line 19
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/google/gson/internal/LinkedTreeMap;

    .line 24
    .line 25
    :try_start_0
    iget-boolean v1, p0, Lcom/apple/android/music/utils/f;->d:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x2

    .line 31
    const-string v3, "value"

    .line 32
    .line 33
    const-string v4, "mandatoryUpdate"

    .line 34
    .line 35
    const-string v5, "version"

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    :try_start_1
    invoke-virtual {v0, v5}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0, v5}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/lang/Double;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 52
    .line 53
    .line 54
    move-result-wide v5

    .line 55
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget-object v7, Lja/c;->a:Lja/c;

    .line 60
    .line 61
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget-object v3, Lja/c;->a:Lja/c;

    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    sget-object v7, Lja/c;->j:LO2/e$a;

    .line 74
    .line 75
    invoke-virtual {v3, v7, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget p1, p0, Lcom/apple/android/music/utils/f;->c:I

    .line 79
    .line 80
    int-to-double v7, p1

    .line 81
    cmpl-double p1, v5, v7

    .line 82
    .line 83
    if-lez p1, :cond_3

    .line 84
    .line 85
    invoke-virtual {v0, v4}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_0

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/utils/f;->c()V

    .line 98
    .line 99
    .line 100
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 101
    .line 102
    sget-object p0, LXj/b;->b:LXj/b;

    .line 103
    .line 104
    new-instance p1, Lja/k;

    .line 105
    .line 106
    invoke-direct {p1, v2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p0, p1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_0
    new-instance p1, Lcom/apple/android/music/utils/g;

    .line 114
    .line 115
    invoke-direct {p1, p0}, Lcom/apple/android/music/utils/g;-><init>(Lcom/apple/android/music/utils/f;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p1}, Lcom/apple/android/music/utils/I0;->l(Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_1
    if-eqz p1, :cond_3

    .line 123
    .line 124
    invoke-virtual {p1, v5}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_3

    .line 129
    .line 130
    invoke-virtual {p1, v5}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Ljava/lang/Double;

    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 137
    .line 138
    .line 139
    move-result-wide v5

    .line 140
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    sget-object v7, Lja/c;->a:Lja/c;

    .line 145
    .line 146
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sget-object v3, Lja/c;->a:Lja/c;

    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    sget-object v7, Lja/c;->j:LO2/e$a;

    .line 159
    .line 160
    invoke-virtual {v3, v7, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    iget v0, p0, Lcom/apple/android/music/utils/f;->c:I

    .line 164
    .line 165
    int-to-double v7, v0

    .line 166
    cmpl-double v0, v5, v7

    .line 167
    .line 168
    if-lez v0, :cond_3

    .line 169
    .line 170
    invoke-virtual {p1, v4}, Lcom/google/gson/internal/LinkedTreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-eqz p1, :cond_2

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/utils/f;->c()V

    .line 183
    .line 184
    .line 185
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 186
    .line 187
    sget-object p0, LXj/b;->b:LXj/b;

    .line 188
    .line 189
    new-instance p1, Lja/k;

    .line 190
    .line 191
    invoke-direct {p1, v2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 192
    .line 193
    .line 194
    invoke-static {p0, p1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_2
    new-instance p1, Lcom/apple/android/music/utils/g;

    .line 199
    .line 200
    invoke-direct {p1, p0}, Lcom/apple/android/music/utils/g;-><init>(Lcom/apple/android/music/utils/f;)V

    .line 201
    .line 202
    .line 203
    invoke-static {p1}, Lcom/apple/android/music/utils/I0;->l(Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :catch_0
    move-exception p0

    .line 208
    new-instance p1, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const-string v0, "Error when checking for app update "

    .line 211
    .line 212
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    invoke-static {p0}, Ldc/c;->b(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    :cond_3
    return-void
.end method
