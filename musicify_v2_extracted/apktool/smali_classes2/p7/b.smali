.class public final Lp7/b;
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
.field public final c:Lu3/a;

.field public final d:Ljava/util/ArrayList;

.field public final e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;


# direct methods
.method public constructor <init>(Lu3/a;Ljava/util/ArrayList;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/paging/e0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp7/b;->c:Lu3/a;

    .line 10
    .line 11
    iput-object p2, p0, Lp7/b;->d:Ljava/util/ArrayList;

    .line 12
    .line 13
    iput-object p3, p0, Lp7/b;->e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V
    .locals 0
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
    iget-object p1, p0, Lp7/b;->c:Lu3/a;

    .line 2
    .line 3
    invoke-static {p1}, LNj/H;->g(LNj/G;)Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iget-object p0, p0, Lp7/b;->d:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, p1, p0}, Landroidx/paging/e0$a;->b(ILjava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1, p0}, Landroidx/paging/e0$a;->a(ILjava/util/List;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
    .locals 4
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
    iget-object v0, p0, Lp7/b;->e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasAdditionalPages()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lp7/b;->c:Lu3/a;

    .line 10
    .line 11
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    sget-object v1, LXj/b;->b:LXj/b;

    .line 21
    .line 22
    new-instance v2, Lp7/b$a;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct {v2, p2, p1, v3, p0}, Lp7/b$a;-><init>(Landroidx/paging/e0$c;Landroidx/paging/e0$d;Lkotlin/coroutines/Continuation;Lp7/b;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x2

    .line 29
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    :goto_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 34
    .line 35
    invoke-virtual {p2, p0}, Landroidx/paging/e0$c;->a(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
