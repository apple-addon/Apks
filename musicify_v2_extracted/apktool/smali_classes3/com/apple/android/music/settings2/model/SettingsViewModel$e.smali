.class public final Lcom/apple/android/music/settings2/model/SettingsViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/SettingsViewModel;-><init>(Landroid/app/Application;)V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.SettingsViewModel$5$1"
    f = "SettingsViewModel.kt"
    l = {
        0x108
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic c:Lcom/apple/android/music/settings2/model/SettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary;",
            "Lcom/apple/android/music/settings2/model/SettingsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/SettingsViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->c:Lcom/apple/android/music/settings2/model/SettingsViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->c:Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->f()LXh/c;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v1, Lcom/apple/android/music/settings2/model/SettingsViewModel$e$a;->a:Lcom/apple/android/music/settings2/model/SettingsViewModel$e$a;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, LKh/h;

    .line 38
    .line 39
    invoke-direct {v1, p1}, LKh/h;-><init>(LKh/j;)V

    .line 40
    .line 41
    .line 42
    iput v2, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->a:I

    .line 43
    .line 44
    invoke-static {v1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-ne p1, v0, :cond_2

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;->c:Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 52
    .line 53
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->access$get_isMediaLibraryReady$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catch_0
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :catch_1
    move-exception p0

    .line 70
    throw p0
.end method
