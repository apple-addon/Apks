.class public final Lcom/apple/android/music/replay/ReplayViewModel$f;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replay/ReplayViewModel;->getDevToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.replay.ReplayViewModel"
    f = "ReplayViewModel.kt"
    l = {
        0x44
    }
    m = "getDevToken"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/replay/ReplayViewModel;

.field public b:Lcom/apple/android/music/replay/ReplayViewModel;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/replay/ReplayViewModel;

.field public e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replay/ReplayViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/replay/ReplayViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/replay/ReplayViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel$f;->d:Lcom/apple/android/music/replay/ReplayViewModel;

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
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel$f;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/replay/ReplayViewModel$f;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/replay/ReplayViewModel$f;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel$f;->d:Lcom/apple/android/music/replay/ReplayViewModel;

    .line 11
    .line 12
    invoke-static {p1, p0}, Lcom/apple/android/music/replay/ReplayViewModel;->access$getDevToken(Lcom/apple/android/music/replay/ReplayViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
