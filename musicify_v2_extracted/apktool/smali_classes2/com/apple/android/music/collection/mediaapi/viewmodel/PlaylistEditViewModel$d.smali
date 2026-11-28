.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LV0/y;",
        "LTa/n0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LV0/y;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$firstTrackColor$1"
    f = "PlaylistEditViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:J

.field public synthetic b:LTa/n0;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LV0/y;

    .line 2
    .line 3
    iget-wide p0, p1, LV0/y;->a:J

    .line 4
    .line 5
    check-cast p2, LTa/n0;

    .line 6
    .line 7
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, v1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-wide p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;->a:J

    .line 16
    .line 17
    iput-object p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;->b:LTa/n0;

    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;->a:J

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;->b:LTa/n0;

    .line 9
    .line 10
    sget-object p1, LTa/n0$c;->a:LTa/n0$c;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    sget-wide v0, LV0/y;->h:J

    .line 19
    .line 20
    :cond_0
    new-instance p0, LV0/y;

    .line 21
    .line 22
    invoke-direct {p0, v0, v1}, LV0/y;-><init>(J)V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method
