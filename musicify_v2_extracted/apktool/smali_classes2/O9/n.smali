.class public final LO9/n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.newtab.NewTabScreenKt$shelves$1$3"
    f = "NewTabScreen.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:LN8/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lkotlin/jvm/internal/F;Ljava/lang/String;ILN8/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "I",
            "LN8/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO9/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO9/n;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 2
    .line 3
    iput-object p2, p0, LO9/n;->b:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, LO9/n;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput p4, p0, LO9/n;->d:I

    .line 8
    .line 9
    iput-object p5, p0, LO9/n;->e:LN8/d;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LO9/n;

    .line 2
    .line 3
    iget v4, p0, LO9/n;->d:I

    .line 4
    .line 5
    iget-object v5, p0, LO9/n;->e:LN8/d;

    .line 6
    .line 7
    iget-object v1, p0, LO9/n;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 8
    .line 9
    iget-object v2, p0, LO9/n;->b:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iget-object v3, p0, LO9/n;->c:Ljava/lang/String;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LO9/n;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lkotlin/jvm/internal/F;Ljava/lang/String;ILN8/d;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO9/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO9/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO9/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LO9/n;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    iget-object p1, p0, LO9/n;->b:Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v7, p1

    .line 17
    check-cast v7, Ljava/lang/String;

    .line 18
    .line 19
    iget-object v10, p0, LO9/n;->e:LN8/d;

    .line 20
    .line 21
    const/4 v11, 0x0

    .line 22
    const/4 v12, 0x0

    .line 23
    iget-object v0, p0, LO9/n;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget v1, p0, LO9/n;->d:I

    .line 26
    .line 27
    const-string v2, "shelf"

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v9, 0x0

    .line 34
    const/16 v13, 0x1b58

    .line 35
    .line 36
    invoke-static/range {v0 .. v13}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
