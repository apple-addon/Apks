.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "SSBagJNIConnectorKotlin"


# instance fields
.field private final ssBagInterface:Lz6/d;


# direct methods
.method public constructor <init>(Lz6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;->ssBagInterface:Lz6/d;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;->allocate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::string"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;->ssBagInterface:Lz6/d;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz6/d;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v0, "library-daap/base-url"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const-string p0, "https://librarydaap.itunes.apple.com/WebObjects/MZDaap.woa/daap"

    .line 19
    .line 20
    :cond_0
    return-object p0
.end method
