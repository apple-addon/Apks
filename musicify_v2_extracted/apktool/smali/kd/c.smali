.class public final Lkd/c;
.super Lcom/fasterxml/jackson/core/j;
.source "MusicApp"


# instance fields
.field public final c:Lkd/c;

.field public d:Lkd/a;

.field public e:Lkd/c;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/Object;

.field public h:Z


# direct methods
.method public constructor <init>(ILkd/c;Lkd/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lkd/c;->c:Lkd/c;

    .line 7
    .line 8
    iput-object p3, p0, Lkd/c;->d:Lkd/a;

    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    iput p1, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lkd/c;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lkd/c;
    .locals 4

    .line 1
    iget-object v0, p0, Lkd/c;->e:Lkd/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lkd/c;

    .line 8
    .line 9
    iget-object v3, p0, Lkd/c;->d:Lkd/a;

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Lkd/a;

    .line 15
    .line 16
    iget-object v3, v3, Lkd/a;->a:Lkd/b;

    .line 17
    .line 18
    invoke-direct {v1, v3}, Lkd/a;-><init>(Lkd/b;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-direct {v0, v2, p0, v1}, Lkd/c;-><init>(ILkd/c;Lkd/a;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lkd/c;->e:Lkd/c;

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    iput v2, v0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 28
    .line 29
    const/4 p0, -0x1

    .line 30
    iput p0, v0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 31
    .line 32
    iput-object v1, v0, Lkd/c;->f:Ljava/lang/String;

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    iput-boolean p0, v0, Lkd/c;->h:Z

    .line 36
    .line 37
    iput-object v1, v0, Lkd/c;->g:Ljava/lang/Object;

    .line 38
    .line 39
    iget-object p0, v0, Lkd/c;->d:Lkd/a;

    .line 40
    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    iput-object v1, p0, Lkd/a;->b:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v1, p0, Lkd/a;->c:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v1, p0, Lkd/a;->d:Ljava/util/HashSet;

    .line 48
    .line 49
    :cond_2
    return-object v0
.end method

.method public final d(Ljava/lang/String;)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/i;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_9

    .line 5
    .line 6
    iget-boolean v0, p0, Lkd/c;->h:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_4

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lkd/c;->h:Z

    .line 13
    .line 14
    iput-object p1, p0, Lkd/c;->f:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v1, p0, Lkd/c;->d:Lkd/a;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_7

    .line 20
    .line 21
    iget-object v3, v1, Lkd/a;->b:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    iput-object p1, v1, Lkd/a;->b:Ljava/lang/String;

    .line 26
    .line 27
    :goto_0
    move v3, v2

    .line 28
    goto :goto_2

    .line 29
    :cond_1
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    :goto_1
    move v3, v0

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    iget-object v3, v1, Lkd/a;->c:Ljava/lang/String;

    .line 38
    .line 39
    if-nez v3, :cond_3

    .line 40
    .line 41
    iput-object p1, v1, Lkd/a;->c:Ljava/lang/String;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    iget-object v3, v1, Lkd/a;->d:Ljava/util/HashSet;

    .line 52
    .line 53
    if-nez v3, :cond_5

    .line 54
    .line 55
    new-instance v3, Ljava/util/HashSet;

    .line 56
    .line 57
    const/16 v4, 0x10

    .line 58
    .line 59
    invoke-direct {v3, v4}, Ljava/util/HashSet;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iput-object v3, v1, Lkd/a;->d:Ljava/util/HashSet;

    .line 63
    .line 64
    iget-object v4, v1, Lkd/a;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    iget-object v3, v1, Lkd/a;->d:Ljava/util/HashSet;

    .line 70
    .line 71
    iget-object v4, v1, Lkd/a;->c:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_5
    iget-object v3, v1, Lkd/a;->d:Ljava/util/HashSet;

    .line 77
    .line 78
    invoke-virtual {v3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    xor-int/2addr v3, v0

    .line 83
    :goto_2
    if-nez v3, :cond_6

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_6
    new-instance p0, Lcom/fasterxml/jackson/core/e;

    .line 87
    .line 88
    const-string v0, "Duplicate field \'"

    .line 89
    .line 90
    const-string v2, "\'"

    .line 91
    .line 92
    invoke-static {v0, p1, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iget-object v0, v1, Lkd/a;->a:Lkd/b;

    .line 97
    .line 98
    invoke-direct {p0, v0, p1}, Lcom/fasterxml/jackson/core/e;-><init>(Lcom/fasterxml/jackson/core/f;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_7
    :goto_3
    iget p0, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 103
    .line 104
    if-gez p0, :cond_8

    .line 105
    .line 106
    return v2

    .line 107
    :cond_8
    return v0

    .line 108
    :cond_9
    :goto_4
    const/4 p0, 0x4

    .line 109
    return p0
.end method

.method public final e()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x2

    .line 6
    if-ne v0, v3, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, Lkd/c;->h:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x5

    .line 13
    return p0

    .line 14
    :cond_0
    iput-boolean v1, p0, Lkd/c;->h:Z

    .line 15
    .line 16
    iget v0, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 17
    .line 18
    add-int/2addr v0, v2

    .line 19
    iput v0, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 20
    .line 21
    return v3

    .line 22
    :cond_1
    if-ne v0, v2, :cond_3

    .line 23
    .line 24
    iget v0, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 25
    .line 26
    add-int/lit8 v3, v0, 0x1

    .line 27
    .line 28
    iput v3, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 29
    .line 30
    if-gez v0, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return v2

    .line 34
    :cond_3
    iget v0, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 35
    .line 36
    add-int/2addr v0, v2

    .line 37
    iput v0, p0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 38
    .line 39
    if-nez v0, :cond_4

    .line 40
    .line 41
    :goto_0
    return v1

    .line 42
    :cond_4
    const/4 p0, 0x3

    .line 43
    return p0
.end method
