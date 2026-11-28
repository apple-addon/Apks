.class public final Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion;",
        "",
        "<init>",
        "()V",
        "_create",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;",
        "builder",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic _create(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;
    .locals 1

    .line 1
    const-string p0, "builder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;Lkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
