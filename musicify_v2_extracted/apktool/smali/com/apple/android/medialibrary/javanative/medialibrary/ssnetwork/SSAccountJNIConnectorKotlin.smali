.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "SSAccountJNIConnectorKotlin"


# instance fields
.field private final ssAccountInterface:Lz6/c;


# direct methods
.method public constructor <init>(Lz6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;->ssAccountInterface:Lz6/c;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;->allocate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(I)Ljava/lang/String;
    .locals 0
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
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
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;->ssAccountInterface:Lz6/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz6/c;->a(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
