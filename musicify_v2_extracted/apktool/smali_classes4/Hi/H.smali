.class public final LHi/H;
.super LHi/s;
.source "MusicApp"

# interfaces
.implements LEi/P;


# static fields
.field public static final synthetic h:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final c:LHi/N;

.field public final d:Ldj/c;

.field public final e:Ltj/i;

.field public final f:Ltj/i;

.field public final g:Lnj/j;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LHi/H;

    .line 4
    .line 5
    const-string v2, "fragments"

    .line 6
    .line 7
    const-string v3, "getFragments()Ljava/util/List;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "empty"

    .line 20
    .line 21
    const-string v5, "getEmpty()Z"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x2

    .line 28
    new-array v2, v2, [Lvi/l;

    .line 29
    .line 30
    aput-object v0, v2, v4

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    aput-object v1, v2, v0

    .line 34
    .line 35
    sput-object v2, LHi/H;->h:[Lvi/l;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(LHi/N;Ldj/c;Ltj/c;)V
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
    const-string v0, "storageManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LFi/g$a;->a:LFi/g$a$a;

    .line 17
    .line 18
    iget-object v1, p2, Ldj/c;->a:Ldj/d;

    .line 19
    .line 20
    invoke-virtual {v1}, Ldj/d;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    sget-object v1, Ldj/d;->e:Ldj/f;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v1}, Ldj/d;->f()Ldj/f;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :goto_0
    invoke-direct {p0, v0, v1}, LHi/s;-><init>(LFi/g;Ldj/f;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LHi/H;->c:LHi/N;

    .line 37
    .line 38
    iput-object p2, p0, LHi/H;->d:Ldj/c;

    .line 39
    .line 40
    new-instance p1, LEi/Y;

    .line 41
    .line 42
    const/4 p2, 0x1

    .line 43
    invoke-direct {p1, p0, p2}, LEi/Y;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    new-instance p2, Ltj/c$h;

    .line 47
    .line 48
    invoke-direct {p2, p3, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 49
    .line 50
    .line 51
    iput-object p2, p0, LHi/H;->e:Ltj/i;

    .line 52
    .line 53
    new-instance p1, LHi/F;

    .line 54
    .line 55
    invoke-direct {p1, p0}, LHi/F;-><init>(LHi/H;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, Ltj/c$h;

    .line 59
    .line 60
    invoke-direct {p2, p3, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 61
    .line 62
    .line 63
    iput-object p2, p0, LHi/H;->f:Ltj/i;

    .line 64
    .line 65
    new-instance p1, Lnj/j;

    .line 66
    .line 67
    new-instance p2, LHi/G;

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    invoke-direct {p2, p0, v0}, LHi/G;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-direct {p1, p3, p2}, Lnj/j;-><init>(Ltj/l;Loi/a;)V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, LHi/H;->g:Lnj/j;

    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public final A0()LHi/N;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/H;->c:LHi/N;

    .line 2
    .line 3
    return-object p0
.end method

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
    invoke-interface {p1, p0, p2}, LEi/m;->f(LHi/H;Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p0, p0, LHi/H;->d:Ldj/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()LEi/k;
    .locals 2

    .line 1
    iget-object v0, p0, LHi/H;->d:Ldj/c;

    .line 2
    .line 3
    iget-object v1, v0, Ldj/c;->a:Ldj/d;

    .line 4
    .line 5
    invoke-virtual {v1}, Ldj/d;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object p0, p0, LHi/H;->c:LHi/N;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LHi/N;->o0(Ldj/c;)LEi/P;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LEi/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LEi/P;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_1
    invoke-interface {p1}, LEi/P;->c()Ldj/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LHi/H;->d:Ldj/c;

    .line 17
    .line 18
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-interface {p1}, LEi/P;->A0()LHi/N;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p0, p0, LHi/H;->c:LHi/N;

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public final f0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/I;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LHi/H;->h:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LHi/H;->e:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/List;

    .line 13
    .line 14
    return-object p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LHi/H;->c:LHi/N;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, LHi/H;->d:Ldj/c;

    .line 10
    .line 11
    invoke-virtual {p0}, Ldj/c;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final isEmpty()Z
    .locals 2

    .line 1
    sget-object v0, LHi/H;->h:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LHi/H;->f:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final l()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/H;->g:Lnj/j;

    .line 2
    .line 3
    return-object p0
.end method
