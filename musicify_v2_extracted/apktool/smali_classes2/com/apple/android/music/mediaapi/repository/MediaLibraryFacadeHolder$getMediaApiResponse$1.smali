.class final Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder"
    f = "MediaLibraryFacadeHolder.kt"
    l = {
        0x22c
    }
    m = "getMediaApiResponse"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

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
    .locals 8

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->label:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->access$getMediaApiResponse(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
