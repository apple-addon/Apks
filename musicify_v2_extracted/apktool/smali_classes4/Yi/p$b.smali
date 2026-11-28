.class public final LYi/p$b;
.super Lej/h;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYi/p$b$b;,
        LYi/p$b$c;
    }
.end annotation


# static fields
.field public static final h:LYi/p$b;

.field public static final j:LYi/p$b$a;


# instance fields
.field public final a:Lej/c;

.field public b:I

.field public c:LYi/p$b$c;

.field public d:LYi/p;

.field public e:I

.field public f:B

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LYi/p$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LYi/p$b;->j:LYi/p$b$a;

    .line 7
    .line 8
    new-instance v0, LYi/p$b;

    .line 9
    .line 10
    invoke-direct {v0}, LYi/p$b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LYi/p$b;->h:LYi/p$b;

    .line 14
    .line 15
    sget-object v1, LYi/p$b$c;->INV:LYi/p$b$c;

    .line 16
    .line 17
    iput-object v1, v0, LYi/p$b;->c:LYi/p$b$c;

    .line 18
    .line 19
    sget-object v1, LYi/p;->V:LYi/p;

    .line 20
    .line 21
    iput-object v1, v0, LYi/p$b;->d:LYi/p;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    iput v1, v0, LYi/p$b;->e:I

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LYi/p$b;->f:B

    .line 8
    iput v0, p0, LYi/p$b;->g:I

    .line 9
    sget-object v0, Lej/c;->a:Lej/o;

    iput-object v0, p0, LYi/p$b;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(LYi/p$b$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/a;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LYi/p$b;->f:B

    .line 3
    iput v0, p0, LYi/p$b;->g:I

    .line 4
    iget-object p1, p1, Lej/h$b;->a:Lej/c;

    .line 5
    iput-object p1, p0, LYi/p$b;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(Lej/d;Lej/f;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lej/j;
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LYi/p$b;->f:B

    .line 12
    iput v0, p0, LYi/p$b;->g:I

    .line 13
    sget-object v0, LYi/p$b$c;->INV:LYi/p$b$c;

    iput-object v0, p0, LYi/p$b;->c:LYi/p$b$c;

    .line 14
    sget-object v0, LYi/p;->V:LYi/p;

    .line 15
    iput-object v0, p0, LYi/p$b;->d:LYi/p;

    const/4 v0, 0x0

    .line 16
    iput v0, p0, LYi/p$b;->e:I

    .line 17
    new-instance v1, Lej/c$b;

    invoke-direct {v1}, Lej/c$b;-><init>()V

    const/4 v2, 0x1

    .line 18
    invoke-static {v1, v2}, Lej/e;->j(Ljava/io/OutputStream;I)Lej/e;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_c

    .line 19
    :try_start_0
    invoke-virtual {p1}, Lej/d;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v7, 0x2

    if-eq v4, v5, :cond_6

    const/16 v5, 0x12

    if-eq v4, v5, :cond_3

    const/16 v5, 0x18

    if-eq v4, v5, :cond_2

    .line 20
    invoke-virtual {p1, v4, v3}, Lej/d;->q(ILej/e;)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    .line 21
    :cond_2
    iget v4, p0, LYi/p$b;->b:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, LYi/p$b;->b:I

    .line 22
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 23
    iput v4, p0, LYi/p$b;->e:I

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 24
    :cond_3
    iget v4, p0, LYi/p$b;->b:I

    and-int/2addr v4, v7

    if-ne v4, v7, :cond_4

    .line 25
    iget-object v4, p0, LYi/p$b;->d:LYi/p;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {v4}, LYi/p;->l(LYi/p;)LYi/p$c;

    move-result-object v6

    .line 27
    :cond_4
    sget-object v4, LYi/p;->W:LYi/p$a;

    invoke-virtual {p1, v4, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v4

    check-cast v4, LYi/p;

    iput-object v4, p0, LYi/p$b;->d:LYi/p;

    if-eqz v6, :cond_5

    .line 28
    invoke-virtual {v6, v4}, LYi/p$c;->h(LYi/p;)LYi/p$c;

    .line 29
    invoke-virtual {v6}, LYi/p$c;->g()LYi/p;

    move-result-object v4

    iput-object v4, p0, LYi/p$b;->d:LYi/p;

    .line 30
    :cond_5
    iget v4, p0, LYi/p$b;->b:I

    or-int/2addr v4, v7

    iput v4, p0, LYi/p$b;->b:I

    goto :goto_0

    .line 31
    :cond_6
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v5

    if-eqz v5, :cond_a

    if-eq v5, v2, :cond_9

    if-eq v5, v7, :cond_8

    const/4 v7, 0x3

    if-eq v5, v7, :cond_7

    goto :goto_1

    .line 32
    :cond_7
    sget-object v6, LYi/p$b$c;->STAR:LYi/p$b$c;

    goto :goto_1

    .line 33
    :cond_8
    sget-object v6, LYi/p$b$c;->INV:LYi/p$b$c;

    goto :goto_1

    .line 34
    :cond_9
    sget-object v6, LYi/p$b$c;->OUT:LYi/p$b$c;

    goto :goto_1

    .line 35
    :cond_a
    sget-object v6, LYi/p$b$c;->IN:LYi/p$b$c;

    :goto_1
    if-nez v6, :cond_b

    .line 36
    invoke-virtual {v3, v4}, Lej/e;->v(I)V

    .line 37
    invoke-virtual {v3, v5}, Lej/e;->v(I)V

    goto :goto_0

    .line 38
    :cond_b
    iget v4, p0, LYi/p$b;->b:I

    or-int/2addr v4, v2

    iput v4, p0, LYi/p$b;->b:I

    .line 39
    iput-object v6, p0, LYi/p$b;->c:LYi/p$b$c;
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 40
    :goto_2
    :try_start_1
    new-instance p2, Lej/j;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 42
    iput-object p0, p2, Lej/j;->a:Lej/p;

    .line 43
    throw p2

    .line 44
    :goto_3
    iput-object p0, p1, Lej/j;->a:Lej/p;

    .line 45
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    :goto_4
    :try_start_2
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    :catch_2
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/p$b;->a:Lej/c;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/p$b;->a:Lej/c;

    .line 48
    throw p1

    .line 49
    :goto_5
    throw p1

    .line 50
    :cond_c
    :try_start_3
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 51
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/p$b;->a:Lej/c;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/p$b;->a:Lej/c;

    .line 52
    throw p1

    .line 53
    :catch_3
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/p$b;->a:Lej/c;

    return-void
.end method


# virtual methods
.method public final a(Lej/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LYi/p$b;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, LYi/p$b;->b:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LYi/p$b;->c:LYi/p$b$c;

    .line 11
    .line 12
    invoke-virtual {v0}, LYi/p$b$c;->getNumber()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v1, v0}, Lej/e;->l(II)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v0, p0, LYi/p$b;->b:I

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    and-int/2addr v0, v1

    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LYi/p$b;->d:LYi/p;

    .line 26
    .line 27
    invoke-virtual {p1, v1, v0}, Lej/e;->o(ILej/p;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget v0, p0, LYi/p$b;->b:I

    .line 31
    .line 32
    const/4 v1, 0x4

    .line 33
    and-int/2addr v0, v1

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    iget v1, p0, LYi/p$b;->e:I

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Lej/e;->m(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object p0, p0, LYi/p$b;->a:Lej/c;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Lej/e;->r(Lej/c;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final getSerializedSize()I
    .locals 3

    .line 1
    iget v0, p0, LYi/p$b;->g:I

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
    iget v0, p0, LYi/p$b;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LYi/p$b;->c:LYi/p$b$c;

    .line 14
    .line 15
    invoke-virtual {v0}, LYi/p$b$c;->getNumber()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v1, v0}, Lej/e;->a(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget v1, p0, LYi/p$b;->b:I

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    and-int/2addr v1, v2

    .line 29
    if-ne v1, v2, :cond_2

    .line 30
    .line 31
    iget-object v1, p0, LYi/p$b;->d:LYi/p;

    .line 32
    .line 33
    invoke-static {v2, v1}, Lej/e;->d(ILej/p;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/2addr v0, v1

    .line 38
    :cond_2
    iget v1, p0, LYi/p$b;->b:I

    .line 39
    .line 40
    const/4 v2, 0x4

    .line 41
    and-int/2addr v1, v2

    .line 42
    if-ne v1, v2, :cond_3

    .line 43
    .line 44
    const/4 v1, 0x3

    .line 45
    iget v2, p0, LYi/p$b;->e:I

    .line 46
    .line 47
    invoke-static {v1, v2}, Lej/e;->b(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget-object v1, p0, LYi/p$b;->a:Lej/c;

    .line 53
    .line 54
    invoke-virtual {v1}, Lej/c;->size()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/2addr v1, v0

    .line 59
    iput v1, p0, LYi/p$b;->g:I

    .line 60
    .line 61
    return v1
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, LYi/p$b;->f:B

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
    iget v0, p0, LYi/p$b;->b:I

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    and-int/2addr v0, v3

    .line 15
    if-ne v0, v3, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LYi/p$b;->d:LYi/p;

    .line 18
    .line 19
    invoke-virtual {v0}, LYi/p;->isInitialized()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iput-byte v2, p0, LYi/p$b;->f:B

    .line 26
    .line 27
    return v2

    .line 28
    :cond_2
    iput-byte v1, p0, LYi/p$b;->f:B

    .line 29
    .line 30
    return v1
.end method

.method public final newBuilderForType()Lej/p$a;
    .locals 0

    .line 1
    new-instance p0, LYi/p$b$b;

    .line 2
    .line 3
    invoke-direct {p0}, LYi/p$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toBuilder()Lej/p$a;
    .locals 1

    .line 1
    new-instance v0, LYi/p$b$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/p$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LYi/p$b$b;->g(LYi/p$b;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
