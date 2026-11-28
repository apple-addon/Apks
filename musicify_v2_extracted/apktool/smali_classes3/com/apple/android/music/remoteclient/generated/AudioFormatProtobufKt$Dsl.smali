.class public final Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\u0008\u0011\n\u0002\u0010\u0008\n\u0002\u0008\u0018\n\u0002\u0010\u000e\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0012J\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0012J\u0006\u00102\u001a\u00020\u0010J\u0006\u00103\u001a\u00020\u0012J\u0006\u00107\u001a\u00020\u0010J\u0006\u00108\u001a\u00020\u0012J\u0006\u0010<\u001a\u00020\u0010J\u0006\u0010=\u001a\u00020\u0012J\u0006\u0010D\u001a\u00020\u0010J\u0006\u0010E\u001a\u00020\u0012J\u0006\u0010I\u001a\u00020\u0010J\u0006\u0010J\u001a\u00020\u0012J\u0006\u0010N\u001a\u00020\u0010J\u0006\u0010O\u001a\u00020\u0012J\u0006\u0010V\u001a\u00020\u0010J\u0006\u0010W\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\t8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00138G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R$\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00138G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001c\u0010\u0016\"\u0004\u0008\u001d\u0010\u0018R$\u0010 \u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00138G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\u0016\"\u0004\u0008\"\u0010\u0018R$\u0010&\u001a\u00020%2\u0006\u0010\u0008\u001a\u00020%8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R$\u0010-\u001a\u00020\u00122\u0006\u0010\u0008\u001a\u00020\u00128G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R$\u00104\u001a\u00020\u00122\u0006\u0010\u0008\u001a\u00020\u00128G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010/\"\u0004\u00086\u00101R$\u00109\u001a\u00020%2\u0006\u0010\u0008\u001a\u00020%8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008:\u0010(\"\u0004\u0008;\u0010*R$\u0010?\u001a\u00020>2\u0006\u0010\u0008\u001a\u00020>8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR$\u0010F\u001a\u00020>2\u0006\u0010\u0008\u001a\u00020>8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008G\u0010A\"\u0004\u0008H\u0010CR$\u0010K\u001a\u00020>2\u0006\u0010\u0008\u001a\u00020>8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008L\u0010A\"\u0004\u0008M\u0010CR$\u0010Q\u001a\u00020P2\u0006\u0010\u0008\u001a\u00020P8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010U\u00a8\u0006Y"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;",
        "",
        "_builder",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)V",
        "_build",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
        "value",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;",
        "tier",
        "getTier",
        "()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;",
        "setTier",
        "(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;)V",
        "clearTier",
        "",
        "hasTier",
        "",
        "",
        "bitrate",
        "getBitrate",
        "()J",
        "setBitrate",
        "(J)V",
        "clearBitrate",
        "hasBitrate",
        "sampleRate",
        "getSampleRate",
        "setSampleRate",
        "clearSampleRate",
        "hasSampleRate",
        "bitDepth",
        "getBitDepth",
        "setBitDepth",
        "clearBitDepth",
        "hasBitDepth",
        "",
        "codec",
        "getCodec",
        "()I",
        "setCodec",
        "(I)V",
        "clearCodec",
        "hasCodec",
        "spatialized",
        "getSpatialized",
        "()Z",
        "setSpatialized",
        "(Z)V",
        "clearSpatialized",
        "hasSpatialized",
        "multiChannel",
        "getMultiChannel",
        "setMultiChannel",
        "clearMultiChannel",
        "hasMultiChannel",
        "channelLayout",
        "getChannelLayout",
        "setChannelLayout",
        "clearChannelLayout",
        "hasChannelLayout",
        "",
        "audioChannelLayoutDescription",
        "getAudioChannelLayoutDescription",
        "()Ljava/lang/String;",
        "setAudioChannelLayoutDescription",
        "(Ljava/lang/String;)V",
        "clearAudioChannelLayoutDescription",
        "hasAudioChannelLayoutDescription",
        "groupID",
        "getGroupID",
        "setGroupID",
        "clearGroupID",
        "hasGroupID",
        "stableVariantID",
        "getStableVariantID",
        "setStableVariantID",
        "clearStableVariantID",
        "hasStableVariantID",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;",
        "renderingMode",
        "getRenderingMode",
        "()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;",
        "setRenderingMode",
        "(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;)V",
        "clearRenderingMode",
        "hasRenderingMode",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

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

.method public final clearAudioChannelLayoutDescription()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearAudioChannelLayoutDescription()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearBitDepth()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearBitDepth()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearBitrate()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearBitrate()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearChannelLayout()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearChannelLayout()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearCodec()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearCodec()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearGroupID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearGroupID()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearMultiChannel()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearMultiChannel()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRenderingMode()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSampleRate()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearSampleRate()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearSpatialized()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearSpatialized()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearStableVariantID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearStableVariantID()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearTier()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getAudioChannelLayoutDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getAudioChannelLayoutDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAudioChannelLayoutDescription(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getBitDepth()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getBitDepth()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getBitrate()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getBitrate()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getChannelLayout()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getChannelLayout()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getCodec()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getCodec()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getGroupID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getGroupID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getGroupID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getMultiChannel()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getMultiChannel()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getRenderingMode(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getSampleRate()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getSampleRate()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getSpatialized()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getSpatialized()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getStableVariantID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getStableVariantID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getStableVariantID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTier(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasAudioChannelLayoutDescription()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasAudioChannelLayoutDescription()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasBitDepth()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasBitDepth()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasBitrate()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasBitrate()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasChannelLayout()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasChannelLayout()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasCodec()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasCodec()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasGroupID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasGroupID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasMultiChannel()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasMultiChannel()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRenderingMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasRenderingMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSampleRate()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasSampleRate()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasSpatialized()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasSpatialized()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasStableVariantID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasStableVariantID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasTier()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->hasTier()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setAudioChannelLayoutDescription(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setAudioChannelLayoutDescription(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setBitDepth(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setBitDepth(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setBitrate(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setBitrate(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setChannelLayout(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setChannelLayout(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCodec(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setCodec(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setGroupID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setGroupID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setMultiChannel(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setMultiChannel(Z)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setRenderingMode(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setRenderingMode(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setSampleRate(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setSampleRate(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setSpatialized(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setSpatialized(Z)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setStableVariantID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setStableVariantID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTier(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setTier(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
