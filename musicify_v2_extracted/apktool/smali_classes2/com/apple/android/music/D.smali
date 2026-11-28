.class public final Lcom/apple/android/music/D;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.AppleMusicApplication"
    f = "AppleMusicApplication.kt"
    l = {
        0x37b,
        0x394,
        0x395,
        0x396
    }
    m = "onSubscriptionStatusChange"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/AppleMusicApplication;

.field public b:I

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lcom/apple/android/music/AppleMusicApplication;

.field public j:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AppleMusicApplication;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/AppleMusicApplication;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/D;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/D;->h:Lcom/apple/android/music/AppleMusicApplication;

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
    iput-object p1, p0, Lcom/apple/android/music/D;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/D;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/D;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/D;->h:Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lcom/apple/android/music/AppleMusicApplication;->b(Lcom/apple/android/music/AppleMusicApplication;LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
