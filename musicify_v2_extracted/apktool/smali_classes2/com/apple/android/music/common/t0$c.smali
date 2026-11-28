.class public final Lcom/apple/android/music/common/t0$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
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
    c = "com.apple.android.music.common.MediaEntityViewController$onItemClicked$4"
    f = "MediaEntityViewController.kt"
    l = {
        0x108
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/t0;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:Landroid/view/View;

.field public final synthetic e:I

.field public final synthetic f:Lcom/apple/android/music/common/actionsheet/J;

.field public final synthetic g:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/t0;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/view/View;",
            "I",
            "Lcom/apple/android/music/common/actionsheet/J;",
            "Landroid/os/Bundle;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/t0$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/t0$c;->b:Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/t0$c;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/t0$c;->d:Landroid/view/View;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/common/t0$c;->e:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/common/t0$c;->f:Lcom/apple/android/music/common/actionsheet/J;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/common/t0$c;->g:Landroid/os/Bundle;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/common/t0$c;

    .line 2
    .line 3
    iget-object v5, p0, Lcom/apple/android/music/common/t0$c;->f:Lcom/apple/android/music/common/actionsheet/J;

    .line 4
    .line 5
    iget-object v6, p0, Lcom/apple/android/music/common/t0$c;->g:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/t0$c;->b:Lcom/apple/android/music/common/t0;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/t0$c;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/common/t0$c;->d:Landroid/view/View;

    .line 12
    .line 13
    iget v4, p0, Lcom/apple/android/music/common/t0$c;->e:I

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/common/t0$c;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/t0$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/t0$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/t0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/t0$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/common/t0$c;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, Lcom/apple/android/music/common/t0$c;->b:Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput v3, p0, Lcom/apple/android/music/common/t0$c;->a:I

    .line 30
    .line 31
    invoke-static {v4, v2, p0}, Lcom/apple/android/music/common/t0;->w0(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Lgi/c;)Ljava/io/Serializable;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    iget v0, p0, Lcom/apple/android/music/common/t0$c;->e:I

    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/common/t0$c;->d:Landroid/view/View;

    .line 43
    .line 44
    if-eqz p1, :cond_4

    .line 45
    .line 46
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/Multiroom;

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/common/t0$c;->g:Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-virtual {v4, p1, v1, v0, p0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/t0$c;->f:Lcom/apple/android/music/common/actionsheet/J;

    .line 58
    .line 59
    invoke-virtual {v4, v2, v1, v0, p0}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 60
    .line 61
    .line 62
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
