.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/i;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public b:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/collection/mediaapi/viewmodel/h;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->b:Z

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 11
    .line 12
    return-object p0
.end method
