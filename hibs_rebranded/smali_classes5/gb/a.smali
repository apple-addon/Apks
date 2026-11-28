.class public Lgb/a;
.super Lgb/g;
.source "SourceFile"


# static fields
.field public static final j:[Ljava/lang/String;


# instance fields
.field public g:Lgb/b;

.field public h:I

.field public i:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "DCERPC_BIND_ERR_PROPOSED_TRANSFER_SYNTAXES_NOT_SUPPORTED"

    .line 2
    .line 3
    const-string v1, "DCERPC_BIND_ERR_LOCAL_LIMIT_EXCEEDED"

    .line 4
    .line 5
    const-string v2, "0"

    .line 6
    .line 7
    const-string v3, "DCERPC_BIND_ERR_ABSTRACT_SYNTAX_NOT_SUPPORTED"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lgb/a;->j:[Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/g;-><init>()V

    return-void
.end method

.method public constructor <init>(Lgb/b;Lgb/f;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lgb/g;-><init>()V

    .line 3
    iput-object p1, p0, Lgb/a;->g:Lgb/b;

    .line 4
    invoke-virtual {p2}, Lgb/f;->s()I

    move-result p1

    iput p1, p0, Lgb/a;->h:I

    .line 5
    invoke-virtual {p2}, Lgb/f;->p()I

    move-result p1

    iput p1, p0, Lgb/a;->i:I

    const/16 p1, 0xb

    .line 6
    iput p1, p0, Lgb/g;->a:I

    const/4 p1, 0x3

    .line 7
    iput p1, p0, Lgb/g;->b:I

    return-void
.end method

.method public static d0(I)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ge p0, v0, :cond_0

    .line 3
    .line 4
    sget-object v0, Lgb/a;->j:[Ljava/lang/String;

    .line 5
    .line 6
    aget-object p0, v0, p0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "0x"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {p0, v0}, LNb/e;->c(II)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :goto_0
    return-object p0
.end method


# virtual methods
.method public C(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    iget v0, p0, Lgb/a;->h:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lgb/a;->i:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p1, v1}, Lib/a;->n(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lib/a;->n(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, Lib/a;->n(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lib/a;->n(I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lgb/a;->g:Lgb/b;

    .line 35
    .line 36
    invoke-virtual {v0}, Lgb/b;->i()Lgb/j;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p1}, Lgb/l$d;->m(Lib/a;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lgb/a;->g:Lgb/b;

    .line 44
    .line 45
    invoke-virtual {v0}, Lgb/b;->c()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lgb/a;->g:Lgb/b;

    .line 53
    .line 54
    invoke-virtual {v0}, Lgb/b;->d()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lgb/c;->Z9:Lgb/j;

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Lgb/l$d;->m(Lib/a;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x2

    .line 67
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public H()Lgb/e;
    .locals 2

    .line 1
    iget v0, p0, Lgb/g;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lgb/e;

    .line 6
    .line 7
    iget v1, p0, Lgb/g;->f:I

    .line 8
    .line 9
    invoke-static {v1}, Lgb/a;->d0(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Lgb/e;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method

.method public s(Lib/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lib/a;->f()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lib/a;->f()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lib/a;->e()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lib/a;->f()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, v0}, Lib/a;->a(I)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lib/a;->g()I

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lib/a;->f()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lgb/g;->f:I

    .line 32
    .line 33
    invoke-virtual {p1}, Lib/a;->f()I

    .line 34
    .line 35
    .line 36
    const/16 v0, 0x14

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lib/a;->a(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
