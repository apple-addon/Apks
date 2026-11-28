.class public final LI9/w;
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
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$sendAnthemEvent$1"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:LI9/d;

.field public final synthetic b:LK9/b;

.field public final synthetic c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LG9/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LK6/b;


# direct methods
.method public constructor <init>(LI9/d;LK9/b;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;LK6/b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "LK9/b;",
            "Ljava/util/List<",
            "LG9/c;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LK6/b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/w;->a:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/w;->b:LK9/b;

    .line 4
    .line 5
    iput-object p3, p0, LI9/w;->c:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, LI9/w;->d:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, LI9/w;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LI9/w;->f:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, LI9/w;->g:LK6/b;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, LI9/w;

    .line 2
    .line 3
    iget-object v6, p0, LI9/w;->f:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v7, p0, LI9/w;->g:LK6/b;

    .line 6
    .line 7
    iget-object v1, p0, LI9/w;->a:LI9/d;

    .line 8
    .line 9
    iget-object v2, p0, LI9/w;->b:LK9/b;

    .line 10
    .line 11
    iget-object v3, p0, LI9/w;->c:Ljava/util/List;

    .line 12
    .line 13
    iget-object v4, p0, LI9/w;->d:Ljava/util/List;

    .line 14
    .line 15
    iget-object v5, p0, LI9/w;->e:Ljava/lang/String;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, LI9/w;-><init>(LI9/d;LK9/b;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;LK6/b;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, LI9/w;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/w;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LI9/w;->a:LI9/d;

    .line 7
    .line 8
    iget-object p1, p1, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    new-instance v0, LG9/t;

    .line 11
    .line 12
    new-instance v3, Ljava/util/ArrayList;

    .line 13
    .line 14
    iget-object v1, p0, LI9/w;->d:Ljava/util/List;

    .line 15
    .line 16
    check-cast v1, Ljava/util/Collection;

    .line 17
    .line 18
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LI9/w;->c:Ljava/util/List;

    .line 22
    .line 23
    iget-object v4, p0, LI9/w;->e:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, p0, LI9/w;->b:LK9/b;

    .line 26
    .line 27
    iget-object v5, p0, LI9/w;->f:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v6, p0, LI9/w;->g:LK6/b;

    .line 30
    .line 31
    invoke-direct/range {v0 .. v6}, LG9/t;-><init>(LK9/b;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
