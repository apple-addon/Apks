.class public LAd/f;
.super LAd/l;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final l:Lod/g;

.field public final x:Lod/g;


# direct methods
.method public constructor <init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LAd/m;",
            "Lod/g;",
            "[",
            "Lod/g;",
            "Lod/g;",
            "Lod/g;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 1
    move-object/from16 v9, p5

    .line 2
    .line 3
    move-object/from16 v10, p6

    .line 4
    .line 5
    iget v0, v9, Lod/g;->c:I

    .line 6
    .line 7
    iget v1, v10, Lod/g;->c:I

    .line 8
    .line 9
    xor-int v5, v0, v1

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move-object v3, p3

    .line 15
    move-object v4, p4

    .line 16
    move-object/from16 v6, p7

    .line 17
    .line 18
    move-object/from16 v7, p8

    .line 19
    .line 20
    move/from16 v8, p9

    .line 21
    .line 22
    invoke-direct/range {v0 .. v8}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    iput-object v9, p0, LAd/f;->l:Lod/g;

    .line 26
    .line 27
    iput-object v10, p0, LAd/f;->x:Lod/g;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public A1(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)Lod/g;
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
    new-instance v0, LAd/f;

    .line 2
    .line 3
    iget-object v6, p0, LAd/f;->x:Lod/g;

    .line 4
    .line 5
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v5, p0, LAd/f;->l:Lod/g;

    .line 8
    .line 9
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 10
    .line 11
    iget-boolean v9, p0, Lod/g;->f:Z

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

.method public B1(Lod/g;)Lod/g;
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
    new-instance v1, LAd/f;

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
    iget-object v6, p0, LAd/f;->l:Lod/g;

    .line 21
    .line 22
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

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

.method public bridge synthetic C1(Lvd/d;)Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LAd/f;->J1(Lvd/d;)LAd/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final D1(Lod/g;)Lod/g;
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lod/g;->D1(Lod/g;)Lod/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lod/g;->o1()Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v0, LAd/f;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Lod/g;->D1(Lod/g;)Lod/g;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    check-cast v0, LAd/f;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, LAd/f;->K1(Lod/g;)LAd/f;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_0
    invoke-virtual {p1}, Lod/g;->l1()Lod/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lod/g;->D1(Lod/g;)Lod/g;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eq p1, p0, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Lod/g;->B1(Lod/g;)Lod/g;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    return-object v0
.end method

.method public bridge synthetic E1()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/f;->L1()LAd/f;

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
    invoke-virtual {p0, p1}, LAd/f;->M1(Ljava/lang/Object;)LAd/f;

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
    invoke-virtual {p0, p1}, LAd/f;->N1(Ljava/lang/Object;)LAd/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final I1()Ljava/lang/String;
    .locals 3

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
    iget-object v1, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/16 v2, 0x3c

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lde/f;->f1()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const/16 v1, 0x2c

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 37
    .line 38
    invoke-virtual {p0}, Lde/f;->f1()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const/16 p0, 0x3e

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method public J1(Lvd/d;)LAd/f;
    .locals 10

    .line 1
    new-instance v0, LAd/f;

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

.method public K1(Lod/g;)LAd/f;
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
    new-instance v1, LAd/f;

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

.method public L1()LAd/f;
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
    new-instance v1, LAd/f;

    .line 7
    .line 8
    iget-object v0, p0, LAd/f;->x:Lod/g;

    .line 9
    .line 10
    invoke-virtual {v0}, Lod/g;->E1()Lod/g;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    iget-object v6, p0, LAd/f;->l:Lod/g;

    .line 15
    .line 16
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 19
    .line 20
    iget-object v3, p0, LAd/l;->j:LAd/m;

    .line 21
    .line 22
    iget-object v4, p0, LAd/l;->g:Lod/g;

    .line 23
    .line 24
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 25
    .line 26
    iget-object v9, p0, Lod/g;->e:Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v10, 0x1

    .line 29
    invoke-direct/range {v1 .. v10}, LAd/f;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public M1(Ljava/lang/Object;)LAd/f;
    .locals 10

    .line 1
    new-instance v0, LAd/f;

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

.method public N1(Ljava/lang/Object;)LAd/f;
    .locals 10

    .line 1
    new-instance v0, LAd/f;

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

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eq v2, v3, :cond_2

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    check-cast p1, LAd/f;

    .line 21
    .line 22
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 23
    .line 24
    iget-object v3, p1, Lod/g;->b:Ljava/lang/Class;

    .line 25
    .line 26
    if-ne v2, v3, :cond_3

    .line 27
    .line 28
    iget-object v2, p0, LAd/f;->l:Lod/g;

    .line 29
    .line 30
    iget-object v3, p1, LAd/f;->l:Lod/g;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 39
    .line 40
    iget-object p1, p1, LAd/f;->x:Lod/g;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    return v0

    .line 49
    :cond_3
    return v1
.end method

.method public final l1()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-static {v0, p1}, LAd/l;->H1(Ljava/lang/Class;Ljava/lang/StringBuilder;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x3c

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LAd/f;->l:Lod/g;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lod/g;->m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lod/g;->m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, ">;"

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method public final o1()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, LAd/f;->l:Lod/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LAd/f;->l:Lod/g;

    .line 8
    .line 9
    iget-object p0, p0, LAd/f;->x:Lod/g;

    .line 10
    .line 11
    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "[map-like type; class %s, %s -> %s]"

    .line 16
    .line 17
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final u1()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lod/g;->u1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LAd/f;->x:Lod/g;

    .line 8
    .line 9
    invoke-virtual {v0}, Lod/g;->u1()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, LAd/f;->l:Lod/g;

    .line 16
    .line 17
    invoke-virtual {p0}, Lod/g;->u1()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final x1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final z1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
