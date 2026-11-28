.class public final LAd/g;
.super LAd/f;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final A1(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)Lod/g;
    .locals 10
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
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 6
    .line 7
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 8
    .line 9
    iget-object v6, p0, LAd/f;->x:Lod/g;

    .line 10
    .line 11
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move-object v4, p4

    .line 17
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final B1(Lod/g;)Lod/g;
    .locals 11

    .line 1
    iget-object v0, p0, LAd/f;->x:Lod/g;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/g;

    .line 7
    .line 8
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 9
    .line 10
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 11
    .line 12
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 13
    .line 14
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 15
    .line 16
    iget-object v6, p0, LAd/f;->l:Lod/g;

    .line 17
    .line 18
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v9, p0, Lod/g;->e:Ljava/lang/Object;

    .line 21
    .line 22
    iget-boolean v10, p0, Lod/g;->f:Z

    .line 23
    .line 24
    move-object v7, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final C1(Lvd/d;)Lod/g;
    .locals 10

    .line 1
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v1, p0, LAd/f;->x:Lod/g;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lod/g;->F1(Ljava/lang/Object;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 10
    .line 11
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 14
    .line 15
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 16
    .line 17
    iget-object v3, p0, LAd/l;->g:Lod/g;

    .line 18
    .line 19
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 20
    .line 21
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 22
    .line 23
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 24
    .line 25
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public final bridge synthetic E1()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/g;->O1()LAd/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final F1(Ljava/lang/Object;)Lod/g;
    .locals 10

    .line 1
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 6
    .line 7
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 8
    .line 9
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->g:Lod/g;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    iget-object v6, p0, LAd/f;->x:Lod/g;

    .line 18
    .line 19
    move-object v8, p1

    .line 20
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final G1(Ljava/lang/Object;)Lod/g;
    .locals 10

    .line 1
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 6
    .line 7
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 8
    .line 9
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->g:Lod/g;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    iget-object v6, p0, LAd/f;->x:Lod/g;

    .line 18
    .line 19
    move-object v7, p1

    .line 20
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final J1(Lvd/d;)LAd/f;
    .locals 10

    .line 1
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v1, p0, LAd/f;->x:Lod/g;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lod/g;->F1(Ljava/lang/Object;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 10
    .line 11
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 14
    .line 15
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 16
    .line 17
    iget-object v3, p0, LAd/l;->g:Lod/g;

    .line 18
    .line 19
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 20
    .line 21
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 22
    .line 23
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 24
    .line 25
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public final K1(Lod/g;)LAd/f;
    .locals 11

    .line 1
    iget-object v0, p0, LAd/f;->l:Lod/g;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/g;

    .line 7
    .line 8
    iget-object v9, p0, Lod/g;->e:Ljava/lang/Object;

    .line 9
    .line 10
    iget-boolean v10, p0, Lod/g;->f:Z

    .line 11
    .line 12
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 13
    .line 14
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 15
    .line 16
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 17
    .line 18
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 19
    .line 20
    iget-object v7, p0, LAd/f;->x:Lod/g;

    .line 21
    .line 22
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v6, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final bridge synthetic L1()LAd/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/g;->O1()LAd/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final M1(Ljava/lang/Object;)LAd/f;
    .locals 10

    .line 1
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 6
    .line 7
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 8
    .line 9
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->g:Lod/g;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    iget-object v6, p0, LAd/f;->x:Lod/g;

    .line 18
    .line 19
    move-object v8, p1

    .line 20
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final N1(Ljava/lang/Object;)LAd/f;
    .locals 10

    .line 1
    new-instance v0, LAd/g;

    .line 2
    .line 3
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 6
    .line 7
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 8
    .line 9
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 10
    .line 11
    iget-object v3, p0, LAd/l;->g:Lod/g;

    .line 12
    .line 13
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 14
    .line 15
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    iget-object v6, p0, LAd/f;->x:Lod/g;

    .line 18
    .line 19
    move-object v7, p1

    .line 20
    invoke-direct/range {v0 .. v9}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final O1()LAd/g;
    .locals 11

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
    new-instance v1, LAd/g;

    .line 7
    .line 8
    iget-object v0, p0, LAd/f;->l:Lod/g;

    .line 9
    .line 10
    invoke-virtual {v0}, Lod/g;->E1()Lod/g;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    iget-object v0, p0, LAd/f;->x:Lod/g;

    .line 15
    .line 16
    invoke-virtual {v0}, Lod/g;->E1()Lod/g;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    iget-object v9, p0, Lod/g;->e:Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v10, 0x1

    .line 23
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 24
    .line 25
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 26
    .line 27
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 28
    .line 29
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 30
    .line 31
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-direct/range {v1 .. v10}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[map type; class "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 9
    .line 10
    const-string v2, ", "

    .line 11
    .line 12
    invoke-static {v1, v0, v2}, LJ3/I;->b(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, " -> "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, "]"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
