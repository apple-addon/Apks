.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::ContentRestrictions"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "ContentRestrictions.h"
    }
    link = {
        "medialibrarycore"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native restrictEroticContent()Z
.end method

.method public native restrictExplicitLyrics()Z
.end method

.method public native restrictedMoviesRank()I
.end method

.method public native restrictedTVShowsRank()I
.end method

.method public native setRestrictEroticContent(Z)V
.end method

.method public native setRestrictExplicitLyrics(Z)V
.end method

.method public native setRestrictedMoviesRank(I)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::TrackContentRating"
            }
        .end annotation
    .end param
.end method

.method public native setRestrictedTVShowsRank(I)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::TrackContentRatingRank"
            }
        .end annotation
    .end param
.end method
