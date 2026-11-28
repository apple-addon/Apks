.class public final Luj/n;
.super Luj/o;
.source "MusicApp"

# interfaces
.implements Luj/l;
.implements Lxj/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luj/n$a;
    }
.end annotation


# instance fields
.field public final b:Luj/H;

.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Luj/H;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Luj/o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luj/n;->b:Luj/H;

    .line 5
    .line 6
    iput-boolean p2, p0, Luj/n;->c:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final I0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final O0(Z)Luj/H;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Luj/n;->b:Luj/H;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Luj/H;->O0(Z)Luj/H;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 2

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/n;

    .line 7
    .line 8
    iget-object v1, p0, Luj/n;->b:Luj/H;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-boolean p0, p0, Luj/n;->c:Z

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Luj/n;-><init>(Luj/H;Z)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final Q0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/n;->b:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final S0(Luj/H;)Luj/o;
    .locals 1

    .line 1
    new-instance v0, Luj/n;

    .line 2
    .line 3
    iget-boolean p0, p0, Luj/n;->c:Z

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, Luj/n;-><init>(Luj/H;Z)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final o(Luj/z;)Luj/o0;
    .locals 1

    .line 1
    const-string v0, "replacement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Luj/z;->K0()Luj/o0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-boolean p0, p0, Luj/n;->c:Z

    .line 11
    .line 12
    invoke-static {p1, p0}, Luj/L;->a(Luj/o0;Z)Luj/o0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Luj/n;->b:Luj/H;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, " & Any"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final u()Z
    .locals 1

    .line 1
    iget-object p0, p0, Luj/n;->b:Luj/H;

    .line 2
    .line 3
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lvj/p;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Luj/Y;->d()LEi/h;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    instance-of p0, p0, LEi/g0;

    .line 20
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
