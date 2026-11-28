.class public final Lyi/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/U;

.field public final b:Lyi/U$a;


# direct methods
.method public constructor <init>(Lyi/U$a;Lyi/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lyi/T;->a:Lyi/U;

    .line 5
    .line 6
    iput-object p1, p0, Lyi/T;->b:Lyi/U$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lyi/T;->b:Lyi/U$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lyi/U$a;->g:[Lvi/l;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    iget-object v0, v0, Lyi/U$a;->d:Lyi/j0$a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "getValue(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v0, Lnj/l;

    .line 23
    .line 24
    sget-object v1, Lyi/E$c;->DECLARED:Lyi/E$c;

    .line 25
    .line 26
    iget-object p0, p0, Lyi/T;->a:Lyi/U;

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1}, Lyi/E;->r(Lnj/l;Lyi/E$c;)Ljava/util/Collection;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
