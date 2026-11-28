.class public Ll9/i;
.super Lj9/k;
.source "SourceFile"


# static fields
.field public static final A:[B

.field public static final B:[B


# instance fields
.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Ljava/util/Map;

.field public u:Ljava/util/List;

.field public v:[Ljava/lang/String;

.field public w:Ljava/lang/String;

.field public x:Ll9/t;

.field public y:Lj9/e;

.field public z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll9/i;->A:[B

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    new-array v0, v0, [B

    .line 11
    .line 12
    fill-array-data v0, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v0, Ll9/i;->B:[B

    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :array_0
    .array-data 1
        0xdt
        0xat
    .end array-data

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    nop

    .line 25
    :array_1
    .array-data 1
        0x44t
        0x4ft
        0x4et
        0x45t
        0xdt
        0xat
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IZLjava/io/PrintStream;Ljava/util/Properties;Z)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    move-object v0, p1

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "mail."

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v7

    .line 17
    move-object v1, p0

    .line 18
    move-object v2, p2

    .line 19
    move v3, p3

    .line 20
    move v4, p4

    .line 21
    move-object v5, p5

    .line 22
    move-object/from16 v6, p6

    .line 23
    .line 24
    move/from16 v8, p7

    .line 25
    .line 26
    invoke-direct/range {v1 .. v8}, Lj9/k;-><init>(Ljava/lang/String;IZLjava/io/PrintStream;Ljava/util/Properties;Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iput-boolean v1, v9, Ll9/i;->q:Z

    .line 31
    .line 32
    iput-boolean v1, v9, Ll9/i;->r:Z

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    iput-object v2, v9, Ll9/i;->t:Ljava/util/Map;

    .line 36
    .line 37
    iput-object v2, v9, Ll9/i;->u:Ljava/util/List;

    .line 38
    .line 39
    :try_start_0
    iput-object v0, v9, Ll9/i;->w:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0}, Ll9/i;->w()V

    .line 42
    .line 43
    .line 44
    const-string v0, "IMAP4rev1"

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v2, 0x1

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    iput-boolean v2, v9, Ll9/i;->r:Z

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    :goto_0
    const/4 v0, 0x2

    .line 59
    new-array v0, v0, [Ljava/lang/String;

    .line 60
    .line 61
    iput-object v0, v9, Ll9/i;->v:[Ljava/lang/String;

    .line 62
    .line 63
    const-string v3, "UTF-8"

    .line 64
    .line 65
    aput-object v3, v0, v1

    .line 66
    .line 67
    invoke-static {}, Ljavax/mail/internet/MimeUtility;->getDefaultJavaCharset()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v1}, Ljavax/mail/internet/MimeUtility;->mimeCharset(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    aput-object v1, v0, v2

    .line 76
    .line 77
    iput-boolean v2, v9, Ll9/i;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    return-void

    .line 80
    :goto_1
    iget-boolean v1, v9, Ll9/i;->q:Z

    .line 81
    .line 82
    if-nez v1, :cond_1

    .line 83
    .line 84
    invoke-virtual {p0}, Ll9/i;->c()V

    .line 85
    .line 86
    .line 87
    :cond_1
    throw v0
.end method


# virtual methods
.method public final A(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lj9/b;->o(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "COPY"

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public declared-synchronized A0()Lj9/m;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ll9/i;->z:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Ll9/i;->l()Lj9/m;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception v0

    .line 17
    :try_start_2
    invoke-static {v0}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :catch_1
    move-exception v0

    .line 23
    invoke-static {v0}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 24
    .line 25
    .line 26
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    :goto_0
    monitor-exit p0

    .line 28
    return-object v0

    .line 29
    :goto_1
    monitor-exit p0

    .line 30
    throw v0
.end method

.method public B([Ll9/p;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/p;->d([Ll9/p;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Ll9/i;->A(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public B0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance v0, Lj9/b;

    .line 10
    .line 11
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p2}, Lj9/b;->o(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "RENAME"

    .line 21
    .line 22
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public C(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "CREATE"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public C0([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Ll9/i;->x:Ll9/t;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    :try_start_0
    const-class v1, Ll9/k;

    .line 10
    .line 11
    const/4 v4, 0x6

    .line 12
    new-array v5, v4, [Ljava/lang/Class;

    .line 13
    .line 14
    const-class v6, Ll9/i;

    .line 15
    .line 16
    aput-object v6, v5, v2

    .line 17
    .line 18
    aput-object v0, v5, v3

    .line 19
    .line 20
    const-class v6, Ljava/util/Properties;

    .line 21
    .line 22
    const/4 v7, 0x2

    .line 23
    aput-object v6, v5, v7

    .line 24
    .line 25
    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 26
    .line 27
    const/4 v8, 0x3

    .line 28
    aput-object v6, v5, v8

    .line 29
    .line 30
    const-class v6, Ljava/io/PrintStream;

    .line 31
    .line 32
    const/4 v9, 0x4

    .line 33
    aput-object v6, v5, v9

    .line 34
    .line 35
    const/4 v6, 0x5

    .line 36
    aput-object v0, v5, v6

    .line 37
    .line 38
    invoke-virtual {v1, v5}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-array v1, v4, [Ljava/lang/Object;

    .line 43
    .line 44
    aput-object p0, v1, v2

    .line 45
    .line 46
    iget-object v4, p0, Ll9/i;->w:Ljava/lang/String;

    .line 47
    .line 48
    aput-object v4, v1, v3

    .line 49
    .line 50
    iget-object v4, p0, Lj9/k;->f:Ljava/util/Properties;

    .line 51
    .line 52
    aput-object v4, v1, v7

    .line 53
    .line 54
    iget-boolean v4, p0, Lj9/k;->c:Z

    .line 55
    .line 56
    if-eqz v4, :cond_0

    .line 57
    .line 58
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catch_0
    move-exception p1

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 64
    .line 65
    :goto_0
    aput-object v4, v1, v8

    .line 66
    .line 67
    iget-object v4, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 68
    .line 69
    aput-object v4, v1, v9

    .line 70
    .line 71
    iget-object v4, p0, Lj9/k;->a:Ljava/lang/String;

    .line 72
    .line 73
    aput-object v4, v1, v6

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ll9/t;

    .line 80
    .line 81
    iput-object v0, p0, Ll9/i;->x:Ll9/t;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_1
    iget-boolean p2, p0, Lj9/k;->c:Z

    .line 85
    .line 86
    if-eqz p2, :cond_1

    .line 87
    .line 88
    iget-object p2, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 89
    .line 90
    new-instance p3, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string p4, "IMAP DEBUG: Can\'t load SASL authenticator: "

    .line 93
    .line 94
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :cond_1
    return-void

    .line 108
    :cond_2
    :goto_2
    if-eqz p1, :cond_5

    .line 109
    .line 110
    array-length v0, p1

    .line 111
    if-lez v0, :cond_5

    .line 112
    .line 113
    new-instance v0, Ljava/util/ArrayList;

    .line 114
    .line 115
    array-length v1, p1

    .line 116
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 117
    .line 118
    .line 119
    :goto_3
    array-length v1, p1

    .line 120
    if-lt v2, v1, :cond_3

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_3
    iget-object v1, p0, Ll9/i;->u:Ljava/util/List;

    .line 124
    .line 125
    aget-object v4, p1, v2

    .line 126
    .line 127
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    aget-object v1, p1, v2

    .line 134
    .line 135
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_5
    iget-object v0, p0, Ll9/i;->u:Ljava/util/List;

    .line 142
    .line 143
    :goto_4
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    new-array p1, p1, [Ljava/lang/String;

    .line 148
    .line 149
    invoke-interface {v0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    move-object v5, p1

    .line 154
    check-cast v5, [Ljava/lang/String;

    .line 155
    .line 156
    iget-object v4, p0, Ll9/i;->x:Ll9/t;

    .line 157
    .line 158
    move-object v6, p2

    .line 159
    move-object v7, p3

    .line 160
    move-object v8, p4

    .line 161
    move-object v9, p5

    .line 162
    invoke-interface/range {v4 .. v9}, Ll9/t;->a([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_6

    .line 167
    .line 168
    iput-boolean v3, p0, Ll9/i;->s:Z

    .line 169
    .line 170
    :cond_6
    return-void
.end method

.method public final D(Ljavax/mail/Flags;)Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljavax/mail/Flags;->getSystemFlags()[Ljavax/mail/Flags$Flag;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    array-length v5, v1

    .line 19
    const/16 v6, 0x20

    .line 20
    .line 21
    if-lt v4, v5, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Ljavax/mail/Flags;->getUserFlags()[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    const/4 p1, 0x0

    .line 28
    :goto_1
    array-length v1, v5

    .line 29
    if-lt p1, v1, :cond_0

    .line 30
    .line 31
    const-string p1, ")"

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_0
    if-eqz v2, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    :goto_2
    aget-object v1, v5, p1

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    add-int/lit8 p1, p1, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    aget-object v5, v1, v4

    .line 57
    .line 58
    sget-object v7, Ljavax/mail/Flags$Flag;->ANSWERED:Ljavax/mail/Flags$Flag;

    .line 59
    .line 60
    if-ne v5, v7, :cond_3

    .line 61
    .line 62
    const-string v5, "\\Answered"

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    sget-object v7, Ljavax/mail/Flags$Flag;->DELETED:Ljavax/mail/Flags$Flag;

    .line 66
    .line 67
    if-ne v5, v7, :cond_4

    .line 68
    .line 69
    const-string v5, "\\Deleted"

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    sget-object v7, Ljavax/mail/Flags$Flag;->DRAFT:Ljavax/mail/Flags$Flag;

    .line 73
    .line 74
    if-ne v5, v7, :cond_5

    .line 75
    .line 76
    const-string v5, "\\Draft"

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_5
    sget-object v7, Ljavax/mail/Flags$Flag;->FLAGGED:Ljavax/mail/Flags$Flag;

    .line 80
    .line 81
    if-ne v5, v7, :cond_6

    .line 82
    .line 83
    const-string v5, "\\Flagged"

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_6
    sget-object v7, Ljavax/mail/Flags$Flag;->RECENT:Ljavax/mail/Flags$Flag;

    .line 87
    .line 88
    if-ne v5, v7, :cond_7

    .line 89
    .line 90
    const-string v5, "\\Recent"

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_7
    sget-object v7, Ljavax/mail/Flags$Flag;->SEEN:Ljavax/mail/Flags$Flag;

    .line 94
    .line 95
    if-ne v5, v7, :cond_9

    .line 96
    .line 97
    const-string v5, "\\Seen"

    .line 98
    .line 99
    :goto_3
    if-eqz v2, :cond_8

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    goto :goto_4

    .line 103
    :cond_8
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    :goto_4
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 107
    .line 108
    .line 109
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 110
    .line 111
    goto :goto_0
.end method

.method public final D0(Ljava/lang/String;Ljavax/mail/search/SearchTerm;)[I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;,
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ll9/u;->h(Ljavax/mail/search/SearchTerm;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0, p1, p2, v1}, Ll9/i;->k0(Ljava/lang/String;Ljavax/mail/search/SearchTerm;Ljava/lang/String;)[I

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p1

    .line 13
    :catch_0
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    iget-object v2, p0, Ll9/i;->v:[Ljava/lang/String;

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    if-ge v0, v3, :cond_2

    .line 18
    .line 19
    aget-object v2, v2, v0

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :try_start_1
    invoke-virtual {p0, p1, p2, v2}, Ll9/i;->k0(Ljava/lang/String;Ljavax/mail/search/SearchTerm;Ljava/lang/String;)[I

    .line 25
    .line 26
    .line 27
    move-result-object p1
    :try_end_1
    .catch Lj9/f; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljavax/mail/search/SearchException; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    return-object p1

    .line 29
    :catch_1
    move-exception p1

    .line 30
    throw p1

    .line 31
    :catch_2
    move-exception p1

    .line 32
    throw p1

    .line 33
    :catch_3
    iget-object v2, p0, Ll9/i;->v:[Ljava/lang/String;

    .line 34
    .line 35
    aput-object v1, v2, v0

    .line 36
    .line 37
    :catch_4
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance p1, Ljavax/mail/search/SearchException;

    .line 41
    .line 42
    const-string p2, "Search failed"

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public E(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "DELETE"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public E0(Ljavax/mail/search/SearchTerm;)[I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;,
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    const-string v0, "ALL"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Ll9/i;->D0(Ljava/lang/String;Ljavax/mail/search/SearchTerm;)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public F(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "ACL"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lj9/b;

    .line 14
    .line 15
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lj9/b;->o(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "DELETEACL"

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    array-length p2, p1

    .line 31
    add-int/lit8 p2, p2, -0x1

    .line 32
    .line 33
    aget-object p2, p1, p2

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lj9/k;->h(Lj9/m;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p1, Lj9/d;

    .line 43
    .line 44
    const-string p2, "ACL not supported"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public F0([Ll9/p;Ljavax/mail/search/SearchTerm;)[I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;,
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/p;->d([Ll9/p;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Ll9/i;->D0(Ljava/lang/String;Ljavax/mail/search/SearchTerm;)[I

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ll9/n;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p3}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    new-instance v0, Lj9/b;

    .line 10
    .line 11
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Lj9/b;->o(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p3}, Lj9/b;->o(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    array-length p3, p2

    .line 25
    const/4 v0, 0x1

    .line 26
    sub-int/2addr p3, v0

    .line 27
    aget-object p3, p2, p3

    .line 28
    .line 29
    invoke-virtual {p3}, Lj9/m;->i()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    new-instance v1, Ljava/util/Vector;

    .line 37
    .line 38
    invoke-direct {v1, v0}, Ljava/util/Vector;-><init>(I)V

    .line 39
    .line 40
    .line 41
    array-length v0, p2

    .line 42
    const/4 v3, 0x0

    .line 43
    :goto_0
    if-lt v3, v0, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-lez p1, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    new-array v2, p1, [Ll9/n;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_0
    aget-object v4, p2, v3

    .line 62
    .line 63
    instance-of v5, v4, Ll9/j;

    .line 64
    .line 65
    if-nez v5, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    check-cast v4, Ll9/j;

    .line 69
    .line 70
    invoke-virtual {v4, p1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    new-instance v5, Ll9/n;

    .line 77
    .line 78
    invoke-direct {v5, v4}, Ll9/n;-><init>(Ll9/j;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v5}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    aput-object v2, p2, v3

    .line 85
    .line 86
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    :goto_2
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p3}, Lj9/k;->h(Lj9/m;)V

    .line 93
    .line 94
    .line 95
    return-object v2
.end method

.method public G0(Ljava/lang/String;)Ll9/o;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "SELECT"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Ll9/o;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Ll9/o;-><init>([Lj9/m;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 25
    .line 26
    .line 27
    array-length v1, p1

    .line 28
    const/4 v2, 0x1

    .line 29
    sub-int/2addr v1, v2

    .line 30
    aget-object p1, p1, v1

    .line 31
    .line 32
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Lj9/m;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const-string v3, "READ-ONLY"

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const/4 v3, -0x1

    .line 49
    if-eq v1, v3, :cond_0

    .line 50
    .line 51
    iput v2, v0, Ll9/o;->h:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v1, 0x2

    .line 55
    iput v1, v0, Ll9/o;->h:I

    .line 56
    .line 57
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 58
    .line 59
    .line 60
    return-object v0
.end method

.method public H(Ljava/lang/String;)Ll9/o;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "EXAMINE"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Ll9/o;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Ll9/o;-><init>([Lj9/m;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iput v1, v0, Ll9/o;->h:I

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 28
    .line 29
    .line 30
    array-length v2, p1

    .line 31
    sub-int/2addr v2, v1

    .line 32
    aget-object p1, p1, v2

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public H0(Ljava/lang/String;CLk9/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "ACL"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lj9/b;

    .line 14
    .line 15
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3}, Lk9/a;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3}, Lk9/a;->a()Lk9/n;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lk9/n;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/16 p3, 0x2b

    .line 37
    .line 38
    if-eq p2, p3, :cond_0

    .line 39
    .line 40
    const/16 p3, 0x2d

    .line 41
    .line 42
    if-ne p2, p3, :cond_1

    .line 43
    .line 44
    :cond_0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-static {p2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-direct {p3, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :cond_1
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string p1, "SETACL"

    .line 64
    .line 65
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    array-length p2, p1

    .line 70
    add-int/lit8 p2, p2, -0x1

    .line 71
    .line 72
    aget-object p2, p1, p2

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p2}, Lj9/k;->h(Lj9/m;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    new-instance p1, Lj9/d;

    .line 82
    .line 83
    const-string p2, "ACL not supported"

    .line 84
    .line 85
    invoke-direct {p1, p2}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p1
.end method

.method public I()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "EXPUNGE"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public I0(Lj9/m;)V
    .locals 2

    .line 1
    :cond_0
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    const/16 v1, 0x5b

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    :cond_1
    if-nez v0, :cond_2

    .line 12
    .line 13
    return-void

    .line 14
    :cond_2
    invoke-virtual {p1}, Lj9/m;->p()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "CAPABILITY"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    return-void

    .line 27
    :cond_3
    new-instance v0, Ljava/util/HashMap;

    .line 28
    .line 29
    const/16 v1, 0xa

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Ll9/i;->t:Ljava/util/Map;

    .line 35
    .line 36
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/4 v1, 0x5

    .line 39
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Ll9/i;->u:Ljava/util/List;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ll9/i;->t0(Lj9/m;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public J(IILjava/lang/String;)[Lj9/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-virtual {p0, p1, p3, p2}, Ll9/i;->L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public J0(Ljavax/mail/Quota;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "QUOTA"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    new-instance v0, Lj9/b;

    .line 10
    .line 11
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p1, Ljavax/mail/Quota;->quotaRoot:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lj9/b;

    .line 20
    .line 21
    invoke-direct {v1}, Lj9/b;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v2, p1, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    iget-object v3, p1, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 30
    .line 31
    array-length v4, v3

    .line 32
    if-lt v2, v4, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    aget-object v3, v3, v2

    .line 36
    .line 37
    iget-object v3, v3, Ljavax/mail/Quota$Resource;->name:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v3}, Lj9/b;->i(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, p1, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 43
    .line 44
    aget-object v3, v3, v2

    .line 45
    .line 46
    iget-wide v3, v3, Ljavax/mail/Quota$Resource;->limit:J

    .line 47
    .line 48
    invoke-virtual {v1, v3, v4}, Lj9/b;->n(J)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    invoke-virtual {v0, v1}, Lj9/b;->h(Lj9/b;)V

    .line 55
    .line 56
    .line 57
    const-string p1, "SETQUOTA"

    .line 58
    .line 59
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    array-length v0, p1

    .line 64
    add-int/lit8 v0, v0, -0x1

    .line 65
    .line 66
    aget-object v0, p1, v0

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lj9/k;->h(Lj9/m;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    new-instance p1, Lj9/d;

    .line 76
    .line 77
    const-string v0, "QUOTA not supported"

    .line 78
    .line 79
    invoke-direct {p1, v0}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p1
.end method

.method public K(ILjava/lang/String;)[Lj9/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, v0}, Ll9/i;->L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public K0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "STARTTLS"

    .line 2
    .line 3
    invoke-super {p0, v0}, Lj9/k;->o(Ljava/lang/String;)V
    :try_end_0
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_1

    .line 7
    :catch_0
    move-exception v0

    .line 8
    goto :goto_0

    .line 9
    :catch_1
    move-exception v0

    .line 10
    goto :goto_2

    .line 11
    :goto_0
    invoke-static {v0}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    new-array v1, v1, [Lj9/m;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    aput-object v0, v1, v2

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lj9/k;->j([Lj9/m;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ll9/i;->c()V

    .line 25
    .line 26
    .line 27
    :goto_1
    return-void

    .line 28
    :goto_2
    throw v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, ")"

    .line 3
    .line 4
    const-string v2, " ("

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    new-instance p3, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v3, "UID FETCH "

    .line 11
    .line 12
    invoke-direct {p3, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v3, "FETCH "

    .line 39
    .line 40
    invoke-direct {p3, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1
.end method

.method public L0(Ljava/lang/String;[Ljava/lang/String;)Ll9/v;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ll9/i;->j0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const-string v0, "IMAP4SUNVERSION"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Lj9/d;

    .line 17
    .line 18
    const-string p2, "STATUS not supported"

    .line 19
    .line 20
    invoke-direct {p1, p2}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    :goto_0
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lj9/b;

    .line 29
    .line 30
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Lj9/b;

    .line 37
    .line 38
    invoke-direct {p1}, Lj9/b;-><init>()V

    .line 39
    .line 40
    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    sget-object p2, Ll9/v;->g:[Ljava/lang/String;

    .line 44
    .line 45
    :cond_2
    array-length v1, p2

    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    :goto_1
    if-lt v3, v1, :cond_8

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lj9/b;->h(Lj9/b;)V

    .line 51
    .line 52
    .line 53
    const-string p1, "STATUS"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    array-length v0, p2

    .line 60
    add-int/lit8 v0, v0, -0x1

    .line 61
    .line 62
    aget-object v0, p2, v0

    .line 63
    .line 64
    invoke-virtual {v0}, Lj9/m;->i()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/4 v3, 0x0

    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    array-length v1, p2

    .line 72
    move-object v4, v3

    .line 73
    :goto_2
    if-lt v2, v1, :cond_3

    .line 74
    .line 75
    move-object v3, v4

    .line 76
    goto :goto_5

    .line 77
    :cond_3
    aget-object v5, p2, v2

    .line 78
    .line 79
    instance-of v6, v5, Ll9/j;

    .line 80
    .line 81
    if-nez v6, :cond_4

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    check-cast v5, Ll9/j;

    .line 85
    .line 86
    invoke-virtual {v5, p1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_6

    .line 91
    .line 92
    if-nez v4, :cond_5

    .line 93
    .line 94
    new-instance v4, Ll9/v;

    .line 95
    .line 96
    invoke-direct {v4, v5}, Ll9/v;-><init>(Lj9/m;)V

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    new-instance v6, Ll9/v;

    .line 101
    .line 102
    invoke-direct {v6, v5}, Ll9/v;-><init>(Lj9/m;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v4, v6}, Ll9/v;->a(Ll9/v;Ll9/v;)V

    .line 106
    .line 107
    .line 108
    :goto_3
    aput-object v3, p2, v2

    .line 109
    .line 110
    :cond_6
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_7
    :goto_5
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v0}, Lj9/k;->h(Lj9/m;)V

    .line 117
    .line 118
    .line 119
    return-object v3

    .line 120
    :cond_8
    aget-object v4, p2, v3

    .line 121
    .line 122
    invoke-virtual {p1, v4}, Lj9/b;->i(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    add-int/lit8 v3, v3, 0x1

    .line 126
    .line 127
    goto :goto_1
.end method

.method public M([Ll9/p;Ljava/lang/String;)[Lj9/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/p;->d([Ll9/p;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, v0}, Ll9/i;->L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public M0(IILjavax/mail/Flags;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1, p3, p4}, Ll9/i;->O0(Ljava/lang/String;Ljavax/mail/Flags;Z)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public N(ILjava/lang/String;)Ll9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Ll9/i;->R(ILjava/lang/String;Z)Ll9/c;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public N0(ILjavax/mail/Flags;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Ll9/i;->O0(Ljava/lang/String;Ljavax/mail/Flags;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public O(ILjava/lang/String;II)Ll9/c;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Ll9/i;->Q(ILjava/lang/String;IIZLj9/e;)Ll9/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final O0(Ljava/lang/String;Ljavax/mail/Flags;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "STORE "

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    new-instance p3, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, " +FLAGS "

    .line 15
    .line 16
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p2}, Ll9/i;->D(Ljavax/mail/Flags;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p1, " -FLAGS "

    .line 44
    .line 45
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p2}, Ll9/i;->D(Ljavax/mail/Flags;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :goto_0
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 64
    .line 65
    .line 66
    array-length p2, p1

    .line 67
    add-int/lit8 p2, p2, -0x1

    .line 68
    .line 69
    aget-object p1, p1, p2

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public P(ILjava/lang/String;IILj9/e;)Ll9/c;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Ll9/i;->Q(ILjava/lang/String;IIZLj9/e;)Ll9/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public P0([Ll9/p;Ljavax/mail/Flags;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/p;->d([Ll9/p;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Ll9/i;->O0(Ljava/lang/String;Ljavax/mail/Flags;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Q(ILjava/lang/String;IIZLj9/e;)Ll9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iput-object p6, p0, Ll9/i;->y:Lj9/e;

    .line 2
    .line 3
    new-instance p6, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const-string p5, "BODY.PEEK["

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p5, "BODY["

    .line 11
    .line 12
    :goto_0
    invoke-direct {p6, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p5, "]<"

    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p5

    .line 32
    :goto_1
    invoke-virtual {p6, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p2, "."

    .line 43
    .line 44
    invoke-virtual {p6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-static {p4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p2, ">"

    .line 55
    .line 56
    invoke-virtual {p6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p0, p1, p2}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 68
    .line 69
    .line 70
    array-length p3, p2

    .line 71
    add-int/lit8 p3, p3, -0x1

    .line 72
    .line 73
    aget-object p3, p2, p3

    .line 74
    .line 75
    invoke-virtual {p3}, Lj9/m;->i()Z

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-eqz p4, :cond_2

    .line 80
    .line 81
    const-class p3, Ll9/c;

    .line 82
    .line 83
    invoke-static {p2, p1, p3}, Ll9/g;->L([Lj9/m;ILjava/lang/Class;)Ll9/m;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Ll9/c;

    .line 88
    .line 89
    return-object p1

    .line 90
    :cond_2
    invoke-virtual {p3}, Lj9/m;->h()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    const/4 p2, 0x0

    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    return-object p2

    .line 98
    :cond_3
    invoke-virtual {p0, p3}, Lj9/k;->h(Lj9/m;)V

    .line 99
    .line 100
    .line 101
    return-object p2
.end method

.method public Q0(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "SUBSCRIBE"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public R(ILjava/lang/String;Z)Ll9/c;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "]"

    .line 2
    .line 3
    if-eqz p3, :cond_1

    .line 4
    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "BODY.PEEK["

    .line 8
    .line 9
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p0, p1, p2}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    new-instance p3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v1, "BODY["

    .line 42
    .line 43
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :goto_1
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p0, p1, p2}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    :goto_2
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 73
    .line 74
    .line 75
    array-length p3, p2

    .line 76
    add-int/lit8 p3, p3, -0x1

    .line 77
    .line 78
    aget-object p3, p2, p3

    .line 79
    .line 80
    invoke-virtual {p3}, Lj9/m;->i()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    const-class p3, Ll9/c;

    .line 87
    .line 88
    invoke-static {p2, p1, p3}, Ll9/g;->L([Lj9/m;ILjava/lang/Class;)Ll9/m;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ll9/c;

    .line 93
    .line 94
    return-object p1

    .line 95
    :cond_3
    invoke-virtual {p3}, Lj9/m;->h()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    const/4 p2, 0x0

    .line 100
    if-eqz p1, :cond_4

    .line 101
    .line 102
    return-object p2

    .line 103
    :cond_4
    invoke-virtual {p0, p3}, Lj9/k;->h(Lj9/m;)V

    .line 104
    .line 105
    .line 106
    return-object p2
.end method

.method public R0([Ll9/x;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "UIDPLUS"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "UID EXPUNGE "

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Ll9/x;->d([Ll9/x;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p1, Lj9/d;

    .line 33
    .line 34
    const-string v0, "UID EXPUNGE not supported"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public S(I)Ll9/d;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "BODYSTRUCTURE"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lj9/k;->j([Lj9/m;)V

    .line 8
    .line 9
    .line 10
    array-length v1, v0

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    aget-object v1, v0, v1

    .line 14
    .line 15
    invoke-virtual {v1}, Lj9/m;->i()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const-class v1, Ll9/d;

    .line 22
    .line 23
    invoke-static {v0, p1, v1}, Ll9/g;->L([Lj9/m;ILjava/lang/Class;)Ll9/m;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ll9/d;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    invoke-virtual {v1}, Lj9/m;->h()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v0, 0x0

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    invoke-virtual {p0, v1}, Lj9/k;->h(Lj9/m;)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method

.method public S0(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "UNSUBSCRIBE"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public T(I)Ljavax/mail/Flags;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "FLAGS"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v4, v2

    .line 11
    :goto_0
    if-lt v3, v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    aget-object v5, v0, v3

    .line 15
    .line 16
    if-eqz v5, :cond_2

    .line 17
    .line 18
    instance-of v6, v5, Ll9/g;

    .line 19
    .line 20
    if-eqz v6, :cond_2

    .line 21
    .line 22
    check-cast v5, Ll9/g;

    .line 23
    .line 24
    invoke-virtual {v5}, Ll9/j;->F()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eq v5, p1, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    aget-object v4, v0, v3

    .line 32
    .line 33
    check-cast v4, Ll9/g;

    .line 34
    .line 35
    const-class v5, Ljavax/mail/Flags;

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Ll9/g;->K(Ljava/lang/Class;)Ll9/m;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Ljavax/mail/Flags;

    .line 42
    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    aput-object v2, v0, v3

    .line 46
    .line 47
    :goto_1
    invoke-virtual {p0, v0}, Lj9/k;->j([Lj9/m;)V

    .line 48
    .line 49
    .line 50
    array-length p1, v0

    .line 51
    add-int/lit8 p1, p1, -0x1

    .line 52
    .line 53
    aget-object p1, v0, p1

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 56
    .line 57
    .line 58
    return-object v4

    .line 59
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0
.end method

.method public U(ILjava/lang/String;)Ll9/r;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const-string p2, "RFC822"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "RFC822."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :goto_0
    invoke-virtual {p0, p1, p2}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 25
    .line 26
    .line 27
    array-length v0, p2

    .line 28
    add-int/lit8 v0, v0, -0x1

    .line 29
    .line 30
    aget-object v0, p2, v0

    .line 31
    .line 32
    invoke-virtual {v0}, Lj9/m;->i()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    const-class v0, Ll9/r;

    .line 39
    .line 40
    invoke-static {p2, p1, v0}, Ll9/g;->L([Lj9/m;ILjava/lang/Class;)Ll9/m;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Ll9/r;

    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_1
    invoke-virtual {v0}, Lj9/m;->h()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    const/4 p2, 0x0

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    return-object p2

    .line 55
    :cond_2
    invoke-virtual {p0, v0}, Lj9/k;->h(Lj9/m;)V

    .line 56
    .line 57
    .line 58
    return-object p2
.end method

.method public V(J)Ll9/w;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "UID"

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, v2}, Ll9/i;->L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    array-length v1, v0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    move-object v5, v3

    .line 16
    :goto_0
    if-lt v4, v1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    aget-object v6, v0, v4

    .line 20
    .line 21
    if-eqz v6, :cond_3

    .line 22
    .line 23
    instance-of v7, v6, Ll9/g;

    .line 24
    .line 25
    if-nez v7, :cond_1

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_1
    check-cast v6, Ll9/g;

    .line 29
    .line 30
    const-class v5, Ll9/w;

    .line 31
    .line 32
    invoke-virtual {v6, v5}, Ll9/g;->K(Ljava/lang/Class;)Ll9/m;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    check-cast v5, Ll9/w;

    .line 37
    .line 38
    if-eqz v5, :cond_3

    .line 39
    .line 40
    iget-wide v6, v5, Ll9/w;->b:J

    .line 41
    .line 42
    cmp-long v8, v6, p1

    .line 43
    .line 44
    if-nez v8, :cond_2

    .line 45
    .line 46
    :goto_1
    invoke-virtual {p0, v0}, Lj9/k;->j([Lj9/m;)V

    .line 47
    .line 48
    .line 49
    array-length p1, v0

    .line 50
    sub-int/2addr p1, v2

    .line 51
    aget-object p1, v0, p1

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 54
    .line 55
    .line 56
    return-object v5

    .line 57
    :cond_2
    move-object v5, v3

    .line 58
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 59
    .line 60
    goto :goto_0
.end method

.method public W(JJ)[Ll9/w;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-wide/16 p1, -0x1

    .line 20
    .line 21
    cmp-long v1, p3, p1

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const-string p1, "*"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string p2, "UID"

    .line 40
    .line 41
    const/4 p3, 0x1

    .line 42
    invoke-virtual {p0, p1, p2, p3}, Ll9/i;->L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance p2, Ljava/util/Vector;

    .line 47
    .line 48
    invoke-direct {p2}, Ljava/util/Vector;-><init>()V

    .line 49
    .line 50
    .line 51
    array-length p4, p1

    .line 52
    const/4 v0, 0x0

    .line 53
    :goto_1
    if-lt v0, p4, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 56
    .line 57
    .line 58
    array-length p4, p1

    .line 59
    sub-int/2addr p4, p3

    .line 60
    aget-object p1, p1, p4

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/util/Vector;->size()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    new-array p1, p1, [Ll9/w;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_1
    aget-object v1, p1, v0

    .line 76
    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    instance-of v2, v1, Ll9/g;

    .line 80
    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_2
    check-cast v1, Ll9/g;

    .line 85
    .line 86
    const-class v2, Ll9/w;

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ll9/g;->K(Ljava/lang/Class;)Ll9/m;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Ll9/w;

    .line 93
    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-virtual {p2, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 100
    .line 101
    goto :goto_1
.end method

.method public X([J)[Ll9/w;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    array-length v3, p1

    .line 9
    if-lt v2, v3, :cond_3

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "UID"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-virtual {p0, p1, v0, v3}, Ll9/i;->L(Ljava/lang/String;Ljava/lang/String;Z)[Lj9/m;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    new-instance v5, Ljava/util/Vector;

    .line 23
    .line 24
    invoke-direct {v5}, Ljava/util/Vector;-><init>()V

    .line 25
    .line 26
    .line 27
    array-length v6, v4

    .line 28
    :goto_1
    if-lt v1, v6, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, v4}, Lj9/k;->j([Lj9/m;)V

    .line 31
    .line 32
    .line 33
    array-length p1, v4

    .line 34
    sub-int/2addr p1, v3

    .line 35
    aget-object p1, v4, p1

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/util/Vector;->size()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    new-array p1, p1, [Ll9/w;

    .line 45
    .line 46
    invoke-virtual {v5, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_0
    aget-object p1, v4, v1

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    instance-of v0, p1, Ll9/g;

    .line 55
    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_1
    check-cast p1, Ll9/g;

    .line 60
    .line 61
    const-class v0, Ll9/w;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ll9/g;->K(Ljava/lang/Class;)Ll9/m;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ll9/w;

    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    invoke-virtual {v5, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    if-lez v2, :cond_4

    .line 78
    .line 79
    const-string v3, ","

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 82
    .line 83
    .line 84
    :cond_4
    aget-wide v3, p1, v2

    .line 85
    .line 86
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_0
.end method

.method public Y(I)Ll9/w;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "UID"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lj9/k;->j([Lj9/m;)V

    .line 8
    .line 9
    .line 10
    array-length v1, v0

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    aget-object v1, v0, v1

    .line 14
    .line 15
    invoke-virtual {v1}, Lj9/m;->i()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const-class v1, Ll9/w;

    .line 22
    .line 23
    invoke-static {v0, p1, v1}, Ll9/g;->L([Lj9/m;ILjava/lang/Class;)Ll9/m;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ll9/w;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    invoke-virtual {v1}, Lj9/m;->h()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v0, 0x0

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    invoke-virtual {p0, v1}, Lj9/k;->h(Lj9/m;)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method

.method public Z(Ljava/lang/String;)[Lk9/a;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "ACL"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_6

    .line 8
    .line 9
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Lj9/b;

    .line 14
    .line 15
    invoke-direct {v1}, Lj9/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "GETACL"

    .line 22
    .line 23
    invoke-virtual {p0, p1, v1}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    array-length v1, p1

    .line 28
    add-int/lit8 v1, v1, -0x1

    .line 29
    .line 30
    aget-object v1, p1, v1

    .line 31
    .line 32
    new-instance v2, Ljava/util/Vector;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/util/Vector;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lj9/m;->i()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_5

    .line 42
    .line 43
    array-length v3, p1

    .line 44
    const/4 v4, 0x0

    .line 45
    :goto_0
    if-lt v4, v3, :cond_0

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_0
    aget-object v5, p1, v4

    .line 49
    .line 50
    instance-of v6, v5, Ll9/j;

    .line 51
    .line 52
    if-nez v6, :cond_1

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_1
    check-cast v5, Ll9/j;

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_4

    .line 62
    .line 63
    invoke-virtual {v5}, Lj9/m;->r()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    :goto_1
    invoke-virtual {v5}, Lj9/m;->r()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-nez v6, :cond_2

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-virtual {v5}, Lj9/m;->r()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    if-nez v7, :cond_3

    .line 78
    .line 79
    :goto_2
    const/4 v5, 0x0

    .line 80
    aput-object v5, p1, v4

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    new-instance v8, Lk9/a;

    .line 84
    .line 85
    new-instance v9, Lk9/n;

    .line 86
    .line 87
    invoke-direct {v9, v7}, Lk9/n;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {v8, v6, v9}, Lk9/a;-><init>(Ljava/lang/String;Lk9/n;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v8}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    :goto_4
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v1}, Lj9/k;->h(Lj9/m;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/util/Vector;->size()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    new-array p1, p1, [Lk9/a;

    .line 111
    .line 112
    invoke-virtual {v2, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return-object p1

    .line 116
    :cond_6
    new-instance p1, Lj9/d;

    .line 117
    .line 118
    const-string v0, "ACL not supported"

    .line 119
    .line 120
    invoke-direct {p1, v0}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p1
.end method

.method public final a0(Lj9/m;)Lk9/b;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_1

    .line 14
    .line 15
    const/16 v2, 0x5b

    .line 16
    .line 17
    if-ne v0, v2, :cond_0

    .line 18
    .line 19
    :cond_1
    if-nez v0, :cond_2

    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_2
    invoke-virtual {p1}, Lj9/m;->p()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v2, "APPENDUID"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    return-object v1

    .line 35
    :cond_3
    invoke-virtual {p1}, Lj9/m;->v()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    invoke-virtual {p1}, Lj9/m;->v()J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    new-instance p1, Lk9/b;

    .line 44
    .line 45
    invoke-direct {p1, v0, v1, v2, v3}, Lk9/b;-><init>(JJ)V

    .line 46
    .line 47
    .line 48
    return-object p1
.end method

.method public b0()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/i;->t:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()V
    .locals 1

    .line 1
    invoke-super {p0}, Lj9/k;->c()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ll9/i;->s:Z

    .line 6
    .line 7
    return-void
.end method

.method public c0()Ljava/io/OutputStream;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0(Ljava/lang/String;)[Ljavax/mail/Quota;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "QUOTA"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_4

    .line 8
    .line 9
    new-instance v1, Lj9/b;

    .line 10
    .line 11
    invoke-direct {v1}, Lj9/b;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "GETQUOTA"

    .line 18
    .line 19
    invoke-virtual {p0, p1, v1}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v1, Ljava/util/Vector;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    .line 26
    .line 27
    .line 28
    array-length v2, p1

    .line 29
    add-int/lit8 v2, v2, -0x1

    .line 30
    .line 31
    aget-object v2, p1, v2

    .line 32
    .line 33
    invoke-virtual {v2}, Lj9/m;->i()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    array-length v3, p1

    .line 40
    const/4 v4, 0x0

    .line 41
    :goto_0
    if-lt v4, v3, :cond_0

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_0
    aget-object v5, p1, v4

    .line 45
    .line 46
    instance-of v6, v5, Ll9/j;

    .line 47
    .line 48
    if-nez v6, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    check-cast v5, Ll9/j;

    .line 52
    .line 53
    invoke-virtual {v5, v0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0, v5}, Ll9/i;->u0(Lj9/m;)Ljavax/mail/Quota;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v1, v5}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    aput-object v5, p1, v4

    .line 68
    .line 69
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    :goto_2
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v2}, Lj9/k;->h(Lj9/m;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    new-array p1, p1, [Ljavax/mail/Quota;

    .line 83
    .line 84
    invoke-virtual {v1, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_4
    new-instance p1, Lj9/d;

    .line 89
    .line 90
    const-string v0, "QUOTA not supported"

    .line 91
    .line 92
    invoke-direct {p1, v0}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public e0(Ljava/lang/String;)[Ljavax/mail/Quota;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "QUOTA"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_7

    .line 8
    .line 9
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Lj9/b;

    .line 14
    .line 15
    invoke-direct {v1}, Lj9/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "GETQUOTAROOT"

    .line 22
    .line 23
    invoke-virtual {p0, p1, v1}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    array-length v1, p1

    .line 28
    add-int/lit8 v1, v1, -0x1

    .line 29
    .line 30
    aget-object v1, p1, v1

    .line 31
    .line 32
    new-instance v2, Ljava/util/Hashtable;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/util/Hashtable;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lj9/m;->i()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x0

    .line 42
    if-eqz v3, :cond_5

    .line 43
    .line 44
    array-length v3, p1

    .line 45
    const/4 v5, 0x0

    .line 46
    :goto_0
    if-lt v5, v3, :cond_0

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_0
    aget-object v6, p1, v5

    .line 50
    .line 51
    instance-of v7, v6, Ll9/j;

    .line 52
    .line 53
    if-nez v7, :cond_1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    check-cast v6, Ll9/j;

    .line 57
    .line 58
    const-string v7, "QUOTAROOT"

    .line 59
    .line 60
    invoke-virtual {v6, v7}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    const/4 v8, 0x0

    .line 65
    if-eqz v7, :cond_3

    .line 66
    .line 67
    invoke-virtual {v6}, Lj9/m;->r()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    :goto_1
    invoke-virtual {v6}, Lj9/m;->r()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    if-nez v7, :cond_2

    .line 75
    .line 76
    aput-object v8, p1, v5

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    new-instance v9, Ljavax/mail/Quota;

    .line 80
    .line 81
    invoke-direct {v9, v7}, Ljavax/mail/Quota;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v7, v9}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-virtual {v6, v0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0, v6}, Ll9/i;->u0(Lj9/m;)Ljavax/mail/Quota;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    iget-object v7, v6, Ljavax/mail/Quota;->quotaRoot:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v2, v7}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Ljavax/mail/Quota;

    .line 105
    .line 106
    iget-object v7, v6, Ljavax/mail/Quota;->quotaRoot:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v2, v7, v6}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    aput-object v8, p1, v5

    .line 112
    .line 113
    :cond_4
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_5
    :goto_3
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v1}, Lj9/k;->h(Lj9/m;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/util/Hashtable;->size()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    new-array p1, p1, [Ljavax/mail/Quota;

    .line 127
    .line 128
    invoke-virtual {v2}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    :goto_4
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_6

    .line 137
    .line 138
    return-object p1

    .line 139
    :cond_6
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Ljavax/mail/Quota;

    .line 144
    .line 145
    aput-object v1, p1, v4

    .line 146
    .line 147
    add-int/lit8 v4, v4, 0x1

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_7
    new-instance p1, Lj9/d;

    .line 151
    .line 152
    const-string v0, "GETQUOTAROOT not supported"

    .line 153
    .line 154
    invoke-direct {p1, v0}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p1
.end method

.method public f()Lj9/e;
    .locals 2

    .line 1
    iget-object v0, p0, Ll9/i;->y:Lj9/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Ll9/i;->y:Lj9/e;

    .line 5
    .line 6
    return-object v0
.end method

.method public f0(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Ll9/i;->t:Ljava/util/Map;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public g0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    sget-object v1, Ll9/i;->B:[B

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    :catch_0
    return-void
.end method

.method public declared-synchronized h0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "IDLE"

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    :try_start_1
    const-string v0, "IDLE"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Lj9/k;->q(Ljava/lang/String;Lj9/b;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Ll9/i;->z:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0}, Ll9/i;->l()Lj9/m;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_1
    .catch Lj9/i; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    goto :goto_2

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_3

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :catch_1
    move-exception v0

    .line 29
    goto :goto_1

    .line 30
    :goto_0
    :try_start_2
    invoke-static {v0}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_2

    .line 35
    :goto_1
    invoke-virtual {v0}, Lj9/l;->a()Lj9/m;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_2
    invoke-virtual {v0}, Lj9/m;->g()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lj9/k;->h(Lj9/m;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    .line 47
    .line 48
    :cond_0
    monitor-exit p0

    .line 49
    return-void

    .line 50
    :cond_1
    :try_start_3
    new-instance v0, Lj9/d;

    .line 51
    .line 52
    const-string v1, "IDLE not supported"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 58
    :goto_3
    monitor-exit p0

    .line 59
    throw v0
.end method

.method public i0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll9/i;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public j0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll9/i;->r:Z

    .line 2
    .line 3
    return v0
.end method

.method public k(Lj9/m;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lj9/k;->k(Lj9/m;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Ll9/i;->I0(Lj9/m;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    move-object v0, p1

    .line 15
    check-cast v0, Ll9/j;

    .line 16
    .line 17
    const-string v1, "PREAUTH"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Ll9/i;->s:Z

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Ll9/i;->I0(Lj9/m;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    new-instance v0, Lj9/g;

    .line 33
    .line 34
    invoke-direct {v0, p0, p1}, Lj9/g;-><init>(Lj9/k;Lj9/m;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public final k0(Ljava/lang/String;Ljavax/mail/search/SearchTerm;Ljava/lang/String;)[I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;,
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    move-object v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {p3}, Ljavax/mail/internet/MimeUtility;->javaCharset(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-static {p2, v1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2, p1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "SEARCH"

    .line 18
    .line 19
    if-nez p3, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "SEARCH CHARSET "

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-virtual {p0, p3, p2}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    :goto_1
    array-length p3, p2

    .line 45
    add-int/lit8 p3, p3, -0x1

    .line 46
    .line 47
    aget-object p3, p2, p3

    .line 48
    .line 49
    invoke-virtual {p3}, Lj9/m;->i()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_7

    .line 54
    .line 55
    new-instance v1, Ljava/util/Vector;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    .line 58
    .line 59
    .line 60
    array-length v2, p2

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    :goto_2
    if-lt v4, v2, :cond_3

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    new-array v6, v5, [I

    .line 70
    .line 71
    :goto_3
    if-lt v3, v5, :cond_2

    .line 72
    .line 73
    move-object v0, v6

    .line 74
    goto :goto_6

    .line 75
    :cond_2
    invoke-virtual {v1, v3}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Ljava/lang/Integer;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    aput p1, v6, v3

    .line 86
    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_3
    aget-object v5, p2, v4

    .line 91
    .line 92
    instance-of v6, v5, Ll9/j;

    .line 93
    .line 94
    if-nez v6, :cond_4

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_4
    check-cast v5, Ll9/j;

    .line 98
    .line 99
    invoke-virtual {v5, p1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_6

    .line 104
    .line 105
    :goto_4
    invoke-virtual {v5}, Lj9/m;->w()I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    const/4 v7, -0x1

    .line 110
    if-ne v6, v7, :cond_5

    .line 111
    .line 112
    aput-object v0, p2, v4

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_5
    new-instance v7, Ljava/lang/Integer;

    .line 116
    .line 117
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v7}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_6
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_7
    :goto_6
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, p3}, Lj9/k;->h(Lj9/m;)V

    .line 131
    .line 132
    .line 133
    return-object v0
.end method

.method public l()Lj9/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ll9/j;->H(Lj9/k;)Ll9/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public l0(Ljava/lang/String;Ljava/lang/String;)[Ll9/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "LIST"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, Ll9/i;->G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ll9/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public m0(Ljava/lang/String;Ljava/lang/String;)[Lk9/n;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "ACL"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lj9/b;

    .line 14
    .line 15
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lj9/b;->o(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "LISTRIGHTS"

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    array-length v0, p2

    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    aget-object v0, p2, v0

    .line 34
    .line 35
    new-instance v1, Ljava/util/Vector;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lj9/m;->i()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_4

    .line 45
    .line 46
    array-length v2, p2

    .line 47
    const/4 v3, 0x0

    .line 48
    :goto_0
    if-lt v3, v2, :cond_0

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_0
    aget-object v4, p2, v3

    .line 52
    .line 53
    instance-of v5, v4, Ll9/j;

    .line 54
    .line 55
    if-nez v5, :cond_1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_1
    check-cast v4, Ll9/j;

    .line 59
    .line 60
    invoke-virtual {v4, p1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_3

    .line 65
    .line 66
    invoke-virtual {v4}, Lj9/m;->r()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4}, Lj9/m;->r()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    :goto_1
    invoke-virtual {v4}, Lj9/m;->r()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-nez v5, :cond_2

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    aput-object v4, p2, v3

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    new-instance v6, Lk9/n;

    .line 83
    .line 84
    invoke-direct {v6, v5}, Lk9/n;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v6}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    :goto_3
    invoke-virtual {p0, p2}, Lj9/k;->j([Lj9/m;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v0}, Lj9/k;->h(Lj9/m;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    new-array p1, p1, [Lk9/n;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-object p1

    .line 110
    :cond_5
    new-instance p1, Lj9/d;

    .line 111
    .line 112
    const-string p2, "ACL not supported"

    .line 113
    .line 114
    invoke-direct {p1, p2}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p1
.end method

.method public n0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Lj9/b;->o(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "LOGIN"

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 19
    .line 20
    .line 21
    array-length p2, p1

    .line 22
    const/4 v0, 0x1

    .line 23
    sub-int/2addr p2, v0

    .line 24
    aget-object p2, p1, p2

    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lj9/k;->h(Lj9/m;)V

    .line 27
    .line 28
    .line 29
    array-length p2, p1

    .line 30
    sub-int/2addr p2, v0

    .line 31
    aget-object p1, p1, p2

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Ll9/i;->I0(Lj9/m;)V

    .line 34
    .line 35
    .line 36
    iput-boolean v0, p0, Ll9/i;->s:Z

    .line 37
    .line 38
    return-void
.end method

.method public o0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "LOGOUT"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, p0, Ll9/i;->s:Z

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj9/k;->j([Lj9/m;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll9/i;->c()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public p()Z
    .locals 1

    .line 1
    const-string v0, "LITERAL+"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public p0(Ljava/lang/String;Ljava/lang/String;)[Ll9/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "LSUB"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, Ll9/i;->G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ll9/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public q0(Ljava/lang/String;)Lk9/n;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "ACL"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lj9/b;

    .line 14
    .line 15
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "MYRIGHTS"

    .line 22
    .line 23
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    array-length v1, v0

    .line 28
    add-int/lit8 v1, v1, -0x1

    .line 29
    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    invoke-virtual {v1}, Lj9/m;->i()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/4 v3, 0x0

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    array-length v2, v0

    .line 40
    const/4 v4, 0x0

    .line 41
    move-object v5, v3

    .line 42
    :goto_0
    if-lt v4, v2, :cond_0

    .line 43
    .line 44
    move-object v3, v5

    .line 45
    goto :goto_2

    .line 46
    :cond_0
    aget-object v6, v0, v4

    .line 47
    .line 48
    instance-of v7, v6, Ll9/j;

    .line 49
    .line 50
    if-nez v7, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    check-cast v6, Ll9/j;

    .line 54
    .line 55
    invoke-virtual {v6, p1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_3

    .line 60
    .line 61
    invoke-virtual {v6}, Lj9/m;->r()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6}, Lj9/m;->r()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-nez v5, :cond_2

    .line 69
    .line 70
    new-instance v5, Lk9/n;

    .line 71
    .line 72
    invoke-direct {v5, v6}, Lk9/n;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    aput-object v3, v0, v4

    .line 76
    .line 77
    :cond_3
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    :goto_2
    invoke-virtual {p0, v0}, Lj9/k;->j([Lj9/m;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v1}, Lj9/k;->h(Lj9/m;)V

    .line 84
    .line 85
    .line 86
    return-object v3

    .line 87
    :cond_5
    new-instance p1, Lj9/d;

    .line 88
    .line 89
    const-string v0, "ACL not supported"

    .line 90
    .line 91
    invoke-direct {p1, v0}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p1
.end method

.method public r(Ljava/lang/String;Ljavax/mail/Flags;Ljava/util/Date;Lj9/h;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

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
    invoke-virtual/range {v0 .. v5}, Ll9/i;->t(Ljava/lang/String;Ljavax/mail/Flags;Ljava/util/Date;Lj9/h;Z)Lk9/b;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public r0()Ll9/q;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "NAMESPACE"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    array-length v3, v2

    .line 15
    add-int/lit8 v3, v3, -0x1

    .line 16
    .line 17
    aget-object v3, v2, v3

    .line 18
    .line 19
    invoke-virtual {v3}, Lj9/m;->i()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_4

    .line 24
    .line 25
    array-length v4, v2

    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v6, v1

    .line 28
    :goto_0
    if-lt v5, v4, :cond_0

    .line 29
    .line 30
    move-object v1, v6

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    aget-object v7, v2, v5

    .line 33
    .line 34
    instance-of v8, v7, Ll9/j;

    .line 35
    .line 36
    if-nez v8, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    check-cast v7, Ll9/j;

    .line 40
    .line 41
    invoke-virtual {v7, v0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    if-eqz v8, :cond_3

    .line 46
    .line 47
    if-nez v6, :cond_2

    .line 48
    .line 49
    new-instance v6, Ll9/q;

    .line 50
    .line 51
    invoke-direct {v6, v7}, Ll9/q;-><init>(Lj9/m;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    aput-object v1, v2, v5

    .line 55
    .line 56
    :cond_3
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    :goto_2
    invoke-virtual {p0, v2}, Lj9/k;->j([Lj9/m;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v3}, Lj9/k;->h(Lj9/m;)V

    .line 63
    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_5
    new-instance v0, Lj9/d;

    .line 67
    .line 68
    const-string v1, "NAMESPACE not supported"

    .line 69
    .line 70
    invoke-direct {v0, v1}, Lj9/d;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public s(Ljava/lang/String;Ljavax/mail/Flags;Ljava/util/Date;Lj9/h;)Lk9/b;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v5, 0x1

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
    invoke-virtual/range {v0 .. v5}, Ll9/i;->t(Ljava/lang/String;Ljavax/mail/Flags;Ljava/util/Date;Lj9/h;Z)Lk9/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public s0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lj9/k;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v1, "IMAP DEBUG: IMAPProtocol noop"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const-string v0, "NOOP"

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p0, v0, v1}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public t(Ljava/lang/String;Ljavax/mail/Flags;Ljava/util/Date;Lj9/h;Z)Lk9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ll9/b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    sget-object p1, Ljavax/mail/Flags$Flag;->RECENT:Ljavax/mail/Flags$Flag;

    .line 16
    .line 17
    invoke-virtual {p2, p1}, Ljavax/mail/Flags;->contains(Ljavax/mail/Flags$Flag;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Ljavax/mail/Flags;

    .line 24
    .line 25
    invoke-direct {v1, p2}, Ljavax/mail/Flags;-><init>(Ljavax/mail/Flags;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljavax/mail/Flags;->remove(Ljavax/mail/Flags$Flag;)V

    .line 29
    .line 30
    .line 31
    move-object p2, v1

    .line 32
    :cond_0
    invoke-virtual {p0, p2}, Ll9/i;->D(Ljavax/mail/Flags;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    if-eqz p3, :cond_2

    .line 40
    .line 41
    invoke-static {p3}, Ll9/l;->a(Ljava/util/Date;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-virtual {v0, p4}, Lj9/b;->j(Lj9/h;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "APPEND"

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 58
    .line 59
    .line 60
    array-length p2, p1

    .line 61
    add-int/lit8 p2, p2, -0x1

    .line 62
    .line 63
    aget-object p2, p1, p2

    .line 64
    .line 65
    invoke-virtual {p0, p2}, Lj9/k;->h(Lj9/m;)V

    .line 66
    .line 67
    .line 68
    if-eqz p5, :cond_3

    .line 69
    .line 70
    array-length p2, p1

    .line 71
    add-int/lit8 p2, p2, -0x1

    .line 72
    .line 73
    aget-object p1, p1, p2

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Ll9/i;->a0(Lj9/m;)Lk9/b;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_3
    const/4 p1, 0x0

    .line 81
    return-object p1
.end method

.method public t0(Lj9/m;)V
    .locals 8

    .line 1
    :cond_0
    :goto_0
    const/16 v0, 0x5d

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lj9/m;->q(C)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v7

    .line 7
    if-nez v7, :cond_1

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_1
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_3

    .line 15
    .line 16
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-ne v1, v0, :cond_2

    .line 21
    .line 22
    :goto_1
    return-void

    .line 23
    :cond_2
    invoke-virtual {p1}, Lj9/m;->D()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_3
    iget-object v0, p0, Ll9/i;->t:Ljava/util/Map;

    .line 28
    .line 29
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 30
    .line 31
    invoke-virtual {v7, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v0, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x5

    .line 40
    const/4 v2, 0x1

    .line 41
    const/4 v3, 0x0

    .line 42
    const-string v4, "AUTH="

    .line 43
    .line 44
    move-object v1, v7

    .line 45
    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    iget-object v0, p0, Ll9/i;->u:Ljava/util/List;

    .line 52
    .line 53
    const/4 v1, 0x5

    .line 54
    invoke-virtual {v7, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    iget-boolean v0, p0, Lj9/k;->c:Z

    .line 62
    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    iget-object v0, p0, Lj9/k;->e:Ljava/io/PrintStream;

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v3, "IMAP DEBUG: AUTH: "

    .line 70
    .line 71
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0
.end method

.method public declared-synchronized u(Ljava/lang/String;Ljava/lang/String;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/Vector;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    :try_start_1
    const-string v4, "AUTHENTICATE LOGIN"

    .line 11
    .line 12
    invoke-virtual {p0, v4, v2}, Lj9/k;->q(Ljava/lang/String;Lj9/b;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v11, v4

    .line 18
    move-object v4, v2

    .line 19
    move-object v2, v11

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :catch_0
    move-exception v4

    .line 25
    :try_start_2
    invoke-static {v4}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const/4 v5, 0x1

    .line 30
    :goto_0
    invoke-virtual {p0}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    new-instance v7, Ljava/io/ByteArrayOutputStream;

    .line 35
    .line 36
    invoke-direct {v7}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v8, Lcom/sun/mail/util/BASE64EncoderStream;

    .line 40
    .line 41
    const v9, 0x7fffffff

    .line 42
    .line 43
    .line 44
    invoke-direct {v8, v7, v9}, Lcom/sun/mail/util/BASE64EncoderStream;-><init>(Ljava/io/OutputStream;I)V

    .line 45
    .line 46
    .line 47
    const/4 v9, 0x1

    .line 48
    :goto_1
    if-eqz v5, :cond_0

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    new-array p1, p1, [Lj9/m;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v4}, Lj9/k;->h(Lj9/m;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v4}, Ll9/i;->I0(Lj9/m;)V

    .line 66
    .line 67
    .line 68
    iput-boolean v3, p0, Ll9/i;->s:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return-void

    .line 72
    :cond_0
    :try_start_3
    invoke-virtual {p0}, Ll9/i;->l()Lj9/m;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v4}, Lj9/m;->g()Z

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    if-eqz v10, :cond_2

    .line 81
    .line 82
    if-eqz v9, :cond_1

    .line 83
    .line 84
    move-object v10, p1

    .line 85
    const/4 v9, 0x0

    .line 86
    goto :goto_2

    .line 87
    :cond_1
    move-object v10, p2

    .line 88
    :goto_2
    invoke-static {v10}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-virtual {v8, v10}, Ljava/io/OutputStream;->write([B)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v8}, Ljava/io/OutputStream;->flush()V

    .line 96
    .line 97
    .line 98
    sget-object v10, Ll9/i;->A:[B

    .line 99
    .line 100
    invoke-virtual {v7, v10}, Ljava/io/OutputStream;->write([B)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    invoke-virtual {v6, v10}, Ljava/io/OutputStream;->write([B)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Ljava/io/OutputStream;->flush()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :catch_1
    move-exception v4

    .line 118
    goto :goto_4

    .line 119
    :cond_2
    invoke-virtual {v4}, Lj9/m;->k()Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    if-eqz v10, :cond_3

    .line 124
    .line 125
    invoke-virtual {v4}, Lj9/m;->c()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    if-eqz v10, :cond_3

    .line 134
    .line 135
    :goto_3
    const/4 v5, 0x1

    .line 136
    goto :goto_1

    .line 137
    :cond_3
    invoke-virtual {v4}, Lj9/m;->f()Z

    .line 138
    .line 139
    .line 140
    move-result v10

    .line 141
    if-eqz v10, :cond_4

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_4
    invoke-virtual {v0, v4}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :goto_4
    :try_start_4
    invoke-static {v4}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 149
    .line 150
    .line 151
    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 152
    goto :goto_3

    .line 153
    :goto_5
    monitor-exit p0

    .line 154
    throw p1
.end method

.method public final u0(Lj9/m;)Ljavax/mail/Quota;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->r()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljavax/mail/Quota;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Ljavax/mail/Quota;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/16 v2, 0x28

    .line 18
    .line 19
    if-ne v0, v2, :cond_2

    .line 20
    .line 21
    new-instance v0, Ljava/util/Vector;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 24
    .line 25
    .line 26
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/16 v3, 0x29

    .line 31
    .line 32
    if-ne v2, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    new-array p1, p1, [Ljavax/mail/Quota$Resource;

    .line 42
    .line 43
    iput-object p1, v1, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_1
    invoke-virtual {p1}, Lj9/m;->p()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    invoke-virtual {p1}, Lj9/m;->v()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    invoke-virtual {p1}, Lj9/m;->v()J

    .line 60
    .line 61
    .line 62
    move-result-wide v6

    .line 63
    new-instance v8, Ljavax/mail/Quota$Resource;

    .line 64
    .line 65
    move-object v2, v8

    .line 66
    invoke-direct/range {v2 .. v7}, Ljavax/mail/Quota$Resource;-><init>(Ljava/lang/String;JJ)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v8}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    new-instance p1, Lj9/j;

    .line 74
    .line 75
    const-string v0, "parse error in QUOTA"

    .line 76
    .line 77
    invoke-direct {p1, v0}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method

.method public declared-synchronized v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/Vector;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    :try_start_1
    const-string v3, "AUTHENTICATE PLAIN"

    .line 10
    .line 11
    invoke-virtual {p0, v3, v1}, Lj9/k;->q(Ljava/lang/String;Lj9/b;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v10, v3

    .line 17
    move-object v3, v1

    .line 18
    move-object v1, v10

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :catch_0
    move-exception v3

    .line 24
    :try_start_2
    invoke-static {v3}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x1

    .line 29
    :goto_0
    invoke-virtual {p0}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    new-instance v6, Ljava/io/ByteArrayOutputStream;

    .line 34
    .line 35
    invoke-direct {v6}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v7, Lcom/sun/mail/util/BASE64EncoderStream;

    .line 39
    .line 40
    const v8, 0x7fffffff

    .line 41
    .line 42
    .line 43
    invoke-direct {v7, v6, v8}, Lcom/sun/mail/util/BASE64EncoderStream;-><init>(Ljava/io/OutputStream;I)V

    .line 44
    .line 45
    .line 46
    :goto_1
    if-eqz v4, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    new-array p1, p1, [Lj9/m;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lj9/k;->j([Lj9/m;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v3}, Lj9/k;->h(Lj9/m;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v3}, Ll9/i;->I0(Lj9/m;)V

    .line 64
    .line 65
    .line 66
    iput-boolean v2, p0, Ll9/i;->s:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :cond_0
    :try_start_3
    invoke-virtual {p0}, Ll9/i;->l()Lj9/m;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v3}, Lj9/m;->g()Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_1

    .line 79
    .line 80
    new-instance v8, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v9, "\u0000"

    .line 90
    .line 91
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v9, "\u0000"

    .line 98
    .line 99
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-static {v8}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    invoke-virtual {v7, v8}, Ljava/io/OutputStream;->write([B)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7}, Ljava/io/OutputStream;->flush()V

    .line 117
    .line 118
    .line 119
    sget-object v8, Ll9/i;->A:[B

    .line 120
    .line 121
    invoke-virtual {v6, v8}, Ljava/io/OutputStream;->write([B)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    invoke-virtual {v5, v8}, Ljava/io/OutputStream;->write([B)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5}, Ljava/io/OutputStream;->flush()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :catch_1
    move-exception v3

    .line 139
    goto :goto_3

    .line 140
    :cond_1
    invoke-virtual {v3}, Lj9/m;->k()Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-eqz v8, :cond_2

    .line 145
    .line 146
    invoke-virtual {v3}, Lj9/m;->c()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    if-eqz v8, :cond_2

    .line 155
    .line 156
    :goto_2
    const/4 v4, 0x1

    .line 157
    goto :goto_1

    .line 158
    :cond_2
    invoke-virtual {v3}, Lj9/m;->f()Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_3

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    invoke-virtual {v0, v3}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :goto_3
    :try_start_4
    invoke-static {v3}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 170
    .line 171
    .line 172
    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 173
    goto :goto_2

    .line 174
    :goto_4
    monitor-exit p0

    .line 175
    throw p1
.end method

.method public v0(ILjava/lang/String;)Ll9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Ll9/i;->R(ILjava/lang/String;Z)Ll9/c;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public w()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "CAPABILITY"

    .line 3
    .line 4
    invoke-virtual {p0, v1, v0}, Lj9/k;->b(Ljava/lang/String;Lj9/b;)[Lj9/m;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    array-length v2, v0

    .line 9
    add-int/lit8 v2, v2, -0x1

    .line 10
    .line 11
    aget-object v2, v0, v2

    .line 12
    .line 13
    invoke-virtual {v2}, Lj9/m;->i()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_3

    .line 18
    .line 19
    new-instance v2, Ljava/util/HashMap;

    .line 20
    .line 21
    const/16 v3, 0xa

    .line 22
    .line 23
    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, Ll9/i;->t:Ljava/util/Map;

    .line 27
    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 v3, 0x5

    .line 31
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object v2, p0, Ll9/i;->u:Ljava/util/List;

    .line 35
    .line 36
    array-length v2, v0

    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-lt v3, v2, :cond_0

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    aget-object v4, v0, v3

    .line 42
    .line 43
    instance-of v5, v4, Ll9/j;

    .line 44
    .line 45
    if-nez v5, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    check-cast v4, Ll9/j;

    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v4}, Ll9/i;->t0(Lj9/m;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    new-instance v1, Lj9/l;

    .line 63
    .line 64
    array-length v2, v0

    .line 65
    add-int/lit8 v2, v2, -0x1

    .line 66
    .line 67
    aget-object v0, v0, v2

    .line 68
    .line 69
    invoke-virtual {v0}, Lj9/m;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-direct {v1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v1
.end method

.method public w0(ILjava/lang/String;II)Ll9/c;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v5, 0x1

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Ll9/i;->Q(ILjava/lang/String;IIZLj9/e;)Ll9/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public x()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "CHECK"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public x0(ILjava/lang/String;IILj9/e;)Ll9/c;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v5, 0x1

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Ll9/i;->Q(ILjava/lang/String;IIZLj9/e;)Ll9/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public y()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const-string v0, "CLOSE"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public y0(Lj9/m;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [Lj9/m;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    aput-object p1, v1, v2

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lj9/k;->j([Lj9/m;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p1}, Lj9/m;->k()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lj9/m;->c()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Ll9/i;->z:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    :cond_0
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    iput-object v2, p0, Ll9/i;->z:Ljava/lang/String;

    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0, p1}, Lj9/k;->h(Lj9/m;)V

    .line 39
    .line 40
    .line 41
    xor-int/lit8 p1, v1, 0x1

    .line 42
    .line 43
    return p1
.end method

.method public z(IILjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1, p3}, Ll9/i;->A(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public z0(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string p1, "PROXYAUTH"

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lj9/k;->n(Ljava/lang/String;Lj9/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
