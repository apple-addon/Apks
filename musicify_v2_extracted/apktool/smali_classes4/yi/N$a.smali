.class public final Lyi/N$a;
.super Lyi/a0$c;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyi/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "Ljava/lang/Object;",
        "E:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/a0$c<",
        "TV;>;",
        "Loi/q;"
    }
.end annotation


# instance fields
.field public final k:Lyi/N;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyi/N<",
            "TD;TE;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyi/N;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyi/N<",
            "TD;TE;TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "property"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lyi/a0$c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lyi/N$a;->k:Lyi/N;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final g()Lvi/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/N$a;->k:Lyi/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/N$a;->k:Lyi/N;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/N;->M:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lyi/N$a;

    .line 10
    .line 11
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method public final w()Lyi/a0;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/N$a;->k:Lyi/N;

    .line 2
    .line 3
    return-object p0
.end method
