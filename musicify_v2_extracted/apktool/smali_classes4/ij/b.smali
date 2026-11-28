.class public Lij/b;
.super Lij/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lij/g<",
        "Ljava/util/List<",
        "+",
        "Lij/g<",
        "*>;>;>;"
    }
.end annotation


# instance fields
.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LEi/D;",
            "Luj/z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lij/g<",
            "*>;>;",
            "Loi/l<",
            "-",
            "LEi/D;",
            "+",
            "Luj/z;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lij/b;->b:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LEi/D;)Luj/z;
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lij/b;->b:Loi/l;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Luj/z;

    .line 13
    .line 14
    invoke-static {p0}, LBi/m;->z(Luj/z;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, LBi/m;->G(Luj/z;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    sget-object p1, LBi/s$a;->W:Ldj/c;

    .line 27
    .line 28
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 29
    .line 30
    invoke-static {p0, p1}, LBi/m;->C(Luj/z;Ldj/d;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    sget-object p1, LBi/s$a;->X:Ldj/c;

    .line 37
    .line 38
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 39
    .line 40
    invoke-static {p0, p1}, LBi/m;->C(Luj/z;Ldj/d;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_0

    .line 45
    .line 46
    sget-object p1, LBi/s$a;->Y:Ldj/c;

    .line 47
    .line 48
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 49
    .line 50
    invoke-static {p0, p1}, LBi/m;->C(Luj/z;Ldj/d;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_0

    .line 55
    .line 56
    sget-object p1, LBi/s$a;->Z:Ldj/c;

    .line 57
    .line 58
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 59
    .line 60
    invoke-static {p0, p1}, LBi/m;->C(Luj/z;Ldj/d;)Z

    .line 61
    .line 62
    .line 63
    :cond_0
    return-object p0
.end method
