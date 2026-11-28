.class public final Lp7/f;
.super Landroidx/paging/e0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/e0<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lu3/a;

.field public e:LNj/J0;


# direct methods
.method public constructor <init>(Ljava/util/List;Lu3/a;)V
    .locals 1

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/paging/e0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lp7/f;->c:Ljava/util/List;

    .line 15
    .line 16
    iput-object p2, p0, Lp7/f;->d:Lu3/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$b;",
            "Landroidx/paging/e0$a<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lp7/f;->e:LNj/J0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, LNj/x0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lp7/f;->e:LNj/J0;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    new-instance p1, Lp7/f$a;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2, v0}, Lp7/f$a;-><init>(Lp7/f;Landroidx/paging/e0$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x3

    .line 26
    iget-object v1, p0, Lp7/f;->d:Lu3/a;

    .line 27
    .line 28
    invoke-static {v1, v0, v0, p1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lp7/f;->e:LNj/J0;

    .line 33
    .line 34
    return-void
.end method

.method public final h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$d;",
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method
