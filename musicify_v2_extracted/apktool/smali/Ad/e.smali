.class public final LAd/e;
.super LAd/d;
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
            ")",
            "Lod/g;"
        }
    .end annotation

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v7, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v8, p0, Lod/g;->f:Z

    .line 6
    .line 7
    iget-object v5, p0, LAd/d;->l:Lod/g;

    .line 8
    .line 9
    iget-object v6, p0, Lod/g;->d:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    move-object v3, p3

    .line 14
    move-object v4, p4

    .line 15
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final B1(Lod/g;)Lod/g;
    .locals 10

    .line 1
    iget-object v0, p0, LAd/d;->l:Lod/g;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/e;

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
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 19
    .line 20
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 21
    .line 22
    move-object v6, p1

    .line 23
    invoke-direct/range {v1 .. v9}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public final C1(Lvd/d;)Lod/g;
    .locals 9

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v1, p0, LAd/d;->l:Lod/g;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lod/g;->F1(Ljava/lang/Object;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 10
    .line 11
    iget-object v6, p0, Lod/g;->d:Ljava/lang/Object;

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
    iget-object v7, p0, Lod/g;->e:Ljava/lang/Object;

    .line 20
    .line 21
    iget-boolean v8, p0, Lod/g;->f:Z

    .line 22
    .line 23
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final bridge synthetic E1()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/e;->N1()LAd/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final F1(Ljava/lang/Object;)Lod/g;
    .locals 9

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v6, p0, Lod/g;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v8, p0, Lod/g;->f:Z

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
    iget-object v5, p0, LAd/d;->l:Lod/g;

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final G1(Ljava/lang/Object;)Lod/g;
    .locals 9

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v7, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v8, p0, Lod/g;->f:Z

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
    iget-object v5, p0, LAd/d;->l:Lod/g;

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final J1(Lvd/d;)LAd/d;
    .locals 9

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v1, p0, LAd/d;->l:Lod/g;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lod/g;->F1(Ljava/lang/Object;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    iget-object v4, p0, LAd/l;->h:[Lod/g;

    .line 10
    .line 11
    iget-object v6, p0, Lod/g;->d:Ljava/lang/Object;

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
    iget-object v7, p0, Lod/g;->e:Ljava/lang/Object;

    .line 20
    .line 21
    iget-boolean v8, p0, Lod/g;->f:Z

    .line 22
    .line 23
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final bridge synthetic K1()LAd/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/e;->N1()LAd/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final L1(Ljava/lang/Object;)LAd/d;
    .locals 9

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v6, p0, Lod/g;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v8, p0, Lod/g;->f:Z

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
    iget-object v5, p0, LAd/d;->l:Lod/g;

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final M1(Ljava/lang/Object;)LAd/d;
    .locals 9

    .line 1
    new-instance v0, LAd/e;

    .line 2
    .line 3
    iget-object v7, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-boolean v8, p0, Lod/g;->f:Z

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
    iget-object v5, p0, LAd/d;->l:Lod/g;

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-direct/range {v0 .. v8}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final N1()LAd/e;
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
    new-instance v1, LAd/e;

    .line 7
    .line 8
    iget-object v0, p0, LAd/d;->l:Lod/g;

    .line 9
    .line 10
    invoke-virtual {v0}, Lod/g;->E1()Lod/g;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v9, 0x1

    .line 17
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 18
    .line 19
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 20
    .line 21
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 22
    .line 23
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 24
    .line 25
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-direct/range {v1 .. v9}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[collection type; class "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 9
    .line 10
    const-string v2, ", contains "

    .line 11
    .line 12
    invoke-static {v1, v0, v2}, LJ3/I;->b(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LAd/d;->l:Lod/g;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p0, "]"

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
