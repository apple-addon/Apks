.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonVector;,
        Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonSRef;,
        Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonNativeInstance;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "SVPerson.h"
    }
    link = {
        "androidappmusic"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
