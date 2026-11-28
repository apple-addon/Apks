.class public abstract Lod/g;
.super Lde/f;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/reflect/Type;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Z


# direct methods
.method public constructor <init>(Ljava/lang/Class;ILjava/lang/Object;Ljava/lang/Object;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x15

    .line 3
    .line 4
    invoke-direct {p0, v0, v1}, Lde/f;-><init>(ZI)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lod/g;->b:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    add-int/2addr p1, p2

    .line 18
    iput p1, p0, Lod/g;->c:I

    .line 19
    .line 20
    iput-object p3, p0, Lod/g;->d:Ljava/lang/Object;

    .line 21
    .line 22
    iput-object p4, p0, Lod/g;->e:Ljava/lang/Object;

    .line 23
    .line 24
    iput-boolean p5, p0, Lod/g;->f:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public abstract A1(Ljava/lang/Class;LAd/m;Lod/g;[Lod/g;)Lod/g;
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
.end method

.method public abstract B1(Lod/g;)Lod/g;
.end method

.method public abstract C1(Lvd/d;)Lod/g;
.end method

.method public D1(Lod/g;)Lod/g;
    .locals 2

    .line 1
    iget-object v0, p1, Lod/g;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lod/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lod/g;->F1(Ljava/lang/Object;)Lod/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v0, p0

    .line 13
    :goto_0
    iget-object p0, p0, Lod/g;->d:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object p1, p1, Lod/g;->d:Ljava/lang/Object;

    .line 16
    .line 17
    if-eq p1, p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lod/g;->G1(Ljava/lang/Object;)Lod/g;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    return-object v0
.end method

.method public abstract E1()Lod/g;
.end method

.method public abstract F1(Ljava/lang/Object;)Lod/g;
.end method

.method public abstract G1(Ljava/lang/Object;)Lod/g;
.end method

.method public bridge synthetic U0()Lod/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lod/g;->q1()Lod/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract equals(Ljava/lang/Object;)Z
.end method

.method public abstract h1(I)Lod/g;
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget p0, p0, Lod/g;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public abstract i1()I
.end method

.method public abstract j1(Ljava/lang/Class;)Lod/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lod/g;"
        }
    .end annotation
.end method

.method public abstract k1()LAd/m;
.end method

.method public l1()Lod/g;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract m1(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
.end method

.method public abstract n1()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lod/g;",
            ">;"
        }
    .end annotation
.end method

.method public o1()Lod/g;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public q1()Lod/g;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract r1()Lod/g;
.end method

.method public t1()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lod/g;->i1()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-lez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public u1()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lod/g;->e:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lod/g;->d:Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method public final v1(Ljava/lang/Class;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    if-ne p0, p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public w1()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract x1()Z
.end method

.method public final y1()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v0, Ljava/lang/Object;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public z1()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
