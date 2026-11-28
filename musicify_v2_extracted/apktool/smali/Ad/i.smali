.class public final LAd/i;
.super LAd/k;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final l:Lod/g;

.field public final x:LAd/i;


# direct methods
.method public constructor <init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 9

    .line 1
    iget v5, p5, Lod/g;->c:I

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    move-object/from16 v6, p7

    .line 9
    .line 10
    move-object/from16 v7, p8

    .line 11
    .line 12
    move/from16 v8, p9

    .line 13
    .line 14
    invoke-direct/range {v0 .. v8}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 15
    .line 16
    .line 17
    iput-object p5, p0, LAd/i;->l:Lod/g;

    .line 18
    .line 19
    if-nez p6, :cond_0

    .line 20
    .line 21
    move-object p6, p0

    .line 22
    :cond_0
    iput-object p6, p0, LAd/i;->x:LAd/i;

    .line 23
    .line 24
    return-void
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
    new-instance v0, LAd/i;

    .line 2
    .line 3
    iget-object v6, p0, LAd/i;->x:LAd/i;

    .line 4
    .line 5
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v2, p0, LAd/l;->j:LAd/m;

    .line 8
    .line 9
    iget-object v5, p0, LAd/i;->l:Lod/g;

    .line 10
    .line 11
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 12
    .line 13
    iget-boolean v9, p0, Lod/g;->f:Z

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    move-object v3, p3

    .line 17
    move-object v4, p4

    .line 18
    invoke-direct/range {v0 .. v9}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final B1(Lod/g;)Lod/g;
    .locals 11

    .line 1
    iget-object v0, p0, LAd/i;->l:Lod/g;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/i;

    .line 7
    .line 8
    iget-object v7, p0, LAd/i;->x:LAd/i;

    .line 9
    .line 10
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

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
    iget-object v9, p0, Lod/g;->e:Ljava/lang/Object;

    .line 21
    .line 22
    iget-boolean v10, p0, Lod/g;->f:Z

    .line 23
    .line 24
    move-object v6, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final C1(Lvd/d;)Lod/g;
    .locals 12

    .line 1
    iget-object v0, p0, LAd/i;->l:Lod/g;

    .line 2
    .line 3
    iget-object v1, v0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    if-ne p1, v1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v2, LAd/i;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lod/g;->F1(Ljava/lang/Object;)Lod/g;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    iget-object v10, p0, Lod/g;->e:Ljava/lang/Object;

    .line 15
    .line 16
    iget-boolean v11, p0, Lod/g;->f:Z

    .line 17
    .line 18
    iget-object v3, p0, Lod/g;->b:Ljava/lang/Class;

    .line 19
    .line 20
    iget-object v4, p0, LAd/l;->j:LAd/m;

    .line 21
    .line 22
    iget-object v5, p0, LAd/l;->g:Lod/g;

    .line 23
    .line 24
    iget-object v6, p0, LAd/l;->h:[Lod/g;

    .line 25
    .line 26
    iget-object v8, p0, LAd/i;->x:LAd/i;

    .line 27
    .line 28
    iget-object v9, p0, Lod/g;->d:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-direct/range {v2 .. v11}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 31
    .line 32
    .line 33
    return-object v2
.end method

.method public final bridge synthetic E1()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/i;->N1()LAd/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final F1(Ljava/lang/Object;)Lod/g;
    .locals 11

    .line 1
    iget-object v0, p0, Lod/g;->e:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/i;

    .line 7
    .line 8
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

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
    iget-object v6, p0, LAd/i;->l:Lod/g;

    .line 21
    .line 22
    iget-object v7, p0, LAd/i;->x:LAd/i;

    .line 23
    .line 24
    move-object v9, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final G1(Ljava/lang/Object;)Lod/g;
    .locals 11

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
    new-instance v1, LAd/i;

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
    iget-object v6, p0, LAd/i;->l:Lod/g;

    .line 21
    .line 22
    iget-object v7, p0, LAd/i;->x:LAd/i;

    .line 23
    .line 24
    move-object v8, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final I1()Ljava/lang/String;
    .locals 2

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
    const/16 v1, 0x3c

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LAd/i;->l:Lod/g;

    .line 21
    .line 22
    invoke-virtual {p0}, Lde/f;->f1()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 p0, 0x3e

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public final bridge synthetic K1()LAd/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/i;->N1()LAd/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final L1(Ljava/lang/Object;)LAd/k;
    .locals 11

    .line 1
    iget-object v0, p0, Lod/g;->e:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, LAd/i;

    .line 7
    .line 8
    iget-object v8, p0, Lod/g;->d:Ljava/lang/Object;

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
    iget-object v6, p0, LAd/i;->l:Lod/g;

    .line 21
    .line 22
    iget-object v7, p0, LAd/i;->x:LAd/i;

    .line 23
    .line 24
    move-object v9, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final M1(Ljava/lang/Object;)LAd/k;
    .locals 11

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
    new-instance v1, LAd/i;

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
    iget-object v6, p0, LAd/i;->l:Lod/g;

    .line 21
    .line 22
    iget-object v7, p0, LAd/i;->x:LAd/i;

    .line 23
    .line 24
    move-object v8, p1

    .line 25
    invoke-direct/range {v1 .. v10}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final N1()LAd/i;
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
    new-instance v1, LAd/i;

    .line 7
    .line 8
    iget-object v0, p0, LAd/i;->l:Lod/g;

    .line 9
    .line 10
    invoke-virtual {v0}, Lod/g;->E1()Lod/g;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    iget-object v7, p0, LAd/i;->x:LAd/i;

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
    invoke-direct/range {v1 .. v10}, LAd/i;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;LAd/i;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public final U0()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, LAd/i;->l:Lod/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final Y0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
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
    const-class v2, LAd/i;

    .line 14
    .line 15
    if-eq v1, v2, :cond_2

    .line 16
    .line 17
    return v0

    .line 18
    :cond_2
    check-cast p1, LAd/i;

    .line 19
    .line 20
    iget-object v1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 21
    .line 22
    iget-object v2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 23
    .line 24
    if-eq v1, v2, :cond_3

    .line 25
    .line 26
    return v0

    .line 27
    :cond_3
    iget-object p0, p0, LAd/i;->l:Lod/g;

    .line 28
    .line 29
    iget-object p1, p1, LAd/i;->l:Lod/g;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method

.method public final l1()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, LAd/i;->l:Lod/g;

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
    iget-object p0, p0, LAd/i;->l:Lod/g;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lod/g;->m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, ">;"

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final q1()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, LAd/i;->l:Lod/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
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
    const-string v1, "[reference type, class "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LAd/i;->I1()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/16 v1, 0x3c

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LAd/i;->l:Lod/g;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ">]"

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
