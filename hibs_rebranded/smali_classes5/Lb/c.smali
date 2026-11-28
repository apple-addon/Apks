.class public LLb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLb/c$b;,
        LLb/c$a;
    }
.end annotation


# static fields
.field public static final g:Lmb/a;

.field public static final h:Lorg/slf4j/Logger;

.field public static final i:Ljava/lang/String; = "dc"


# instance fields
.field public a:LLb/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLb/c$a<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Object;

.field public e:LLb/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLb/c$a<",
            "Lmb/b;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lmb/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lmb/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LLb/c;->g:Lmb/a;

    .line 7
    .line 8
    const-class v0, LLb/c;

    .line 9
    .line 10
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LLb/c;->a:LLb/c$a;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LLb/c;->b:Ljava/lang/Object;

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LLb/c;->c:Ljava/util/Map;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/Object;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LLb/c;->d:Ljava/lang/Object;

    .line 27
    .line 28
    iput-object p1, p0, LLb/c;->e:LLb/c$a;

    .line 29
    .line 30
    new-instance p1, Ljava/lang/Object;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LLb/c;->f:Ljava/lang/Object;

    .line 36
    .line 37
    return-void
.end method

.method public static e(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lmb/b;LLb/c$a;)LLb/c$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;>;",
            "Lmb/b;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;)",
            "LLb/c$a<",
            "Lmb/b;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_2

    .line 2
    .line 3
    new-instance p1, LLb/c$a;

    .line 4
    .line 5
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ldb/i;->H()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-direct {p1, v0, v1}, LLb/c$a;-><init>(J)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p1, LLb/c$a;->b:Ljava/util/Map;

    .line 17
    .line 18
    const-string v0, "\\"

    .line 19
    .line 20
    invoke-interface {p0, v0, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-object p0, p4

    .line 24
    :cond_0
    iget-object p5, p1, LLb/c$a;->b:Ljava/util/Map;

    .line 25
    .line 26
    invoke-interface {p0, p5}, Lmb/b;->h(Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, v0}, Lmb/b;->c(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0}, Lmb/b;->next()Lmb/b;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-ne p0, p4, :cond_0

    .line 37
    .line 38
    sget-object p0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 39
    .line 40
    invoke-interface {p0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 41
    .line 42
    .line 43
    move-result p5

    .line 44
    if-eqz p5, :cond_1

    .line 45
    .line 46
    new-instance p5, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v0, "Have referral "

    .line 52
    .line 53
    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p5, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    invoke-interface {p0, p4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-interface {p3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-object p5, p1

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    new-instance p1, LLb/c$b;

    .line 72
    .line 73
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {p0}, Ldb/i;->H()J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    invoke-direct {p1, v0, v1}, LLb/c$b;-><init>(J)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    :goto_0
    return-object p5
.end method

.method public static f(Ljava/util/Map;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 20
    .line 21
    sget-object v1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 22
    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v3, "Domain "

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Ljava/util/Map;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/util/Map$Entry;

    .line 74
    .line 75
    sget-object v2, LLb/c;->h:Lorg/slf4j/Logger;

    .line 76
    .line 77
    new-instance v3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v4, "  Root "

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, LLb/c$a;

    .line 108
    .line 109
    iget-object v2, v2, LLb/c$a;->b:Ljava/util/Map;

    .line 110
    .line 111
    if-eqz v2, :cond_1

    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, LLb/c$a;

    .line 118
    .line 119
    iget-object v1, v1, LLb/c$a;->b:Ljava/util/Map;

    .line 120
    .line 121
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_1

    .line 134
    .line 135
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Ljava/util/Map$Entry;

    .line 140
    .line 141
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Lmb/b;

    .line 146
    .line 147
    move-object v4, v3

    .line 148
    :cond_2
    sget-object v5, LLb/c;->h:Lorg/slf4j/Logger;

    .line 149
    .line 150
    new-instance v6, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v7, "    "

    .line 156
    .line 157
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    check-cast v7, Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v7, " => "

    .line 170
    .line 171
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    invoke-interface {v5, v6}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v4}, Lmb/b;->next()Lmb/b;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    if-ne v4, v3, :cond_2

    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_3
    return-void
.end method

.method public static l(Ldb/d;Ldb/l;)LLb/h0;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    move-object v1, p1

    .line 5
    :goto_0
    :try_start_0
    invoke-interface {v1}, Ldb/l;->getServer()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_2

    .line 10
    .line 11
    invoke-interface {v1}, Ldb/l;->getServer()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 19
    if-nez v2, :cond_2

    .line 20
    .line 21
    :try_start_1
    invoke-interface {p0}, Ldb/d;->j()Ldb/J;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-interface {v1}, Ldb/l;->getServer()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-interface {p0}, Ldb/d;->getCredentials()Ldb/j;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v2}, Ldb/j;->c()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v2}, Ldb/i;->d()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Ldb/i;->r0()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    const/4 v2, 0x1

    .line 60
    const/4 v8, 0x1

    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception v2

    .line 63
    goto :goto_2

    .line 64
    :cond_0
    const/4 v2, 0x0

    .line 65
    const/4 v8, 0x0

    .line 66
    :goto_1
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    move-object v4, p0

    .line 69
    invoke-interface/range {v3 .. v8}, Ldb/J;->h(Ldb/d;Ljava/lang/String;IZZ)Ldb/I;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-class v3, LLb/h0;

    .line 74
    .line 75
    invoke-interface {v2, v3}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, LLb/h0;

    .line 80
    .line 81
    invoke-virtual {v2}, LLb/h0;->S2()Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 82
    .line 83
    .line 84
    return-object v2

    .line 85
    :goto_2
    :try_start_2
    sget-object v3, LLb/c;->h:Lorg/slf4j/Logger;

    .line 86
    .line 87
    new-instance v4, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v5, "Connection failed "

    .line 93
    .line 94
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-interface {v1}, Ldb/l;->getServer()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-interface {v3, v4, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v1}, Ldb/l;->next()Ldb/l;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eq v1, p1, :cond_1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    throw v2

    .line 119
    :catch_1
    move-exception p1

    .line 120
    goto :goto_3

    .line 121
    :cond_2
    sget-object p1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 122
    .line 123
    const-string v1, "No server name in referral"

    .line 124
    .line 125
    invoke-interface {p1, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 126
    .line 127
    .line 128
    return-object v0

    .line 129
    :goto_3
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-interface {p0}, Ldb/i;->v()Z

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    if-eqz p0, :cond_4

    .line 138
    .line 139
    instance-of p0, p1, LLb/K;

    .line 140
    .line 141
    if-nez p0, :cond_3

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_3
    check-cast p1, LLb/K;

    .line 145
    .line 146
    throw p1

    .line 147
    :cond_4
    :goto_4
    return-object v0
.end method


# virtual methods
.method public a(Ldb/d;Ljava/lang/String;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, LLb/c;->n(Ldb/d;)Ljava/util/Map;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 16
    .line 17
    invoke-virtual {p2, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    :cond_1
    monitor-exit v0

    .line 29
    return v1

    .line 30
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public b(Ldb/d;Ljava/lang/String;)Ldb/I;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-virtual {p0, p1, p2}, LLb/c;->h(Ldb/d;Ljava/lang/String;)Ldb/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1, v0}, LLb/c;->l(Ldb/d;Ldb/l;)LLb/h0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 24
    .line 25
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const-string v1, "Failed to connect to domain controller for %s"

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    new-array v2, v2, [Ljava/lang/Object;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    aput-object p2, v2, v3

    .line 38
    .line 39
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {v0, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-object p1
.end method

.method public c(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldb/l;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    const/4 v5, 0x5

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, LLb/c;->o(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public declared-synchronized d(Ldb/d;Ljava/lang/String;Ldb/l;)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_a

    .line 11
    .line 12
    instance-of v0, p3, Lmb/b;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 19
    .line 20
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "Inserting referral for "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto/16 :goto_5

    .line 49
    .line 50
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 51
    const/16 v2, 0x5c

    .line 52
    .line 53
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->indexOf(II)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    add-int/lit8 v4, v3, 0x1

    .line 58
    .line 59
    invoke-virtual {p2, v2, v4}, Ljava/lang/String;->indexOf(II)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-ltz v3, :cond_9

    .line 64
    .line 65
    if-gez v5, :cond_2

    .line 66
    .line 67
    goto/16 :goto_3

    .line 68
    .line 69
    :cond_2
    invoke-virtual {p2, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 74
    .line 75
    invoke-virtual {v3, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {p2, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-interface {p3}, Ldb/l;->m()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    const/4 v7, 0x0

    .line 88
    invoke-virtual {p2, v7, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    move-object v5, p3

    .line 97
    check-cast v5, Lmb/b;

    .line 98
    .line 99
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-interface {v6}, Ldb/i;->k0()Z

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    if-eqz v6, :cond_3

    .line 108
    .line 109
    invoke-interface {v5, v3}, Lmb/b;->l(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    if-eqz v6, :cond_4

    .line 117
    .line 118
    new-instance v6, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v7, "Adding key "

    .line 124
    .line 125
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v7, " to "

    .line 132
    .line 133
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    invoke-interface {v0, p3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 147
    .line 148
    .line 149
    move-result p3

    .line 150
    add-int/lit8 p3, p3, 0x2

    .line 151
    .line 152
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    add-int/2addr p3, v3

    .line 157
    invoke-interface {v5, p3}, Lmb/b;->e(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 161
    .line 162
    .line 163
    move-result p3

    .line 164
    sub-int/2addr p3, v1

    .line 165
    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    .line 166
    .line 167
    .line 168
    move-result p3

    .line 169
    if-eq p3, v2, :cond_5

    .line 170
    .line 171
    new-instance p3, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    :cond_5
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 187
    .line 188
    .line 189
    move-result p3

    .line 190
    if-eqz p3, :cond_6

    .line 191
    .line 192
    new-instance p3, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    const-string v1, "Key is "

    .line 198
    .line 199
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    invoke-interface {v0, p3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    :cond_6
    iget-object p3, p0, LLb/c;->e:LLb/c$a;

    .line 213
    .line 214
    iget-object v0, p0, LLb/c;->f:Ljava/lang/Object;

    .line 215
    .line 216
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 217
    if-eqz p3, :cond_7

    .line 218
    .line 219
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 220
    .line 221
    .line 222
    move-result-wide v1

    .line 223
    const-wide/16 v3, 0x2710

    .line 224
    .line 225
    add-long/2addr v1, v3

    .line 226
    iget-wide v3, p3, LLb/c$a;->a:J

    .line 227
    .line 228
    cmp-long v6, v1, v3

    .line 229
    .line 230
    if-lez v6, :cond_8

    .line 231
    .line 232
    goto :goto_1

    .line 233
    :catchall_1
    move-exception p1

    .line 234
    goto :goto_2

    .line 235
    :cond_7
    :goto_1
    new-instance p3, LLb/c$a;

    .line 236
    .line 237
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    invoke-interface {p1}, Ldb/i;->H()J

    .line 242
    .line 243
    .line 244
    move-result-wide v1

    .line 245
    invoke-direct {p3, v1, v2}, LLb/c$a;-><init>(J)V

    .line 246
    .line 247
    .line 248
    :cond_8
    iput-object p3, p0, LLb/c;->e:LLb/c$a;

    .line 249
    .line 250
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 251
    :try_start_2
    iget-object p1, p3, LLb/c$a;->b:Ljava/util/Map;

    .line 252
    .line 253
    invoke-interface {p1, p2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 254
    .line 255
    .line 256
    monitor-exit p0

    .line 257
    return-void

    .line 258
    :goto_2
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 259
    :try_start_4
    throw p1

    .line 260
    :cond_9
    :goto_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 263
    .line 264
    .line 265
    const-string p3, "Invalid UNC path "

    .line 266
    .line 267
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    invoke-interface {v0, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 278
    .line 279
    .line 280
    monitor-exit p0

    .line 281
    return-void

    .line 282
    :cond_a
    :goto_4
    monitor-exit p0

    .line 283
    return-void

    .line 284
    :goto_5
    monitor-exit p0

    .line 285
    throw p1
.end method

.method public final g(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmb/b;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/c;->b(Ldb/d;Ljava/lang/String;)Ldb/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    :try_start_0
    sget-object p1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 9
    .line 10
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    new-instance p3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p4, "Failed to get domain controller for "

    .line 22
    .line 23
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_0
    :goto_0
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-interface {v0}, Ldb/I;->close()V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-object v1

    .line 46
    :cond_2
    :try_start_1
    const-class v2, LLb/i0;

    .line 47
    .line 48
    invoke-interface {v0, v2}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, LLb/i0;

    .line 53
    .line 54
    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    :try_start_2
    invoke-interface {v2}, LLb/i0;->S2()Z

    .line 56
    .line 57
    .line 58
    invoke-interface {v2}, Ldb/I;->z()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p4
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 62
    :goto_1
    move-object v8, p4

    .line 63
    goto :goto_2

    .line 64
    :catchall_1
    move-exception p1

    .line 65
    goto :goto_4

    .line 66
    :catch_0
    move-exception v3

    .line 67
    :try_start_3
    sget-object v4, LLb/c;->h:Lorg/slf4j/Logger;

    .line 68
    .line 69
    const-string v5, "Failed to connect to domain controller"

    .line 70
    .line 71
    invoke-interface {v4, v5, v3}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :goto_2
    const/4 v10, 0x0

    .line 76
    move-object v3, p0

    .line 77
    move-object v4, p1

    .line 78
    move-object v5, v2

    .line 79
    move-object v6, p2

    .line 80
    move-object v7, p2

    .line 81
    move-object v9, p3

    .line 82
    invoke-virtual/range {v3 .. v10}, LLb/c;->k(Ldb/d;LLb/i0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmb/b;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 87
    invoke-interface {v0}, Ldb/I;->close()V

    .line 88
    .line 89
    .line 90
    sget-object p4, LLb/c;->h:Lorg/slf4j/Logger;

    .line 91
    .line 92
    invoke-interface {p4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v2, "Have DC referral "

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-interface {p4, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    if-eqz p1, :cond_4

    .line 119
    .line 120
    invoke-interface {p1}, Ldb/l;->getServer()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    if-eqz p2, :cond_4

    .line 129
    .line 130
    invoke-interface {p1}, Ldb/l;->b()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    if-eqz p2, :cond_4

    .line 139
    .line 140
    new-instance p2, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    const-string p3, "Dropping self-referential referral "

    .line 146
    .line 147
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p4, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_4
    move-object v1, p1

    .line 162
    :goto_3
    return-object v1

    .line 163
    :goto_4
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 164
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 165
    :goto_5
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 166
    :catchall_2
    move-exception p2

    .line 167
    if-eqz v0, :cond_5

    .line 168
    .line 169
    :try_start_7
    invoke-interface {v0}, Ldb/I;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 170
    .line 171
    .line 172
    goto :goto_6

    .line 173
    :catchall_3
    move-exception p3

    .line 174
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 175
    .line 176
    .line 177
    :cond_5
    :goto_6
    throw p2
.end method

.method public final h(Ldb/d;Ljava/lang/String;)Ldb/l;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    move-object v1, p0

    .line 2
    move-object/from16 v8, p2

    .line 3
    .line 4
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v9, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v9

    .line 16
    :cond_0
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 17
    .line 18
    invoke-virtual {v8, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v10

    .line 22
    iget-object v11, v1, LLb/c;->d:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v11

    .line 25
    :try_start_0
    iget-object v0, v1, LLb/c;->c:Ljava/util/Map;

    .line 26
    .line 27
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LLb/c$a;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    iget-wide v4, v0, LLb/c$a;->a:J

    .line 40
    .line 41
    cmp-long v6, v2, v4

    .line 42
    .line 43
    if-lez v6, :cond_1

    .line 44
    .line 45
    move-object v0, v9

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :cond_1
    :goto_0
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-object v0, v0, LLb/c$a;->b:Ljava/util/Map;

    .line 53
    .line 54
    const-string v2, "dc"

    .line 55
    .line 56
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lmb/b;

    .line 61
    .line 62
    sget-object v2, LLb/c;->g:Lmb/a;

    .line 63
    .line 64
    if-ne v0, v2, :cond_2

    .line 65
    .line 66
    monitor-exit v11

    .line 67
    return-object v9

    .line 68
    :cond_2
    monitor-exit v11

    .line 69
    return-object v0

    .line 70
    :cond_3
    new-instance v12, LLb/c$a;

    .line 71
    .line 72
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0}, Ldb/i;->H()J

    .line 77
    .line 78
    .line 79
    move-result-wide v2

    .line 80
    invoke-direct {v12, v2, v3}, LLb/c$a;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    :try_start_1
    invoke-interface {p1}, Ldb/d;->j()Ldb/J;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const/4 v6, 0x0

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    move-object v3, p1

    .line 91
    move-object/from16 v4, p2

    .line 92
    .line 93
    invoke-interface/range {v2 .. v7}, Ldb/J;->h(Ldb/d;Ljava/lang/String;IZZ)Ldb/I;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-class v2, LLb/i0;

    .line 98
    .line 99
    invoke-interface {v0, v2}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    move-object v13, v0

    .line 104
    check-cast v13, LLb/i0;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    .line 106
    :try_start_2
    monitor-enter v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 107
    :try_start_3
    invoke-interface {p1}, Ldb/d;->c()Ldb/d;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v2, "\\"

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    const/4 v7, 0x1

    .line 129
    move-object v2, v13

    .line 130
    move-object/from16 v5, p2

    .line 131
    .line 132
    move-object v6, v10

    .line 133
    invoke-interface/range {v2 .. v7}, LLb/i0;->J2(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-eqz v0, :cond_5

    .line 138
    .line 139
    sget-object v2, LLb/c;->h:Lorg/slf4j/Logger;

    .line 140
    .line 141
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_4

    .line 146
    .line 147
    new-instance v3, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    const-string v4, "Got DC referral "

    .line 153
    .line 154
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :catchall_1
    move-exception v0

    .line 169
    goto :goto_2

    .line 170
    :cond_4
    :goto_1
    const-class v2, Lmb/b;

    .line 171
    .line 172
    invoke-interface {v0, v2}, Ldb/l;->a(Ljava/lang/Class;)Ldb/l;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Lmb/b;

    .line 177
    .line 178
    iget-object v3, v12, LLb/c$a;->b:Ljava/util/Map;

    .line 179
    .line 180
    const-string v4, "dc"

    .line 181
    .line 182
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    iget-object v2, v1, LLb/c;->c:Ljava/util/Map;

    .line 186
    .line 187
    invoke-interface {v2, v10, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    monitor-exit v13
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 191
    :try_start_4
    invoke-interface {v13}, Ldb/I;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 192
    .line 193
    .line 194
    :try_start_5
    monitor-exit v11
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 195
    return-object v0

    .line 196
    :catch_0
    move-exception v0

    .line 197
    goto :goto_4

    .line 198
    :cond_5
    :try_start_6
    monitor-exit v13
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 199
    :try_start_7
    invoke-interface {v13}, Ldb/I;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 200
    .line 201
    .line 202
    goto :goto_5

    .line 203
    :goto_2
    :try_start_8
    monitor-exit v13
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 204
    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 205
    :catchall_2
    move-exception v0

    .line 206
    move-object v2, v0

    .line 207
    :try_start_a
    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 208
    :catchall_3
    move-exception v0

    .line 209
    move-object v3, v0

    .line 210
    if-eqz v13, :cond_6

    .line 211
    .line 212
    :try_start_b
    invoke-interface {v13}, Ldb/I;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 213
    .line 214
    .line 215
    goto :goto_3

    .line 216
    :catchall_4
    move-exception v0

    .line 217
    move-object v4, v0

    .line 218
    :try_start_c
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    :cond_6
    :goto_3
    throw v3
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 222
    :goto_4
    :try_start_d
    sget-object v2, LLb/c;->h:Lorg/slf4j/Logger;

    .line 223
    .line 224
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_7

    .line 229
    .line 230
    const-string v3, "Getting domain controller for %s failed"

    .line 231
    .line 232
    const/4 v4, 0x1

    .line 233
    new-array v4, v4, [Ljava/lang/Object;

    .line 234
    .line 235
    const/4 v5, 0x0

    .line 236
    aput-object v8, v4, v5

    .line 237
    .line 238
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-interface {v2, v3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 243
    .line 244
    .line 245
    :cond_7
    iget-object v2, v12, LLb/c$a;->b:Ljava/util/Map;

    .line 246
    .line 247
    const-string v3, "dc"

    .line 248
    .line 249
    sget-object v4, LLb/c;->g:Lmb/a;

    .line 250
    .line 251
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-interface {v2}, Ldb/i;->v()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_9

    .line 263
    .line 264
    instance-of v2, v0, LLb/K;

    .line 265
    .line 266
    if-nez v2, :cond_8

    .line 267
    .line 268
    goto :goto_5

    .line 269
    :cond_8
    check-cast v0, LLb/K;

    .line 270
    .line 271
    throw v0

    .line 272
    :cond_9
    :goto_5
    iget-object v0, v12, LLb/c$a;->b:Ljava/util/Map;

    .line 273
    .line 274
    const-string v2, "dc"

    .line 275
    .line 276
    sget-object v3, LLb/c;->g:Lmb/a;

    .line 277
    .line 278
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    iget-object v0, v1, LLb/c;->c:Ljava/util/Map;

    .line 282
    .line 283
    invoke-interface {v0, v10, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    monitor-exit v11

    .line 287
    return-object v9

    .line 288
    :goto_6
    monitor-exit v11
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 289
    throw v0
.end method

.method public final i(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;)Lmb/b;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;>;)",
            "Lmb/b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    move-object v6, p2

    .line 2
    move-object v7, p3

    .line 3
    move-object/from16 v3, p7

    .line 4
    .line 5
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 6
    .line 7
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "Is a domain referral for "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v2, "Resolving root "

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-interface {v3, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, LLb/c$a;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-wide v4, v1, LLb/c$a;->a:J

    .line 69
    .line 70
    cmp-long v8, p5, v4

    .line 71
    .line 72
    if-lez v8, :cond_3

    .line 73
    .line 74
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_2

    .line 79
    .line 80
    new-instance v4, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v5, "Removing expired "

    .line 86
    .line 87
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-object v1, v1, LLb/c$a;->b:Ljava/util/Map;

    .line 91
    .line 92
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    invoke-interface {v3, p3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-object v5, v2

    .line 106
    goto :goto_0

    .line 107
    :cond_3
    move-object v5, v1

    .line 108
    :goto_0
    if-nez v5, :cond_4

    .line 109
    .line 110
    const-string v1, "Loadings roots"

    .line 111
    .line 112
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    move-object v9, p0

    .line 116
    move-object v8, p1

    .line 117
    invoke-virtual {p0, p1, p2, p3, p2}, LLb/c;->g(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmb/b;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    move-object v0, p1

    .line 122
    move-object v1, p2

    .line 123
    move-object v2, p3

    .line 124
    move-object/from16 v3, p7

    .line 125
    .line 126
    move-object v4, v10

    .line 127
    invoke-static/range {v0 .. v5}, LLb/c;->e(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lmb/b;LLb/c$a;)LLb/c$a;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    move-object v5, v10

    .line 132
    move-object v10, v0

    .line 133
    goto :goto_1

    .line 134
    :cond_4
    move-object v9, p0

    .line 135
    move-object v8, p1

    .line 136
    instance-of v0, v5, LLb/c$b;

    .line 137
    .line 138
    if-eqz v0, :cond_5

    .line 139
    .line 140
    move-object v5, v2

    .line 141
    move-object v10, v5

    .line 142
    goto :goto_1

    .line 143
    :cond_5
    iget-object v0, v5, LLb/c$a;->b:Ljava/util/Map;

    .line 144
    .line 145
    const-string v1, "\\"

    .line 146
    .line 147
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Lmb/b;

    .line 152
    .line 153
    move-object v10, v5

    .line 154
    move-object v5, v0

    .line 155
    :goto_1
    if-eqz v10, :cond_6

    .line 156
    .line 157
    move-object v0, p0

    .line 158
    move-object v1, p1

    .line 159
    move-object v2, p2

    .line 160
    move-object v3, p3

    .line 161
    move-object v4, p4

    .line 162
    move-wide/from16 v6, p5

    .line 163
    .line 164
    move-object v8, v10

    .line 165
    invoke-virtual/range {v0 .. v8}, LLb/c;->j(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmb/b;JLLb/c$a;)Lmb/b;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    return-object v0

    .line 170
    :cond_6
    return-object v5
.end method

.method public final j(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmb/b;JLLb/c$a;)Lmb/b;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lmb/b;",
            "J",
            "LLb/c$a<",
            "Lmb/b;",
            ">;)",
            "Lmb/b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    const-string v10, "\\"

    .line 8
    .line 9
    const/16 v2, 0x5c

    .line 10
    .line 11
    const/4 v11, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x1

    .line 19
    if-gt v3, v4, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    sub-int/2addr v3, v4

    .line 27
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-ne v3, v2, :cond_1

    .line 32
    .line 33
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    sub-int/2addr v3, v4

    .line 38
    invoke-virtual {v0, v11, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v3, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_0
    move-object v3, v10

    .line 46
    :goto_1
    sget-object v4, LLb/c;->h:Lorg/slf4j/Logger;

    .line 47
    .line 48
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_3

    .line 53
    .line 54
    new-instance v5, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v6, "Initial link is "

    .line 60
    .line 61
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    if-eqz v1, :cond_6

    .line 75
    .line 76
    invoke-interface/range {p5 .. p5}, Ldb/l;->i()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_4

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    move-object v4, v1

    .line 88
    :cond_5
    :goto_2
    move-object v12, v3

    .line 89
    goto :goto_4

    .line 90
    :cond_6
    :goto_3
    iget-object v4, v9, LLb/c$a;->b:Ljava/util/Map;

    .line 91
    .line 92
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, Lmb/b;

    .line 97
    .line 98
    if-eqz v4, :cond_7

    .line 99
    .line 100
    sget-object v2, LLb/c;->h:Lorg/slf4j/Logger;

    .line 101
    .line 102
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_5

    .line 107
    .line 108
    new-instance v5, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v6, "Found at "

    .line 114
    .line 115
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-interface {v2, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_7
    invoke-virtual {v3, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    if-lez v5, :cond_8

    .line 134
    .line 135
    invoke-virtual {v3, v11, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    goto :goto_3

    .line 140
    :cond_8
    sget-object v2, LLb/c;->h:Lorg/slf4j/Logger;

    .line 141
    .line 142
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-eqz v5, :cond_5

    .line 147
    .line 148
    new-instance v5, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    const-string v6, "Not found "

    .line 154
    .line 155
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-interface {v2, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :goto_4
    const/4 v2, 0x0

    .line 170
    if-eqz v4, :cond_a

    .line 171
    .line 172
    invoke-interface {v4}, Ldb/l;->j()J

    .line 173
    .line 174
    .line 175
    move-result-wide v5

    .line 176
    cmp-long v3, p6, v5

    .line 177
    .line 178
    if-lez v3, :cond_a

    .line 179
    .line 180
    sget-object v3, LLb/c;->h:Lorg/slf4j/Logger;

    .line 181
    .line 182
    invoke-interface {v3}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_9

    .line 187
    .line 188
    new-instance v4, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    const-string v5, "Expiring links "

    .line 194
    .line 195
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :cond_9
    iget-object v3, v9, LLb/c$a;->b:Ljava/util/Map;

    .line 209
    .line 210
    invoke-interface {v3, v12}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-object v4, v2

    .line 214
    :cond_a
    if-nez v4, :cond_13

    .line 215
    .line 216
    move-object/from16 v13, p1

    .line 217
    .line 218
    invoke-static {v13, v1}, LLb/c;->l(Ldb/d;Ldb/l;)LLb/h0;

    .line 219
    .line 220
    .line 221
    move-result-object v14

    .line 222
    if-nez v14, :cond_c

    .line 223
    .line 224
    if-eqz v14, :cond_b

    .line 225
    .line 226
    invoke-interface {v14}, Ldb/I;->close()V

    .line 227
    .line 228
    .line 229
    :cond_b
    return-object v2

    .line 230
    :cond_c
    :try_start_0
    invoke-interface {v14}, Ldb/I;->z()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    move-object v1, p0

    .line 235
    move-object/from16 v2, p1

    .line 236
    .line 237
    move-object v3, v14

    .line 238
    move-object/from16 v4, p2

    .line 239
    .line 240
    move-object/from16 v5, p2

    .line 241
    .line 242
    move-object/from16 v7, p3

    .line 243
    .line 244
    move-object/from16 v8, p4

    .line 245
    .line 246
    invoke-virtual/range {v1 .. v8}, LLb/c;->k(Ldb/d;LLb/i0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmb/b;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    if-eqz v4, :cond_12

    .line 251
    .line 252
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-interface {v1}, Ldb/i;->k0()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_d

    .line 261
    .line 262
    instance-of v1, v4, Lmb/a;

    .line 263
    .line 264
    if-eqz v1, :cond_d

    .line 265
    .line 266
    move-object v1, v4

    .line 267
    check-cast v1, Lmb/a;

    .line 268
    .line 269
    move-object/from16 v2, p2

    .line 270
    .line 271
    invoke-virtual {v1, v2}, Lmb/a;->n(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    goto :goto_5

    .line 275
    :catchall_0
    move-exception v0

    .line 276
    move-object v1, v0

    .line 277
    goto/16 :goto_8

    .line 278
    .line 279
    :cond_d
    move-object/from16 v2, p2

    .line 280
    .line 281
    :goto_5
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    add-int/lit8 v1, v1, 0x2

    .line 286
    .line 287
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    add-int/2addr v1, v2

    .line 292
    invoke-interface {v4, v1}, Lmb/b;->e(I)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v4}, Ldb/l;->m()I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-eqz v0, :cond_e

    .line 300
    .line 301
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    goto :goto_6

    .line 306
    :cond_e
    const/4 v2, 0x0

    .line 307
    :goto_6
    if-le v1, v2, :cond_f

    .line 308
    .line 309
    sget-object v1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 310
    .line 311
    const-string v2, "Consumed more than we provided"

    .line 312
    .line 313
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :cond_f
    if-eqz v0, :cond_10

    .line 317
    .line 318
    invoke-interface {v4}, Ldb/l;->m()I

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    if-lez v1, :cond_10

    .line 323
    .line 324
    invoke-interface {v4}, Ldb/l;->m()I

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    invoke-virtual {v0, v11, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v10

    .line 332
    :cond_10
    invoke-interface {v4, v10}, Lmb/b;->f(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 336
    .line 337
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    if-eqz v1, :cond_11

    .line 342
    .line 343
    new-instance v1, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 346
    .line 347
    .line 348
    const-string v2, "Have referral "

    .line 349
    .line 350
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    :cond_11
    iget-object v0, v9, LLb/c$a;->b:Ljava/util/Map;

    .line 364
    .line 365
    invoke-interface {v0, v10, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    goto :goto_7

    .line 369
    :cond_12
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 370
    .line 371
    new-instance v1, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 374
    .line 375
    .line 376
    const-string v2, "No referral found for "

    .line 377
    .line 378
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 389
    .line 390
    .line 391
    :goto_7
    invoke-interface {v14}, Ldb/I;->close()V

    .line 392
    .line 393
    .line 394
    goto :goto_a

    .line 395
    :goto_8
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 396
    :catchall_1
    move-exception v0

    .line 397
    move-object v2, v0

    .line 398
    :try_start_2
    invoke-interface {v14}, Ldb/I;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 399
    .line 400
    .line 401
    goto :goto_9

    .line 402
    :catchall_2
    move-exception v0

    .line 403
    move-object v3, v0

    .line 404
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 405
    .line 406
    .line 407
    :goto_9
    throw v2

    .line 408
    :cond_13
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 409
    .line 410
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-eqz v1, :cond_14

    .line 415
    .line 416
    new-instance v1, Ljava/lang/StringBuilder;

    .line 417
    .line 418
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 419
    .line 420
    .line 421
    const-string v2, "Have cached referral for "

    .line 422
    .line 423
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-interface {v4}, Ldb/l;->i()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    const-string v2, " "

    .line 434
    .line 435
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    :cond_14
    :goto_a
    return-object v4
.end method

.method public k(Ldb/d;LLb/i0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmb/b;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p7

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-interface {v3}, Ldb/i;->p0()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    return-object v4

    .line 17
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "\\"

    .line 23
    .line 24
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    move-object v6, p3

    .line 28
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    move-object/from16 v5, p6

    .line 35
    .line 36
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    new-instance v5, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    :cond_1
    :try_start_0
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 61
    .line 62
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_2

    .line 67
    .line 68
    new-instance v5, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v6, "Fetching referral for "

    .line 74
    .line 75
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-interface {v0, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catch_0
    move-exception v0

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    :goto_0
    const/4 v10, 0x0

    .line 92
    move-object v5, p2

    .line 93
    move-object v6, p1

    .line 94
    move-object v7, v3

    .line 95
    move-object/from16 v8, p5

    .line 96
    .line 97
    move-object v9, p4

    .line 98
    invoke-interface/range {v5 .. v10}, LLb/i0;->J2(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-eqz v5, :cond_6

    .line 103
    .line 104
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_3

    .line 109
    .line 110
    const-string v6, "Referral for %s: %s"

    .line 111
    .line 112
    const/4 v7, 0x2

    .line 113
    new-array v7, v7, [Ljava/lang/Object;

    .line 114
    .line 115
    aput-object v3, v7, v2

    .line 116
    .line 117
    aput-object v5, v7, v1

    .line 118
    .line 119
    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-interface {v0, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_3
    const-class v0, Lmb/b;

    .line 127
    .line 128
    invoke-interface {v5, v0}, Ldb/l;->a(Ljava/lang/Class;)Ldb/l;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Lmb/b;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    .line 134
    return-object v0

    .line 135
    :goto_1
    sget-object v5, LLb/c;->h:Lorg/slf4j/Logger;

    .line 136
    .line 137
    invoke-interface {v5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_4

    .line 142
    .line 143
    const-string v6, "Getting referral for %s failed"

    .line 144
    .line 145
    new-array v1, v1, [Ljava/lang/Object;

    .line 146
    .line 147
    aput-object v3, v1, v2

    .line 148
    .line 149
    invoke-static {v6, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-interface {v5, v1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    :cond_4
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-interface {v1}, Ldb/i;->v()Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_6

    .line 165
    .line 166
    instance-of v1, v0, LLb/K;

    .line 167
    .line 168
    if-nez v1, :cond_5

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_5
    check-cast v0, LLb/K;

    .line 172
    .line 173
    throw v0

    .line 174
    :cond_6
    :goto_2
    return-object v4
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lmb/b;
    .locals 5

    .line 1
    sget-object v0, LLb/c;->h:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "No match for domain based root, checking standalone "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, LLb/c;->f:Ljava/lang/Object;

    .line 30
    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    iget-object v1, p0, LLb/c;->e:LLb/c$a;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-wide v2, v1, LLb/c$a;->a:J

    .line 37
    .line 38
    cmp-long v4, p4, v2

    .line 39
    .line 40
    if-lez v4, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_1
    :goto_0
    new-instance v1, LLb/c$a;

    .line 47
    .line 48
    const-wide/16 p4, 0x0

    .line 49
    .line 50
    invoke-direct {v1, p4, p5}, LLb/c$a;-><init>(J)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iput-object v1, p0, LLb/c;->e:LLb/c$a;

    .line 54
    .line 55
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    new-instance p4, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string p5, "\\"

    .line 62
    .line 63
    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p1, "\\"

    .line 70
    .line 71
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string p2, "\\"

    .line 82
    .line 83
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-nez p2, :cond_3

    .line 88
    .line 89
    new-instance p2, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    :cond_3
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object p2, v1, LLb/c$a;->b:Ljava/util/Map;

    .line 111
    .line 112
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result p3

    .line 124
    :cond_4
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result p4

    .line 128
    if-eqz p4, :cond_8

    .line 129
    .line 130
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p4

    .line 134
    check-cast p4, Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 137
    .line 138
    .line 139
    move-result p5

    .line 140
    if-ne p5, p3, :cond_5

    .line 141
    .line 142
    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p5

    .line 146
    goto :goto_2

    .line 147
    :cond_5
    if-ge p5, p3, :cond_7

    .line 148
    .line 149
    invoke-virtual {p1, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result p5

    .line 153
    :goto_2
    if-eqz p5, :cond_4

    .line 154
    .line 155
    sget-object p1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 156
    .line 157
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    if-eqz p2, :cond_6

    .line 162
    .line 163
    new-instance p2, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    const-string p3, "Matched "

    .line 169
    .line 170
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    :cond_6
    iget-object p1, v1, LLb/c$a;->b:Ljava/util/Map;

    .line 184
    .line 185
    invoke-interface {p1, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Lmb/b;

    .line 190
    .line 191
    return-object p1

    .line 192
    :cond_7
    sget-object p5, LLb/c;->h:Lorg/slf4j/Logger;

    .line 193
    .line 194
    invoke-interface {p5}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-eqz v0, :cond_4

    .line 199
    .line 200
    new-instance v0, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string v2, " vs. "

    .line 209
    .line 210
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p4

    .line 220
    invoke-interface {p5, p4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_8
    sget-object p2, LLb/c;->h:Lorg/slf4j/Logger;

    .line 225
    .line 226
    invoke-interface {p2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 227
    .line 228
    .line 229
    move-result p3

    .line 230
    if-eqz p3, :cond_9

    .line 231
    .line 232
    new-instance p3, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    const-string p4, "No match for "

    .line 238
    .line 239
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    invoke-interface {p2, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    :cond_9
    const/4 p1, 0x0

    .line 253
    return-object p1

    .line 254
    :goto_3
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 255
    throw p1
.end method

.method public final n(Ldb/d;)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LLb/c$a<",
            "Lmb/b;",
            ">;>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_e

    .line 11
    .line 12
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ldb/j;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_e

    .line 21
    .line 22
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ldb/j;->b()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    goto/16 :goto_7

    .line 37
    .line 38
    :cond_0
    iget-object v0, p0, LLb/c;->a:LLb/c$a;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    iget-object v0, p0, LLb/c;->a:LLb/c$a;

    .line 47
    .line 48
    iget-wide v4, v0, LLb/c$a;->a:J

    .line 49
    .line 50
    cmp-long v0, v2, v4

    .line 51
    .line 52
    if-lez v0, :cond_1

    .line 53
    .line 54
    iput-object v1, p0, LLb/c;->a:LLb/c$a;

    .line 55
    .line 56
    :cond_1
    iget-object v0, p0, LLb/c;->a:LLb/c$a;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    iget-object p1, v0, LLb/c$a;->b:Ljava/util/Map;

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_2
    const-wide/16 v2, 0xa

    .line 64
    .line 65
    :try_start_0
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Ldb/j;->b()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {p0, p1, v8}, LLb/c;->b(Ldb/d;Ljava/lang/String;)Ldb/I;

    .line 74
    .line 75
    .line 76
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    :try_start_1
    new-instance v10, LLb/c$a;

    .line 78
    .line 79
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-interface {v4}, Ldb/i;->H()J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    mul-long v4, v4, v2

    .line 88
    .line 89
    invoke-direct {v10, v4, v5}, LLb/c$a;-><init>(J)V

    .line 90
    .line 91
    .line 92
    if-eqz v0, :cond_3

    .line 93
    .line 94
    const-class v4, LLb/i0;

    .line 95
    .line 96
    invoke-interface {v0, v4}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    check-cast v4, LLb/i0;

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :catchall_0
    move-exception v1

    .line 104
    goto/16 :goto_3

    .line 105
    .line 106
    :cond_3
    move-object v4, v1

    .line 107
    :goto_0
    if-eqz v4, :cond_4

    .line 108
    .line 109
    invoke-interface {p1}, Ldb/d;->c()Ldb/d;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    const-string v6, ""

    .line 114
    .line 115
    invoke-interface {v4}, Ldb/I;->z()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    const/4 v9, 0x0

    .line 120
    invoke-interface/range {v4 .. v9}, LLb/i0;->J2(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    move-object v4, v1

    .line 126
    :goto_1
    if-eqz v4, :cond_8

    .line 127
    .line 128
    const-class v1, Lmb/b;

    .line 129
    .line 130
    invoke-interface {v4, v1}, Ldb/l;->a(Ljava/lang/Class;)Ldb/l;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    check-cast v1, Lmb/b;

    .line 135
    .line 136
    move-object v4, v1

    .line 137
    :cond_5
    invoke-interface {v4}, Ldb/l;->getServer()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    iget-object v6, v10, LLb/c$a;->b:Ljava/util/Map;

    .line 146
    .line 147
    new-instance v7, Ljava/util/HashMap;

    .line 148
    .line 149
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-interface {v6, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    sget-object v6, LLb/c;->h:Lorg/slf4j/Logger;

    .line 156
    .line 157
    invoke-interface {v6}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_6

    .line 162
    .line 163
    new-instance v7, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    const-string v8, "Inserting cache entry for domain "

    .line 169
    .line 170
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v5, ": "

    .line 177
    .line 178
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-interface {v6, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    invoke-interface {v4}, Lmb/b;->next()Lmb/b;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    if-ne v4, v1, :cond_5

    .line 196
    .line 197
    iput-object v10, p0, LLb/c;->a:LLb/c$a;

    .line 198
    .line 199
    iget-object v1, v10, LLb/c$a;->b:Ljava/util/Map;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 200
    .line 201
    if-eqz v0, :cond_7

    .line 202
    .line 203
    :try_start_2
    invoke-interface {v0}, Ldb/I;->close()V

    .line 204
    .line 205
    .line 206
    goto :goto_2

    .line 207
    :catch_0
    move-exception v0

    .line 208
    goto :goto_5

    .line 209
    :cond_7
    :goto_2
    return-object v1

    .line 210
    :cond_8
    if-eqz v0, :cond_9

    .line 211
    .line 212
    invoke-interface {v0}, Ldb/I;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 213
    .line 214
    .line 215
    :cond_9
    return-object v1

    .line 216
    :goto_3
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 217
    :catchall_1
    move-exception v4

    .line 218
    if-eqz v0, :cond_a

    .line 219
    .line 220
    :try_start_4
    invoke-interface {v0}, Ldb/I;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 221
    .line 222
    .line 223
    goto :goto_4

    .line 224
    :catchall_2
    move-exception v0

    .line 225
    :try_start_5
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 226
    .line 227
    .line 228
    :cond_a
    :goto_4
    throw v4
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 229
    :goto_5
    sget-object v1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 230
    .line 231
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-eqz v4, :cond_b

    .line 236
    .line 237
    new-instance v4, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    const-string v5, "getting trusted domains failed: "

    .line 243
    .line 244
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    invoke-interface {v5}, Ldb/j;->b()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    invoke-interface {v1, v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 263
    .line 264
    .line 265
    :cond_b
    new-instance v1, LLb/c$a;

    .line 266
    .line 267
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-interface {v4}, Ldb/i;->H()J

    .line 272
    .line 273
    .line 274
    move-result-wide v4

    .line 275
    mul-long v4, v4, v2

    .line 276
    .line 277
    invoke-direct {v1, v4, v5}, LLb/c$a;-><init>(J)V

    .line 278
    .line 279
    .line 280
    iput-object v1, p0, LLb/c;->a:LLb/c$a;

    .line 281
    .line 282
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    invoke-interface {p1}, Ldb/i;->v()Z

    .line 287
    .line 288
    .line 289
    move-result p1

    .line 290
    if-eqz p1, :cond_d

    .line 291
    .line 292
    instance-of p1, v0, LLb/K;

    .line 293
    .line 294
    if-nez p1, :cond_c

    .line 295
    .line 296
    goto :goto_6

    .line 297
    :cond_c
    check-cast v0, LLb/K;

    .line 298
    .line 299
    throw v0

    .line 300
    :cond_d
    :goto_6
    iget-object p1, p0, LLb/c;->a:LLb/c$a;

    .line 301
    .line 302
    iget-object p1, p1, LLb/c$a;->b:Ljava/util/Map;

    .line 303
    .line 304
    return-object p1

    .line 305
    :cond_e
    :goto_7
    return-object v1
.end method

.method public final o(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    move-object/from16 v10, p4

    .line 6
    .line 7
    move/from16 v11, p5

    .line 8
    .line 9
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ldb/i;->p0()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-nez v1, :cond_9

    .line 19
    .line 20
    if-eqz v0, :cond_9

    .line 21
    .line 22
    const-string v1, "IPC$"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_9

    .line 29
    .line 30
    if-gtz v11, :cond_0

    .line 31
    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_0
    if-nez p2, :cond_1

    .line 35
    .line 36
    return-object v2

    .line 37
    :cond_1
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v12

    .line 41
    sget-object v1, LLb/c;->h:Lorg/slf4j/Logger;

    .line 42
    .line 43
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    const-string v3, "Resolving \\%s\\%s%s"

    .line 50
    .line 51
    const/4 v4, 0x3

    .line 52
    new-array v4, v4, [Ljava/lang/Object;

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    aput-object v12, v4, v5

    .line 56
    .line 57
    const/4 v5, 0x1

    .line 58
    aput-object v0, v4, v5

    .line 59
    .line 60
    if-eqz v10, :cond_2

    .line 61
    .line 62
    move-object v5, v10

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const-string v5, ""

    .line 65
    .line 66
    :goto_0
    const/4 v6, 0x2

    .line 67
    aput-object v5, v4, v6

    .line 68
    .line 69
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-interface {v1, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 77
    .line 78
    .line 79
    move-result-wide v13

    .line 80
    iget-object v15, v9, LLb/c;->b:Ljava/lang/Object;

    .line 81
    .line 82
    monitor-enter v15

    .line 83
    :try_start_0
    invoke-virtual/range {p0 .. p1}, LLb/c;->n(Ldb/d;)Ljava/util/Map;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    if-eqz v3, :cond_6

    .line 88
    .line 89
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    invoke-static {v3}, LLb/c;->f(Ljava/util/Map;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {v3, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    move-object v8, v1

    .line 110
    check-cast v8, Ljava/util/Map;

    .line 111
    .line 112
    if-eqz v8, :cond_5

    .line 113
    .line 114
    move-object/from16 v1, p0

    .line 115
    .line 116
    move-object/from16 v2, p1

    .line 117
    .line 118
    move-object v3, v12

    .line 119
    move-object v4, v0

    .line 120
    move-object/from16 v5, p4

    .line 121
    .line 122
    move-wide v6, v13

    .line 123
    invoke-virtual/range {v1 .. v8}, LLb/c;->i(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;)Lmb/b;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    :cond_5
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-interface {v1}, Ldb/i;->k0()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_6

    .line 136
    .line 137
    instance-of v1, v2, Lmb/a;

    .line 138
    .line 139
    if-eqz v1, :cond_6

    .line 140
    .line 141
    move-object v1, v2

    .line 142
    check-cast v1, Lmb/a;

    .line 143
    .line 144
    invoke-virtual {v1, v12}, Lmb/a;->n(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    :cond_6
    move-object v3, v0

    .line 148
    monitor-exit v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 149
    if-nez v2, :cond_7

    .line 150
    .line 151
    if-eqz v10, :cond_7

    .line 152
    .line 153
    move-object/from16 v1, p0

    .line 154
    .line 155
    move-object v2, v12

    .line 156
    move-object/from16 v4, p4

    .line 157
    .line 158
    move-wide v5, v13

    .line 159
    invoke-virtual/range {v1 .. v6}, LLb/c;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lmb/b;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    :cond_7
    if-eqz v2, :cond_8

    .line 164
    .line 165
    invoke-interface {v2}, Lmb/b;->d()Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_8

    .line 170
    .line 171
    move-object/from16 v0, p1

    .line 172
    .line 173
    invoke-virtual {v9, v0, v10, v11, v2}, LLb/c;->p(Ldb/d;Ljava/lang/String;ILmb/b;)Lmb/b;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    :cond_8
    return-object v2

    .line 178
    :goto_2
    :try_start_1
    monitor-exit v15
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 179
    throw v0

    .line 180
    :cond_9
    :goto_3
    return-object v2
.end method

.method public final p(Ldb/d;Ljava/lang/String;ILmb/b;)Lmb/b;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    :cond_0
    invoke-interface/range {p4 .. p4}, Lmb/b;->next()Lmb/b;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-interface/range {p4 .. p4}, Ldb/l;->getPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    const-string v6, ""

    .line 16
    .line 17
    if-eqz v5, :cond_1

    .line 18
    .line 19
    new-instance v5, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const/16 v7, 0x5c

    .line 25
    .line 26
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-interface/range {p4 .. p4}, Ldb/l;->getPath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-object v5, v6

    .line 42
    :goto_0
    new-instance v7, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-interface {v4}, Ldb/l;->m()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    invoke-virtual {v0, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    :cond_2
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    sget-object v5, LLb/c;->h:Lorg/slf4j/Logger;

    .line 68
    .line 69
    invoke-interface {v5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_3

    .line 74
    .line 75
    invoke-interface {v4}, Ldb/l;->getServer()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-interface {v4}, Ldb/l;->b()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-interface {v4}, Ldb/l;->getPath()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    const/4 v9, 0x5

    .line 88
    new-array v9, v9, [Ljava/lang/Object;

    .line 89
    .line 90
    const/4 v10, 0x0

    .line 91
    aput-object v6, v9, v10

    .line 92
    .line 93
    aput-object v7, v9, v2

    .line 94
    .line 95
    const/4 v6, 0x2

    .line 96
    aput-object v8, v9, v6

    .line 97
    .line 98
    const/4 v6, 0x3

    .line 99
    aput-object v0, v9, v6

    .line 100
    .line 101
    const/4 v6, 0x4

    .line 102
    aput-object v12, v9, v6

    .line 103
    .line 104
    const-string v6, "Intermediate referral, server %s share %s refPath %s origPath %s nextPath %s"

    .line 105
    .line 106
    invoke-static {v6, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-interface {v5, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    invoke-interface {v4}, Ldb/l;->getServer()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    invoke-interface {v4}, Ldb/l;->b()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    add-int/lit8 v13, p3, -0x1

    .line 122
    .line 123
    move-object v8, p0

    .line 124
    move-object v9, p1

    .line 125
    invoke-virtual/range {v8 .. v13}, LLb/c;->o(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    if-eqz v6, :cond_6

    .line 130
    .line 131
    invoke-interface {v5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-eqz v7, :cond_4

    .line 136
    .line 137
    new-instance v7, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v8, "Next referral is "

    .line 143
    .line 144
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-interface {v5, v7}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :cond_4
    if-nez v3, :cond_5

    .line 158
    .line 159
    invoke-interface {v4, v6}, Lmb/b;->p(Ldb/l;)Lmb/b;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    goto :goto_1

    .line 164
    :cond_5
    invoke-interface {v4, v6}, Lmb/b;->p(Ldb/l;)Lmb/b;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-interface {v3, v5}, Lmb/b;->k(Lmb/b;)V

    .line 169
    .line 170
    .line 171
    :cond_6
    :goto_1
    if-ne v4, v1, :cond_0

    .line 172
    .line 173
    if-eqz v3, :cond_7

    .line 174
    .line 175
    return-object v3

    .line 176
    :cond_7
    return-object v1
.end method
