.class public final Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u000c\"\u0004\u0008\u0015\u0010\u000eR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0008\u001a\u00020\u00188G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001d\u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
        "value",
        "",
        "playbackSessionIdentifier",
        "getPlaybackSessionIdentifier",
        "()Ljava/lang/String;",
        "setPlaybackSessionIdentifier",
        "(Ljava/lang/String;)V",
        "clearPlaybackSessionIdentifier",
        "",
        "hasPlaybackSessionIdentifier",
        "",
        "playbackSessionRevision",
        "getPlaybackSessionRevision",
        "setPlaybackSessionRevision",
        "clearPlaybackSessionRevision",
        "hasPlaybackSessionRevision",
        "",
        "playbackSessionPriority",
        "getPlaybackSessionPriority",
        "()I",
        "setPlaybackSessionPriority",
        "(I)V",
        "clearPlaybackSessionPriority",
        "hasPlaybackSessionPriority",
        "Companion",
        "SV_RemoteClient_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "build(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final clearPlaybackSessionIdentifier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->clearPlaybackSessionIdentifier()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPlaybackSessionPriority()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->clearPlaybackSessionPriority()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPlaybackSessionRevision()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->clearPlaybackSessionRevision()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPlaybackSessionIdentifier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getPlaybackSessionPriority()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->getPlaybackSessionPriority()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPlaybackSessionRevision()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->getPlaybackSessionRevision()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPlaybackSessionRevision(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasPlaybackSessionIdentifier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->hasPlaybackSessionIdentifier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPlaybackSessionPriority()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->hasPlaybackSessionPriority()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPlaybackSessionRevision()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->hasPlaybackSessionRevision()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setPlaybackSessionIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->setPlaybackSessionIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPlaybackSessionPriority(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->setPlaybackSessionPriority(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPlaybackSessionRevision(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->setPlaybackSessionRevision(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
