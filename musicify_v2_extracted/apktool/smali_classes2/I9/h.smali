.class public final LI9/h;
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
        "LG9/a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$executeAnthemQuery$2"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x65f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LI9/d;

.field public final synthetic c:LK9/a;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LK9/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lo8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo8/h<",
            "LK9/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lo8/h<",
            "LK9/g;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI9/d;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lo8/h;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "LK9/a;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LK9/g;",
            ">;",
            "Lo8/h<",
            "LK9/g;",
            ">;",
            "Ljava/util/List<",
            "Lo8/h<",
            "LK9/g;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/h;->b:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/h;->c:LK9/a;

    .line 4
    .line 5
    iput-object p3, p0, LI9/h;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LI9/h;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LI9/h;->f:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LI9/h;->g:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, LI9/h;->h:Ljava/util/List;

    .line 14
    .line 15
    iput-object p8, p0, LI9/h;->j:Lo8/h;

    .line 16
    .line 17
    iput-object p9, p0, LI9/h;->k:Ljava/util/List;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1, p10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 11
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
    new-instance v0, LI9/h;

    .line 2
    .line 3
    iget-object v8, p0, LI9/h;->j:Lo8/h;

    .line 4
    .line 5
    iget-object v9, p0, LI9/h;->k:Ljava/util/List;

    .line 6
    .line 7
    iget-object v1, p0, LI9/h;->b:LI9/d;

    .line 8
    .line 9
    iget-object v2, p0, LI9/h;->c:LK9/a;

    .line 10
    .line 11
    iget-object v3, p0, LI9/h;->d:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, LI9/h;->e:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, LI9/h;->f:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v6, p0, LI9/h;->g:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, p0, LI9/h;->h:Ljava/util/List;

    .line 20
    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, LI9/h;-><init>(LI9/d;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lo8/h;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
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
    invoke-virtual {p0, p1, p2}, LI9/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LI9/h;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LI9/h;->b:LI9/d;

    .line 26
    .line 27
    iget-object v3, p1, LI9/d;->x:LG9/g;

    .line 28
    .line 29
    iget-object p1, p0, LI9/h;->j:Lo8/h;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object p1, p1, Lo8/h;->a:Ljava/lang/String;

    .line 34
    .line 35
    :goto_0
    move-object v11, p1

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    iput v2, p0, LI9/h;->a:I

    .line 40
    .line 41
    iget-object v10, p0, LI9/h;->h:Ljava/util/List;

    .line 42
    .line 43
    iget-object v12, p0, LI9/h;->k:Ljava/util/List;

    .line 44
    .line 45
    iget-object v4, p0, LI9/h;->c:LK9/a;

    .line 46
    .line 47
    iget-object v5, p0, LI9/h;->d:Ljava/lang/String;

    .line 48
    .line 49
    const-string v6, "playlist-idea"

    .line 50
    .line 51
    iget-object v7, p0, LI9/h;->e:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v8, p0, LI9/h;->f:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v9, p0, LI9/h;->g:Ljava/lang/String;

    .line 56
    .line 57
    move-object v13, p0

    .line 58
    invoke-virtual/range {v3 .. v13}, LG9/g;->f(LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-ne p0, v0, :cond_3

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_3
    return-object p0
.end method
