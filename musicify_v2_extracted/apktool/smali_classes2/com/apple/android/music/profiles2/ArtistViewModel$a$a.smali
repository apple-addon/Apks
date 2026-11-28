.class public final Lcom/apple/android/music/profiles2/ArtistViewModel$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$a$a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/profiles2/d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$a$a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 4
    .line 5
    :try_start_0
    instance-of p2, p1, Lcom/apple/android/music/profiles2/d$d;

    .line 6
    .line 7
    if-eqz p2, :cond_2

    .line 8
    .line 9
    move-object p2, p1

    .line 10
    check-cast p2, Lcom/apple/android/music/profiles2/d$d;

    .line 11
    .line 12
    iget-object p2, p2, Lcom/apple/android/music/profiles2/d$d;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    invoke-static {p0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$setPageEntity$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 15
    .line 16
    .line 17
    move-object p2, p1

    .line 18
    check-cast p2, Lcom/apple/android/music/profiles2/d$d;

    .line 19
    .line 20
    iget-object p2, p2, Lcom/apple/android/music/profiles2/d$d;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    invoke-static {p0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$seedFavoriteStateFrom(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 23
    .line 24
    .line 25
    check-cast p1, Lcom/apple/android/music/profiles2/d$d;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/apple/android/music/profiles2/d$d;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getLastSeenArtistId$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_0

    .line 42
    .line 43
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$setLastSeenArtistId$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$get_defaultPlayableContent$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)LQj/j0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-static {p0, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$setDefaultPlayableContentFetched$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Z)V

    .line 56
    .line 57
    .line 58
    :cond_0
    if-eqz p2, :cond_1

    .line 59
    .line 60
    invoke-static {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getDefaultPlayableContentFetched$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-nez p2, :cond_2

    .line 65
    .line 66
    :cond_1
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$fetchDefaultPlayableContent(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_0
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :catch_1
    move-exception p0

    .line 77
    throw p0
.end method
