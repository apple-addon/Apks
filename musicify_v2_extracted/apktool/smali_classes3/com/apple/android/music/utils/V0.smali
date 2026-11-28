.class public final synthetic Lcom/apple/android/music/utils/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Landroidx/lifecycle/x;

.field public final synthetic c:J

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/x;JLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/V0;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/V0;->b:Landroidx/lifecycle/x;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/utils/V0;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/utils/V0;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/V0;->a:Lkotlin/jvm/internal/F;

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
    new-instance v3, Lcom/apple/android/music/utils/Y0;

    .line 14
    .line 15
    iget-object v6, p0, Lcom/apple/android/music/utils/V0;->d:Loi/l;

    .line 16
    .line 17
    iget-wide v4, p0, Lcom/apple/android/music/utils/V0;->c:J

    .line 18
    .line 19
    const/4 v8, 0x0

    .line 20
    move-object v7, p1

    .line 21
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/utils/Y0;-><init>(JLoi/l;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/utils/V0;->b:Landroidx/lifecycle/x;

    .line 25
    .line 26
    const/4 p1, 0x3

    .line 27
    invoke-static {p0, v2, v2, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iput-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
