.class public final Lx9/u1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchLandingImpl"
    f = "MediaApiSearchLandingImpl.kt"
    l = {
        0x34,
        0x43,
        0x46,
        0x46
    }
    m = "getSearchRecommendations"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/Object;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/google/android/gms/internal/cast/g0;

.field public f:I


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/g0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx9/u1;->e:Lcom/google/android/gms/internal/cast/g0;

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
    .locals 7

    .line 1
    iput-object p1, p0, Lx9/u1;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lx9/u1;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lx9/u1;->f:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    iget-object v0, p0, Lx9/u1;->e:Lcom/google/android/gms/internal/cast/g0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v6, p0

    .line 18
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/gms/internal/cast/g0;->a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
