.class public final Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKtKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a+\u0010\u0008\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0017"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;",
        "",
        "block",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "-initializenowPlayingPlayerPathProtobuf",
        "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "nowPlayingPlayerPathProtobuf",
        "copy",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
        "Lcom/apple/android/music/remoteclient/generated/OriginProtobuf;",
        "getOriginOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/OriginProtobuf;",
        "originOrNull",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;",
        "getClientOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;",
        "clientOrNull",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;",
        "getPlayerOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;",
        "playerOrNull",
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
.method public static final -initializenowPlayingPlayerPathProtobuf(Loi/l;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;"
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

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
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static final synthetic copy(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, "toBuilder(...)"

    .line 18
    .line 19
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static final getClientOrNull(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;->hasClient()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;->getClient()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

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

.method public static final getOriginOrNull(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/OriginProtobuf;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;->hasOrigin()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;->getOrigin()Lcom/apple/android/music/remoteclient/generated/OriginProtobuf;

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

.method public static final getPlayerOrNull(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;->hasPlayer()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;->getPlayer()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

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
