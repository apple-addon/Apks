.class public final Luj/I;
.super Luj/H;
.source "MusicApp"


# instance fields
.field public final b:Luj/Y;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Luj/d0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:Lnj/l;

.field public final f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lvj/g;",
            "Luj/H;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Luj/Y;Ljava/util/List;ZLnj/l;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Luj/Y;",
            "Ljava/util/List<",
            "+",
            "Luj/d0;",
            ">;Z",
            "Lnj/l;",
            "Loi/l<",
            "-",
            "Lvj/g;",
            "+",
            "Luj/H;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "constructor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "arguments"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "memberScope"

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
    iput-object p1, p0, Luj/I;->b:Luj/Y;

    .line 20
    .line 21
    iput-object p2, p0, Luj/I;->c:Ljava/util/List;

    .line 22
    .line 23
    iput-boolean p3, p0, Luj/I;->d:Z

    .line 24
    .line 25
    iput-object p4, p0, Luj/I;->e:Lnj/l;

    .line 26
    .line 27
    iput-object p5, p0, Luj/I;->f:Loi/l;

    .line 28
    .line 29
    instance-of p0, p4, Lwj/g;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    instance-of p0, p4, Lwj/m;

    .line 34
    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    new-instance p2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string p3, "SimpleTypeImpl should not be created for error type: "

    .line 43
    .line 44
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 p3, 0xa

    .line 51
    .line 52
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_1
    return-void
.end method


# virtual methods
.method public final I0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Luj/I;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public final J0(Lvj/g;)Luj/z;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Luj/I;->f:Loi/l;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Luj/H;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    return-object p1
.end method

.method public final M0(Lvj/g;)Luj/o0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Luj/I;->f:Loi/l;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Luj/H;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    return-object p1
.end method

.method public final O0(Z)Luj/H;
    .locals 1

    .line 1
    iget-boolean v0, p0, Luj/I;->d:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    new-instance p1, Luj/G;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Luj/p;-><init>(Luj/H;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_1
    new-instance p1, Luj/F;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Luj/p;-><init>(Luj/H;)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LAj/a;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v0, Luj/J;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Luj/J;-><init>(Luj/H;Luj/W;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final U()Luj/W;
    .locals 0

    .line 1
    sget-object p0, Luj/W;->b:Luj/W$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Luj/W;->c:Luj/W;

    .line 7
    .line 8
    return-object p0
.end method

.method public final l()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/I;->e:Lnj/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n0()Luj/Y;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/I;->b:Luj/Y;

    .line 2
    .line 3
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
    iget-object p0, p0, Luj/I;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
