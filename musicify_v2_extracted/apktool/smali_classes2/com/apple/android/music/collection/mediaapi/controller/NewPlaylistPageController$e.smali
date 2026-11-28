.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->awaitExpression9Bitmap(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController"
    f = "NewPlaylistPageController.kt"
    l = {
        0x303
    }
    m = "awaitExpression9Bitmap"
.end annotation


# instance fields
.field public a:Lfc/d;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

.field public d:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$awaitExpression9Bitmap(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
