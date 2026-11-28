.class public final Lcom/google/protobuf/q$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/q$c$a;,
        Lcom/google/protobuf/q$c$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/google/protobuf/q$h;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Z

.field public final c:Ljava/util/HashMap;


# direct methods
.method public constructor <init>([Lcom/google/protobuf/q$h;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/protobuf/q$c;->c:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/IdentityHashMap;

    .line 12
    .line 13
    array-length v1, p1

    .line 14
    invoke-direct {v0, v1}, Ljava/util/IdentityHashMap;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/google/protobuf/q$c;->a:Ljava/util/Set;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lcom/google/protobuf/q$c;->b:Z

    .line 25
    .line 26
    array-length v0, p1

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    if-ge v1, v0, :cond_0

    .line 29
    .line 30
    aget-object v2, p1, v1

    .line 31
    .line 32
    iget-object v3, p0, Lcom/google/protobuf/q$c;->a:Ljava/util/Set;

    .line 33
    .line 34
    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lcom/google/protobuf/q$c;->d(Lcom/google/protobuf/q$h;)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p1, p0, Lcom/google/protobuf/q$c;->a:Ljava/util/Set;

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/google/protobuf/q$h;

    .line 60
    .line 61
    :try_start_0
    iget-object v1, v0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/google/protobuf/p$i;->b()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/q$c;->a(Lcom/google/protobuf/q$h;Ljava/lang/String;)V
    :try_end_0
    .catch Lcom/google/protobuf/q$d; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :catch_0
    move-exception p0

    .line 72
    new-instance p1, Ljava/lang/AssertionError;

    .line 73
    .line 74
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    throw p1

    .line 78
    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/q$h;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p2, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0, p1, v1}, Lcom/google/protobuf/q$c;->a(Lcom/google/protobuf/q$h;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    new-instance v1, Lcom/google/protobuf/q$c$a;

    .line 27
    .line 28
    invoke-direct {v1, v0, p2, p1}, Lcom/google/protobuf/q$c$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/google/protobuf/q$h;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/google/protobuf/q$c;->c:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {p0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/google/protobuf/q$i;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    instance-of p0, v1, Lcom/google/protobuf/q$c$a;

    .line 45
    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 50
    .line 51
    const-string p2, "\""

    .line 52
    .line 53
    const-string v2, "\" is already defined (as something other than a package) in file \""

    .line 54
    .line 55
    invoke-static {p2, v0, v2}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {v1}, Lcom/google/protobuf/q$i;->a()Lcom/google/protobuf/q$h;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v0, v0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v0, "\"."

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-direct {p0, p1, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$h;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_2
    :goto_1
    return-void
.end method

.method public final b(Lcom/google/protobuf/q$i;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/protobuf/q$i;->g()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_8

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const-string v4, "\""

    .line 18
    .line 19
    if-ge v2, v3, :cond_4

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/16 v5, 0x61

    .line 26
    .line 27
    if-gt v5, v3, :cond_0

    .line 28
    .line 29
    const/16 v5, 0x7a

    .line 30
    .line 31
    if-le v3, v5, :cond_3

    .line 32
    .line 33
    :cond_0
    const/16 v5, 0x41

    .line 34
    .line 35
    if-gt v5, v3, :cond_1

    .line 36
    .line 37
    const/16 v5, 0x5a

    .line 38
    .line 39
    if-le v3, v5, :cond_3

    .line 40
    .line 41
    :cond_1
    const/16 v5, 0x5f

    .line 42
    .line 43
    if-eq v3, v5, :cond_3

    .line 44
    .line 45
    const/16 v5, 0x30

    .line 46
    .line 47
    if-gt v5, v3, :cond_2

    .line 48
    .line 49
    const/16 v5, 0x39

    .line 50
    .line 51
    if-gt v3, v5, :cond_2

    .line 52
    .line 53
    if-lez v2, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 57
    .line 58
    const-string v1, "\" is not a valid identifier."

    .line 59
    .line 60
    invoke-static {v4, v0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-direct {p0, p1, v0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/q$i;->e()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object p0, p0, Lcom/google/protobuf/q$c;->c:Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lcom/google/protobuf/q$i;

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    invoke-virtual {p0, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/google/protobuf/q$i;->a()Lcom/google/protobuf/q$h;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {v2}, Lcom/google/protobuf/q$i;->a()Lcom/google/protobuf/q$h;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const-string v5, "\"."

    .line 97
    .line 98
    if-ne p0, v3, :cond_6

    .line 99
    .line 100
    const/16 p0, 0x2e

    .line 101
    .line 102
    invoke-virtual {v0, p0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    const/4 v2, -0x1

    .line 107
    if-ne p0, v2, :cond_5

    .line 108
    .line 109
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 110
    .line 111
    const-string v1, "\" is already defined."

    .line 112
    .line 113
    invoke-static {v4, v0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-direct {p0, p1, v0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0

    .line 121
    :cond_5
    new-instance v2, Lcom/google/protobuf/q$d;

    .line 122
    .line 123
    new-instance v3, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v4, p0, 0x1

    .line 129
    .line 130
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v4, "\" is already defined in \""

    .line 138
    .line 139
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v1, p0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-direct {v2, p1, p0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw v2

    .line 160
    :cond_6
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 161
    .line 162
    const-string v1, "\" is already defined in file \""

    .line 163
    .line 164
    invoke-static {v4, v0, v1}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v2}, Lcom/google/protobuf/q$i;->a()Lcom/google/protobuf/q$h;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iget-object v1, v1, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-direct {p0, p1, v0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_7
    return-void

    .line 193
    :cond_8
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 194
    .line 195
    const-string v0, "Missing name."

    .line 196
    .line 197
    invoke-direct {p0, p1, v0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p0
.end method

.method public final c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$c;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/protobuf/q$i;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    sget-object v1, Lcom/google/protobuf/q$c$b;->ALL_SYMBOLS:Lcom/google/protobuf/q$c$b;

    .line 12
    .line 13
    if-eq p2, v1, :cond_2

    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/q$c$b;->TYPES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 16
    .line 17
    if-ne p2, v1, :cond_1

    .line 18
    .line 19
    instance-of v1, v0, Lcom/google/protobuf/q$b;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    instance-of v1, v0, Lcom/google/protobuf/q$e;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    :cond_0
    return-object v0

    .line 28
    :cond_1
    sget-object v1, Lcom/google/protobuf/q$c$b;->AGGREGATES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 29
    .line 30
    if-ne p2, v1, :cond_3

    .line 31
    .line 32
    instance-of v1, v0, Lcom/google/protobuf/q$b;

    .line 33
    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    instance-of v1, v0, Lcom/google/protobuf/q$e;

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    instance-of v1, v0, Lcom/google/protobuf/q$c$a;

    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    instance-of v1, v0, Lcom/google/protobuf/q$l;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    :cond_2
    return-object v0

    .line 49
    :cond_3
    iget-object p0, p0, Lcom/google/protobuf/q$c;->a:Ljava/util/Set;

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Lcom/google/protobuf/q$h;

    .line 66
    .line 67
    iget-object v0, v0, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 68
    .line 69
    iget-object v0, v0, Lcom/google/protobuf/q$c;->c:Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/google/protobuf/q$i;

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    sget-object v1, Lcom/google/protobuf/q$c$b;->ALL_SYMBOLS:Lcom/google/protobuf/q$c$b;

    .line 80
    .line 81
    if-eq p2, v1, :cond_7

    .line 82
    .line 83
    sget-object v1, Lcom/google/protobuf/q$c$b;->TYPES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 84
    .line 85
    if-ne p2, v1, :cond_6

    .line 86
    .line 87
    instance-of v1, v0, Lcom/google/protobuf/q$b;

    .line 88
    .line 89
    if-nez v1, :cond_5

    .line 90
    .line 91
    instance-of v1, v0, Lcom/google/protobuf/q$e;

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    :cond_5
    return-object v0

    .line 96
    :cond_6
    sget-object v1, Lcom/google/protobuf/q$c$b;->AGGREGATES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 97
    .line 98
    if-ne p2, v1, :cond_4

    .line 99
    .line 100
    instance-of v1, v0, Lcom/google/protobuf/q$b;

    .line 101
    .line 102
    if-nez v1, :cond_7

    .line 103
    .line 104
    instance-of v1, v0, Lcom/google/protobuf/q$e;

    .line 105
    .line 106
    if-nez v1, :cond_7

    .line 107
    .line 108
    instance-of v1, v0, Lcom/google/protobuf/q$c$a;

    .line 109
    .line 110
    if-nez v1, :cond_7

    .line 111
    .line 112
    instance-of v1, v0, Lcom/google/protobuf/q$l;

    .line 113
    .line 114
    if-eqz v1, :cond_4

    .line 115
    .line 116
    :cond_7
    return-object v0

    .line 117
    :cond_8
    const/4 p0, 0x0

    .line 118
    return-object p0
.end method

.method public final d(Lcom/google/protobuf/q$h;)V
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/google/protobuf/q$h;->f:[Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/google/protobuf/q$h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/google/protobuf/q$c;->a:Ljava/util/Set;

    .line 28
    .line 29
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/google/protobuf/q$c;->d(Lcom/google/protobuf/q$h;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-void
.end method

.method public final e(Ljava/lang/String;Lcom/google/protobuf/q$i;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0, p3}, Lcom/google/protobuf/q$c;->c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    goto :goto_3

    .line 19
    :cond_0
    const/16 v1, 0x2e

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, -0x1

    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    .line 28
    move-object v3, p1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    invoke-virtual {p1, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/google/protobuf/q$i;->e()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->lastIndexOf(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-ne v5, v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, p1, p3}, Lcom/google/protobuf/q$c;->c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    move-object v0, p1

    .line 55
    goto :goto_3

    .line 56
    :cond_2
    add-int/lit8 v6, v5, 0x1

    .line 57
    .line 58
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    sget-object v8, Lcom/google/protobuf/q$c$b;->AGGREGATES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 69
    .line 70
    invoke-virtual {p0, v7, v8}, Lcom/google/protobuf/q$c;->c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    if-eqz v7, :cond_6

    .line 75
    .line 76
    if-eq v1, v2, :cond_3

    .line 77
    .line 78
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p0, v0, p3}, Lcom/google/protobuf/q$c;->c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    move-object v1, v0

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    move-object v1, v7

    .line 95
    :goto_2
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :goto_3
    if-nez v1, :cond_5

    .line 100
    .line 101
    iget-boolean v1, p0, Lcom/google/protobuf/q$c;->b:Z

    .line 102
    .line 103
    if-eqz v1, :cond_4

    .line 104
    .line 105
    sget-object v1, Lcom/google/protobuf/q$c$b;->TYPES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 106
    .line 107
    if-ne p3, v1, :cond_4

    .line 108
    .line 109
    sget-object p2, Lcom/google/protobuf/q;->a:Ljava/util/logging/Logger;

    .line 110
    .line 111
    new-instance p3, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    const-string v1, "The descriptor for message type \""

    .line 114
    .line 115
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string p1, "\" cannot be found and a placeholder is created for it"

    .line 122
    .line 123
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p2, p1}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    new-instance p1, Lcom/google/protobuf/q$b;

    .line 134
    .line 135
    invoke-direct {p1, v0}, Lcom/google/protobuf/q$b;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object p0, p0, Lcom/google/protobuf/q$c;->a:Ljava/util/Set;

    .line 139
    .line 140
    iget-object p2, p1, Lcom/google/protobuf/q$b;->c:Lcom/google/protobuf/q$h;

    .line 141
    .line 142
    invoke-interface {p0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    return-object p1

    .line 146
    :cond_4
    new-instance p0, Lcom/google/protobuf/q$d;

    .line 147
    .line 148
    const-string p3, "\""

    .line 149
    .line 150
    const-string v0, "\" is not defined."

    .line 151
    .line 152
    invoke-static {p3, p1, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-direct {p0, p2, p1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_5
    return-object v1

    .line 161
    :cond_6
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 162
    .line 163
    .line 164
    goto :goto_1
.end method
