.class public Ll8/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/d;


# instance fields
.field public a:LD8/c$a;

.field public b:LD8/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll8/d;->a:LD8/c$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LD8/c;->a(Ld8/d;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll8/d;->b:LD8/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public c(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LD8/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LD8/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Ll8/d;->a:LD8/c$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LD8/c;->c(Ld8/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public e(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll8/d;->a:LD8/c$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LD8/c;->e(Ld8/d;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    new-instance p1, LD8/a;

    .line 18
    .line 19
    invoke-direct {p1}, LD8/a;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Ll8/d;->b:LD8/a;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, Ll8/d;->b:LD8/a;

    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ll8/d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Ll8/d;

    .line 12
    .line 13
    invoke-virtual {p0}, Ll8/d;->g()LD8/c$a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Ll8/d;->g()LD8/c$a;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Ll8/d;->h()LD8/a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p1}, Ll8/d;->h()LD8/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    :goto_0
    return v0
.end method

.method public g()LD8/c$a;
    .locals 1

    .line 1
    iget-object v0, p0, Ll8/d;->a:LD8/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LD8/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ll8/d;->b:LD8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Ll8/d;->g()LD8/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ll8/d;->h()LD8/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x2

    .line 10
    new-array v2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    aput-object v0, v2, v3

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aput-object v1, v2, v0

    .line 17
    .line 18
    invoke-static {v2}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public i(LD8/c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll8/d;->a:LD8/c$a;

    .line 2
    .line 3
    return-void
.end method

.method public j(LD8/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll8/d;->b:LD8/a;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ll8/d;->g()LD8/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ll8/d;->h()LD8/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x2

    .line 10
    new-array v2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    aput-object v0, v2, v3

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aput-object v1, v2, v0

    .line 17
    .line 18
    const-string v0, "LSAPR_POLICY_PRIMARY_DOM_INFO{Name:%s, Sid:%s}"

    .line 19
    .line 20
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method
