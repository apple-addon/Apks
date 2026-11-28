.class public final synthetic Lcom/apple/android/music/utils/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Landroidx/lifecycle/C;

.field public final synthetic c:J

.field public final synthetic d:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/C;JLoi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/W0;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/W0;->b:Landroidx/lifecycle/C;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/utils/W0;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/utils/W0;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/W0;->a:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iget-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, LNj/r0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v1, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/utils/W0;->b:Landroidx/lifecycle/C;

    .line 14
    .line 15
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v3, Lcom/apple/android/music/utils/a1;

    .line 20
    .line 21
    iget-object v4, p0, Lcom/apple/android/music/utils/W0;->d:Loi/a;

    .line 22
    .line 23
    iget-wide v5, p0, Lcom/apple/android/music/utils/W0;->c:J

    .line 24
    .line 25
    invoke-direct {v3, v5, v6, v4, v2}, Lcom/apple/android/music/utils/a1;-><init>(JLoi/a;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {v1, v2, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iput-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
