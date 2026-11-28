.class public final Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u000c\"\u0004\u0008\u0015\u0010\u000eR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0008\u001a\u00020\u00188G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\u0017\u0010 \u001a\u0004\u0018\u00010\u0018*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf;",
        "value",
        "",
        "startTime",
        "getStartTime",
        "()D",
        "setStartTime",
        "(D)V",
        "clearStartTime",
        "",
        "hasStartTime",
        "",
        "endTime",
        "getEndTime",
        "setEndTime",
        "clearEndTime",
        "hasEndTime",
        "Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;",
        "token",
        "getToken",
        "()Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;",
        "setToken",
        "(Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;)V",
        "clearToken",
        "hasToken",
        "tokenOrNull",
        "getTokenOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf;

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

.method public final clearEndTime()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->clearEndTime()Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearStartTime()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->clearStartTime()Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearToken()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->clearToken()Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getEndTime()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->getEndTime()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getStartTime()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->getStartTime()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getToken()Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->getToken()Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getToken(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTokenOrNull(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKtKt;->getTokenOrNull(Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final hasEndTime()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->hasEndTime()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasStartTime()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->hasStartTime()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasToken()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->hasToken()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setEndTime(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->setEndTime(D)Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setStartTime(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->setStartTime(D)Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setToken(Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;->setToken(Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;)Lcom/apple/android/music/remoteclient/generated/LyricsEventProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
