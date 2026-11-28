.class public final LYi/u;
.super Lej/h;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYi/u$b;,
        LYi/u$d;,
        LYi/u$c;
    }
.end annotation


# static fields
.field public static final l:LYi/u;

.field public static final x:LYi/u$a;


# instance fields
.field public final a:Lej/c;

.field public b:I

.field public c:I

.field public d:I

.field public e:LYi/u$c;

.field public f:I

.field public g:I

.field public h:LYi/u$d;

.field public j:B

.field public k:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LYi/u$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LYi/u;->x:LYi/u$a;

    .line 7
    .line 8
    new-instance v0, LYi/u;

    .line 9
    .line 10
    invoke-direct {v0}, LYi/u;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LYi/u;->l:LYi/u;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, v0, LYi/u;->c:I

    .line 17
    .line 18
    iput v1, v0, LYi/u;->d:I

    .line 19
    .line 20
    sget-object v2, LYi/u$c;->ERROR:LYi/u$c;

    .line 21
    .line 22
    iput-object v2, v0, LYi/u;->e:LYi/u$c;

    .line 23
    .line 24
    iput v1, v0, LYi/u;->f:I

    .line 25
    .line 26
    iput v1, v0, LYi/u;->g:I

    .line 27
    .line 28
    sget-object v1, LYi/u$d;->LANGUAGE_VERSION:LYi/u$d;

    .line 29
    .line 30
    iput-object v1, v0, LYi/u;->h:LYi/u$d;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LYi/u;->j:B

    .line 8
    iput v0, p0, LYi/u;->k:I

    .line 9
    sget-object v0, Lej/c;->a:Lej/o;

    iput-object v0, p0, LYi/u;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(LYi/u$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/a;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LYi/u;->j:B

    .line 3
    iput v0, p0, LYi/u;->k:I

    .line 4
    iget-object p1, p1, Lej/h$b;->a:Lej/c;

    .line 5
    iput-object p1, p0, LYi/u;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(Lej/d;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lej/j;
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LYi/u;->j:B

    .line 12
    iput v0, p0, LYi/u;->k:I

    const/4 v0, 0x0

    .line 13
    iput v0, p0, LYi/u;->c:I

    .line 14
    iput v0, p0, LYi/u;->d:I

    .line 15
    sget-object v1, LYi/u$c;->ERROR:LYi/u$c;

    iput-object v1, p0, LYi/u;->e:LYi/u$c;

    .line 16
    iput v0, p0, LYi/u;->f:I

    .line 17
    iput v0, p0, LYi/u;->g:I

    .line 18
    sget-object v1, LYi/u$d;->LANGUAGE_VERSION:LYi/u$d;

    iput-object v1, p0, LYi/u;->h:LYi/u$d;

    .line 19
    new-instance v1, Lej/c$b;

    invoke-direct {v1}, Lej/c$b;-><init>()V

    const/4 v2, 0x1

    .line 20
    invoke-static {v1, v2}, Lej/e;->j(Ljava/io/OutputStream;I)Lej/e;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_10

    .line 21
    :try_start_0
    invoke-virtual {p1}, Lej/d;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_f

    const/4 v6, 0x2

    const/16 v7, 0x10

    if-eq v4, v7, :cond_e

    const/16 v8, 0x18

    const/4 v9, 0x0

    if-eq v4, v8, :cond_9

    const/16 v8, 0x20

    if-eq v4, v8, :cond_8

    const/16 v5, 0x28

    if-eq v4, v5, :cond_7

    const/16 v5, 0x30

    if-eq v4, v5, :cond_2

    .line 22
    invoke-virtual {p1, v4, v3}, Lej/d;->q(ILej/e;)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    .line 23
    :cond_2
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v5

    if-eqz v5, :cond_5

    if-eq v5, v2, :cond_4

    if-eq v5, v6, :cond_3

    goto :goto_1

    .line 24
    :cond_3
    sget-object v9, LYi/u$d;->API_VERSION:LYi/u$d;

    goto :goto_1

    .line 25
    :cond_4
    sget-object v9, LYi/u$d;->COMPILER_VERSION:LYi/u$d;

    goto :goto_1

    .line 26
    :cond_5
    sget-object v9, LYi/u$d;->LANGUAGE_VERSION:LYi/u$d;

    :goto_1
    if-nez v9, :cond_6

    .line 27
    invoke-virtual {v3, v4}, Lej/e;->v(I)V

    .line 28
    invoke-virtual {v3, v5}, Lej/e;->v(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto/16 :goto_4

    .line 29
    :cond_6
    iget v4, p0, LYi/u;->b:I

    or-int/2addr v4, v8

    iput v4, p0, LYi/u;->b:I

    .line 30
    iput-object v9, p0, LYi/u;->h:LYi/u$d;

    goto :goto_0

    .line 31
    :cond_7
    iget v4, p0, LYi/u;->b:I

    or-int/2addr v4, v7

    iput v4, p0, LYi/u;->b:I

    .line 32
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 33
    iput v4, p0, LYi/u;->g:I

    goto :goto_0

    .line 34
    :cond_8
    iget v4, p0, LYi/u;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LYi/u;->b:I

    .line 35
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 36
    iput v4, p0, LYi/u;->f:I

    goto :goto_0

    .line 37
    :cond_9
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v5

    if-eqz v5, :cond_c

    if-eq v5, v2, :cond_b

    if-eq v5, v6, :cond_a

    goto :goto_2

    .line 38
    :cond_a
    sget-object v9, LYi/u$c;->HIDDEN:LYi/u$c;

    goto :goto_2

    .line 39
    :cond_b
    sget-object v9, LYi/u$c;->ERROR:LYi/u$c;

    goto :goto_2

    .line 40
    :cond_c
    sget-object v9, LYi/u$c;->WARNING:LYi/u$c;

    :goto_2
    if-nez v9, :cond_d

    .line 41
    invoke-virtual {v3, v4}, Lej/e;->v(I)V

    .line 42
    invoke-virtual {v3, v5}, Lej/e;->v(I)V

    goto/16 :goto_0

    .line 43
    :cond_d
    iget v4, p0, LYi/u;->b:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, LYi/u;->b:I

    .line 44
    iput-object v9, p0, LYi/u;->e:LYi/u$c;

    goto/16 :goto_0

    .line 45
    :cond_e
    iget v4, p0, LYi/u;->b:I

    or-int/2addr v4, v6

    iput v4, p0, LYi/u;->b:I

    .line 46
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 47
    iput v4, p0, LYi/u;->d:I

    goto/16 :goto_0

    .line 48
    :cond_f
    iget v4, p0, LYi/u;->b:I

    or-int/2addr v4, v2

    iput v4, p0, LYi/u;->b:I

    .line 49
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 50
    iput v4, p0, LYi/u;->c:I
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 51
    :goto_3
    :try_start_1
    new-instance v0, Lej/j;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 53
    iput-object p0, v0, Lej/j;->a:Lej/p;

    .line 54
    throw v0

    .line 55
    :goto_4
    iput-object p0, p1, Lej/j;->a:Lej/p;

    .line 56
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    :goto_5
    :try_start_2
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 58
    :catch_2
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object v0

    iput-object v0, p0, LYi/u;->a:Lej/c;

    goto :goto_6

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object v0

    iput-object v0, p0, LYi/u;->a:Lej/c;

    .line 59
    throw p1

    .line 60
    :goto_6
    throw p1

    .line 61
    :cond_10
    :try_start_3
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 62
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/u;->a:Lej/c;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object v0

    iput-object v0, p0, LYi/u;->a:Lej/c;

    .line 63
    throw p1

    .line 64
    :catch_3
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/u;->a:Lej/c;

    return-void
.end method


# virtual methods
.method public final a(Lej/e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LYi/u;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, LYi/u;->b:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, LYi/u;->c:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, LYi/u;->b:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, LYi/u;->d:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, LYi/u;->b:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, LYi/u;->e:LYi/u$c;

    .line 33
    .line 34
    invoke-virtual {v0}, LYi/u$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-virtual {p1, v2, v0}, Lej/e;->l(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v0, p0, LYi/u;->b:I

    .line 43
    .line 44
    const/16 v2, 0x8

    .line 45
    .line 46
    and-int/2addr v0, v2

    .line 47
    if-ne v0, v2, :cond_3

    .line 48
    .line 49
    iget v0, p0, LYi/u;->f:I

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget v0, p0, LYi/u;->b:I

    .line 55
    .line 56
    const/16 v1, 0x10

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-ne v0, v1, :cond_4

    .line 60
    .line 61
    const/4 v0, 0x5

    .line 62
    iget v1, p0, LYi/u;->g:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lej/e;->m(II)V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget v0, p0, LYi/u;->b:I

    .line 68
    .line 69
    const/16 v1, 0x20

    .line 70
    .line 71
    and-int/2addr v0, v1

    .line 72
    if-ne v0, v1, :cond_5

    .line 73
    .line 74
    iget-object v0, p0, LYi/u;->h:LYi/u$d;

    .line 75
    .line 76
    invoke-virtual {v0}, LYi/u$d;->getNumber()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v1, 0x6

    .line 81
    invoke-virtual {p1, v1, v0}, Lej/e;->l(II)V

    .line 82
    .line 83
    .line 84
    :cond_5
    iget-object p0, p0, LYi/u;->a:Lej/c;

    .line 85
    .line 86
    invoke-virtual {p1, p0}, Lej/e;->r(Lej/c;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final getSerializedSize()I
    .locals 4

    .line 1
    iget v0, p0, LYi/u;->k:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, LYi/u;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, LYi/u;->c:I

    .line 14
    .line 15
    invoke-static {v1, v0}, Lej/e;->b(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget v1, p0, LYi/u;->b:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, LYi/u;->d:I

    .line 28
    .line 29
    invoke-static {v2, v1}, Lej/e;->b(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget v1, p0, LYi/u;->b:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, LYi/u;->e:LYi/u$c;

    .line 41
    .line 42
    invoke-virtual {v1}, LYi/u$c;->getNumber()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v3, 0x3

    .line 47
    invoke-static {v3, v1}, Lej/e;->a(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget v1, p0, LYi/u;->b:I

    .line 53
    .line 54
    const/16 v3, 0x8

    .line 55
    .line 56
    and-int/2addr v1, v3

    .line 57
    if-ne v1, v3, :cond_4

    .line 58
    .line 59
    iget v1, p0, LYi/u;->f:I

    .line 60
    .line 61
    invoke-static {v2, v1}, Lej/e;->b(II)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    add-int/2addr v0, v1

    .line 66
    :cond_4
    iget v1, p0, LYi/u;->b:I

    .line 67
    .line 68
    const/16 v2, 0x10

    .line 69
    .line 70
    and-int/2addr v1, v2

    .line 71
    if-ne v1, v2, :cond_5

    .line 72
    .line 73
    const/4 v1, 0x5

    .line 74
    iget v2, p0, LYi/u;->g:I

    .line 75
    .line 76
    invoke-static {v1, v2}, Lej/e;->b(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    add-int/2addr v0, v1

    .line 81
    :cond_5
    iget v1, p0, LYi/u;->b:I

    .line 82
    .line 83
    const/16 v2, 0x20

    .line 84
    .line 85
    and-int/2addr v1, v2

    .line 86
    if-ne v1, v2, :cond_6

    .line 87
    .line 88
    iget-object v1, p0, LYi/u;->h:LYi/u$d;

    .line 89
    .line 90
    invoke-virtual {v1}, LYi/u$d;->getNumber()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v2, 0x6

    .line 95
    invoke-static {v2, v1}, Lej/e;->a(II)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_6
    iget-object v1, p0, LYi/u;->a:Lej/c;

    .line 101
    .line 102
    invoke-virtual {v1}, Lej/c;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    add-int/2addr v1, v0

    .line 107
    iput v1, p0, LYi/u;->k:I

    .line 108
    .line 109
    return v1
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, LYi/u;->j:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, LYi/u;->j:B

    .line 12
    .line 13
    return v1
.end method

.method public final newBuilderForType()Lej/p$a;
    .locals 0

    .line 1
    new-instance p0, LYi/u$b;

    .line 2
    .line 3
    invoke-direct {p0}, LYi/u$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toBuilder()Lej/p$a;
    .locals 1

    .line 1
    new-instance v0, LYi/u$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/u$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LYi/u$b;->g(LYi/u;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
