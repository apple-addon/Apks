.class final Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->requestMiniSinfs(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController"
    f = "MiniSinfsController.kt"
    l = {
        0x5e
    }
    m = "requestMiniSinfs"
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
.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->this$0:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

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
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->label:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController$requestMiniSinfs$1;->this$0:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;->access$requestMiniSinfs(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
