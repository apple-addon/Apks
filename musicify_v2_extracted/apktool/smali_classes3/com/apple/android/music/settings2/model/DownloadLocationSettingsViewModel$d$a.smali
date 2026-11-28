.class public final Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1$snapshot$1"
    f = "DownloadLocationSettingsViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;-><init>(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->c()Lcom/apple/android/music/download/g;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 11
    .line 12
    invoke-static {}, Ls8/j;->g()Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->a:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;->b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 27
    .line 28
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->access$freeSpaceSummary(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Lcom/apple/android/music/download/g;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    :cond_1
    invoke-direct {v0, p1, v1, v3, v2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;-><init>(Lcom/apple/android/music/download/g;ZLjava/lang/String;Z)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method
