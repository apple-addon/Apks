.class public final Lcom/apple/android/music/remoteclient/generated/TracklistKtKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a+\u0010\u0008\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a+\u0010\u0008\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\u000c\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\n*\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0011"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;",
        "",
        "block",
        "Lcom/apple/android/music/remoteclient/generated/Tracklist;",
        "-initializetracklist",
        "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist;",
        "tracklist",
        "copy",
        "(Lcom/apple/android/music/remoteclient/generated/Tracklist;Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist;",
        "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;",
        "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;",
        "(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;",
        "Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;",
        "getStartingItemIndexPathOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;",
        "startingItemIndexPathOrNull",
        "SV_RemoteClient_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final -initializetracklist(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/Tracklist;"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Tracklist;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "newBuilder(...)"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;)Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Tracklist;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static final synthetic copy(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl$Companion;

    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->toBuilder()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    const-string v1, "toBuilder(...)"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;)Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;

    move-result-object p0

    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic copy(Lcom/apple/android/music/remoteclient/generated/Tracklist;Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/remoteclient/generated/Tracklist;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/Tracklist;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;

    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist;->toBuilder()Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;

    move-result-object p0

    const-string v1, "toBuilder(...)"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;)Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;

    move-result-object p0

    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Tracklist;

    move-result-object p0

    return-object p0
.end method

.method public static final getStartingItemIndexPathOrNull(Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;->hasStartingItemIndexPath()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;->getStartingItemIndexPath()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method
