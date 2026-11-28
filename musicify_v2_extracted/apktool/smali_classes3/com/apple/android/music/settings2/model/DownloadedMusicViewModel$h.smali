.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel"
    f = "DownloadedMusicViewModel.kt"
    l = {
        0x107,
        0x108,
        0x10b,
        0x10e,
        0x114,
        0x117,
        0x11d
    }
    m = "querySections"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/util/LinkedHashMap;

.field public d:Ljava/util/List;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

.field public g:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->f:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->f:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 11
    .line 12
    invoke-static {p1, p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$querySections(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
