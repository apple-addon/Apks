.class public final Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKtKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a+\u0010\u0008\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\r\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\r\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0015"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;",
        "",
        "block",
        "Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;",
        "-initializeradioCreationProperties",
        "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;",
        "radioCreationProperties",
        "copy",
        "(Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;",
        "Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference;",
        "getSeedContentReferenceOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference;",
        "seedContentReferenceOrNull",
        "getNowPlayingContentReferenceOrNull",
        "nowPlayingContentReferenceOrNull",
        "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;",
        "getAccountInfoOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;",
        "accountInfoOrNull",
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
.method public static final -initializeradioCreationProperties(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;"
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;->newBuilder()Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties$Builder;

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
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static final synthetic copy(Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;"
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
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl$Companion;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;->toBuilder()Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties$Builder;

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
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static final getAccountInfoOrNull(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;->hasAccountInfo()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;->getAccountInfo()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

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

.method public static final getNowPlayingContentReferenceOrNull(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;->hasNowPlayingContentReference()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;->getNowPlayingContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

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

.method public static final getSeedContentReferenceOrNull(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;->hasSeedContentReference()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;->getSeedContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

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
