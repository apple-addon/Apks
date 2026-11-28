.class public final LZb/f$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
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
    c = "com.apple.android.music.ui.lockupfactory.BaseLockupFactory$Lockup$4"
    f = "BaseLockupFactory.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:LZb/f;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:I

.field public final synthetic g:LN8/d;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LZb/f;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;ILN8/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "LZb/f;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;I",
            "LN8/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LZb/f$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZb/f$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LZb/f$a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iput-object p3, p0, LZb/f$a;->c:LZb/f;

    .line 6
    .line 7
    iput-object p4, p0, LZb/f$a;->d:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iput-object p5, p0, LZb/f$a;->e:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput p6, p0, LZb/f$a;->f:I

    .line 12
    .line 13
    iput-object p7, p0, LZb/f$a;->g:LN8/d;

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
    new-instance v0, LZb/f$a;

    .line 2
    .line 3
    iget v6, p0, LZb/f$a;->f:I

    .line 4
    .line 5
    iget-object v7, p0, LZb/f$a;->g:LN8/d;

    .line 6
    .line 7
    iget-object v1, p0, LZb/f$a;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LZb/f$a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v3, p0, LZb/f$a;->c:LZb/f;

    .line 12
    .line 13
    iget-object v4, p0, LZb/f$a;->d:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    iget-object v5, p0, LZb/f$a;->e:Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, LZb/f$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LZb/f;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;ILN8/d;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LZb/f$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LZb/f$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LZb/f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, LZb/f$a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LZb/f$a;->c:LZb/f;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, LZb/f;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object p1, p0, LZb/f$a;->d:Lkotlin/jvm/internal/F;

    .line 34
    .line 35
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v11, p1

    .line 38
    check-cast v11, Ljava/lang/String;

    .line 39
    .line 40
    iget-object p1, p0, LZb/f$a;->e:Lkotlin/jvm/internal/F;

    .line 41
    .line 42
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v12, p1

    .line 45
    check-cast v12, Ljava/lang/String;

    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    iget-object v10, p0, LZb/f$a;->g:LN8/d;

    .line 49
    .line 50
    iget v1, p0, LZb/f$a;->f:I

    .line 51
    .line 52
    iget-object v6, p0, LZb/f$a;->a:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    const/16 v13, 0x200

    .line 56
    .line 57
    move-object v7, v6

    .line 58
    invoke-static/range {v0 .. v13}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
