.class public final Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
        "",
        "clearType",
        "()V",
        "",
        "hasType",
        "()Z",
        "clearImageData",
        "hasImageData",
        "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;",
        "",
        "value",
        "getType",
        "()Ljava/lang/String;",
        "setType",
        "(Ljava/lang/String;)V",
        "type",
        "Lcom/google/protobuf/h;",
        "getImageData",
        "()Lcom/google/protobuf/h;",
        "setImageData",
        "(Lcom/google/protobuf/h;)V",
        "imageData",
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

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

.method public final clearImageData()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->clearImageData()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearType()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->clearType()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getImageData()Lcom/google/protobuf/h;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->getImageData()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getImageData(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->getType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final hasImageData()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->hasImageData()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasType()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->hasType()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setImageData(Lcom/google/protobuf/h;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->setImageData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setType(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->setType(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
