.class public final Lhk/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;
.implements Lpi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;",
        "Lpi/a;"
    }
.end annotation


# instance fields
.field public final a:Lgk/r;

.field public final b:Lhk/T;

.field public final c:Lbk/c;


# direct methods
.method public constructor <init>(Lgk/r;Lhk/T;Lbk/c;)V
    .locals 1

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lhk/A;->a:Lgk/r;

    .line 15
    .line 16
    iput-object p2, p0, Lhk/A;->b:Lhk/T;

    .line 17
    .line 18
    iput-object p3, p0, Lhk/A;->c:Lbk/c;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lhk/A;->b:Lhk/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->w()B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/16 v0, 0xa

    .line 8
    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    new-instance v0, Lhk/U;

    .line 2
    .line 3
    sget-object v2, Lhk/a0;->OBJ:Lhk/a0;

    .line 4
    .line 5
    iget-object v6, p0, Lhk/A;->c:Lbk/c;

    .line 6
    .line 7
    invoke-interface {v6}, Lbk/b;->getDescriptor()Ldk/e;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v3, p0, Lhk/A;->b:Lhk/T;

    .line 12
    .line 13
    iget-object v1, p0, Lhk/A;->a:Lgk/r;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-direct/range {v0 .. v5}, Lhk/U;-><init>(Lgk/c;Lhk/a0;Lhk/a;Ldk/e;Lhk/U$a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v6}, Lhk/U;->a0(Lbk/b;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final remove()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
