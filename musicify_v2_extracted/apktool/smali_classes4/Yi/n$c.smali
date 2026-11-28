.class public final LYi/n$c;
.super Lej/h;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYi/n$c$b;,
        LYi/n$c$c;
    }
.end annotation


# static fields
.field public static final h:LYi/n$c;

.field public static final j:LYi/n$c$a;


# instance fields
.field public final a:Lej/c;

.field public b:I

.field public c:I

.field public d:I

.field public e:LYi/n$c$c;

.field public f:B

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LYi/n$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LYi/n$c;->j:LYi/n$c$a;

    .line 7
    .line 8
    new-instance v0, LYi/n$c;

    .line 9
    .line 10
    invoke-direct {v0}, LYi/n$c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LYi/n$c;->h:LYi/n$c;

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    iput v1, v0, LYi/n$c;->c:I

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput v1, v0, LYi/n$c;->d:I

    .line 20
    .line 21
    sget-object v1, LYi/n$c$c;->PACKAGE:LYi/n$c$c;

    .line 22
    .line 23
    iput-object v1, v0, LYi/n$c;->e:LYi/n$c$c;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LYi/n$c;->f:B

    .line 8
    iput v0, p0, LYi/n$c;->g:I

    .line 9
    sget-object v0, Lej/c;->a:Lej/o;

    iput-object v0, p0, LYi/n$c;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(LYi/n$c$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/a;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LYi/n$c;->f:B

    .line 3
    iput v0, p0, LYi/n$c;->g:I

    .line 4
    iget-object p1, p1, Lej/h$b;->a:Lej/c;

    .line 5
    iput-object p1, p0, LYi/n$c;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(Lej/d;)V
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
    iput-byte v0, p0, LYi/n$c;->f:B

    .line 12
    iput v0, p0, LYi/n$c;->g:I

    .line 13
    iput v0, p0, LYi/n$c;->c:I

    const/4 v0, 0x0

    .line 14
    iput v0, p0, LYi/n$c;->d:I

    .line 15
    sget-object v1, LYi/n$c$c;->PACKAGE:LYi/n$c$c;

    iput-object v1, p0, LYi/n$c;->e:LYi/n$c$c;

    .line 16
    new-instance v1, Lej/c$b;

    invoke-direct {v1}, Lej/c$b;-><init>()V

    const/4 v2, 0x1

    .line 17
    invoke-static {v1, v2}, Lej/e;->j(Ljava/io/OutputStream;I)Lej/e;

    move-result-object v3

    :cond_0
    :goto_0
    if-nez v0, :cond_9

    .line 18
    :try_start_0
    invoke-virtual {p1}, Lej/d;->n()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_8

    const/16 v5, 0x10

    const/4 v6, 0x2

    if-eq v4, v5, :cond_7

    const/16 v5, 0x18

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
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v5

    if-eqz v5, :cond_5

    if-eq v5, v2, :cond_4

    if-eq v5, v6, :cond_3

    const/4 v6, 0x0

    goto :goto_1

    .line 21
    :cond_3
    sget-object v6, LYi/n$c$c;->LOCAL:LYi/n$c$c;

    goto :goto_1

    .line 22
    :cond_4
    sget-object v6, LYi/n$c$c;->PACKAGE:LYi/n$c$c;

    goto :goto_1

    .line 23
    :cond_5
    sget-object v6, LYi/n$c$c;->CLASS:LYi/n$c$c;

    :goto_1
    if-nez v6, :cond_6

    .line 24
    invoke-virtual {v3, v4}, Lej/e;->v(I)V

    .line 25
    invoke-virtual {v3, v5}, Lej/e;->v(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 26
    :cond_6
    iget v4, p0, LYi/n$c;->b:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, LYi/n$c;->b:I

    .line 27
    iput-object v6, p0, LYi/n$c;->e:LYi/n$c$c;

    goto :goto_0

    .line 28
    :cond_7
    iget v4, p0, LYi/n$c;->b:I

    or-int/2addr v4, v6

    iput v4, p0, LYi/n$c;->b:I

    .line 29
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 30
    iput v4, p0, LYi/n$c;->d:I

    goto :goto_0

    .line 31
    :cond_8
    iget v4, p0, LYi/n$c;->b:I

    or-int/2addr v4, v2

    iput v4, p0, LYi/n$c;->b:I

    .line 32
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v4

    .line 33
    iput v4, p0, LYi/n$c;->c:I
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 34
    :goto_2
    :try_start_1
    new-instance v0, Lej/j;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 36
    iput-object p0, v0, Lej/j;->a:Lej/p;

    .line 37
    throw v0

    .line 38
    :goto_3
    iput-object p0, p1, Lej/j;->a:Lej/p;

    .line 39
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    :goto_4
    :try_start_2
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 41
    :catch_2
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object v0

    iput-object v0, p0, LYi/n$c;->a:Lej/c;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object v0

    iput-object v0, p0, LYi/n$c;->a:Lej/c;

    .line 42
    throw p1

    .line 43
    :goto_5
    throw p1

    .line 44
    :cond_9
    :try_start_3
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 45
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/n$c;->a:Lej/c;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object v0

    iput-object v0, p0, LYi/n$c;->a:Lej/c;

    .line 46
    throw p1

    .line 47
    :catch_3
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/n$c;->a:Lej/c;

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
    invoke-virtual {p0}, LYi/n$c;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, LYi/n$c;->b:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, LYi/n$c;->c:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, LYi/n$c;->b:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, LYi/n$c;->d:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, LYi/n$c;->b:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, LYi/n$c;->e:LYi/n$c$c;

    .line 33
    .line 34
    invoke-virtual {v0}, LYi/n$c$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x3

    .line 39
    invoke-virtual {p1, v1, v0}, Lej/e;->l(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object p0, p0, LYi/n$c;->a:Lej/c;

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
    iget v0, p0, LYi/n$c;->g:I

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
    iget v0, p0, LYi/n$c;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, LYi/n$c;->c:I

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
    iget v1, p0, LYi/n$c;->b:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, LYi/n$c;->d:I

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
    iget v1, p0, LYi/n$c;->b:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, LYi/n$c;->e:LYi/n$c$c;

    .line 41
    .line 42
    invoke-virtual {v1}, LYi/n$c$c;->getNumber()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x3

    .line 47
    invoke-static {v2, v1}, Lej/e;->a(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget-object v1, p0, LYi/n$c;->a:Lej/c;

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
    iput v1, p0, LYi/n$c;->g:I

    .line 60
    .line 61
    return v1
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, LYi/n$c;->f:B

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
    iget v0, p0, LYi/n$c;->b:I

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    and-int/2addr v0, v3

    .line 15
    if-ne v0, v3, :cond_2

    .line 16
    .line 17
    iput-byte v1, p0, LYi/n$c;->f:B

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    iput-byte v2, p0, LYi/n$c;->f:B

    .line 21
    .line 22
    return v2
.end method

.method public final newBuilderForType()Lej/p$a;
    .locals 0

    .line 1
    new-instance p0, LYi/n$c$b;

    .line 2
    .line 3
    invoke-direct {p0}, LYi/n$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toBuilder()Lej/p$a;
    .locals 1

    .line 1
    new-instance v0, LYi/n$c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/n$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LYi/n$c$b;->g(LYi/n$c;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
