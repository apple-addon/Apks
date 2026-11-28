.class public final LYi/t;
.super Lej/h$d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYi/t$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$d<",
        "LYi/t;",
        ">;"
    }
.end annotation


# static fields
.field public static final x:LYi/t;

.field public static final y:LYi/t$a;


# instance fields
.field public final b:Lej/c;

.field public c:I

.field public d:I

.field public e:I

.field public f:LYi/p;

.field public g:I

.field public h:LYi/p;

.field public j:I

.field public k:B

.field public l:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LYi/t$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LYi/t;->y:LYi/t$a;

    .line 7
    .line 8
    new-instance v0, LYi/t;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, LYi/t;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LYi/t;->x:LYi/t;

    .line 15
    .line 16
    iput v1, v0, LYi/t;->d:I

    .line 17
    .line 18
    iput v1, v0, LYi/t;->e:I

    .line 19
    .line 20
    sget-object v2, LYi/p;->V:LYi/p;

    .line 21
    .line 22
    iput-object v2, v0, LYi/t;->f:LYi/p;

    .line 23
    .line 24
    iput v1, v0, LYi/t;->g:I

    .line 25
    .line 26
    iput-object v2, v0, LYi/t;->h:LYi/p;

    .line 27
    .line 28
    iput v1, v0, LYi/t;->j:I

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 6
    invoke-direct {p0}, Lej/h$d;-><init>()V

    const/4 p1, -0x1

    .line 7
    iput-byte p1, p0, LYi/t;->k:B

    .line 8
    iput p1, p0, LYi/t;->l:I

    .line 9
    sget-object p1, Lej/c;->a:Lej/o;

    iput-object p1, p0, LYi/t;->b:Lej/c;

    return-void
.end method

.method public constructor <init>(LYi/t$b;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lej/h$d;-><init>(Lej/h$c;)V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LYi/t;->k:B

    .line 3
    iput v0, p0, LYi/t;->l:I

    .line 4
    iget-object p1, p1, Lej/h$b;->a:Lej/c;

    .line 5
    iput-object p1, p0, LYi/t;->b:Lej/c;

    return-void
.end method

.method public constructor <init>(Lej/d;Lej/f;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lej/j;
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Lej/h$d;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LYi/t;->k:B

    .line 12
    iput v0, p0, LYi/t;->l:I

    const/4 v0, 0x0

    .line 13
    iput v0, p0, LYi/t;->d:I

    .line 14
    iput v0, p0, LYi/t;->e:I

    .line 15
    sget-object v1, LYi/p;->V:LYi/p;

    .line 16
    iput-object v1, p0, LYi/t;->f:LYi/p;

    .line 17
    iput v0, p0, LYi/t;->g:I

    .line 18
    iput-object v1, p0, LYi/t;->h:LYi/p;

    .line 19
    iput v0, p0, LYi/t;->j:I

    .line 20
    new-instance v1, Lej/c$b;

    invoke-direct {v1}, Lej/c$b;-><init>()V

    const/4 v2, 0x1

    .line 21
    invoke-static {v1, v2}, Lej/e;->j(Ljava/io/OutputStream;I)Lej/e;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_c

    .line 22
    :try_start_0
    invoke-virtual {p1}, Lej/d;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_b

    const/16 v6, 0x10

    if-eq v4, v6, :cond_a

    const/16 v7, 0x1a

    const/4 v8, 0x0

    if-eq v4, v7, :cond_7

    const/16 v7, 0x22

    if-eq v4, v7, :cond_4

    const/16 v6, 0x28

    if-eq v4, v6, :cond_3

    const/16 v5, 0x30

    if-eq v4, v5, :cond_2

    .line 23
    invoke-virtual {p0, p1, v3, p2, v4}, Lej/h$d;->i(Lej/d;Lej/e;Lej/f;I)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto/16 :goto_1

    :catch_1
    move-exception p1

    goto/16 :goto_2

    .line 24
    :cond_2
    iget v4, p0, LYi/t;->c:I

    or-int/lit8 v4, v4, 0x20

    iput v4, p0, LYi/t;->c:I

    .line 25
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 26
    iput v4, p0, LYi/t;->j:I

    goto :goto_0

    .line 27
    :cond_3
    iget v4, p0, LYi/t;->c:I

    or-int/2addr v4, v5

    iput v4, p0, LYi/t;->c:I

    .line 28
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 29
    iput v4, p0, LYi/t;->g:I

    goto :goto_0

    .line 30
    :cond_4
    iget v4, p0, LYi/t;->c:I

    and-int/2addr v4, v6

    if-ne v4, v6, :cond_5

    .line 31
    iget-object v4, p0, LYi/t;->h:LYi/p;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {v4}, LYi/p;->l(LYi/p;)LYi/p$c;

    move-result-object v8

    .line 33
    :cond_5
    sget-object v4, LYi/p;->W:LYi/p$a;

    invoke-virtual {p1, v4, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v4

    check-cast v4, LYi/p;

    iput-object v4, p0, LYi/t;->h:LYi/p;

    if-eqz v8, :cond_6

    .line 34
    invoke-virtual {v8, v4}, LYi/p$c;->h(LYi/p;)LYi/p$c;

    .line 35
    invoke-virtual {v8}, LYi/p$c;->g()LYi/p;

    move-result-object v4

    iput-object v4, p0, LYi/t;->h:LYi/p;

    .line 36
    :cond_6
    iget v4, p0, LYi/t;->c:I

    or-int/2addr v4, v6

    iput v4, p0, LYi/t;->c:I

    goto :goto_0

    .line 37
    :cond_7
    iget v4, p0, LYi/t;->c:I

    const/4 v5, 0x4

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_8

    .line 38
    iget-object v4, p0, LYi/t;->f:LYi/p;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {v4}, LYi/p;->l(LYi/p;)LYi/p$c;

    move-result-object v8

    .line 40
    :cond_8
    sget-object v4, LYi/p;->W:LYi/p$a;

    invoke-virtual {p1, v4, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v4

    check-cast v4, LYi/p;

    iput-object v4, p0, LYi/t;->f:LYi/p;

    if-eqz v8, :cond_9

    .line 41
    invoke-virtual {v8, v4}, LYi/p$c;->h(LYi/p;)LYi/p$c;

    .line 42
    invoke-virtual {v8}, LYi/p$c;->g()LYi/p;

    move-result-object v4

    iput-object v4, p0, LYi/t;->f:LYi/p;

    .line 43
    :cond_9
    iget v4, p0, LYi/t;->c:I

    or-int/2addr v4, v5

    iput v4, p0, LYi/t;->c:I

    goto/16 :goto_0

    .line 44
    :cond_a
    iget v4, p0, LYi/t;->c:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, LYi/t;->c:I

    .line 45
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 46
    iput v4, p0, LYi/t;->e:I

    goto/16 :goto_0

    .line 47
    :cond_b
    iget v4, p0, LYi/t;->c:I

    or-int/2addr v4, v2

    iput v4, p0, LYi/t;->c:I

    .line 48
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 49
    iput v4, p0, LYi/t;->d:I
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 50
    :goto_1
    :try_start_1
    new-instance p2, Lej/j;

    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 52
    iput-object p0, p2, Lej/j;->a:Lej/p;

    .line 53
    throw p2

    .line 54
    :goto_2
    iput-object p0, p1, Lej/j;->a:Lej/p;

    .line 55
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    :goto_3
    :try_start_2
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    :catch_2
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/t;->b:Lej/c;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/t;->b:Lej/c;

    .line 58
    throw p1

    .line 59
    :goto_4
    invoke-virtual {p0}, Lej/h$d;->h()V

    .line 60
    throw p1

    .line 61
    :cond_c
    :try_start_3
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 62
    :catch_3
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/t;->b:Lej/c;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/t;->b:Lej/c;

    .line 63
    throw p1

    .line 64
    :goto_5
    invoke-virtual {p0}, Lej/h$d;->h()V

    return-void
.end method


# virtual methods
.method public final a(Lej/e;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LYi/t;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    new-instance v0, Lej/h$d$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lej/h$d$a;-><init>(Lej/h$d;)V

    .line 7
    .line 8
    .line 9
    iget v1, p0, LYi/t;->c:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    and-int/2addr v1, v2

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget v1, p0, LYi/t;->d:I

    .line 16
    .line 17
    invoke-virtual {p1, v2, v1}, Lej/e;->m(II)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget v1, p0, LYi/t;->c:I

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    and-int/2addr v1, v2

    .line 24
    if-ne v1, v2, :cond_1

    .line 25
    .line 26
    iget v1, p0, LYi/t;->e:I

    .line 27
    .line 28
    invoke-virtual {p1, v2, v1}, Lej/e;->m(II)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget v1, p0, LYi/t;->c:I

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    and-int/2addr v1, v2

    .line 35
    if-ne v1, v2, :cond_2

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    iget-object v3, p0, LYi/t;->f:LYi/p;

    .line 39
    .line 40
    invoke-virtual {p1, v1, v3}, Lej/e;->o(ILej/p;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget v1, p0, LYi/t;->c:I

    .line 44
    .line 45
    const/16 v3, 0x10

    .line 46
    .line 47
    and-int/2addr v1, v3

    .line 48
    if-ne v1, v3, :cond_3

    .line 49
    .line 50
    iget-object v1, p0, LYi/t;->h:LYi/p;

    .line 51
    .line 52
    invoke-virtual {p1, v2, v1}, Lej/e;->o(ILej/p;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    iget v1, p0, LYi/t;->c:I

    .line 56
    .line 57
    const/16 v2, 0x8

    .line 58
    .line 59
    and-int/2addr v1, v2

    .line 60
    if-ne v1, v2, :cond_4

    .line 61
    .line 62
    const/4 v1, 0x5

    .line 63
    iget v2, p0, LYi/t;->g:I

    .line 64
    .line 65
    invoke-virtual {p1, v1, v2}, Lej/e;->m(II)V

    .line 66
    .line 67
    .line 68
    :cond_4
    iget v1, p0, LYi/t;->c:I

    .line 69
    .line 70
    const/16 v2, 0x20

    .line 71
    .line 72
    and-int/2addr v1, v2

    .line 73
    if-ne v1, v2, :cond_5

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    iget v2, p0, LYi/t;->j:I

    .line 77
    .line 78
    invoke-virtual {p1, v1, v2}, Lej/e;->m(II)V

    .line 79
    .line 80
    .line 81
    :cond_5
    const/16 v1, 0xc8

    .line 82
    .line 83
    invoke-virtual {v0, v1, p1}, Lej/h$d$a;->a(ILej/e;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, p0, LYi/t;->b:Lej/c;

    .line 87
    .line 88
    invoke-virtual {p1, p0}, Lej/e;->r(Lej/c;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final getDefaultInstanceForType()Lej/p;
    .locals 0

    .line 1
    sget-object p0, LYi/t;->x:LYi/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSerializedSize()I
    .locals 4

    .line 1
    iget v0, p0, LYi/t;->l:I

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
    iget v0, p0, LYi/t;->c:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, LYi/t;->d:I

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
    iget v1, p0, LYi/t;->c:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, LYi/t;->e:I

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
    iget v1, p0, LYi/t;->c:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    iget-object v3, p0, LYi/t;->f:LYi/p;

    .line 42
    .line 43
    invoke-static {v1, v3}, Lej/e;->d(ILej/p;)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    :cond_3
    iget v1, p0, LYi/t;->c:I

    .line 49
    .line 50
    const/16 v3, 0x10

    .line 51
    .line 52
    and-int/2addr v1, v3

    .line 53
    if-ne v1, v3, :cond_4

    .line 54
    .line 55
    iget-object v1, p0, LYi/t;->h:LYi/p;

    .line 56
    .line 57
    invoke-static {v2, v1}, Lej/e;->d(ILej/p;)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_4
    iget v1, p0, LYi/t;->c:I

    .line 63
    .line 64
    const/16 v2, 0x8

    .line 65
    .line 66
    and-int/2addr v1, v2

    .line 67
    if-ne v1, v2, :cond_5

    .line 68
    .line 69
    const/4 v1, 0x5

    .line 70
    iget v2, p0, LYi/t;->g:I

    .line 71
    .line 72
    invoke-static {v1, v2}, Lej/e;->b(II)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v0, v1

    .line 77
    :cond_5
    iget v1, p0, LYi/t;->c:I

    .line 78
    .line 79
    const/16 v2, 0x20

    .line 80
    .line 81
    and-int/2addr v1, v2

    .line 82
    if-ne v1, v2, :cond_6

    .line 83
    .line 84
    const/4 v1, 0x6

    .line 85
    iget v2, p0, LYi/t;->j:I

    .line 86
    .line 87
    invoke-static {v1, v2}, Lej/e;->b(II)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    add-int/2addr v0, v1

    .line 92
    :cond_6
    invoke-virtual {p0}, Lej/h$d;->e()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    add-int/2addr v1, v0

    .line 97
    iget-object v0, p0, LYi/t;->b:Lej/c;

    .line 98
    .line 99
    invoke-virtual {v0}, Lej/c;->size()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    add-int/2addr v0, v1

    .line 104
    iput v0, p0, LYi/t;->l:I

    .line 105
    .line 106
    return v0
.end method

.method public final isInitialized()Z
    .locals 5

    .line 1
    iget-byte v0, p0, LYi/t;->k:B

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
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    iget v0, p0, LYi/t;->c:I

    .line 12
    .line 13
    and-int/lit8 v3, v0, 0x2

    .line 14
    .line 15
    const/4 v4, 0x2

    .line 16
    if-ne v3, v4, :cond_5

    .line 17
    .line 18
    const/4 v3, 0x4

    .line 19
    and-int/2addr v0, v3

    .line 20
    if-ne v0, v3, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, LYi/t;->f:LYi/p;

    .line 23
    .line 24
    invoke-virtual {v0}, LYi/p;->isInitialized()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    iput-byte v2, p0, LYi/t;->k:B

    .line 31
    .line 32
    return v2

    .line 33
    :cond_2
    iget v0, p0, LYi/t;->c:I

    .line 34
    .line 35
    const/16 v3, 0x10

    .line 36
    .line 37
    and-int/2addr v0, v3

    .line 38
    if-ne v0, v3, :cond_3

    .line 39
    .line 40
    iget-object v0, p0, LYi/t;->h:LYi/p;

    .line 41
    .line 42
    invoke-virtual {v0}, LYi/p;->isInitialized()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    iput-byte v2, p0, LYi/t;->k:B

    .line 49
    .line 50
    return v2

    .line 51
    :cond_3
    invoke-virtual {p0}, Lej/h$d;->d()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_4

    .line 56
    .line 57
    iput-byte v2, p0, LYi/t;->k:B

    .line 58
    .line 59
    return v2

    .line 60
    :cond_4
    iput-byte v1, p0, LYi/t;->k:B

    .line 61
    .line 62
    return v1

    .line 63
    :cond_5
    iput-byte v2, p0, LYi/t;->k:B

    .line 64
    .line 65
    return v2
.end method

.method public final newBuilderForType()Lej/p$a;
    .locals 0

    .line 1
    new-instance p0, LYi/t$b;

    .line 2
    .line 3
    invoke-direct {p0}, LYi/t$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toBuilder()Lej/p$a;
    .locals 1

    .line 1
    new-instance v0, LYi/t$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/t$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LYi/t$b;->h(LYi/t;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
