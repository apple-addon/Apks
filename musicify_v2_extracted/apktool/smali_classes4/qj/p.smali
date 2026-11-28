.class public abstract Lqj/p;
.super Lqj/o;
.source "MusicApp"


# instance fields
.field public final g:LZi/a;

.field public final h:Laj/d;

.field public final j:Lqj/G;

.field public k:LYi/l;

.field public l:Lsj/t;


# direct methods
.method public constructor <init>(Ldj/c;Ltj/c;LEi/D;LYi/l;LZi/a;)V
    .locals 1

    .line 1
    const-string p2, "fqName"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "module"

    .line 7
    .line 8
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "metadataVersion"

    .line 12
    .line 13
    invoke-static {p5, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "fqName"

    .line 17
    .line 18
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p2, "module"

    .line 22
    .line 23
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p3, p1}, LHi/P;-><init>(LEi/D;Ldj/c;)V

    .line 27
    .line 28
    .line 29
    iput-object p5, p0, Lqj/p;->g:LZi/a;

    .line 30
    .line 31
    new-instance p1, Laj/d;

    .line 32
    .line 33
    iget-object p2, p4, LYi/l;->d:LYi/o;

    .line 34
    .line 35
    const-string p3, "getStrings(...)"

    .line 36
    .line 37
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object p3, p4, LYi/l;->e:LYi/n;

    .line 41
    .line 42
    const-string v0, "getQualifiedNames(...)"

    .line 43
    .line 44
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p1, p2, p3}, Laj/d;-><init>(LYi/o;LYi/n;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lqj/p;->h:Laj/d;

    .line 51
    .line 52
    new-instance p2, Lqj/G;

    .line 53
    .line 54
    new-instance p3, LVi/s;

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-direct {p3, p0, v0}, LVi/s;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p2, p4, p1, p5, p3}, Lqj/G;-><init>(LYi/l;Laj/d;LZi/a;LVi/s;)V

    .line 61
    .line 62
    .line 63
    iput-object p2, p0, Lqj/p;->j:Lqj/G;

    .line 64
    .line 65
    iput-object p4, p0, Lqj/p;->k:LYi/l;

    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public final M0()Lqj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lqj/p;->j:Lqj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final N0(Lqj/l;)V
    .locals 11

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lqj/p;->k:LYi/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Lqj/p;->k:LYi/l;

    .line 12
    .line 13
    new-instance v2, Lsj/t;

    .line 14
    .line 15
    iget-object v4, v0, LYi/l;->f:LYi/k;

    .line 16
    .line 17
    const-string v0, "getPackage(...)"

    .line 18
    .line 19
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v1, "scope of "

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    new-instance v10, LRi/m;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-direct {v10, p0, v0}, LRi/m;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    iget-object v6, p0, Lqj/p;->g:LZi/a;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    iget-object v5, p0, Lqj/p;->h:Laj/d;

    .line 46
    .line 47
    move-object v3, p0

    .line 48
    move-object v8, p1

    .line 49
    invoke-direct/range {v2 .. v10}, Lsj/t;-><init>(LEi/I;LYi/k;Laj/c;Laj/a;LWi/p;Lqj/l;Ljava/lang/String;Loi/a;)V

    .line 50
    .line 51
    .line 52
    iput-object v2, v3, Lqj/p;->l:Lsj/t;

    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "Repeated call to DeserializedPackageFragmentImpl::initialize"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0
.end method

.method public final l()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lqj/p;->l:Lsj/t;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "_memberScope"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method
