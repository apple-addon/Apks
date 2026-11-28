.class public LAd/k;
.super LAd/l;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 2
    sget-object v0, LAd/m;->g:LAd/m;

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1, v1}, LAd/k;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LAd/m;",
            "Lod/g;",
            "[",
            "Lod/g;",
            ")V"
        }
    .end annotation

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v8}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    return-void
.end method

.method public static J1(Ljava/lang/Class;)LAd/k;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LAd/k;"
        }
    .end annotation

    .line 1
    new-instance v0, LAd/k;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x0

    .line 10
    move-object v1, p0

    .line 11
    invoke-direct/range {v0 .. v8}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public A1(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)Lod/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LAd/m;",
            "Lod/g;",
            "[",
            "Lod/g;",
            ")",
            "Lod/g;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public B1(Lod/g;)Lod/g;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string p1, "Simple types have no content types; cannot call withContentType()"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public C1(Lvd/d;)Lod/g;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string p1, "Simple types have no content types; cannot call withContenTypeHandler()"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public bridge synthetic E1()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/k;->K1()LAd/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic F1(Ljava/lang/Object;)Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LAd/k;->L1(Ljava/lang/Object;)LAd/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic G1(Ljava/lang/Object;)Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LAd/k;->M1(Ljava/lang/Object;)LAd/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public I1()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LAd/l;->j:LAd/m;

    .line 16
    .line 17
    iget-object v1, v1, LAd/m;->b:[Lod/g;

    .line 18
    .line 19
    array-length v1, v1

    .line 20
    if-lez v1, :cond_2

    .line 21
    .line 22
    const/16 v2, 0x3c

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v2}, LAd/l;->h1(I)Lod/g;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-lez v2, :cond_0

    .line 35
    .line 36
    const/16 v4, 0x2c

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {v3}, Lde/f;->f1()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/16 p0, 0x3e

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public K1()LAd/k;
    .locals 10

    .line 1
    iget-boolean v0, p0, Lod/g;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/k;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 16
    .line 17
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v9, 0x1

    .line 22
    invoke-direct/range {v1 .. v9}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public L1(Ljava/lang/Object;)LAd/k;
    .locals 10

    .line 1
    iget-object v0, p0, Lod/g;->e:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/k;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 16
    .line 17
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 18
    .line 19
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 20
    .line 21
    move-object v8, p1

    .line 22
    invoke-direct/range {v1 .. v9}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public M1(Ljava/lang/Object;)LAd/k;
    .locals 10

    .line 1
    iget-object v0, p0, Lod/g;->d:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/k;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 16
    .line 17
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 18
    .line 19
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 20
    .line 21
    move-object v7, p1

    .line 22
    invoke-direct/range {v1 .. v9}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v0

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eq v1, v2, :cond_2

    .line 18
    .line 19
    return v0

    .line 20
    :cond_2
    check-cast p1, LAd/k;

    .line 21
    .line 22
    iget-object v1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 23
    .line 24
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 25
    .line 26
    if-eq v1, v2, :cond_3

    .line 27
    .line 28
    return v0

    .line 29
    :cond_3
    iget-object p0, p0, LAd/l;->j:LAd/m;

    .line 30
    .line 31
    iget-object p1, p1, LAd/l;->j:LAd/m;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, LAd/m;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0
.end method

.method public m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 3

    .line 1
    iget-object v0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-static {v0, p1}, LAd/l;->H1(Ljava/lang/Class;Ljava/lang/StringBuilder;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAd/l;->j:LAd/m;

    .line 7
    .line 8
    iget-object v0, v0, LAd/m;->b:[Lod/g;

    .line 9
    .line 10
    array-length v0, v0

    .line 11
    if-lez v0, :cond_1

    .line 12
    .line 13
    const/16 v1, 0x3c

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-ge v1, v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v1}, LAd/l;->h1(I)Lod/g;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, p1}, Lod/g;->m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/16 p0, 0x3e

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :cond_1
    const/16 p0, 0x3b

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x28

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "[simple type, class "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LAd/k;->I1()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/16 p0, 0x5d

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public final x1()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
