.class public final Lcom/apple/android/music/profiles2/ArtistViewModel$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$b$a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LP9/c;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p1, LP9/c;->a:Lcom/apple/android/music/common/v0;

    .line 4
    .line 5
    iget-object p2, p1, Lcom/apple/android/music/common/v0;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$b$a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget p1, p1, Lcom/apple/android/music/common/v0;->b:I

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    if-ne p1, v0, :cond_0

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getPendingFavoriteWrite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getPendingFavoriteWrite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$setPendingFavoriteWrite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Boolean;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    if-eqz p2, :cond_3

    .line 60
    .line 61
    invoke-static {p0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$isOnPage(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    sget-object p1, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->URGENT:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 69
    .line 70
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$schedulePageRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    :goto_1
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 78
    .line 79
    return-object p0

    .line 80
    :catch_0
    move-exception p0

    .line 81
    goto :goto_3

    .line 82
    :catch_1
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    :goto_3
    throw p0
.end method
