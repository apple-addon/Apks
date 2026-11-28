.class public abstract Lkd/b;
.super Lid/a;
.source "MusicApp"


# static fields
.field public static final l:[I


# instance fields
.field public final f:Li2/a;

.field public final g:[I

.field public h:I

.field public j:Ljd/e;

.field public k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ljd/a;->d:[I

    .line 2
    .line 3
    sput-object v0, Lkd/b;->l:[I

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Li2/a;ILod/p;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lid/a;->b:I

    .line 5
    .line 6
    sget-object p3, Lcom/fasterxml/jackson/core/f$b;->STRICT_DUPLICATE_DETECTION:Lcom/fasterxml/jackson/core/f$b;

    .line 7
    .line 8
    invoke-virtual {p3, p2}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    new-instance p3, Lkd/a;

    .line 16
    .line 17
    invoke-direct {p3, p0}, Lkd/a;-><init>(Lkd/b;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p3, v0

    .line 22
    :goto_0
    new-instance v1, Lkd/c;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, v2, v0, p3}, Lkd/c;-><init>(ILkd/c;Lkd/a;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lid/a;->d:Lkd/c;

    .line 29
    .line 30
    sget-object p3, Lcom/fasterxml/jackson/core/f$b;->WRITE_NUMBERS_AS_STRINGS:Lcom/fasterxml/jackson/core/f$b;

    .line 31
    .line 32
    invoke-virtual {p3, p2}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    iput-boolean p3, p0, Lid/a;->c:Z

    .line 37
    .line 38
    sget-object p3, Lkd/b;->l:[I

    .line 39
    .line 40
    iput-object p3, p0, Lkd/b;->g:[I

    .line 41
    .line 42
    sget-object p3, Lnd/e;->h:Ljd/e;

    .line 43
    .line 44
    iput-object p3, p0, Lkd/b;->j:Ljd/e;

    .line 45
    .line 46
    iput-object p1, p0, Lkd/b;->f:Li2/a;

    .line 47
    .line 48
    sget-object p1, Lcom/fasterxml/jackson/core/f$b;->ESCAPE_NON_ASCII:Lcom/fasterxml/jackson/core/f$b;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    const/16 p1, 0x7f

    .line 57
    .line 58
    iput p1, p0, Lkd/b;->h:I

    .line 59
    .line 60
    :cond_1
    sget-object p1, Lcom/fasterxml/jackson/core/f$b;->QUOTE_FIELD_NAMES:Lcom/fasterxml/jackson/core/f$b;

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    xor-int/lit8 p1, p1, 0x1

    .line 67
    .line 68
    iput-boolean p1, p0, Lkd/b;->k:Z

    .line 69
    .line 70
    return-void
.end method


# virtual methods
.method public final A0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/fasterxml/jackson/core/f;->o0(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final N0(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/j;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Can not "

    .line 8
    .line 9
    const-string v2, ", expecting field name (context: "

    .line 10
    .line 11
    const-string v3, ")"

    .line 12
    .line 13
    invoke-static {v1, p1, v2, v0, v3}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final O0(ILjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    if-eq p1, v1, :cond_3

    .line 6
    .line 7
    if-eq p1, v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x5

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    sget p0, Lnd/j;->a:I

    .line 16
    .line 17
    new-instance p0, Ljava/lang/RuntimeException;

    .line 18
    .line 19
    const-string p1, "Internal error: this code path should never get executed"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_0
    invoke-virtual {p0, p2}, Lkd/b;->N0(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 31
    .line 32
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/m;->b(Lkd/b;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/m;->j(Lkd/b;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 43
    .line 44
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/m;->a(Lkd/b;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    iget-object p1, p0, Lid/a;->d:Lkd/c;

    .line 49
    .line 50
    iget p1, p1, Lcom/fasterxml/jackson/core/j;->a:I

    .line 51
    .line 52
    if-ne p1, v1, :cond_5

    .line 53
    .line 54
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 55
    .line 56
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/m;->g(Lkd/b;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_5
    if-ne p1, v0, :cond_6

    .line 61
    .line 62
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 63
    .line 64
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/m;->c(Lcom/fasterxml/jackson/core/f;)V

    .line 65
    .line 66
    .line 67
    :cond_6
    return-void
.end method

.method public final P0(Lcom/fasterxml/jackson/core/f$b;)Lcom/fasterxml/jackson/core/f;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f$b;->g()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lid/a;->b:I

    .line 6
    .line 7
    not-int v2, v0

    .line 8
    and-int/2addr v1, v2

    .line 9
    iput v1, p0, Lid/a;->b:I

    .line 10
    .line 11
    sget v1, Lid/a;->e:I

    .line 12
    .line 13
    and-int/2addr v0, v1

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->WRITE_NUMBERS_AS_STRINGS:Lcom/fasterxml/jackson/core/f$b;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    iput-boolean v1, p0, Lid/a;->c:Z

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->ESCAPE_NON_ASCII:Lcom/fasterxml/jackson/core/f$b;

    .line 25
    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    .line 28
    iput v1, p0, Lkd/b;->h:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->STRICT_DUPLICATE_DETECTION:Lcom/fasterxml/jackson/core/f$b;

    .line 32
    .line 33
    if-ne p1, v0, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    iput-object v1, v0, Lkd/c;->d:Lkd/a;

    .line 39
    .line 40
    iput-object v0, p0, Lid/a;->d:Lkd/c;

    .line 41
    .line 42
    :cond_2
    :goto_0
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->QUOTE_FIELD_NAMES:Lcom/fasterxml/jackson/core/f$b;

    .line 43
    .line 44
    if-ne p1, v0, :cond_3

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    iput-boolean p1, p0, Lkd/b;->k:Z

    .line 48
    .line 49
    :cond_3
    return-object p0
.end method
