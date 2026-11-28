.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel"
    f = "DownloadedMusicViewModel.kt"
    l = {
        0xff
    }
    m = "querySections$addSection"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

.field public b:Ljava/util/List;

.field public c:Ljava/util/LinkedHashMap;

.field public d:Ljava/lang/String;

.field public synthetic e:Ljava/lang/Object;

.field public f:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->f:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    move-object v5, p0

    .line 16
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
