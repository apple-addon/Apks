.class public LLb/y;
.super LLb/z;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x274d6ad21b349344L


# instance fields
.field public g:[B

.field public h:[B

.field public i:Z

.field public j:Ldb/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 15
    invoke-direct {p0}, LLb/z;-><init>()V

    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, LLb/y;->i:Z

    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 1

    .line 17
    const-string v0, ""

    invoke-direct {p0, p1, v0, v0, v0}, LLb/y;-><init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;Ljava/lang/String;)V
    .locals 3

    .line 18
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->j0()Ljava/lang/String;

    move-result-object v0

    .line 19
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v1

    invoke-interface {v1}, Ldb/i;->l0()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v1

    invoke-interface {v1}, Ldb/i;->l0()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, "GUEST"

    .line 20
    :goto_0
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v2

    invoke-interface {v2}, Ldb/i;->O()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v2

    invoke-interface {v2}, Ldb/i;->O()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_1
    const-string v2, ""

    .line 21
    :goto_1
    invoke-direct {p0, p2, v0, v1, v2}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 22
    iput-boolean p2, p0, LLb/y;->i:Z

    .line 23
    iput-object p1, p0, LLb/y;->j:Ldb/d;

    return-void
.end method

.method public constructor <init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p2

    invoke-interface {p2}, Ldb/i;->j0()Ljava/lang/String;

    move-result-object p2

    :goto_0
    if-eqz p3, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p3

    invoke-interface {p3}, Ldb/i;->l0()Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_2

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p3

    invoke-interface {p3}, Ldb/i;->l0()Ljava/lang/String;

    move-result-object p3

    goto :goto_1

    :cond_2
    const-string p3, "GUEST"

    :goto_1
    if-eqz p4, :cond_3

    goto :goto_2

    .line 4
    :cond_3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p4

    invoke-interface {p4}, Ldb/i;->O()Ljava/lang/String;

    move-result-object p4

    if-eqz p4, :cond_4

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p4

    invoke-interface {p4}, Ldb/i;->O()Ljava/lang/String;

    move-result-object p4

    goto :goto_2

    :cond_4
    const-string p4, ""

    :goto_2
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p2, p3, p4, v0}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V

    const/4 p2, 0x0

    .line 6
    iput-boolean p2, p0, LLb/y;->i:Z

    .line 7
    iput-object p1, p0, LLb/y;->j:Ldb/d;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;[B[B[B)V
    .locals 0

    .line 8
    const/4 p3, 0x0

    .line 9
    invoke-direct {p0, p1, p2, p3}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p3, 0x0

    .line 10
    iput-boolean p3, p0, LLb/y;->i:Z

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    if-eqz p4, :cond_0

    if-eqz p5, :cond_0

    .line 11
    iput-object p4, p0, LLb/y;->g:[B

    .line 12
    iput-object p5, p0, LLb/y;->h:[B

    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, LLb/y;->i:Z

    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "External credentials cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static w(LLb/y;LLb/y;)V
    .locals 3

    .line 1
    iget-object v0, p1, LLb/y;->j:Ldb/d;

    .line 2
    .line 3
    iput-object v0, p0, LLb/y;->j:Ldb/d;

    .line 4
    .line 5
    iget-boolean v0, p1, LLb/y;->i:Z

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LLb/y;->i:Z

    .line 11
    .line 12
    iget-object v0, p1, LLb/y;->g:[B

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    array-length v2, v0

    .line 18
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    iput-object v0, p0, LLb/y;->g:[B

    .line 25
    .line 26
    iget-object p1, p1, LLb/y;->h:[B

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    array-length v0, p1

    .line 31
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :cond_1
    iput-object v1, p0, LLb/y;->h:[B

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {p0, p1}, LLb/z;->f(LLb/z;LLb/z;)V

    .line 39
    .line 40
    .line 41
    :goto_1
    return-void
.end method


# virtual methods
.method public bridge synthetic clone()LLb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/y;->v()LLb/y;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, LLb/y;->v()LLb/y;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic e()LLb/z;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/y;->v()LLb/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    invoke-super {p0, p1}, LLb/z;->equals(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    instance-of v0, p1, LLb/y;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LLb/y;->u()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    xor-int/2addr p1, v2

    .line 18
    return p1

    .line 19
    :cond_0
    check-cast p1, LLb/y;

    .line 20
    .line 21
    invoke-virtual {p0}, LLb/y;->u()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, LLb/y;->u()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, LLb/y;->g:[B

    .line 34
    .line 35
    iget-object v3, p1, LLb/y;->g:[B

    .line 36
    .line 37
    invoke-static {v0, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, LLb/y;->h:[B

    .line 44
    .line 45
    iget-object p1, p1, LLb/y;->h:[B

    .line 46
    .line 47
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    :cond_1
    return v1

    .line 55
    :cond_2
    return v2

    .line 56
    :cond_3
    return v1
.end method

.method public g(Ldb/d;[B)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/y;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LLb/y;->g:[B

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, LLb/z;->g(Ldb/d;[B)[B

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public l(Ldb/d;[B)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/y;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LLb/y;->h:[B

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, LLb/z;->l(Ldb/d;[B)[B

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public m(Ldb/d;[B[BI)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/y;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1, p2, p3, p4}, LLb/z;->m(Ldb/d;[B[BI)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public n(Ldb/d;[B)[B
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/y;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-super {p0, p1, p2}, LLb/z;->n(Ldb/d;[B)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/y;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public v()LLb/y;
    .locals 1

    .line 1
    new-instance v0, LLb/y;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, LLb/y;->w(LLb/y;LLb/y;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public x()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/y;->j:Ldb/d;

    .line 2
    .line 3
    return-object v0
.end method
