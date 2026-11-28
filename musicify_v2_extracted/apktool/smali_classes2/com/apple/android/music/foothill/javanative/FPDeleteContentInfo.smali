.class public final Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\u0007H\u0087 J\u0011\u0010\t\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0087 J\t\u0010\n\u001a\u00020\u0007H\u0087 J\u0011\u0010\n\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0087 J\t\u0010\u000b\u001a\u00020\u000cH\u0087 J\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u000cH\u0087 \u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "purchaserAccountID",
        "",
        "value",
        "downloaderAccountID",
        "familyID",
        "familyDepartureFlag",
        "",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "FPDeleteContentInfo"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "FairPlayStructuresPublic.h",
        "PlatformTypes.h"
    }
    link = {
        "storeapi"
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
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
.end method


# virtual methods
.method public final native downloaderAccountID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native downloaderAccountID(J)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native familyDepartureFlag()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native familyDepartureFlag(I)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native familyID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native familyID(J)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native purchaserAccountID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native purchaserAccountID(J)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method
