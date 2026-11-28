.class public final LRj/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lei/e;


# instance fields
.field public final synthetic a:Lei/e;

.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lei/e;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRj/o;->a:Lei/e;

    .line 5
    .line 6
    iput-object p2, p0, LRj/o;->b:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "Lei/e$a;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRj/o;->a:Lei/e;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lei/e;->fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final get(Lei/e$b;)Lei/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lei/e$a;",
            ">(",
            "Lei/e$b<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRj/o;->a:Lei/e;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final minusKey(Lei/e$b;)Lei/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e$b<",
            "*>;)",
            "Lei/e;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRj/o;->a:Lei/e;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lei/e;->minusKey(Lei/e$b;)Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final plus(Lei/e;)Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LRj/o;->a:Lei/e;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
