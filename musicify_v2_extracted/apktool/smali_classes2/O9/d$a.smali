.class public final LO9/d$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO9/d;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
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
    c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$1$1"
    f = "NewTabLockupFactory.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic b:LO9/d;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic j:LN8/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LO9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLN8/d;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO9/d$a;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 2
    .line 3
    iput-object p2, p0, LO9/d$a;->b:LO9/d;

    .line 4
    .line 5
    iput-object p3, p0, LO9/d$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput p4, p0, LO9/d$a;->d:I

    .line 8
    .line 9
    iput-object p5, p0, LO9/d$a;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LO9/d$a;->f:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, LO9/d$a;->g:Ljava/lang/String;

    .line 14
    .line 15
    iput-boolean p8, p0, LO9/d$a;->h:Z

    .line 16
    .line 17
    iput-object p9, p0, LO9/d$a;->j:LN8/d;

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
    new-instance v0, LO9/d$a;

    .line 2
    .line 3
    iget-object v3, p0, LO9/d$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object v6, p0, LO9/d$a;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v7, p0, LO9/d$a;->g:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v1, p0, LO9/d$a;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 10
    .line 11
    iget-object v2, p0, LO9/d$a;->b:LO9/d;

    .line 12
    .line 13
    iget v4, p0, LO9/d$a;->d:I

    .line 14
    .line 15
    iget-object v5, p0, LO9/d$a;->e:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v8, p0, LO9/d$a;->h:Z

    .line 18
    .line 19
    iget-object v9, p0, LO9/d$a;->j:LN8/d;

    .line 20
    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, LO9/d$a;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LO9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLN8/d;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LO9/d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO9/d$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO9/d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, LO9/d$a;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LO9/d$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iget-object v2, p0, LO9/d$a;->b:LO9/d;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, LZb/f;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v12, 0x0

    .line 33
    iget v1, p0, LO9/d$a;->d:I

    .line 34
    .line 35
    iget-object v5, p0, LO9/d$a;->e:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v6, p0, LO9/d$a;->f:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v7, p0, LO9/d$a;->g:Ljava/lang/String;

    .line 40
    .line 41
    iget-boolean v8, p0, LO9/d$a;->h:Z

    .line 42
    .line 43
    const/4 v9, 0x0

    .line 44
    iget-object v10, p0, LO9/d$a;->j:LN8/d;

    .line 45
    .line 46
    const/16 v13, 0x1a00

    .line 47
    .line 48
    invoke-static/range {v0 .. v13}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
