.class public final Lcom/apple/android/music/player/L0$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0;->r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.PlayerHelper$playContainerWithStartItemAndShuffle$1"
    f = "PlayerHelper.kt"
    l = {
        0x3bd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:LF9/a;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "IZZ",
            "LF9/a;",
            "Ljava/lang/String;",
            "ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/L0$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/L0$g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/L0$g;->c:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/L0$g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/player/L0$g;->e:I

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/player/L0$g;->f:Z

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/apple/android/music/player/L0$g;->g:Z

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/player/L0$g;->h:LF9/a;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/player/L0$g;->j:Ljava/lang/String;

    .line 16
    .line 17
    iput-boolean p9, p0, Lcom/apple/android/music/player/L0$g;->k:Z

    .line 18
    .line 19
    iput-boolean p10, p0, Lcom/apple/android/music/player/L0$g;->l:Z

    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-direct {p0, p1, p11}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 12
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
    new-instance v0, Lcom/apple/android/music/player/L0$g;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/apple/android/music/player/L0$g;->h:LF9/a;

    .line 4
    .line 5
    iget-object v8, p0, Lcom/apple/android/music/player/L0$g;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/L0$g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/L0$g;->c:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/player/L0$g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v4, p0, Lcom/apple/android/music/player/L0$g;->e:I

    .line 14
    .line 15
    iget-boolean v5, p0, Lcom/apple/android/music/player/L0$g;->f:Z

    .line 16
    .line 17
    iget-boolean v6, p0, Lcom/apple/android/music/player/L0$g;->g:Z

    .line 18
    .line 19
    iget-boolean v9, p0, Lcom/apple/android/music/player/L0$g;->k:Z

    .line 20
    .line 21
    iget-boolean v10, p0, Lcom/apple/android/music/player/L0$g;->l:Z

    .line 22
    .line 23
    move-object v11, p2

    .line 24
    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/player/L0$g;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;IZZLF9/a;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/L0$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/L0$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/L0$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/L0$g;->a:I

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
    goto :goto_0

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
    iput v2, p0, Lcom/apple/android/music/player/L0$g;->a:I

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/player/L0$g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/apple/android/music/player/L0$g;->c:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {v1, v3, p1, v2, p0}, Lcom/apple/android/music/utils/i;->b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    sget-object p1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/player/L0$g$a;

    .line 50
    .line 51
    iget-object v2, p0, Lcom/apple/android/music/player/L0$g;->h:LF9/a;

    .line 52
    .line 53
    iget-object v6, p0, Lcom/apple/android/music/player/L0$g;->j:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/android/music/player/L0$g;->c:Landroid/content/Context;

    .line 56
    .line 57
    iget-object v4, p0, Lcom/apple/android/music/player/L0$g;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 58
    .line 59
    iget-object v5, p0, Lcom/apple/android/music/player/L0$g;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 60
    .line 61
    iget v1, p0, Lcom/apple/android/music/player/L0$g;->e:I

    .line 62
    .line 63
    iget-boolean v7, p0, Lcom/apple/android/music/player/L0$g;->f:Z

    .line 64
    .line 65
    iget-boolean v8, p0, Lcom/apple/android/music/player/L0$g;->g:Z

    .line 66
    .line 67
    iget-boolean v9, p0, Lcom/apple/android/music/player/L0$g;->k:Z

    .line 68
    .line 69
    iget-boolean v10, p0, Lcom/apple/android/music/player/L0$g;->l:Z

    .line 70
    .line 71
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/player/L0$g$a;-><init>(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v5, v3, v0}, Lcom/apple/android/music/player/L0;->d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z

    .line 78
    .line 79
    .line 80
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
