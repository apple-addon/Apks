.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVArtworkInfoNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "ArtworkInfo"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "mlcore"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native _artworkCloudToken()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native _artworkCloudToken(Ljava/lang/String;)V
.end method

.method public native _artworkPid()J
.end method

.method public native _artworkPid(J)V
.end method

.method public native _artworkURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native _artworkURL(Ljava/lang/String;)V
.end method

.method public native _variantType()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "mlcore::Artwork::VariantType"
        }
    .end annotation
.end method

.method public native _variantType(I)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::Artwork::VariantType"
            }
        .end annotation
    .end param
.end method
