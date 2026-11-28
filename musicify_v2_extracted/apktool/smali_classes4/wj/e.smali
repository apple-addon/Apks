.class public final Lwj/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/D;


# static fields
.field public static final a:Lwj/e;

.field public static final b:Ldj/f;

.field public static final c:Lbi/x;

.field public static final d:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lwj/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lwj/e;->a:Lwj/e;

    .line 7
    .line 8
    sget-object v0, Lwj/b;->ERROR_MODULE:Lwj/b;

    .line 9
    .line 10
    invoke-virtual {v0}, Lwj/b;->a()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Ldj/f;->q(Ljava/lang/String;)Ldj/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lwj/e;->b:Ldj/f;

    .line 19
    .line 20
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 21
    .line 22
    sput-object v0, Lwj/e;->c:Lbi/x;

    .line 23
    .line 24
    sget-object v0, Lwj/d;->a:Lwj/d;

    .line 25
    .line 26
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lwj/e;->d:Lai/t;

    .line 31
    .line 32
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final a()LEi/k;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final d()LEi/k;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getName()Ldj/f;
    .locals 0

    .line 1
    sget-object p0, Lwj/e;->b:Ldj/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i0(LEi/C;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LEi/C;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string p0, "capability"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public final j()LBi/m;
    .locals 0

    .line 1
    sget-object p0, Lwj/e;->d:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LBi/m;

    .line 8
    .line 9
    return-object p0
.end method

.method public final o0(Ldj/c;)LEi/P;
    .locals 0

    .line 1
    const-string p0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string p1, "Should not be called!"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final s(Ldj/c;Loi/l;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/c;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "Ldj/c;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "fqName"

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

.method public final w(LEi/D;)Z
    .locals 0

    .line 1
    const-string p0, "targetModule"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final y0()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/D;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lwj/e;->c:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method
