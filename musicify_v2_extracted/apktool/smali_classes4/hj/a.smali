.class public final Lhj/a;
.super Luj/H;
.source "MusicApp"

# interfaces
.implements Lxj/c;


# instance fields
.field public final b:Luj/d0;

.field public final c:Lhj/c;

.field public final d:Z

.field public final e:Luj/W;


# direct methods
.method public constructor <init>(Luj/d0;Lhj/c;ZLuj/W;)V
    .locals 1

    .line 1
    const-string v0, "typeProjection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "constructor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "attributes"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Luj/H;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lhj/a;->b:Luj/d0;

    .line 20
    .line 21
    iput-object p2, p0, Lhj/a;->c:Lhj/c;

    .line 22
    .line 23
    iput-boolean p3, p0, Lhj/a;->d:Z

    .line 24
    .line 25
    iput-object p4, p0, Lhj/a;->e:Luj/W;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final I0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lhj/a;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public final J0(Lvj/g;)Luj/z;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lhj/a;

    .line 7
    .line 8
    iget-object v1, p0, Lhj/a;->b:Luj/d0;

    .line 9
    .line 10
    invoke-interface {v1, p1}, Luj/d0;->a(Lvj/g;)Luj/d0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, Lhj/a;->e:Luj/W;

    .line 15
    .line 16
    iget-object v2, p0, Lhj/a;->c:Lhj/c;

    .line 17
    .line 18
    iget-boolean p0, p0, Lhj/a;->d:Z

    .line 19
    .line 20
    invoke-direct {v0, p1, v2, p0, v1}, Lhj/a;-><init>(Luj/d0;Lhj/c;ZLuj/W;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final L0(Z)Luj/o0;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lhj/a;->d:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lhj/a;

    .line 7
    .line 8
    iget-object v1, p0, Lhj/a;->e:Luj/W;

    .line 9
    .line 10
    iget-object v2, p0, Lhj/a;->b:Luj/d0;

    .line 11
    .line 12
    iget-object p0, p0, Lhj/a;->c:Lhj/c;

    .line 13
    .line 14
    invoke-direct {v0, v2, p0, p1, v1}, Lhj/a;-><init>(Luj/d0;Lhj/c;ZLuj/W;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final M0(Lvj/g;)Luj/o0;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lhj/a;

    .line 7
    .line 8
    iget-object v1, p0, Lhj/a;->b:Luj/d0;

    .line 9
    .line 10
    invoke-interface {v1, p1}, Luj/d0;->a(Lvj/g;)Luj/d0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, Lhj/a;->e:Luj/W;

    .line 15
    .line 16
    iget-object v2, p0, Lhj/a;->c:Lhj/c;

    .line 17
    .line 18
    iget-boolean p0, p0, Lhj/a;->d:Z

    .line 19
    .line 20
    invoke-direct {v0, p1, v2, p0, v1}, Lhj/a;-><init>(Luj/d0;Lhj/c;ZLuj/W;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final O0(Z)Luj/H;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lhj/a;->d:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lhj/a;

    .line 7
    .line 8
    iget-object v1, p0, Lhj/a;->e:Luj/W;

    .line 9
    .line 10
    iget-object v2, p0, Lhj/a;->b:Luj/d0;

    .line 11
    .line 12
    iget-object p0, p0, Lhj/a;->c:Lhj/c;

    .line 13
    .line 14
    invoke-direct {v0, v2, p0, p1, v1}, Lhj/a;-><init>(Luj/d0;Lhj/c;ZLuj/W;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 3

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lhj/a;

    .line 7
    .line 8
    iget-object v1, p0, Lhj/a;->c:Lhj/c;

    .line 9
    .line 10
    iget-boolean v2, p0, Lhj/a;->d:Z

    .line 11
    .line 12
    iget-object p0, p0, Lhj/a;->b:Luj/d0;

    .line 13
    .line 14
    invoke-direct {v0, p0, v1, v2, p1}, Lhj/a;-><init>(Luj/d0;Lhj/c;ZLuj/W;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final U()Luj/W;
    .locals 0

    .line 1
    iget-object p0, p0, Lhj/a;->e:Luj/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l()Lnj/l;
    .locals 2

    .line 1
    sget-object p0, Lwj/h;->CAPTURED_TYPE_SCOPE:Lwj/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p0, v1, v0}, Lwj/l;->a(Lwj/h;Z[Ljava/lang/String;)Lwj/g;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final n0()Luj/Y;
    .locals 0

    .line 1
    iget-object p0, p0, Lhj/a;->c:Lhj/c;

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
    const-string v1, "Captured("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lhj/a;->b:Luj/d0;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean p0, p0, Lhj/a;->d:Z

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    const-string p0, "?"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string p0, ""

    .line 26
    .line 27
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public final y()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Luj/d0;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method
