.class public final LFi/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFi/b;


# instance fields
.field public final a:LBi/m;

.field public final b:Ldj/c;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ldj/f;",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LBi/m;Ldj/c;Ljava/util/Map;)V
    .locals 1

    .line 1
    const-string v0, "builtIns"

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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LFi/k;->a:LBi/m;

    .line 15
    .line 16
    iput-object p2, p0, LFi/k;->b:Ldj/c;

    .line 17
    .line 18
    iput-object p3, p0, LFi/k;->c:Ljava/util/Map;

    .line 19
    .line 20
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    .line 21
    .line 22
    new-instance p2, LFi/j;

    .line 23
    .line 24
    const/4 p3, 0x0

    .line 25
    invoke-direct {p2, p0, p3}, LFi/j;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LFi/k;->d:Ljava/lang/Object;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ldj/f;",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LFi/k;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, LFi/k;->b:Ldj/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Luj/z;
    .locals 1

    .line 1
    iget-object p0, p0, LFi/k;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Luj/z;

    .line 13
    .line 14
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 0

    .line 1
    sget-object p0, LEi/b0;->a:LEi/b0$a;

    .line 2
    .line 3
    return-object p0
.end method
