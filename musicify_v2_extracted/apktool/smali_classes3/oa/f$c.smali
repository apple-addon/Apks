.class public final Loa/f$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Loa/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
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
    c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$4$1"
    f = "RadioLockupFactory.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Loa/f;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:LN8/d;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/f;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ZLN8/d;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loa/f;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Ljava/lang/String;",
            "Z",
            "LN8/d;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Loa/f$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Loa/f$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Loa/f$c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iput-object p3, p0, Loa/f$c;->c:Loa/f;

    .line 6
    .line 7
    iput-object p4, p0, Loa/f$c;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iput p5, p0, Loa/f$c;->e:I

    .line 10
    .line 11
    iput-object p6, p0, Loa/f$c;->f:Ljava/lang/String;

    .line 12
    .line 13
    iput-boolean p7, p0, Loa/f$c;->g:Z

    .line 14
    .line 15
    iput-object p8, p0, Loa/f$c;->h:LN8/d;

    .line 16
    .line 17
    iput-object p9, p0, Loa/f$c;->j:Ljava/lang/String;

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
    new-instance v0, Loa/f$c;

    .line 2
    .line 3
    iget-object v8, p0, Loa/f$c;->h:LN8/d;

    .line 4
    .line 5
    iget-object v9, p0, Loa/f$c;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Loa/f$c;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Loa/f$c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v3, p0, Loa/f$c;->c:Loa/f;

    .line 12
    .line 13
    iget-object v4, p0, Loa/f$c;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    iget v5, p0, Loa/f$c;->e:I

    .line 16
    .line 17
    iget-object v6, p0, Loa/f$c;->f:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v7, p0, Loa/f$c;->g:Z

    .line 20
    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, Loa/f$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/f;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ZLN8/d;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Loa/f$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Loa/f$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Loa/f$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Loa/f$c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Loa/f$c;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iget-object v2, p0, Loa/f$c;->c:Loa/f;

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
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const/4 v11, 0x0

    .line 32
    iget-object v12, p0, Loa/f$c;->j:Ljava/lang/String;

    .line 33
    .line 34
    iget v1, p0, Loa/f$c;->e:I

    .line 35
    .line 36
    iget-object v5, p0, Loa/f$c;->f:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v6, p0, Loa/f$c;->a:Ljava/lang/String;

    .line 39
    .line 40
    iget-boolean v8, p0, Loa/f$c;->g:Z

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    iget-object v10, p0, Loa/f$c;->h:LN8/d;

    .line 44
    .line 45
    const/16 v13, 0xa00

    .line 46
    .line 47
    move-object v7, v6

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
