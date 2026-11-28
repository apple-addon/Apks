.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "InitialLibraryRevisionStepsStatus"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "InitialLibraryRevisionStepsStatus.hpp"
    }
    link = {
        "androidappmusic"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;->allocate()V

    return-void
.end method

.method public constructor <init>(LB6/h;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;->allocate()V

    .line 5
    iget v0, p1, LB6/h;->a:I

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;->setItemsVersion(I)V

    .line 7
    iget v0, p1, LB6/h;->b:I

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;->setPlaylistVersion(I)V

    .line 9
    iget v0, p1, LB6/h;->c:I

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;->setLyricsVersion(I)V

    .line 11
    iget p1, p1, LB6/h;->d:I

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;->setTastesVersion(I)V

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native getItemsVersion()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getItemsVersion"
        }
    .end annotation
.end method

.method public native getLyricsVersion()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getLyricsVersion"
        }
    .end annotation
.end method

.method public native getPlaylistVersion()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getPlaylistVersion"
        }
    .end annotation
.end method

.method public native getTastesVersion()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getTastesVersion"
        }
    .end annotation
.end method

.method public native setItemsVersion(I)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setItemsVersion"
        }
    .end annotation
.end method

.method public native setLyricsVersion(I)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setLyricsVersion"
        }
    .end annotation
.end method

.method public native setPlaylistVersion(I)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setPlaylistVersion"
        }
    .end annotation
.end method

.method public native setTastesVersion(I)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setTastesVersion"
        }
    .end annotation
.end method
