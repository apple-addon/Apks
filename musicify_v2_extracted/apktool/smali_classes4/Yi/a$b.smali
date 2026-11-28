.class public final LYi/a$b;
.super Lej/h;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYi/a$b$b;,
        LYi/a$b$c;
    }
.end annotation


# static fields
.field public static final g:LYi/a$b;

.field public static final h:LYi/a$b$a;


# instance fields
.field public final a:Lej/c;

.field public b:I

.field public c:I

.field public d:LYi/a$b$c;

.field public e:B

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LYi/a$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LYi/a$b;->h:LYi/a$b$a;

    .line 7
    .line 8
    new-instance v0, LYi/a$b;

    .line 9
    .line 10
    invoke-direct {v0}, LYi/a$b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LYi/a$b;->g:LYi/a$b;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, v0, LYi/a$b;->c:I

    .line 17
    .line 18
    sget-object v1, LYi/a$b$c;->M:LYi/a$b$c;

    .line 19
    .line 20
    iput-object v1, v0, LYi/a$b;->d:LYi/a$b$c;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LYi/a$b;->e:B

    .line 8
    iput v0, p0, LYi/a$b;->f:I

    .line 9
    sget-object v0, Lej/c;->a:Lej/o;

    iput-object v0, p0, LYi/a$b;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(LYi/a$b$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/a;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LYi/a$b;->e:B

    .line 3
    iput v0, p0, LYi/a$b;->f:I

    .line 4
    iget-object p1, p1, Lej/h$b;->a:Lej/c;

    .line 5
    iput-object p1, p0, LYi/a$b;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(Lej/d;Lej/f;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lej/j;
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LYi/a$b;->e:B

    .line 12
    iput v0, p0, LYi/a$b;->f:I

    const/4 v0, 0x0

    .line 13
    iput v0, p0, LYi/a$b;->c:I

    .line 14
    sget-object v1, LYi/a$b$c;->M:LYi/a$b$c;

    .line 15
    iput-object v1, p0, LYi/a$b;->d:LYi/a$b$c;

    .line 16
    new-instance v1, Lej/c$b;

    invoke-direct {v1}, Lej/c$b;-><init>()V

    const/4 v2, 0x1

    .line 17
    invoke-static {v1, v2}, Lej/e;->j(Ljava/io/OutputStream;I)Lej/e;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 18
    :try_start_0
    invoke-virtual {p1}, Lej/d;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_5

    const/16 v5, 0x12

    if-eq v4, v5, :cond_2

    .line 19
    invoke-virtual {p1, v4, v3}, Lej/d;->q(ILej/e;)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    .line 20
    :cond_2
    iget v4, p0, LYi/a$b;->b:I

    const/4 v5, 0x2

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_3

    .line 21
    iget-object v4, p0, LYi/a$b;->d:LYi/a$b$c;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    new-instance v6, LYi/a$b$c$b;

    invoke-direct {v6}, LYi/a$b$c$b;-><init>()V

    .line 23
    invoke-virtual {v6, v4}, LYi/a$b$c$b;->g(LYi/a$b$c;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    :cond_3
    const/4 v6, 0x0

    .line 24
    :goto_1
    sget-object v4, LYi/a$b$c;->Q:LYi/a$b$c$a;

    invoke-virtual {p1, v4, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v4

    check-cast v4, LYi/a$b$c;

    iput-object v4, p0, LYi/a$b;->d:LYi/a$b$c;

    if-eqz v6, :cond_4

    .line 25
    invoke-virtual {v6, v4}, LYi/a$b$c$b;->g(LYi/a$b$c;)V

    .line 26
    invoke-virtual {v6}, LYi/a$b$c$b;->f()LYi/a$b$c;

    move-result-object v4

    iput-object v4, p0, LYi/a$b;->d:LYi/a$b$c;

    .line 27
    :cond_4
    iget v4, p0, LYi/a$b;->b:I

    or-int/2addr v4, v5

    iput v4, p0, LYi/a$b;->b:I

    goto :goto_0

    .line 28
    :cond_5
    iget v4, p0, LYi/a$b;->b:I

    or-int/2addr v4, v2

    iput v4, p0, LYi/a$b;->b:I

    .line 29
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 30
    iput v4, p0, LYi/a$b;->c:I
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 31
    :goto_2
    :try_start_1
    new-instance p2, Lej/j;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 33
    iput-object p0, p2, Lej/j;->a:Lej/p;

    .line 34
    throw p2

    .line 35
    :goto_3
    iput-object p0, p1, Lej/j;->a:Lej/p;

    .line 36
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    :goto_4
    :try_start_2
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 38
    :catch_2
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/a$b;->a:Lej/c;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/a$b;->a:Lej/c;

    .line 39
    throw p1

    .line 40
    :goto_5
    throw p1

    .line 41
    :cond_6
    :try_start_3
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 42
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/a$b;->a:Lej/c;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/a$b;->a:Lej/c;

    .line 43
    throw p1

    .line 44
    :catch_3
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/a$b;->a:Lej/c;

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
    invoke-virtual {p0}, LYi/a$b;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, LYi/a$b;->b:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, LYi/a$b;->c:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, LYi/a$b;->b:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, LYi/a$b;->d:LYi/a$b$c;

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lej/e;->o(ILej/p;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, LYi/a$b;->a:Lej/c;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lej/e;->r(Lej/c;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final getSerializedSize()I
    .locals 3

    .line 1
    iget v0, p0, LYi/a$b;->f:I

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
    iget v0, p0, LYi/a$b;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, LYi/a$b;->c:I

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
    iget v1, p0, LYi/a$b;->b:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, LYi/a$b;->d:LYi/a$b$c;

    .line 28
    .line 29
    invoke-static {v2, v1}, Lej/e;->d(ILej/p;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget-object v1, p0, LYi/a$b;->a:Lej/c;

    .line 35
    .line 36
    invoke-virtual {v1}, Lej/c;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/2addr v1, v0

    .line 41
    iput v1, p0, LYi/a$b;->f:I

    .line 42
    .line 43
    return v1
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, LYi/a$b;->e:B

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
    iget v0, p0, LYi/a$b;->b:I

    .line 12
    .line 13
    and-int/lit8 v3, v0, 0x1

    .line 14
    .line 15
    if-ne v3, v1, :cond_4

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    and-int/2addr v0, v3

    .line 19
    if-ne v0, v3, :cond_3

    .line 20
    .line 21
    iget-object v0, p0, LYi/a$b;->d:LYi/a$b$c;

    .line 22
    .line 23
    invoke-virtual {v0}, LYi/a$b$c;->isInitialized()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    iput-byte v2, p0, LYi/a$b;->e:B

    .line 30
    .line 31
    return v2

    .line 32
    :cond_2
    iput-byte v1, p0, LYi/a$b;->e:B

    .line 33
    .line 34
    return v1

    .line 35
    :cond_3
    iput-byte v2, p0, LYi/a$b;->e:B

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iput-byte v2, p0, LYi/a$b;->e:B

    .line 39
    .line 40
    return v2
.end method

.method public final newBuilderForType()Lej/p$a;
    .locals 0

    .line 1
    new-instance p0, LYi/a$b$b;

    .line 2
    .line 3
    invoke-direct {p0}, LYi/a$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toBuilder()Lej/p$a;
    .locals 1

    .line 1
    new-instance v0, LYi/a$b$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/a$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LYi/a$b$b;->g(LYi/a$b;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
