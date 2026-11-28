.class public LLb/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldb/g<",
        "LLb/k;",
        ">;"
    }
.end annotation


# static fields
.field public static final i:Lorg/slf4j/Logger;


# instance fields
.field public final a:Lrb/a;

.field public final b:Lrb/b;

.field public final c:Ldb/F;

.field public final d:LLb/m0;

.field public final e:Ldb/w;

.field public final f:Z

.field public g:I

.field public h:LLb/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/r;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/r;->i:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/P;LLb/m0;Ljava/lang/String;ILdb/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLb/r;->c:Ldb/F;

    .line 5
    .line 6
    iput-object p5, p0, LLb/r;->e:Ldb/w;

    .line 7
    .line 8
    invoke-virtual {p1}, LLb/P;->X1()Ldb/G;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ldb/G;->getType()I

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    const/4 p4, 0x2

    .line 17
    if-ne p3, p4, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p3, 0x0

    .line 22
    :goto_0
    iput-boolean p3, p0, LLb/r;->f:Z

    .line 23
    .line 24
    invoke-interface {p1}, Ldb/G;->getURL()Ljava/net/URL;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    invoke-virtual {p4}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p4

    .line 36
    if-eqz p4, :cond_1

    .line 37
    .line 38
    new-instance p1, Lrb/a;

    .line 39
    .line 40
    invoke-virtual {p2}, LLb/m0;->b()Ldb/i;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-virtual {p2}, LLb/m0;->Q1()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p4

    .line 48
    const/high16 p5, -0x80000000

    .line 49
    .line 50
    invoke-direct {p1, p3, p4, p5}, Lrb/a;-><init>(Ldb/i;Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, LLb/r;->a:Lrb/a;

    .line 54
    .line 55
    new-instance p1, Lrb/b;

    .line 56
    .line 57
    invoke-virtual {p2}, LLb/m0;->b()Ldb/i;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-direct {p1, p3}, Lrb/b;-><init>(Ldb/i;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, LLb/r;->b:Lrb/b;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    if-eqz p3, :cond_2

    .line 68
    .line 69
    new-instance p3, Lrb/a;

    .line 70
    .line 71
    invoke-virtual {p2}, LLb/m0;->b()Ldb/i;

    .line 72
    .line 73
    .line 74
    move-result-object p4

    .line 75
    invoke-interface {p1}, Ldb/G;->getURL()Ljava/net/URL;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const/4 p5, -0x1

    .line 84
    invoke-direct {p3, p4, p1, p5}, Lrb/a;-><init>(Ldb/i;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    iput-object p3, p0, LLb/r;->a:Lrb/a;

    .line 88
    .line 89
    new-instance p1, Lrb/b;

    .line 90
    .line 91
    invoke-virtual {p2}, LLb/m0;->b()Ldb/i;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    invoke-direct {p1, p3}, Lrb/b;-><init>(Ldb/i;)V

    .line 96
    .line 97
    .line 98
    iput-object p1, p0, LLb/r;->b:Lrb/b;

    .line 99
    .line 100
    :goto_1
    invoke-virtual {p2}, LLb/m0;->c()LLb/m0;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, LLb/r;->d:LLb/m0;

    .line 105
    .line 106
    :try_start_0
    invoke-direct {p0}, LLb/r;->j()LLb/k;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p1, p0, LLb/r;->h:LLb/k;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    return-void

    .line 113
    :catch_0
    move-exception p1

    .line 114
    iget-object p2, p0, LLb/r;->d:LLb/m0;

    .line 115
    .line 116
    invoke-virtual {p2}, LLb/m0;->release()V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_2
    new-instance p2, LLb/O;

    .line 121
    .line 122
    new-instance p3, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    const-string p4, "The requested list operations is invalid: "

    .line 128
    .line 129
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-interface {p1}, Ldb/G;->getURL()Ljava/net/URL;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {p2, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p2
.end method

.method private f()V
    .locals 1

    .line 1
    iget-object v0, p0, LLb/r;->d:LLb/m0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/m0;->release()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LLb/r;->h:LLb/k;

    .line 8
    .line 9
    return-void
.end method

.method private final g(LLb/k;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, LLb/k;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LLb/r;->e:Ldb/w;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v2, 0x0

    .line 12
    :try_start_0
    iget-object v3, p0, LLb/r;->c:Ldb/F;

    .line 13
    .line 14
    invoke-interface {v0, v3, p1}, Ldb/w;->a(Ldb/F;Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    return v2

    .line 21
    :cond_1
    return v1

    .line 22
    :catch_0
    move-exception p1

    .line 23
    sget-object v0, LLb/r;->i:Lorg/slf4j/Logger;

    .line 24
    .line 25
    const-string v1, "Failed to apply name filter"

    .line 26
    .line 27
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return v2
.end method

.method private j()LLb/k;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/r;->d:LLb/m0;

    .line 2
    .line 3
    iget-object v1, p0, LLb/r;->a:Lrb/a;

    .line 4
    .line 5
    iget-object v2, p0, LLb/r;->b:Lrb/b;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    new-array v3, v3, [LLb/B;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, v3}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LLb/r;->e()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LLb/r;->c()LLb/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-direct {p0}, LLb/r;->f()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final c()LLb/k;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/r;->b:Lrb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lsb/b;->b1()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xea

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/r;->b:Lrb/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Lsb/b;->Z0()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, LLb/r;->b:Lrb/b;

    .line 21
    .line 22
    invoke-virtual {v0}, Lsb/b;->Z0()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    :cond_1
    :goto_0
    iget v2, p0, LLb/r;->g:I

    .line 27
    .line 28
    if-ge v2, v0, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, LLb/r;->b:Lrb/b;

    .line 31
    .line 32
    invoke-virtual {v2}, Lsb/b;->a1()[LLb/k;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget v3, p0, LLb/r;->g:I

    .line 37
    .line 38
    aget-object v2, v2, v3

    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    iput v3, p0, LLb/r;->g:I

    .line 43
    .line 44
    invoke-direct {p0, v2}, LLb/r;->g(LLb/k;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    return-object v2

    .line 51
    :cond_2
    iget-boolean v0, p0, LLb/r;->f:Z

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v0, p0, LLb/r;->b:Lrb/b;

    .line 56
    .line 57
    invoke-virtual {v0}, Lsb/b;->b1()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-ne v0, v1, :cond_3

    .line 62
    .line 63
    iget-object v0, p0, LLb/r;->a:Lrb/a;

    .line 64
    .line 65
    iget-object v1, p0, LLb/r;->b:Lrb/b;

    .line 66
    .line 67
    invoke-virtual {v1}, Lrb/b;->r1()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-virtual {v0, v2, v1}, Lrb/a;->g1(ILjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, LLb/r;->b:Lrb/b;

    .line 76
    .line 77
    invoke-virtual {v0}, Lsb/b;->reset()V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LLb/r;->a:Lrb/a;

    .line 81
    .line 82
    const/16 v1, -0x29

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lsb/a;->k1(B)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, LLb/r;->d:LLb/m0;

    .line 88
    .line 89
    iget-object v1, p0, LLb/r;->a:Lrb/a;

    .line 90
    .line 91
    iget-object v3, p0, LLb/r;->b:Lrb/b;

    .line 92
    .line 93
    new-array v4, v2, [LLb/B;

    .line 94
    .line 95
    invoke-virtual {v0, v1, v3, v4}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, LLb/r;->e()V

    .line 99
    .line 100
    .line 101
    iput v2, p0, LLb/r;->g:I

    .line 102
    .line 103
    invoke-virtual {p0}, LLb/r;->c()LLb/k;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :cond_3
    const/4 v0, 0x0

    .line 109
    return-object v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/r;->h:LLb/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, LLb/r;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/r;->b:Lrb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lsb/b;->b1()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x888

    .line 8
    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const/16 v1, 0xea

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, LLb/O;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v1, v0, v2}, LLb/O;-><init>(IZ)V

    .line 22
    .line 23
    .line 24
    throw v1

    .line 25
    :cond_1
    :goto_0
    return-void

    .line 26
    :cond_2
    new-instance v0, LLb/q0;

    .line 27
    .line 28
    invoke-direct {v0}, LLb/q0;-><init>()V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/r;->h:LLb/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public i()LLb/k;
    .locals 4

    .line 1
    iget-object v0, p0, LLb/r;->h:LLb/k;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, LLb/r;->c()LLb/k;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, LLb/r;->f()V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :catch_0
    move-exception v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput-object v1, p0, LLb/r;->h:LLb/k;
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :goto_0
    sget-object v2, LLb/r;->i:Lorg/slf4j/Logger;

    .line 19
    .line 20
    const-string v3, "Enumeration failed"

    .line 21
    .line 22
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-object v1, p0, LLb/r;->h:LLb/k;

    .line 27
    .line 28
    :goto_1
    return-object v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/r;->i()LLb/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "remove"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
