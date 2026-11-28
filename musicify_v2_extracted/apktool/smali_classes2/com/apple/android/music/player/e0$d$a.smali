.class public final Lcom/apple/android/music/player/e0$d$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/e0$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Integer;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1$1"
    f = "MediaSessionCallbacks.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/e0;

.field public final synthetic b:LJ4/q2;

.field public final synthetic c:Ljava/lang/Integer;

.field public final synthetic d:Lcom/apple/android/medialibrary/library/MediaLibrary$f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e0;LJ4/q2;Ljava/lang/Integer;Lcom/apple/android/medialibrary/library/MediaLibrary$f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/e0;",
            "LJ4/q2;",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/e0$d$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/e0$d$a;->a:Lcom/apple/android/music/player/e0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/e0$d$a;->b:LJ4/q2;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/e0$d$a;->c:Ljava/lang/Integer;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/e0$d$a;->d:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/player/e0$d$a;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/e0$d$a;->c:Ljava/lang/Integer;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/e0$d$a;->d:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/e0$d$a;->a:Lcom/apple/android/music/player/e0;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/e0$d$a;->b:LJ4/q2;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/e0$d$a;-><init>(Lcom/apple/android/music/player/e0;LJ4/q2;Ljava/lang/Integer;Lcom/apple/android/medialibrary/library/MediaLibrary$f;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/e0$d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/e0$d$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e0$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/e0$d$a;->d:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/player/e0$d$a;->a:Lcom/apple/android/music/player/e0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/player/e0$d$a;->b:LJ4/q2;

    .line 17
    .line 18
    invoke-virtual {v1, v2, p1}, Lcom/apple/android/music/player/e0;->t(LJ4/q2;Loi/l;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v1, "toggleCurrentItemFavoriteState() Success: old="

    .line 24
    .line 25
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/player/e0$d$a;->c:Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p0, " new="

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string p1, "e0"

    .line 46
    .line 47
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    new-instance p1, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 54
    .line 55
    .line 56
    return-object p1
.end method
