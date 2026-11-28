.class public final synthetic Lcom/apple/android/music/mediaapi/repository/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;->c(Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
