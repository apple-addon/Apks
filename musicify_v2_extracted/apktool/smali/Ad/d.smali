.class public LAd/d;
.super LAd/l;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final l:Lod/g;


# direct methods
.method public constructor <init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V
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
            "Lod/g;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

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
    move-object v6, p6

    .line 9
    move-object/from16 v7, p7

    .line 10
    .line 11
    move/from16 v8, p8

    .line 12
    .line 13
    invoke-direct/range {v0 .. v8}, LAd/l;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    iput-object p5, p0, LAd/d;->l:Lod/g;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public A1(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)Lod/g;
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
    new-instance v0, LAd/d;

    .line 2
    .line 3
    iget-object v5, p0, LAd/d;->l:Lod/g;

    .line 4
    .line 5
    iget-object v6, p0, Lod/g;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v7, p0, Lod/g;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iget-boolean v8, p0, Lod/g;->f:Z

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

.method public B1(Lod/g;)Lod/g;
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
    new-instance v1, LAd/d;

    .line 7
    .line 8
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 9
    .line 10
    iget-boolean v9, p0, Lod/g;->f:Z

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
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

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

.method public bridge synthetic C1(Lvd/d;)Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LAd/d;->J1(Lvd/d;)LAd/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final D1(Lod/g;)Lod/g;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lod/g;->D1(Lod/g;)Lod/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lod/g;->l1()Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LAd/d;->l:Lod/g;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lod/g;->D1(Lod/g;)Lod/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eq p1, p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lod/g;->B1(Lod/g;)Lod/g;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    return-object v0
.end method

.method public bridge synthetic E1()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LAd/d;->K1()LAd/d;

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
    invoke-virtual {p0, p1}, LAd/d;->L1(Ljava/lang/Object;)LAd/d;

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
    invoke-virtual {p0, p1}, LAd/d;->M1(Ljava/lang/Object;)LAd/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    iget-object p0, p0, LAd/d;->l:Lod/g;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x3c

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lde/f;->f1()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const/16 p0, 0x3e

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public J1(Lvd/d;)LAd/d;
    .locals 9

    .line 1
    new-instance v0, LAd/d;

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

.method public K1()LAd/d;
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
    new-instance v1, LAd/d;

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
    iget-object v5, p0, LAd/l;->h:[Lod/g;

    .line 15
    .line 16
    iget-object v7, p0, Lod/g;->d:Ljava/lang/Object;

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
    iget-object v8, p0, Lod/g;->e:Ljava/lang/Object;

    .line 25
    .line 26
    const/4 v9, 0x1

    .line 27
    invoke-direct/range {v1 .. v9}, LAd/d;-><init>(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;Lod/g;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method

.method public L1(Ljava/lang/Object;)LAd/d;
    .locals 9

    .line 1
    new-instance v0, LAd/d;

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

.method public M1(Ljava/lang/Object;)LAd/d;
    .locals 9

    .line 1
    new-instance v0, LAd/d;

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
    check-cast p1, LAd/d;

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
    iget-object p0, p0, LAd/d;->l:Lod/g;

    .line 29
    .line 30
    iget-object p1, p1, LAd/d;->l:Lod/g;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lod/g;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_3

    .line 37
    .line 38
    return v0

    .line 39
    :cond_3
    return v1
.end method

.method public final l1()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, LAd/d;->l:Lod/g;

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
    iget-object p0, p0, LAd/d;->l:Lod/g;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lod/g;->m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, ">;"

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[collection-like type; class "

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
    iget-object p0, p0, LAd/d;->l:Lod/g;

    .line 8
    .line 9
    invoke-virtual {p0}, Lod/g;->u1()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public final w1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final x1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
