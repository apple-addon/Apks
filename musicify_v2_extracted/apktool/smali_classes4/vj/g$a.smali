.class public final Lvj/g$a;
.super Lvj/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lvj/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lvj/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lvj/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvj/g$a;->a:Lvj/g$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Ldj/b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(LEi/D;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(LEi/k;)V
    .locals 0

    .line 1
    const-string p0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(LEi/e;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/e;",
            ")",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LEi/h;->i()Luj/Y;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Luj/Y;->b()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string p1, "getSupertypes(...)"

    .line 15
    .line 16
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final h(Lxj/f;)Luj/z;
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Luj/z;

    .line 7
    .line 8
    return-object p1
.end method
