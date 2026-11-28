.class public final Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ItemKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00138G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0013*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0008\u001a\u00020\u00128G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/Item$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/Item;",
        "value",
        "Lcom/apple/android/music/remoteclient/generated/Item$MediaType;",
        "mediaType",
        "getMediaType",
        "()Lcom/apple/android/music/remoteclient/generated/Item$MediaType;",
        "setMediaType",
        "(Lcom/apple/android/music/remoteclient/generated/Item$MediaType;)V",
        "clearMediaType",
        "",
        "hasMediaType",
        "",
        "Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;",
        "identifierSet",
        "getIdentifierSet",
        "()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;",
        "setIdentifierSet",
        "(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;)V",
        "clearIdentifierSet",
        "hasIdentifierSet",
        "identifierSetOrNull",
        "getIdentifierSetOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;",
        "excludeFromShuffle",
        "getExcludeFromShuffle",
        "()Z",
        "setExcludeFromShuffle",
        "(Z)V",
        "clearExcludeFromShuffle",
        "hasExcludeFromShuffle",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/Item$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/Item;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->build()Lcom/apple/android/music/remoteclient/generated/Item;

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

.method public final clearExcludeFromShuffle()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->clearExcludeFromShuffle()Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIdentifierSet()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->clearIdentifierSet()Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearMediaType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->clearMediaType()Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getExcludeFromShuffle()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->getExcludeFromShuffle()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIdentifierSet()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->getIdentifierSet()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getIdentifierSet(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getIdentifierSetOrNull(Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ItemKtKt;->getIdentifierSetOrNull(Lcom/apple/android/music/remoteclient/generated/ItemOrBuilder;)Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getMediaType()Lcom/apple/android/music/remoteclient/generated/Item$MediaType;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->getMediaType()Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getMediaType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasExcludeFromShuffle()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->hasExcludeFromShuffle()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIdentifierSet()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->hasIdentifierSet()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasMediaType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->hasMediaType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setExcludeFromShuffle(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->setExcludeFromShuffle(Z)Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIdentifierSet(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->setIdentifierSet(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;)Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setMediaType(Lcom/apple/android/music/remoteclient/generated/Item$MediaType;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Item$Builder;->setMediaType(Lcom/apple/android/music/remoteclient/generated/Item$MediaType;)Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
