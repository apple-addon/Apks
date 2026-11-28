.class public Ly3/e;
.super Lcom/fasterxml/jackson/core/o;
.source "SourceFile"


# instance fields
.field public final f:Ly3/e;

.field public g:Ly3/e;

.field public h:Ljava/lang/String;

.field public i:Ly3/d;

.field public j:Z

.field public k:Z


# direct methods
.method public constructor <init>(ILy3/e;Ly3/d;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Ly3/e;->f:Ly3/e;

    .line 7
    .line 8
    iput-object p3, p0, Ly3/e;->i:Ly3/d;

    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    iput p1, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 12
    .line 13
    iput-boolean p4, p0, Ly3/e;->j:Z

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Ly3/e;->k:Z

    .line 17
    .line 18
    return-void
.end method

.method public static y(Ly3/d;)Ly3/e;
    .locals 4

    .line 1
    new-instance v0, Ly3/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v3, v1, p0, v2}, Ly3/e;-><init>(ILy3/e;Ly3/d;Z)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public A()Ly3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/e;->i:Ly3/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B()Ly3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/e;->f:Ly3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public D()Lcom/fasterxml/jackson/core/p;
    .locals 2

    .line 1
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ly3/e;->j:Z

    .line 8
    .line 9
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-boolean v0, p0, Ly3/e;->k:Z

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 24
    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Ly3/e;->k:Z

    .line 29
    .line 30
    sget-object v0, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_2
    const/4 v0, 0x0

    .line 34
    return-object v0
.end method

.method public E(ILy3/d;Z)Ly3/e;
    .locals 0

    .line 1
    iput p1, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Ly3/e;->i:Ly3/d;

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    iput p1, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Ly3/e;->h:Ljava/lang/String;

    .line 10
    .line 11
    iput-boolean p3, p0, Ly3/e;->j:Z

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Ly3/e;->k:Z

    .line 15
    .line 16
    return-object p0
.end method

.method public F(Ljava/lang/String;)Ly3/d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly3/e;->h:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Ly3/e;->k:Z

    .line 5
    .line 6
    iget-object p1, p0, Ly3/e;->i:Ly3/d;

    .line 7
    .line 8
    return-object p1
.end method

.method public G()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ly3/e;->i:Ly3/d;

    .line 3
    .line 4
    iget-object v1, p0, Ly3/e;->f:Ly3/e;

    .line 5
    .line 6
    :goto_0
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v2, p0, Ly3/e;->f:Ly3/e;

    .line 9
    .line 10
    iput-object v0, v2, Ly3/e;->i:Ly3/d;

    .line 11
    .line 12
    iget-object v1, v1, Ly3/e;->f:Ly3/e;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public H(Lcom/fasterxml/jackson/core/i;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly3/e;->i:Ly3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    sget-object v1, Ly3/d;->a:Ly3/d;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p0, Ly3/e;->k:Z

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Ly3/e;->j:Z

    .line 26
    .line 27
    iget v1, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    if-ne v1, v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->W3()V

    .line 33
    .line 34
    .line 35
    iget-boolean v0, p0, Ly3/e;->k:Z

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    if-ne v1, v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->S3()V

    .line 48
    .line 49
    .line 50
    :cond_3
    :goto_0
    return-void
.end method

.method public I(Lcom/fasterxml/jackson/core/i;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly3/e;->i:Ly3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    sget-object v1, Ly3/d;->a:Ly3/d;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Ly3/e;->f:Ly3/e;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ly3/e;->r(Lcom/fasterxml/jackson/core/i;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-boolean v0, p0, Ly3/e;->k:Z

    .line 22
    .line 23
    if-eqz v0, :cond_4

    .line 24
    .line 25
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, Ly3/e;->j:Z

    .line 33
    .line 34
    iget v1, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->W3()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    if-ne v1, v0, :cond_4

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->S3()V

    .line 51
    .line 52
    .line 53
    :cond_4
    :goto_0
    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public bridge synthetic e()Lcom/fasterxml/jackson/core/o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly3/e;->B()Ly3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public p(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final r(Lcom/fasterxml/jackson/core/i;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly3/e;->i:Ly3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    sget-object v1, Ly3/d;->a:Ly3/d;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Ly3/e;->f:Ly3/e;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ly3/e;->r(Lcom/fasterxml/jackson/core/i;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-boolean v0, p0, Ly3/e;->k:Z

    .line 23
    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    iput-boolean v1, p0, Ly3/e;->k:Z

    .line 27
    .line 28
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, Ly3/e;->j:Z

    .line 36
    .line 37
    iget v2, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 38
    .line 39
    const/4 v3, 0x2

    .line 40
    if-ne v2, v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->W3()V

    .line 43
    .line 44
    .line 45
    iget-boolean v0, p0, Ly3/e;->k:Z

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    iput-boolean v1, p0, Ly3/e;->k:Z

    .line 50
    .line 51
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    if-ne v2, v0, :cond_4

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->S3()V

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_0
    return-void
.end method

.method public s(Ljava/lang/StringBuilder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly3/e;->f:Ly3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ly3/e;->s(Ljava/lang/StringBuilder;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_2

    .line 12
    .line 13
    const/16 v0, 0x7b

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Ly3/e;->h:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x22

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Ly3/e;->h:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/16 v0, 0x3f

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    :goto_0
    const/16 v0, 0x7d

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/4 v1, 0x1

    .line 48
    if-ne v0, v1, :cond_3

    .line 49
    .line 50
    const/16 v0, 0x5b

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/o;->a()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const/16 v0, 0x5d

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    const-string v0, "/"

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    :goto_1
    return-void
.end method

.method public t(Ly3/d;)Ly3/d;
    .locals 3

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->a:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return-object p1

    .line 7
    :cond_0
    iget v1, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    add-int/2addr v1, v2

    .line 11
    iput v1, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 12
    .line 13
    if-ne v0, v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Ly3/d;->h(I)Ly3/d;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    invoke-virtual {p1, v1}, Ly3/d;->s(I)Ly3/d;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x40

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ly3/e;->s(Ljava/lang/StringBuilder;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public u(Lcom/fasterxml/jackson/core/i;)Ly3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Ly3/e;->i:Ly3/d;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget-object v0, Ly3/d;->a:Ly3/d;

    .line 13
    .line 14
    if-eq p1, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Ly3/d;->b()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p1, p0, Ly3/e;->f:Ly3/e;

    .line 20
    .line 21
    return-object p1
.end method

.method public v(Lcom/fasterxml/jackson/core/i;)Ly3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Ly3/e;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->i3()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Ly3/e;->i:Ly3/d;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget-object v0, Ly3/d;->a:Ly3/d;

    .line 13
    .line 14
    if-eq p1, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Ly3/d;->c()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p1, p0, Ly3/e;->f:Ly3/e;

    .line 20
    .line 21
    return-object p1
.end method

.method public w(Ly3/d;Z)Ly3/e;
    .locals 2

    .line 1
    iget-object v0, p0, Ly3/e;->g:Ly3/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ly3/e;

    .line 7
    .line 8
    invoke-direct {v0, v1, p0, p1, p2}, Ly3/e;-><init>(ILy3/e;Ly3/d;Z)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ly3/e;->g:Ly3/e;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1, p2}, Ly3/e;->E(ILy3/d;Z)Ly3/e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public x(Ly3/d;Z)Ly3/e;
    .locals 2

    .line 1
    iget-object v0, p0, Ly3/e;->g:Ly3/e;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ly3/e;

    .line 7
    .line 8
    invoke-direct {v0, v1, p0, p1, p2}, Ly3/e;-><init>(ILy3/e;Ly3/d;Z)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ly3/e;->g:Ly3/e;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1, p2}, Ly3/e;->E(ILy3/d;Z)Ly3/e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public z(Ly3/e;)Ly3/e;
    .locals 2

    .line 1
    iget-object v0, p0, Ly3/e;->f:Ly3/e;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    :goto_0
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, v0, Ly3/e;->f:Ly3/e;

    .line 9
    .line 10
    if-ne v1, p1, :cond_1

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_1
    move-object v0, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_2
    const/4 p1, 0x0

    .line 16
    return-object p1
.end method
