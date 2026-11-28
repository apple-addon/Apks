.class public abstract LHi/P;
.super LHi/t;
.source "MusicApp"

# interfaces
.implements LEi/I;


# instance fields
.field public final e:Ldj/c;

.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(LEi/D;Ldj/c;)V
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LFi/g$a;->a:LFi/g$a$a;

    .line 12
    .line 13
    iget-object v1, p2, Ldj/c;->a:Ldj/d;

    .line 14
    .line 15
    invoke-virtual {v1}, Ldj/d;->c()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    sget-object v1, Ldj/d;->e:Ldj/f;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Ldj/d;->f()Ldj/f;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :goto_0
    sget-object v2, LEi/b0;->a:LEi/b0$a;

    .line 29
    .line 30
    invoke-direct {p0, p1, v0, v1, v2}, LHi/t;-><init>(LEi/k;LFi/g;Ldj/f;LEi/b0;)V

    .line 31
    .line 32
    .line 33
    iput-object p2, p0, LHi/P;->e:Ldj/c;

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v1, "package "

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p2, " of "

    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, LHi/P;->f:Ljava/lang/String;

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final D0(LEi/m;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LEi/m<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p0, p2}, LEi/m;->d(LHi/P;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/P;->e:Ldj/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()LEi/D;
    .locals 1

    .line 2
    invoke-super {p0}, LHi/t;->d()LEi/k;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LEi/D;

    return-object p0
.end method

.method public final bridge synthetic d()LEi/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LHi/P;->d()LEi/D;

    move-result-object p0

    return-object p0
.end method

.method public h()LEi/b0;
    .locals 0

    .line 1
    sget-object p0, LEi/b0;->a:LEi/b0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/P;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
