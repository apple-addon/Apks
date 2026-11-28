.class public final Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010!\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00138G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0008\u001a\u00020\u001b8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 R\u0017\u0010#\u001a\u0004\u0018\u00010\u001b*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf;",
        "value",
        "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;",
        "adjustment",
        "getAdjustment",
        "()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;",
        "setAdjustment",
        "(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;)V",
        "clearAdjustment",
        "",
        "hasAdjustment",
        "",
        "",
        "outputDeviceUID",
        "getOutputDeviceUID",
        "()Ljava/lang/String;",
        "setOutputDeviceUID",
        "(Ljava/lang/String;)V",
        "clearOutputDeviceUID",
        "hasOutputDeviceUID",
        "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;",
        "details",
        "getDetails",
        "()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;",
        "setDetails",
        "(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V",
        "clearDetails",
        "hasDetails",
        "detailsOrNull",
        "getDetailsOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf;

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

.method public final clearAdjustment()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->clearAdjustment()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDetails()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->clearDetails()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearOutputDeviceUID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->clearOutputDeviceUID()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getAdjustment()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->getAdjustment()Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAdjustment(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDetails(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getDetailsOrNull(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKtKt;->getDetailsOrNull(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getOutputDeviceUID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->getOutputDeviceUID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getOutputDeviceUID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasAdjustment()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->hasAdjustment()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDetails()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->hasDetails()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasOutputDeviceUID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->hasOutputDeviceUID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setAdjustment(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->setAdjustment(Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setDetails(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->setDetails(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setOutputDeviceUID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;->setOutputDeviceUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
