.class public Lwj/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lnj/l;


# instance fields
.field public final b:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(Lwj/h;[Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "formatParams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lwj/h;->a()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    array-length v0, p2

    .line 19
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    array-length v0, p2

    .line 24
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lwj/g;->b:Ljava/lang/String;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic b(Ldj/f;LMi/c;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lwj/g;->i(Ldj/f;LMi/c;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/Collection;

    .line 6
    .line 7
    return-object p0
.end method

.method public c()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Lnj/d;Loi/l;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnj/d;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "LEi/k;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 7
    .line 8
    return-object p0
.end method

.method public e()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic f(Ldj/f;LMi/a;)Ljava/util/Collection;
    .locals 0

    .line 1
    check-cast p2, LMi/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lwj/g;->h(Ldj/f;LMi/c;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object p0
.end method

.method public g(Ldj/f;LMi/a;)LEi/h;
    .locals 1

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "location"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lwj/a;

    .line 12
    .line 13
    sget-object p2, Lwj/b;->ERROR_CLASS:Lwj/b;

    .line 14
    .line 15
    invoke-virtual {p2}, Lwj/b;->a()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const/4 v0, 0x1

    .line 20
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Ldj/f;->q(Ljava/lang/String;)Ldj/f;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p0, p1}, Lwj/a;-><init>(Ldj/f;)V

    .line 37
    .line 38
    .line 39
    return-object p0
.end method

.method public h(Ldj/f;LMi/c;)Ljava/util/Set;
    .locals 9

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "location"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwj/c;

    .line 12
    .line 13
    sget-object v1, Lwj/l;->c:Lwj/a;

    .line 14
    .line 15
    const-string p0, "containingDeclaration"

    .line 16
    .line 17
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v3, LFi/g$a;->a:LFi/g$a$a;

    .line 21
    .line 22
    sget-object p0, Lwj/b;->ERROR_FUNCTION:Lwj/b;

    .line 23
    .line 24
    invoke-virtual {p0}, Lwj/b;->a()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Ldj/f;->q(Ljava/lang/String;)Ldj/f;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    sget-object v5, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 33
    .line 34
    sget-object v6, LEi/b0;->a:LEi/b0$a;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct/range {v0 .. v6}, LHi/X;-><init>(LEi/k;LEi/a0;LFi/g;Ldj/f;LEi/b$a;LEi/b0;)V

    .line 38
    .line 39
    .line 40
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 41
    .line 42
    sget-object p0, Lwj/k;->RETURN_TYPE_FOR_FUNCTION:Lwj/k;

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    new-array p1, p1, [Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p0, p1}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    sget-object v7, LEi/B;->OPEN:LEi/B;

    .line 52
    .line 53
    sget-object v8, LEi/q;->e:LEi/q$h;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    move-object v4, v3

    .line 57
    move-object v5, v3

    .line 58
    invoke-virtual/range {v0 .. v8}, LHi/X;->Z0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)LHi/X;

    .line 59
    .line 60
    .line 61
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method

.method public i(Ldj/f;LMi/c;)Ljava/util/Set;
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "location"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lwj/l;->f:Ljava/util/Set;

    .line 12
    .line 13
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ErrorScope{"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lwj/g;->b:Ljava/lang/String;

    .line 9
    .line 10
    const/16 v1, 0x7d

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
